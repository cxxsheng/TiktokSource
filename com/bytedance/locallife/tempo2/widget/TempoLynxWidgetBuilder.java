package com.bytedance.locallife.tempo2.widget;

import X.C0Z18;
import X.C1870220yev;
import X.C1872510yic;
import X.C19807212Ux;
import X.InterfaceC1869900yeP;
import X.InterfaceC1870330yf6;
import X.InterfaceC1870350yf8;
import X.InterfaceC1871080ygJ;
import android.content.Context;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeLynxHolder;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TempoLynxWidgetBuilder extends C1872510yic {
    public final InterfaceC1871080ygJ LJI;

    public TempoLynxWidgetBuilder() {
        super("lynx");
        C1870220yev.LIZLLL().LIZ();
        this.LJI = C19807212Ux.LIZ;
    }

    @Override // X.C1872510yic, X.AbstractC1870310yf4
    public final void LIZLLL() {
        super.LIZLLL();
        LJI(new String[]{"url", "data", "globalProps", "preDecode"}, new InterfaceC1870350yf8() { // from class: X.0ygH
            @Override // X.InterfaceC1870800yfr
            public final void LIZ(Object obj, NodeHolder holder) {
                Object first;
                Object first2;
                Object first3;
                String str;
                Map<String, ? extends Object> mapEmptyMap;
                Map<String, ? extends Object> mapEmptyMap2;
                List value = (List) obj;
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Pair pair = (Pair) value.get(0);
                if (pair != null) {
                    first = pair.getFirst();
                } else {
                    first = null;
                }
                Pair pair2 = (Pair) value.get(1);
                if (pair2 != null) {
                    first2 = pair2.getFirst();
                } else {
                    first2 = null;
                }
                Pair pair3 = (Pair) value.get(2);
                if (pair3 != null) {
                    first3 = pair3.getFirst();
                } else {
                    first3 = null;
                }
                if (holder instanceof NodeLynxHolder) {
                    NodeLynxHolder nodeLynxHolder = (NodeLynxHolder) holder;
                    if (first instanceof String) {
                        str = (String) first;
                    } else {
                        str = null;
                    }
                    if (!(first2 instanceof Map) || (mapEmptyMap = (Map) first2) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    if (!(first3 instanceof Map) || (mapEmptyMap2 = (Map) first3) == null) {
                        mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                    }
                    nodeLynxHolder.LJIL(str, mapEmptyMap, mapEmptyMap2);
                }
            }
        }, new InterfaceC1869900yeP() { // from class: X.0ygI
            @Override // X.InterfaceC1869900yeP
            public final void LIZ(C1869320ydT loadConfig, List valueArray) {
                String str;
                Object next;
                Object second;
                Boolean bool;
                boolean zBooleanValue;
                Object next2;
                Object second2;
                Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
                Intrinsics.checkNotNullParameter(valueArray, "valueArray");
                Iterator it = valueArray.iterator();
                while (true) {
                    str = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((Pair) next).getFirst(), "preDecode")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Pair pair = (Pair) next;
                if (pair != null) {
                    second = pair.getSecond();
                } else {
                    second = null;
                }
                if (second instanceof Boolean) {
                    bool = (Boolean) second;
                } else {
                    bool = null;
                }
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                Iterator it2 = valueArray.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (Intrinsics.areEqual(((Pair) next2).getFirst(), "url")) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                Pair pair2 = (Pair) next2;
                if (pair2 != null) {
                    second2 = pair2.getSecond();
                } else {
                    second2 = null;
                }
                if (second2 instanceof String) {
                    str = (String) second2;
                }
                if (zBooleanValue && str != null && str.length() != 0) {
                    this.LIZ.LJI.LIZIZ(str);
                }
            }
        });
        LJIIIIZZ("onLoadStart", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoLynxWidgetBuilder$initWidget$3
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> action) {
                NodeLynxHolder nodeLynxHolder;
                C0Z18 c0z18;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                if ((holder instanceof NodeLynxHolder) && (nodeLynxHolder = (NodeLynxHolder) holder) != null && (c0z18 = nodeLynxHolder.LJIIZILJ) != null) {
                    c0z18.LIZLLL = new Function0<Unit>() { // from class: com.bytedance.locallife.tempo2.widget.TempoLynxWidgetBuilder$initWidget$3.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            action.invoke(MapsKt__MapsKt.emptyMap());
                            return Unit.INSTANCE;
                        }
                    };
                }
            }
        });
        LJIIIIZZ("onLoadSuccess", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoLynxWidgetBuilder$initWidget$4
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> action) {
                NodeLynxHolder nodeLynxHolder;
                C0Z18 c0z18;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                if ((holder instanceof NodeLynxHolder) && (nodeLynxHolder = (NodeLynxHolder) holder) != null && (c0z18 = nodeLynxHolder.LJIIZILJ) != null) {
                    c0z18.LJFF = new Function0<Unit>() { // from class: com.bytedance.locallife.tempo2.widget.TempoLynxWidgetBuilder$initWidget$4.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            action.invoke(MapsKt__MapsKt.emptyMap());
                            return Unit.INSTANCE;
                        }
                    };
                }
            }
        });
        LJIIIIZZ("onLoadFailed", new InterfaceC1870330yf6() { // from class: com.bytedance.locallife.tempo2.widget.TempoLynxWidgetBuilder$initWidget$5
            @Override // X.InterfaceC1870330yf6
            public final void LIZ(NodeHolder holder, final Function1<? super Map<String, ? extends Object>, Unit> action) {
                NodeLynxHolder nodeLynxHolder;
                C0Z18 c0z18;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                if ((holder instanceof NodeLynxHolder) && (nodeLynxHolder = (NodeLynxHolder) holder) != null && (c0z18 = nodeLynxHolder.LJIIZILJ) != null) {
                    c0z18.LJ = new Function1<String, Unit>() { // from class: com.bytedance.locallife.tempo2.widget.TempoLynxWidgetBuilder$initWidget$5.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str) {
                            String str2 = str;
                            Function1<Map<String, ? extends Object>, Unit> function1 = action;
                            if (str2 == null) {
                                str2 = "";
                            }
                            function1.invoke(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2)));
                            return Unit.INSTANCE;
                        }
                    };
                }
            }
        });
    }

    @Override // X.AbstractC1870310yf4
    public final NodeHolder LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NodeLynxHolder(context, this, this.LJI);
    }
}
