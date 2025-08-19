package com.bytedance.android.livesdk.revenue.service.toolbar;

import X.AbstractC1934707bC;
import X.AbstractC1941107cE;
import X.C07VH;
import X.C1634360sWV;
import X.C1673506aA;
import X.C1932507aq;
import X.InterfaceC1644400smh;
import X.InterfaceC1808906w0;
import X.InterfaceC1935907bO;
import X.InterfaceC1936107bQ;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.LIVE_TOOLBAR_BUTTON_DYNAMIC_ENABLE;
import com.bytedance.android.livesdk.config.ToolBarButtonEntranceConfig;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class RevToolbarRoomServiceImpl implements C07VH, InterfaceC1644400smh {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final InterfaceC1936107bQ a;
    public final List<AbstractC1941107cE> b;
    public final C1634360sWV c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.InterfaceC1644400smh
    public final List<Object> J3() {
        return this.b;
    }

    @Override // X.C07VH
    public final void onStop() {
        ((ArrayList) this.b).clear();
    }

    public final InterfaceC1935907bO LIZ() {
        return (InterfaceC1935907bO) this.c.LIZ(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RevToolbarRoomServiceImpl.class, "commonSlotViewModel", "getCommonSlotViewModel()Lcom/bytedance/android/livesdk/revenue/toolbar/IRevCommonSlotViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC1644400smh
    public final ToolBarButtonEntranceConfig eq0() {
        Boolean value = LIVE_TOOLBAR_BUTTON_DYNAMIC_ENABLE.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return new ToolBarButtonEntranceConfig(value.booleanValue());
    }

    @Override // X.InterfaceC1644400smh
    public final boolean AI(int i) {
        return C1673506aA.LJFF().LJIJJLI(LIZIZ(i));
    }

    @Override // X.InterfaceC1644400smh
    public final String e30(int i) {
        String strName;
        ToolbarButton toolbarButtonLIZIZ = LIZIZ(i);
        if (toolbarButtonLIZIZ == null || (strName = toolbarButtonLIZIZ.name()) == null) {
            return "";
        }
        return strName;
    }

    public final ToolbarButton LIZIZ(int i) {
        InterfaceC1808906w0 interfaceC1808906w0;
        AbstractC1941107cE abstractC1941107cED3;
        InterfaceC1935907bO interfaceC1935907bOLIZ = LIZ();
        if (!(interfaceC1935907bOLIZ instanceof InterfaceC1808906w0) || (interfaceC1808906w0 = (InterfaceC1808906w0) interfaceC1935907bOLIZ) == null || (abstractC1941107cED3 = interfaceC1808906w0.D3(i)) == null) {
            return null;
        }
        ToolbarButton toolbarButtonLJIIJJI = abstractC1941107cED3.LJIIJJI(false, false);
        if (toolbarButtonLJIIJJI != null) {
            toolbarButtonLJIIJJI.setServerId(i);
        }
        return toolbarButtonLJIIJJI;
    }

    public RevToolbarRoomServiceImpl(InterfaceC1936107bQ inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = inst;
        this.b = new ArrayList();
        this.c = new C1634360sWV(new ALambdaS834S0100000_3(this, 367), AFLambdaS355S0000000_3.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    }

    @Override // X.InterfaceC1644400smh
    public final void R81(final AbstractC1934707bC behavior, final RevToolbarConstants constants, final C1932507aq rule) {
        Intrinsics.checkNotNullParameter(constants, "constants");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(rule, "rule");
        ((ArrayList) this.b).add(new AbstractC1941107cE(behavior, constants, rule) { // from class: X.07au
            public final AbstractC1934707bC LJFF;
            public final C1932507aq LJI;
            public final RevToolbarConstants LJII;

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                return new C1932407ap(this.LJI);
            }

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C1932307ao.LIZIZ(this.LJII);
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(button, "button");
                return new C1933007av(this.LJFF);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new C1932407ap(rule), C1932307ao.LIZIZ(constants), 1);
                Intrinsics.checkNotNullParameter(behavior, "behavior");
                Intrinsics.checkNotNullParameter(rule, "rule");
                Intrinsics.checkNotNullParameter(constants, "toolbarButtonConstants");
                this.LJFF = behavior;
                this.LJI = rule;
                this.LJII = constants;
            }
        });
    }
}
