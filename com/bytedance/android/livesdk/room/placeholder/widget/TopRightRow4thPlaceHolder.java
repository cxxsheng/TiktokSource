package com.bytedance.android.livesdk.room.placeholder.widget;

import X.AbstractC1617620s5V;
import X.AbstractC1625090sHY;
import X.C04YF;
import X.C09XP;
import X.C1454250nq0;
import X.C1624460sGX;
import X.C1624870sHC;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC1721506hu;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.message.model.UpperRightWidgetDataMessage;
import com.bytedance.android.livesdk.paas.HostInfoPresenterKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.IWidgetType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TopRightRow4thPlaceHolder extends C1624870sHC implements OnMessageListener {
    public List<C09XP> b;
    public InterfaceC1721506hu c;
    public final HashMap<InterfaceC1721506hu, C1454250nq0> a = new HashMap<>();
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // X.C1624870sHC, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1624870sHC
    public final boolean controlCardVisible() {
        return C1624460sGX.LIZLLL();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        if (!new SSettingKey<Boolean>() { // from class: X.0OlJ
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return 0;
        }
        return 8;
    }

    @Override // X.C1624870sHC, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Collection<C1454250nq0> collectionValues = this.a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (AbstractC1617620s5V abstractC1617620s5V : collectionValues) {
            Intrinsics.checkNotNull(abstractC1617620s5V);
            super.detachWidget(abstractC1617620s5V);
        }
        this.a.clear();
        this.b = null;
        this.c = null;
        this.d.clear();
        super.onUnload();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        ViewGroup viewGroup;
        if (i == 8 && (viewGroup = this.containerView) != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        ViewGroup viewGroup;
        if (i == 8 && (viewGroup = this.containerView) != null) {
            UtilityKotlinExtentionsKt.LJIL(viewGroup);
        }
    }

    @Override // X.C1624870sHC, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        if (isAlive()) {
            super.onLoad(objArr);
        }
    }

    @Override // X.C1624870sHC, X.InterfaceC1939807c1
    public final void detachWidget(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (isAlive() && (widget instanceof IWidgetType)) {
            HashMap<InterfaceC1721506hu, C1454250nq0> map = this.a;
            C1454250nq0 c1454250nq0 = map.get(widget);
            if (c1454250nq0 == null) {
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                c1454250nq0 = new C1454250nq0(widget, dataCenter);
                map.put(widget, c1454250nq0);
            }
            super.detachWidget(c1454250nq0);
            this.a.remove(widget);
        }
    }

    @Override // X.C1624870sHC, X.InterfaceC1939807c1
    public final void requestDismiss(InterfaceC1721506hu widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (isAlive() && (widget instanceof IWidgetType) && Intrinsics.areEqual(widget, this.c)) {
            HashMap<InterfaceC1721506hu, C1454250nq0> map = this.a;
            C1454250nq0 c1454250nq0 = map.get(widget);
            if (c1454250nq0 == null) {
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                c1454250nq0 = new C1454250nq0(widget, dataCenter);
                map.put(widget, c1454250nq0);
            }
            super.requestDismiss(c1454250nq0);
            this.c = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1624870sHC, X.InterfaceC1939807c1
    public final void attachWidget(InterfaceC1721506hu widget) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (isAlive() && (widget instanceof IWidgetType)) {
            HashMap<InterfaceC1721506hu, C1454250nq0> map = this.a;
            C1454250nq0 c1454250nq0 = map.get(widget);
            if (c1454250nq0 == null) {
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                c1454250nq0 = new C1454250nq0(widget, dataCenter);
                map.put(widget, c1454250nq0);
            }
            C1454250nq0 c1454250nq02 = c1454250nq0;
            if (C1624460sGX.LIZLLL()) {
                HashMap<InterfaceC1721506hu, AbstractC1625090sHY> cards = getCards();
                ALambdaS528S0200000_3 aLambdaS528S0200000_3 = new ALambdaS528S0200000_3(this, widget, 34);
                if (cards.get(c1454250nq02) == null) {
                    cards.put(c1454250nq02, aLambdaS528S0200000_3.invoke());
                }
            }
            super.attachWidget(c1454250nq02);
            MiddlewareRoomContext.y8.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
            if (middlewareRoomContextLIZ != null && (interfaceC1702406epLJIIL = middlewareRoomContextLIZ.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
                value.addMessageListener(MessageType.UPPER_RIGHT_WIDGET_DATA_MESSAGE.getIntType(), this);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IWidgetType.ExternalWidgetType externalWidgetTypeLIZLLL;
        IWidgetType iWidgetType;
        if (iMessage instanceof UpperRightWidgetDataMessage) {
            List<C09XP> list = ((UpperRightWidgetDataMessage) iMessage).b;
            this.b = list;
            InterfaceC1721506hu interfaceC1721506hu = this.c;
            if (interfaceC1721506hu != null && list != null) {
                if ((list instanceof Collection) && list.isEmpty()) {
                    requestDismiss(interfaceC1721506hu);
                } else {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        Integer num = ((C09XP) it.next()).b;
                        if (!(interfaceC1721506hu instanceof IWidgetType) || (iWidgetType = (IWidgetType) interfaceC1721506hu) == null || (externalWidgetTypeLIZLLL = iWidgetType.LIZLLL()) == null) {
                            externalWidgetTypeLIZLLL = IWidgetType.ExternalWidgetType.UNKNOWN;
                        }
                        if (Intrinsics.areEqual(num, Integer.valueOf(externalWidgetTypeLIZLLL.getValue()))) {
                            break;
                        }
                    }
                    requestDismiss(interfaceC1721506hu);
                }
            }
            HostInfoPresenterKt.onSaaS(new CallScope(), new ALambdaS863S0100000_32(this, 370));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1624870sHC, X.InterfaceC1939807c1
    public final void requestShow(InterfaceC1721506hu widget) {
        int value;
        IWidgetType iWidgetType;
        IWidgetType.ExternalWidgetType externalWidgetTypeLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value2;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (isAlive() && (widget instanceof IWidgetType)) {
            List<C09XP> list = null;
            if (this.b == null) {
                MiddlewareRoomContext.y8.getClass();
                MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
                if (middlewareRoomContextLIZ != null && (room = middlewareRoomContextLIZ.getRoom()) != null && (value2 = room.getValue()) != null) {
                    list = value2.upperRightWidgetDataList;
                }
                this.b = list;
            }
            InterfaceC1721506hu interfaceC1721506hu = this.c;
            if (interfaceC1721506hu != null) {
                if ((interfaceC1721506hu instanceof IWidgetType) && (iWidgetType = (IWidgetType) interfaceC1721506hu) != null && (externalWidgetTypeLIZLLL = iWidgetType.LIZLLL()) != null) {
                    value = externalWidgetTypeLIZLLL.getValue();
                } else {
                    value = IWidgetType.ExternalWidgetType.UNKNOWN.getValue();
                }
                if (Ig(value, this.b) < Ig(((IWidgetType) widget).LIZLLL().getValue(), this.b)) {
                    requestDismiss(interfaceC1721506hu);
                } else {
                    return;
                }
            }
            HashMap<InterfaceC1721506hu, C1454250nq0> map = this.a;
            C1454250nq0 c1454250nq0 = map.get(widget);
            if (c1454250nq0 == null) {
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                c1454250nq0 = new C1454250nq0(widget, dataCenter);
                map.put(widget, c1454250nq0);
            }
            C1454250nq0 c1454250nq02 = c1454250nq0;
            if (C1624460sGX.LIZLLL()) {
                HashMap<InterfaceC1721506hu, AbstractC1625090sHY> cards = getCards();
                ALambdaS528S0200000_3 aLambdaS528S0200000_3 = new ALambdaS528S0200000_3(this, widget, 34);
                if (cards.get(c1454250nq02) == null) {
                    cards.put(c1454250nq02, aLambdaS528S0200000_3.invoke());
                }
            }
            List<C09XP> list2 = this.b;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    Integer num = ((C09XP) it.next()).b;
                    int value3 = ((IWidgetType) widget).LIZLLL().getValue();
                    if (num != null && num.intValue() == value3) {
                        super.requestShow(c1454250nq02);
                        this.c = widget;
                    }
                }
            }
        }
    }

    public static int Ig(int i, List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C09XP c09xp = (C09XP) it.next();
                Integer num = c09xp.b;
                if (num != null && num.intValue() == i) {
                    Integer num2 = c09xp.d;
                    if (num2 != null) {
                        return num2.intValue();
                    }
                    return 0;
                }
            }
            return 0;
        }
        return 0;
    }
}
