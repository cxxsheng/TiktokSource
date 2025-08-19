package com.bytedance.ies.xelement.pickview;

import X.C2294781ElF;
import X.C2294821ElJ;
import X.C2294841ElL;
import X.InterfaceC2294851ElM;
import X.InterfaceC2294911ElS;
import android.content.Context;
import android.graphics.Typeface;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.bytedance.ies.xelement.pickview.LynxPickerViewColumn;
import com.bytedance.ies.xelement.pickview.css.CssParser;
import com.bytedance.ies.xelement.pickview.view.WheelView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.fontface.FontFaceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LynxPickerViewColumn extends LynxUI<WheelView> {
    public static final C2294841ElL Companion = new Object() { // from class: X.1ElL
    };
    public boolean enableChangeEvent;
    public LocalizeAdapter localizeAdapter;
    public Dynamic range;
    public Dynamic rangeKey;

    @LynxProp(name = "range-key")
    public final void setRangeKey(Dynamic rangeKey) {
        Intrinsics.checkNotNullParameter(rangeKey, "rangeKey");
        this.rangeKey = rangeKey;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, ? extends EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.enableChangeEvent = map.containsKey("change");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxPickerViewColumn(LynxContext context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @LynxProp(name = "mask-style")
    public final void setMaskStyle(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        C2294781ElF.LIZ(CssParser.LIZ(style), new InterfaceC2294851ElM() { // from class: X.1ElH
            @Override // X.InterfaceC2294851ElM
            public final void LIZ(String height) {
                Intrinsics.checkNotNullParameter(height, "height");
            }

            @Override // X.InterfaceC2294851ElM
            public final void LIZIZ(String color) {
                Intrinsics.checkNotNullParameter(color, "color");
                Long lLIZ = C1777820wFt.LIZ(color);
                if (lLIZ != null) {
                    this.LIZ.getView().setMaskColor((int) lLIZ.longValue());
                }
            }
        });
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public WheelView createView(Context context) {
        WheelView wheelView = new WheelView(context);
        if (this.localizeAdapter == null) {
            this.localizeAdapter = new LocalizeAdapter() { // from class: X.0lDb
                @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
                public final Map<String, String> localize() {
                    return new HashMap();
                }
            };
        }
        wheelView.setLocalizeAdapter(this.localizeAdapter);
        wheelView.setCyclic(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wheelView, new ViewGroup.LayoutParams(-1, -1));
        wheelView.setOnItemSelectedListener(new C2294821ElJ(this));
        wheelView.setCurrentIndex(0);
        return wheelView;
    }

    @LynxProp(name = "font-family")
    public final void setFontFamily(String str) {
        if (str == null) {
            return;
        }
        Typeface typeface = TypefaceCache.getTypeface(getLynxContext(), str, 0);
        if (typeface == null) {
            typeface = FontFaceManager.getInstance().getTypeface(getLynxContext(), str, 0, new TypefaceCache.TypefaceListener() { // from class: X.1ElI
                @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.TypefaceListener
                public final void onTypefaceUpdate(Typeface typeface2, int i) {
                    LynxPickerViewColumn.m550setFontFamily$lambda6(this.a, typeface2, i);
                }
            });
            if (typeface == null) {
                return;
            }
        }
        getView().setTypeface(Typeface.create(typeface, 0));
    }

    @LynxProp(name = "visible-count")
    public final void setVisibleCount(String value) throws NumberFormatException {
        int i;
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            i = Integer.parseInt(value);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.pic5.lyn23", "seviscou", "java/lang/Exception", ProfileManager.VERSION);
            i = 5;
        }
        getView().setItemsVisibleCount(i);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1ElD] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1ElE] */
    @LynxProp(name = "indicator-style")
    public final void setIndicatorStyle(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        List list = CssParser.LIZ(style);
        ?? r1 = new Object() { // from class: X.1ElD
            public final void LIZIZ(String size) {
                Intrinsics.checkNotNullParameter(size, "size");
                this.LIZ.getView().setTextSizePx(C1777820wFt.LIZIZ(this.LIZ.mContext, size));
            }

            public final void LIZJ(String weight) {
                Intrinsics.checkNotNullParameter(weight, "weight");
                this.LIZ.getView().setCenterWeight(weight);
            }

            public final void LIZ(String color) {
                Intrinsics.checkNotNullParameter(color, "color");
                Long lLIZ = C1777820wFt.LIZ(color);
                if (lLIZ != null) {
                    LynxPickerViewColumn lynxPickerViewColumn = this.LIZ;
                    int iLongValue = (int) lLIZ.longValue();
                    lynxPickerViewColumn.getView().setTextColorCenter(iLongValue);
                    lynxPickerViewColumn.getView().setTextColorOut(iLongValue);
                }
            }
        };
        Intrinsics.checkNotNullParameter(list, "list");
        String strLIZIZ = C2294781ElF.LIZIZ("font-size", list);
        if (strLIZIZ != null) {
            r1.LIZIZ(strLIZIZ);
        }
        String strLIZIZ2 = C2294781ElF.LIZIZ("color", list);
        if (strLIZIZ2 != null) {
            r1.LIZ(strLIZIZ2);
        }
        String strLIZIZ3 = C2294781ElF.LIZIZ("font-weight", list);
        if (strLIZIZ3 != null) {
            r1.LIZJ(strLIZIZ3);
        }
        ?? r12 = new Object() { // from class: X.1ElE
            public final void LIZ(String color) {
                Intrinsics.checkNotNullParameter(color, "color");
                Long lLIZ = C1777820wFt.LIZ(color);
                if (lLIZ != null) {
                    this.LIZ.getView().setDividerColor((int) lLIZ.longValue());
                }
            }

            public final void LIZIZ(String width) {
                Intrinsics.checkNotNullParameter(width, "width");
                this.LIZ.getView().setDividerWidth(C1777820wFt.LIZIZ(this.LIZ.mContext, width));
            }
        };
        String strLIZIZ4 = C2294781ElF.LIZIZ("border-width", list);
        if (strLIZIZ4 != null) {
            r12.LIZIZ(strLIZIZ4);
        }
        String strLIZIZ5 = C2294781ElF.LIZIZ("border-color", list);
        if (strLIZIZ5 != null) {
            r12.LIZ(strLIZIZ5);
        }
        C2294781ElF.LIZ(list, new InterfaceC2294851ElM() { // from class: X.1ElG
            @Override // X.InterfaceC2294851ElM
            public final void LIZIZ(String color) {
                Intrinsics.checkNotNullParameter(color, "color");
            }

            @Override // X.InterfaceC2294851ElM
            public final void LIZ(String height) throws NumberFormatException {
                Intrinsics.checkNotNullParameter(height, "height");
                this.LIZ.getView().setUserItemHeight(C1777820wFt.LIZIZ(this.LIZ.mContext, height));
            }
        });
    }

    @LynxProp(name = "value")
    public final void setValue(Dynamic value) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(value, "value");
        int iAsInt = 0;
        if (value.getType() == ReadableType.String) {
            try {
                String v = value.asString();
                Intrinsics.checkNotNullExpressionValue(v, "v");
                iAsInt = Integer.parseInt(v);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.pic5.lyn23", "seva", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else if (value.getType() != ReadableType.Int && value.getType() != ReadableType.Long) {
            if (value.getType() == ReadableType.Number) {
                try {
                    iAsInt = (int) value.asDouble();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.xe.pic5.lyn23", "seva", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        } else {
            try {
                iAsInt = value.asInt();
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ie.xe.pic5.lyn23", "seva", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        WheelView view = getView();
        if (view != null) {
            view.setCurrentIndex(iAsInt);
        }
    }

    @LynxProp(name = "range")
    public final void setRange(Dynamic range) {
        ReadableArray readableArrayAsArray;
        String strAsString;
        Intrinsics.checkNotNullParameter(range, "range");
        this.range = range;
        if (range.getType() == ReadableType.Array && !range.isNull() && 1 != 0 && (readableArrayAsArray = range.asArray()) != null && readableArrayAsArray.size() > 0 && !readableArrayAsArray.isNull(0)) {
            final ArrayList arrayList = new ArrayList();
            if (readableArrayAsArray.getType(0) == ReadableType.String) {
                ArrayList<Object> arrayListAsArrayList = readableArrayAsArray.asArrayList();
                if (arrayListAsArrayList != null) {
                    arrayList.addAll(arrayListAsArrayList);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                }
            } else {
                Dynamic dynamic = this.rangeKey;
                if (dynamic != null && (strAsString = dynamic.asString()) != null) {
                    int size = readableArrayAsArray.size();
                    for (int i = 0; i < size; i++) {
                        String string = readableArrayAsArray.getMap(i).getString(strAsString);
                        Intrinsics.checkNotNullExpressionValue(string, "array.getMap(i).getString(key)");
                        arrayList.add(string);
                    }
                }
            }
            getView().setAdapter(new InterfaceC2294911ElS<String>(arrayList) { // from class: X.0UV7
                public final List<String> LIZ;

                @Override // X.InterfaceC2294911ElS
                public final int LIZ() {
                    return this.LIZ.size();
                }

                {
                    this.LIZ = arrayList;
                }

                @Override // X.InterfaceC2294911ElS
                public final String getItem(int i2) {
                    if (i2 >= 0 && i2 < this.LIZ.size()) {
                        return this.LIZ.get(i2);
                    }
                    return "";
                }
            });
            getView().setItemsVisibleCount(5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxPickerViewColumn(LynxContext context, LocalizeAdapter localizeAdapter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.localizeAdapter = localizeAdapter;
    }

    /* renamed from: createView$lambda-1, reason: not valid java name */
    public static final void m547createView$lambda1(LynxPickerViewColumn this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.enableChangeEvent) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this$0.getSign(), "change");
            lynxDetailEvent.addDetail("value", Integer.valueOf(i));
            this$0.getLynxContext().getEventEmitter().sendCustomEvent(lynxDetailEvent);
        }
    }

    /* renamed from: setFontFamily$lambda-6, reason: not valid java name */
    public static final void m550setFontFamily$lambda6(LynxPickerViewColumn this$0, Typeface typeface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getView().setTypeface(Typeface.create(typeface, i));
    }
}
