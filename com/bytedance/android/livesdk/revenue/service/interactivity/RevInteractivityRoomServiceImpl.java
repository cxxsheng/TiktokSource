package com.bytedance.android.livesdk.revenue.service.interactivity;

import X.C07VH;
import X.C1578100r3l;
import X.C1578450r4K;
import X.C1587230rIU;
import X.C1604630rkY;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1634810sXE;
import X.C1936007bP;
import X.C774330UIy;
import X.InterfaceC1162304Zu;
import X.InterfaceC1487320ohL;
import X.InterfaceC1585630rFu;
import X.InterfaceC1638400sd1;
import X.InterfaceC1702406ep;
import X.InterfaceC1936107bQ;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.revenue.interactivity.PublicScreenMessageType;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RevInteractivityRoomServiceImpl implements InterfaceC1638400sd1, C07VH {
    public final InterfaceC1487320ohL a;
    public final InterfaceC1936107bQ b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1638400sd1
    public final void US(float f) {
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(this.a.getDataCenter().hashCode()));
        if (c1631206KdLIZ != null) {
            c1631206KdLIZ.LIZIZ(new C1587230rIU(f, "key_gift_tray_widget"));
        }
    }

    public RevInteractivityRoomServiceImpl(InterfaceC1487320ohL roomService, InterfaceC1936107bQ inst) {
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = roomService;
        this.b = inst;
    }

    @Override // X.InterfaceC1638400sd1
    public final void qe(final PublicScreenMessageType type, final String content, final Integer num, final boolean z, boolean z2, final boolean z3) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epLIZ = C1578100r3l.LIZ(this.a.getDataCenter());
        if (interfaceC1702406epLIZ != null) {
            interfaceC1702406epLIZ.LIZ(new Function1<InterfaceC1585630rFu, Unit>() { // from class: com.bytedance.android.livesdk.revenue.service.interactivity.RevInteractivityRoomServiceImpl$insertSimpleContent$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1585630rFu interfaceC1585630rFu) {
                    InterfaceC1585630rFu it = interfaceC1585630rFu;
                    Intrinsics.checkNotNullParameter(it, "it");
                    PublicScreenMessageType publicScreenMessageType = type;
                    Intrinsics.checkNotNullParameter(publicScreenMessageType, "<this>");
                    if (C774330UIy.LIZ[publicScreenMessageType.ordinal()] == 1) {
                        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType = PublicScreenConfig$MessageModelType.DISABLE_GIFT_NOTICE;
                        String str = content;
                        it.Y8(C1578450r4K.LIZ(null, PSMessageAction.UNKNOW, publicScreenConfig$MessageModelType, null, num, str, z, z3, false));
                        return Unit.INSTANCE;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            });
        }
    }

    @Override // X.InterfaceC1638400sd1
    public final void du(String dressId, IText iText, Map map, IBaseUser user, String finishSelfSchema, C1634810sXE playListener, Map map2) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(finishSelfSchema, "finishSelfSchema");
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        C1604630rkY c1604630rkY = new C1604630rkY(dressId, iText, map, user, finishSelfSchema, playListener, map2);
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) this.b.LIZ().LIZJ(C1936007bP.LIZ);
        if (middlewareRoomContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) middlewareRoomContext.U6.LIZ(middlewareRoomContext, MiddlewareRoomContext.z8[222])) != null) {
            interfaceC1162304Zu.setValue(c1604630rkY);
        }
    }
}
