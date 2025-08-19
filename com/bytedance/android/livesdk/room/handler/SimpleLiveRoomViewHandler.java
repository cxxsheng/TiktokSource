package com.bytedance.android.livesdk.room.handler;

import X.C078V;
import X.C1471810oIK;
import X.C1555905wI;
import X.C1641106Ny;
import X.C1673506aA;
import X.C1936707bW;
import X.C1936807bX;
import X.C1937707bg;
import X.C1937807bh;
import X.C1939907c2;
import X.C1940007c3;
import X.C1940107c4;
import X.C1940207c5;
import X.InterfaceC15989067s;
import X.InterfaceC1627400sLH;
import X.InterfaceC1721506hu;
import X.InterfaceC18534077p;
import X.InterfaceC1939807c1;
import X.InterfaceC2344361Gj1;
import android.view.View;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.commerce.coupon.LiveCouponIconModel;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.room.iconmodel.ExternalIconModelWrapper;
import com.bytedance.android.livesdk.room.placeholder.behavior.AudienceGroupPurchaseWrapper;
import com.bytedance.android.livesdkapi.depend.model.live.ShortTermIndicatorConfig;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalButton;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IExternalViewGroup;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.sti.IExternalIconModel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NotImplementedError;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SimpleLiveRoomViewHandler implements InterfaceC2344361Gj1 {
    public final Map<InterfaceC15989067s, InterfaceC1939807c1> LIZ;
    public final InterfaceC1627400sLH LIZIZ;
    public final DataCenter LIZJ;

    public final void onEventForSaas(C1940207c5 couponDialogWidgetEvent) {
        Intrinsics.checkNotNullParameter(couponDialogWidgetEvent, "couponDialogWidgetEvent");
    }

    @Override // X.InterfaceC2344361Gj1
    public final String getToolbarButtonNames() {
        InterfaceC18534077p interfaceC18534077p;
        C078V c078vLJFF = C1673506aA.LJFF();
        if (!(c078vLJFF instanceof C078V) || c078vLJFF == null || (interfaceC18534077p = c078vLJFF.LJIIIZ) == null) {
            return null;
        }
        return interfaceC18534077p.LJ();
    }

    @Override // X.InterfaceC2344361Gj1
    public final void loadLegacyModel() {
        InterfaceC1627400sLH interfaceC1627400sLH = this.LIZIZ;
        if (interfaceC1627400sLH != null) {
            interfaceC1627400sLH.Mn0(new LiveCouponIconModel(this.LIZJ), Integer.valueOf(ShortTermIndicatorConfig.ElementType.CommerceRaffleTicket.typeId));
        }
    }

    @Override // X.InterfaceC2344361Gj1
    public final IExternalViewGroup LJII() {
        C1940107c4 id = C1940107c4.LIZ;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.areEqual("local_test", ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getChannel());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    public static ExtendedToolbarButton LJIIL(String str) {
        ToolbarButton toolbarButtonFromName = ToolbarButton.fromName(str);
        if (toolbarButtonFromName != null) {
            return toolbarButtonFromName.extended();
        }
        return null;
    }

    @Override // X.InterfaceC2344361Gj1
    public final void LIZ(IExternalButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        ExtendedToolbarButton extendedToolbarButtonLJIIL = LJIIL(button.getTargetButtonName());
        if (extendedToolbarButtonLJIIL != null) {
            C1673506aA.LIZ().LIZ(extendedToolbarButtonLJIIL);
        }
    }

    @Override // X.InterfaceC2344361Gj1
    public final void LIZLLL(IExternalButton viewProvider) {
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        ExtendedToolbarButton extendedToolbarButtonLJIIL = LJIIL(viewProvider.getTargetButtonName());
        if (extendedToolbarButtonLJIIL != null) {
            LJIIJ(extendedToolbarButtonLJIIL, viewProvider);
        }
    }

    @Override // X.InterfaceC2344361Gj1
    public final void LJFF(IExternalButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        ExtendedToolbarButton extendedToolbarButtonLJIIL = LJIIL(button.getTargetButtonName());
        if (extendedToolbarButtonLJIIL != null) {
            C1673506aA.LIZ().LJ(extendedToolbarButtonLJIIL);
        }
    }

    @Override // X.InterfaceC2344361Gj1
    public final <M> void LJIIIZ(IExternalIconModel<M> iconModel) {
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        ExternalIconModelWrapper externalIconModelWrapper = new ExternalIconModelWrapper(iconModel);
        InterfaceC1627400sLH interfaceC1627400sLH = this.LIZIZ;
        if (interfaceC1627400sLH != null) {
            interfaceC1627400sLH.Mn0(externalIconModelWrapper, Integer.valueOf(iconModel.LIZLLL()));
        }
    }

    @Override // X.InterfaceC2344361Gj1
    public final void requestDismiss(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Iterator<T> it = this.LIZ.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC1939807c1) it.next()).requestDismiss(widget);
        }
    }

    @Override // X.InterfaceC2344361Gj1
    public final void requestShow(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Iterator<T> it = this.LIZ.values().iterator();
        while (it.hasNext()) {
            ((InterfaceC1939807c1) it.next()).requestShow(widget);
        }
    }

    public final C1937707bg LJIIJJI(IExternalButton iExternalButton) {
        String targetButtonName = iExternalButton.getTargetButtonName();
        int iHashCode = targetButtonName.hashCode();
        if (iHashCode != -853286175) {
            if (iHashCode != -584678670) {
                if (iHashCode == 180214491 && targetButtonName.equals("COMMERCE")) {
                    if (DataCenterExtensionsKt.isAnchor(this.LIZJ, false)) {
                        return new C1471810oIK(iExternalButton);
                    }
                    return new C1936707bW(iExternalButton);
                }
            } else if (targetButtonName.equals("COMMERCE_LIVE_AD")) {
                if (DataCenterExtensionsKt.isAnchor(this.LIZJ, false)) {
                    return new C1936807bX(iExternalButton);
                }
                return new C1937807bh(iExternalButton);
            }
        } else if (targetButtonName.equals("GROUP_PURCHASE")) {
            if (DataCenterExtensionsKt.isAnchor(this.LIZJ, false)) {
                return new C1937707bg(iExternalButton);
            }
            return new AudienceGroupPurchaseWrapper(iExternalButton);
        }
        return new C1937707bg(iExternalButton);
    }

    @Override // X.InterfaceC2344361Gj1
    public final void LIZIZ(InterfaceC1721506hu widget, InterfaceC15989067s constraint) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        InterfaceC1939807c1 interfaceC1939807c1 = this.LIZ.get(constraint);
        if (interfaceC1939807c1 != null) {
            interfaceC1939807c1.attachWidget(widget);
        }
    }

    @Override // X.InterfaceC2344361Gj1
    public final void LIZJ(InterfaceC1721506hu widget, InterfaceC15989067s constraint) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        InterfaceC1939807c1 interfaceC1939807c1 = this.LIZ.get(constraint);
        if (interfaceC1939807c1 != null) {
            interfaceC1939807c1.detachWidget(widget);
        }
    }

    @Override // X.InterfaceC2344361Gj1
    public final void LJI(NewToolbarButtonConstants button, ToolbarComponentCheckInterface loadFilter) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(loadFilter, "loadFilter");
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LJ(this.LIZJ, button, loadFilter);
    }

    public static void LJIIJ(ExtendedToolbarButton extendedToolbarButton, IExternalButton iExternalButton) {
        C1641106Ny.f.getClass();
        C1641106Ny c1641106NyLIZ = C1555905wI.LIZ(null);
        if (c1641106NyLIZ != null) {
            Map<ExtendedToolbarButton, Function0<View>> value = c1641106NyLIZ.Zk1().getValue();
            ExtendedToolbarButton extendedToolbarButtonMappingFold = ToolbarButton.mappingFold(extendedToolbarButton);
            if (extendedToolbarButtonMappingFold != null) {
                c1641106NyLIZ.Zk1().setValue(MapsKt__MapsKt.plus(value, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(extendedToolbarButtonMappingFold, new ALambdaS834S0100000_3(iExternalButton, 368)))));
            }
        }
    }

    @Override // X.InterfaceC2344361Gj1
    public final void LJ(IExternalButton button, InterfaceC15989067s constraint) {
        ExtendedToolbarButton extendedToolbarButtonLJIIL;
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        if (!NewCommonSlotOpt.LIZIZ() && (extendedToolbarButtonLJIIL = LJIIL(button.getTargetButtonName())) != null) {
            C1937707bg c1937707bgLJIIJJI = LJIIJJI(button);
            if (Intrinsics.areEqual(constraint, C1939907c2.LIZ)) {
                C1673506aA.LJFF().LIZIZ(extendedToolbarButtonLJIIL, c1937707bgLJIIJJI);
            } else if (Intrinsics.areEqual(constraint, C1940007c3.LIZ)) {
                C1673506aA.LIZJ().LIZIZ(extendedToolbarButtonLJIIL, c1937707bgLJIIJJI);
            } else if (Intrinsics.areEqual("local_test", ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getChannel())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("现在不支持除了主按钮区/more按钮区域之外的其他按钮区域");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }
            LJIIJ(extendedToolbarButtonLJIIL, button);
            if (Intrinsics.areEqual(button.getTargetButtonName(), "COMMERCE")) {
                if (DataCenterExtensionsKt.isAnchor(this.LIZJ, false)) {
                    this.LIZJ.lambda$put$1("DATA_COMMERCE_COMPAT_ANCHOR_BTN_ATTACH", Boolean.TRUE);
                } else {
                    DataCenter dataCenter = this.LIZJ;
                    Boolean bool = Boolean.TRUE;
                    dataCenter.lambda$put$1("DATA_COMMERCE_COMPAT_AUDIENCE_BTN_ATTACH", bool);
                    this.LIZJ.lambda$put$1("DATA_COMMERCE_COMPAT_AUDIENCE_HAS_ATTACHED", bool);
                }
            }
            if (Intrinsics.areEqual(button.getTargetButtonName(), "GAME_PROMOTE")) {
                if (DataCenterExtensionsKt.isAnchor(this.LIZJ, false)) {
                    this.LIZJ.lambda$put$1("DATA_GAME_PROMOTE_ANCHOR_BTN_ATTACH", Boolean.TRUE);
                } else {
                    this.LIZJ.lambda$put$1("DATA_GAME_PROMOTE_AUDIENCE_BTN_ATTACH", Boolean.TRUE);
                }
            }
            if (Intrinsics.areEqual(button.getTargetButtonName(), "COMMERCE_LIVE_AD")) {
                if (DataCenterExtensionsKt.isAnchor(this.LIZJ, false)) {
                    this.LIZJ.lambda$put$1("DATA_COMMERCE_COMPAT_ANCHOR_BTN_ATTACH", Boolean.TRUE);
                } else {
                    this.LIZJ.lambda$put$1("DATA_COMMERCE_COMPAT_AUDIENCE_BTN_ATTACH", Boolean.TRUE);
                }
            }
        }
    }

    @Override // X.InterfaceC2344361Gj1
    public final void LJIIIIZZ(IExternalButton button, InterfaceC15989067s constraint) {
        ExtendedToolbarButton extendedToolbarButtonLJIIL;
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(constraint, "constraint");
        if (!NewCommonSlotOpt.LIZIZ() && (extendedToolbarButtonLJIIL = LJIIL(button.getTargetButtonName())) != null) {
            C1937707bg c1937707bgLJIIJJI = LJIIJJI(button);
            if (Intrinsics.areEqual(constraint, C1939907c2.LIZ)) {
                C1673506aA.LJFF().LJJIIJZLJL(extendedToolbarButtonLJIIL, c1937707bgLJIIJJI);
            } else if (Intrinsics.areEqual(constraint, C1940007c3.LIZ)) {
                C1673506aA.LIZJ().LJJIIJZLJL(extendedToolbarButtonLJIIL, c1937707bgLJIIJJI);
            } else if (Intrinsics.areEqual("local_test", ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getChannel())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("An operation is not implemented: ");
                sb.append("现在不支持除了主按钮区/more按钮区域之外的其他按钮区域");
                throw new NotImplementedError(StringBuilderCache.release(sb));
            }
            C1641106Ny.f.getClass();
            C1641106Ny c1641106NyLIZ = C1555905wI.LIZ(null);
            if (c1641106NyLIZ != null) {
                Map<ExtendedToolbarButton, Function0<View>> value = c1641106NyLIZ.Zk1().getValue();
                ExtendedToolbarButton extendedToolbarButtonMappingFold = ToolbarButton.mappingFold(extendedToolbarButtonLJIIL);
                if (extendedToolbarButtonMappingFold != null) {
                    c1641106NyLIZ.Zk1().setValue(MapsKt__MapsKt.minus((Map<? extends ExtendedToolbarButton, ? extends V>) ((Map<? extends Object, ? extends V>) value), extendedToolbarButtonMappingFold));
                }
            }
            if (Intrinsics.areEqual(button.getTargetButtonName(), "COMMERCE")) {
                if (DataCenterExtensionsKt.isAnchor(this.LIZJ, false)) {
                    this.LIZJ.lambda$put$1("DATA_COMMERCE_COMPAT_ANCHOR_BTN_ATTACH", Boolean.FALSE);
                } else {
                    this.LIZJ.lambda$put$1("DATA_COMMERCE_COMPAT_AUDIENCE_BTN_ATTACH", Boolean.FALSE);
                }
            }
            if (Intrinsics.areEqual(button.getTargetButtonName(), "GAME_PROMOTE")) {
                if (DataCenterExtensionsKt.isAnchor(this.LIZJ, false)) {
                    this.LIZJ.lambda$put$1("DATA_GAME_PROMOTE_ANCHOR_BTN_ATTACH", Boolean.FALSE);
                } else {
                    this.LIZJ.lambda$put$1("DATA_GAME_PROMOTE_AUDIENCE_BTN_ATTACH", Boolean.FALSE);
                }
            }
        }
    }

    public SimpleLiveRoomViewHandler(Map<InterfaceC15989067s, InterfaceC1939807c1> placeHolderMap, InterfaceC1627400sLH interfaceC1627400sLH, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(placeHolderMap, "placeHolderMap");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = placeHolderMap;
        this.LIZIZ = interfaceC1627400sLH;
        this.LIZJ = dataCenter;
    }
}
