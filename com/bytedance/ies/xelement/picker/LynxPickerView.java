package com.bytedance.ies.xelement.picker;

import X.C2296171EnU;
import X.C2296191EnW;
import X.C2296311Eni;
import X.C2296371Eno;
import X.C2296381Enp;
import X.C2296431Enu;
import X.C2296531Eo4;
import X.InterfaceC1095050eUe;
import X.InterfaceC2296201EnX;
import X.InterfaceC2296361Enn;
import X.ViewOnClickListenerC2296151EnS;
import X.ViewOnClickListenerC2296251Enc;
import X.ViewOnClickListenerC2296261End;
import Y.ACListenerS60S0200000_49;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.bytedance.ies.xelement.picker.LynxPickerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.UnitUtils;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes46.dex */
public final class LynxPickerView extends UISimpleView<AndroidView> {
    public static final C2296531Eo4 Companion = new Object() { // from class: X.1Eo4
    };
    public String cancelColor;
    public String cancelString;
    public String confirmColor;
    public String confirmString;
    public boolean disabled;
    public boolean enableCancelEvent;
    public boolean enableChangeEvent;
    public boolean enableColumnChangeEvent;
    public String end;
    public String fields;
    public LocalizeAdapter localizeAdapter;
    public String mode;
    public Dynamic range;
    public Dynamic rangeKey;
    public String separator;
    public String start;
    public String title;
    public String titleColor;
    public String titleFontSize;
    public Dynamic value;

    @LynxProp(name = "cancel-color")
    public final void setCancelColor(String str) {
        this.cancelColor = str;
    }

    @LynxProp(name = "cancel-string")
    public final void setCancelString(String str) {
        this.cancelString = str;
    }

    @LynxProp(name = "confirm-color")
    public final void setConfirmColor(String str) {
        this.confirmColor = str;
    }

    @LynxProp(name = "confirm-string")
    public final void setConfirmString(String str) {
        this.confirmString = str;
    }

    @LynxProp(name = "end")
    public final void setEnd(String str) {
        this.end = str;
    }

    @LynxProp(name = "fields")
    public final void setFields(String str) {
        this.fields = str;
    }

    @LynxProp(name = "range")
    public final void setRange(Dynamic dynamic) {
        this.range = dynamic;
    }

    @LynxProp(name = "range-key")
    public final void setRangeKey(Dynamic dynamic) {
        this.rangeKey = dynamic;
    }

    @LynxProp(name = "separator")
    public final void setSeparator(String str) {
        this.separator = str;
    }

    @LynxProp(name = "start")
    public final void setStart(String str) {
        this.start = str;
    }

    @LynxProp(name = MiPushMessage.KEY_TITLE)
    public final void setTitle(String str) {
        this.title = str;
    }

    @LynxProp(name = "title-color")
    public final void setTitleColor(String str) {
        this.titleColor = str;
    }

    @LynxProp(name = "title-font-size")
    public final void setTitleFontSize(String str) {
        this.titleFontSize = str;
    }

    @LynxProp(name = "value")
    public final void setValue(Dynamic dynamic) {
        this.value = dynamic;
    }

    @LynxProp(name = "mode")
    public final void setMode(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.mode = mode;
    }

    @LynxProp(name = "disabled")
    public final void setDisabled(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            this.disabled = bool.booleanValue();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LynxPickerView(LynxContext context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void createDatePicker(Context context) throws ParseException {
        String strAsString;
        String str = this.start;
        String str2 = this.end;
        Dynamic dynamic = this.value;
        if (dynamic != null) {
            strAsString = dynamic.asString();
        } else {
            strAsString = null;
        }
        showDatePicker(context, str, str2, strAsString, this.fields, this.separator);
    }

    private final void createTimePicker(Context context) throws ParseException {
        String strAsString;
        String str = this.start;
        String str2 = this.end;
        Dynamic dynamic = this.value;
        if (dynamic != null) {
            strAsString = dynamic.asString();
        } else {
            strAsString = null;
        }
        showTimePicker(context, str, str2, strAsString, this.fields, this.separator);
    }

    /* renamed from: showDatePicker$lambda-43, reason: not valid java name */
    public static final void m539showDatePicker$lambda43(LynxPickerView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.enableCancelEvent) {
            this$0.getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(this$0.getSign(), "cancel"));
        }
    }

    /* renamed from: showMultiSelectorPicker$lambda-25, reason: not valid java name */
    public static final void m542showMultiSelectorPicker$lambda25(LynxPickerView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.enableCancelEvent) {
            this$0.getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(this$0.getSign(), "cancel"));
        }
    }

    /* renamed from: showSingleSelectorPicker$lambda-16$lambda-9, reason: not valid java name */
    public static final void m544showSingleSelectorPicker$lambda16$lambda9(LynxPickerView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.enableCancelEvent) {
            this$0.getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(this$0.getSign(), "cancel"));
        }
    }

    /* renamed from: showTimePicker$lambda-34, reason: not valid java name */
    public static final void m546showTimePicker$lambda34(LynxPickerView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.enableCancelEvent) {
            this$0.getLynxContext().getEventEmitter().sendCustomEvent(new LynxDetailEvent(this$0.getSign(), "cancel"));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public AndroidView createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AndroidView androidView = new AndroidView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(androidView, new ACListenerS60S0200000_49(this, context, 8));
        return androidView;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, ? extends EventsListener> map) {
        super.setEvents(map);
        if (map != null) {
            this.enableCancelEvent = map.containsKey("cancel");
            this.enableChangeEvent = map.containsKey("change");
            this.enableColumnChangeEvent = map.containsKey("columnchange");
        }
    }

    private final void createSingleSelectorPicker(Context context) {
        ReadableArray readableArrayAsArray;
        String strAsString;
        Dynamic dynamic = this.range;
        if (dynamic != null) {
            if (dynamic.getType() == ReadableType.Array && !dynamic.isNull()) {
                Integer numValueOf = null;
                if (1 != 0 && (readableArrayAsArray = dynamic.asArray()) != null && readableArrayAsArray.size() > 0 && !readableArrayAsArray.isNull(0)) {
                    ArrayList arrayList = new ArrayList();
                    if (readableArrayAsArray.getType(0) == ReadableType.String) {
                        ArrayList<Object> arrayListAsArrayList = readableArrayAsArray.asArrayList();
                        if (arrayListAsArrayList != null) {
                            arrayList.addAll(arrayListAsArrayList);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                        }
                    } else {
                        Dynamic dynamic2 = this.rangeKey;
                        if (dynamic2 != null && (strAsString = dynamic2.asString()) != null) {
                            int size = readableArrayAsArray.size();
                            for (int i = 0; i < size; i++) {
                                String string = readableArrayAsArray.getMap(i).getString(strAsString);
                                Intrinsics.checkNotNullExpressionValue(string, "array.getMap(i).getString(key)");
                                arrayList.add(string);
                            }
                        }
                    }
                    Dynamic dynamic3 = this.value;
                    if (dynamic3 != null) {
                        numValueOf = Integer.valueOf(dynamic3.asInt());
                    }
                    showSingleSelectorPicker(context, arrayList, numValueOf);
                }
            }
        }
    }

    private final void createMultiSelectorPicker(Context context) {
        ReadableArray readableArrayAsArray;
        ArrayList<Object> arrayListAsArrayList;
        ReadableArray readableArrayAsArray2;
        ReadableArray readableArrayAsArray3;
        String string;
        Dynamic dynamic = this.range;
        if (dynamic != null && dynamic.getType() == ReadableType.Array && !dynamic.isNull()) {
            ArrayList arrayList = null;
            if (1 != 0 && (readableArrayAsArray = dynamic.asArray()) != null) {
                ArrayList arrayList2 = new ArrayList();
                int size = readableArrayAsArray.size();
                for (int i = 0; i < size; i++) {
                    ReadableArray array = readableArrayAsArray.getArray(i);
                    ArrayList arrayList3 = new ArrayList();
                    if (!array.isNull(0)) {
                        if (array.getType(0) == ReadableType.String) {
                            ArrayList<Object> arrayListAsArrayList2 = array.asArrayList();
                            if (arrayListAsArrayList2 != null) {
                                arrayList3.addAll(TypeIntrinsics.asMutableList(arrayListAsArrayList2));
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
                            }
                        } else {
                            Dynamic dynamic2 = this.rangeKey;
                            if (dynamic2 != null && (readableArrayAsArray3 = dynamic2.asArray()) != null && (string = readableArrayAsArray3.getString(i)) != null) {
                                int size2 = array.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    String string2 = array.getMap(i2).getString(string);
                                    Intrinsics.checkNotNullExpressionValue(string2, "column.getMap(j).getString(key)");
                                    arrayList3.add(string2);
                                }
                            }
                        }
                    }
                    arrayList2.add(arrayList3);
                }
                Dynamic dynamic3 = this.value;
                if (dynamic3 != null && (readableArrayAsArray2 = dynamic3.asArray()) != null) {
                    arrayListAsArrayList = readableArrayAsArray2.asArrayList();
                } else {
                    arrayListAsArrayList = null;
                }
                if (TypeIntrinsics.isMutableList(arrayListAsArrayList) && arrayListAsArrayList != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListAsArrayList, 10));
                    Iterator<Object> it = arrayListAsArrayList.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf((int) ((Number) it.next()).doubleValue()));
                    }
                }
                showMultiSelectorPicker(context, arrayList2, arrayList);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxPickerView(LynxContext context, LocalizeAdapter localizeAdapter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mode = "selector";
        this.localizeAdapter = localizeAdapter;
    }

    /* renamed from: showMultiSelectorPicker$lambda-22, reason: not valid java name */
    public static final void m540showMultiSelectorPicker$lambda22(LynxPickerView this$0, List list) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.enableChangeEvent) {
            EventEmitter eventEmitter = this$0.getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this$0.getSign(), "change");
            lynxDetailEvent.addDetail("value", list);
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    /* renamed from: showSingleSelectorPicker$lambda-16$lambda-8, reason: not valid java name */
    public static final void m543showSingleSelectorPicker$lambda16$lambda8(LynxPickerView this$0, List list) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.enableChangeEvent) {
            EventEmitter eventEmitter = this$0.getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this$0.getSign(), "change");
            lynxDetailEvent.addDetail("value", list.get(0));
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    /* renamed from: showDatePicker$lambda-42, reason: not valid java name */
    public static final void m538showDatePicker$lambda42(LynxPickerView this$0, String str, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.enableChangeEvent) {
            EventEmitter eventEmitter = this$0.getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this$0.getSign(), "change");
            lynxDetailEvent.addDetail("value", str);
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    /* renamed from: showTimePicker$lambda-33, reason: not valid java name */
    public static final void m545showTimePicker$lambda33(LynxPickerView this$0, String str, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.enableChangeEvent) {
            EventEmitter eventEmitter = this$0.getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this$0.getSign(), "change");
            lynxDetailEvent.addDetail("value", str);
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: createView$lambda-2$lambda-1, reason: not valid java name */
    public static final void m527createView$lambda2$lambda1(LynxPickerView this$0, Context context, View view) throws ParseException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        if (!this$0.disabled) {
            String str = this$0.mode;
            switch (str.hashCode()) {
                case -1364270024:
                    if (str.equals("multiSelector")) {
                        this$0.createMultiSelectorPicker(context);
                        break;
                    }
                    break;
                case 3076014:
                    if (str.equals("date")) {
                        this$0.createDatePicker(context);
                        break;
                    }
                    break;
                case 3560141:
                    if (str.equals("time")) {
                        this$0.createTimePicker(context);
                        break;
                    }
                    break;
                case 1191572447:
                    if (str.equals("selector")) {
                        this$0.createSingleSelectorPicker(context);
                        break;
                    }
                    break;
            }
        }
    }

    private final void showMultiSelectorPicker(Context context, List<? extends List<String>> list, List<Integer> list2) {
        LocalizeAdapter localizeAdapter;
        C2296431Enu c2296431Enu = new C2296431Enu(context);
        if (this.confirmString != null || this.cancelString != null || (localizeAdapter = this.localizeAdapter) == null) {
            localizeAdapter = new LocalizeAdapter() { // from class: X.1Enr
                @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
                public final Map<String, String> localize() {
                    Pair[] pairArr = new Pair[2];
                    String str = this.LIZ.confirmString;
                    if (str == null) {
                        str = "Confirm";
                    }
                    pairArr[0] = TuplesKt.to("confirm", str);
                    String str2 = this.LIZ.cancelString;
                    if (str2 == null) {
                        str2 = "Cancel";
                    }
                    pairArr[1] = TuplesKt.to("cancel", str2);
                    return MapsKt__MapsKt.mapOf(pairArr);
                }
            };
        }
        C2296171EnU c2296171EnU = c2296431Enu.LIZ;
        c2296171EnU.LJIILL = localizeAdapter;
        c2296171EnU.LJIIL = new InterfaceC1095050eUe() { // from class: X.1Eo1
            @Override // X.InterfaceC1095050eUe
            public final void LIZ(List list3) {
                LynxPickerView.m540showMultiSelectorPicker$lambda22(this.LIZ, list3);
            }
        };
        c2296171EnU.LJIIJJI = new C2296191EnW(this);
        c2296431Enu.LIZ().LIZ = new InterfaceC2296201EnX() { // from class: X.1Eo2
            @Override // X.InterfaceC2296201EnX
            public final void onCancel() {
                LynxPickerView.m542showMultiSelectorPicker$lambda25(this.LIZ);
            }
        };
        if (list == null) {
            c2296431Enu.LIZ.LJIILIIL = null;
        } else {
            c2296431Enu.LIZ.LJIILIIL = new ArrayList(list);
        }
        if (list2 == null) {
            c2296431Enu.LIZ.LJIILJJIL = null;
        } else {
            c2296431Enu.LIZ.LJIILJJIL = new ArrayList(list2);
        }
        String str = this.confirmColor;
        if (str != null) {
            c2296431Enu.LIZ().LJ = ColorUtils.parse(str);
        }
        String str2 = this.cancelColor;
        if (str2 != null) {
            c2296431Enu.LIZ().LJFF = ColorUtils.parse(str2);
        }
        String str3 = this.title;
        if (str3 != null) {
            c2296431Enu.LIZ().LIZLLL = str3;
        }
        String str4 = this.titleColor;
        if (str4 != null) {
            c2296431Enu.LIZ().LJI = ColorUtils.parse(str4);
        }
        String str5 = this.titleFontSize;
        if (str5 != null) {
            c2296431Enu.LIZ().LJII = (int) UnitUtils.toPx(str5);
        }
        new ViewOnClickListenerC2296151EnS(c2296431Enu.LIZ).LJII(this.mView);
    }

    private final void showSingleSelectorPicker(Context context, List<String> list, Integer num) {
        LocalizeAdapter localizeAdapter;
        C2296431Enu c2296431Enu = new C2296431Enu(context);
        if (this.confirmString != null || this.cancelString != null || (localizeAdapter = this.localizeAdapter) == null) {
            localizeAdapter = new LocalizeAdapter() { // from class: X.1Ens
                @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
                public final Map<String, String> localize() {
                    Pair[] pairArr = new Pair[2];
                    String str = this.LIZ.confirmString;
                    if (str == null) {
                        str = "Confirm";
                    }
                    pairArr[0] = TuplesKt.to("confirm", str);
                    String str2 = this.LIZ.cancelString;
                    if (str2 == null) {
                        str2 = "Cancel";
                    }
                    pairArr[1] = TuplesKt.to("cancel", str2);
                    return MapsKt__MapsKt.mapOf(pairArr);
                }
            };
        }
        C2296171EnU c2296171EnU = c2296431Enu.LIZ;
        c2296171EnU.LJIILL = localizeAdapter;
        c2296171EnU.LJIIL = new InterfaceC1095050eUe() { // from class: X.1Env
            @Override // X.InterfaceC1095050eUe
            public final void LIZ(List list2) {
                LynxPickerView.m543showSingleSelectorPicker$lambda16$lambda8(this.LIZ, list2);
            }
        };
        c2296431Enu.LIZ().LIZ = new InterfaceC2296201EnX() { // from class: X.1Enw
            @Override // X.InterfaceC2296201EnX
            public final void onCancel() {
                LynxPickerView.m544showSingleSelectorPicker$lambda16$lambda9(this.LIZ);
            }
        };
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(list);
        if (listMutableListOf == null) {
            c2296431Enu.LIZ.LJIILIIL = null;
        } else {
            c2296431Enu.LIZ.LJIILIIL = new ArrayList(listMutableListOf);
        }
        if (num != null) {
            List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(num.intValue()));
            if (listMutableListOf2 == null) {
                c2296431Enu.LIZ.LJIILJJIL = null;
            } else {
                c2296431Enu.LIZ.LJIILJJIL = new ArrayList(listMutableListOf2);
            }
        }
        String str = this.confirmColor;
        if (str != null) {
            c2296431Enu.LIZ().LJ = ColorUtils.parse(str);
        }
        String str2 = this.cancelColor;
        if (str2 != null) {
            c2296431Enu.LIZ().LJFF = ColorUtils.parse(str2);
        }
        String str3 = this.title;
        if (str3 != null) {
            c2296431Enu.LIZ().LIZLLL = str3;
        }
        String str4 = this.titleColor;
        if (str4 != null) {
            c2296431Enu.LIZ().LJI = ColorUtils.parse(str4);
        }
        String str5 = this.titleFontSize;
        if (str5 != null) {
            c2296431Enu.LIZ().LJII = (int) UnitUtils.toPx(str5);
        }
        new ViewOnClickListenerC2296151EnS(c2296431Enu.LIZ).LJII(this.mView);
    }

    /* renamed from: showMultiSelectorPicker$lambda-24, reason: not valid java name */
    public static final void m541showMultiSelectorPicker$lambda24(LynxPickerView this$0, List list, int i, Integer num) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.enableColumnChangeEvent) {
            EventEmitter eventEmitter = this$0.getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this$0.getSign(), "columnchange");
            lynxDetailEvent.addDetail("column", Integer.valueOf(i));
            lynxDetailEvent.addDetail("value", num);
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    private final void showDatePicker(Context context, String str, String str2, String str3, String str4, String str5) throws ParseException {
        LocalizeAdapter localizeAdapter;
        SimpleDateFormat simpleDateFormat;
        C2296381Enp c2296381Enp = new C2296381Enp(context);
        if (this.confirmString != null || this.cancelString != null || (localizeAdapter = this.localizeAdapter) == null) {
            localizeAdapter = new LocalizeAdapter() { // from class: X.1Enq
                @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
                public final Map<String, String> localize() {
                    Pair[] pairArr = new Pair[2];
                    String str6 = this.LIZ.confirmString;
                    if (str6 == null) {
                        str6 = "Confirm";
                    }
                    pairArr[0] = TuplesKt.to("confirm", str6);
                    String str7 = this.LIZ.cancelString;
                    if (str7 == null) {
                        str7 = "Cancel";
                    }
                    pairArr[1] = TuplesKt.to("cancel", str7);
                    return MapsKt__MapsKt.mapOf(pairArr);
                }
            };
        }
        C2296311Eni c2296311Eni = c2296381Enp.LIZ;
        c2296311Eni.LJIIZILJ = localizeAdapter;
        c2296311Eni.LJIIJJI = new InterfaceC2296361Enn() { // from class: X.1Enz
            @Override // X.InterfaceC2296361Enn
            public final void LIZ(View view, String str6) {
                LynxPickerView.m538showDatePicker$lambda42(this.LIZ, str6, view);
            }
        };
        c2296381Enp.LIZIZ().LIZ = new InterfaceC2296201EnX() { // from class: X.1Eo0
            @Override // X.InterfaceC2296201EnX
            public final void onCancel() {
                LynxPickerView.m539showDatePicker$lambda43(this.LIZ);
            }
        };
        if (str5 == null) {
            c2296381Enp.LIZIZ = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        } else {
            c2296381Enp.LIZIZ = str5;
        }
        if ("year".equals(str4)) {
            c2296381Enp.LIZ.LJIIL = new boolean[]{true, false, false};
        } else if ("month".equals(str4)) {
            c2296381Enp.LIZ.LJIIL = new boolean[]{true, true, false};
        } else if ("day".equals(str4)) {
            c2296381Enp.LIZ.LJIIL = new boolean[]{true, true, true};
        } else {
            c2296381Enp.LIZ.LJIILIIL = new boolean[]{true, true, true};
        }
        c2296381Enp.LIZLLL = str;
        c2296381Enp.LJ = str2;
        c2296381Enp.LIZJ = str3;
        String str6 = this.confirmColor;
        if (str6 != null) {
            c2296381Enp.LIZIZ().LJ = ColorUtils.parse(str6);
        }
        String str7 = this.cancelColor;
        if (str7 != null) {
            c2296381Enp.LIZIZ().LJFF = ColorUtils.parse(str7);
        }
        String str8 = this.title;
        if (str8 != null) {
            c2296381Enp.LIZIZ().LIZLLL = str8;
        }
        String str9 = this.titleColor;
        if (str9 != null) {
            c2296381Enp.LIZIZ().LJI = ColorUtils.parse(str9);
        }
        String str10 = this.titleFontSize;
        if (str10 != null) {
            c2296381Enp.LIZIZ().LJII = (int) UnitUtils.toPx(str10);
        }
        c2296381Enp.LIZ.LJIJ = c2296381Enp.LIZIZ;
        try {
            simpleDateFormat = new SimpleDateFormat(c2296381Enp.LIZ(), Locale.getDefault());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.pic.bui4.DatePickerBuilder", "buildDatePickerView", "java/lang/Exception", ProfileManager.VERSION);
            String str11 = c2296381Enp.LIZLLL;
            if (str11 != null) {
                c2296381Enp.LIZLLL = str11.replace(c2296381Enp.LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            String str12 = c2296381Enp.LJ;
            if (str12 != null) {
                c2296381Enp.LJ = str12.replace(c2296381Enp.LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            String str13 = c2296381Enp.LIZJ;
            if (str13 != null) {
                c2296381Enp.LIZJ = str13.replace(c2296381Enp.LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
            c2296381Enp.LIZIZ = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
            simpleDateFormat = new SimpleDateFormat(c2296381Enp.LIZ(), Locale.getDefault());
        }
        String str14 = c2296381Enp.LIZLLL;
        if (str14 != null) {
            try {
                Date date = simpleDateFormat.parse(str14);
                c2296381Enp.LIZ.LJIILL = Calendar.getInstance();
                c2296381Enp.LIZ.LJIILL.setTime(date);
            } catch (ParseException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.xe.pic.bui4.DatePickerBuilder", "buildDatePickerView", "java/text/ParseException", ProfileManager.VERSION);
            }
        }
        String str15 = c2296381Enp.LJ;
        if (str15 != null) {
            try {
                Date date2 = simpleDateFormat.parse(str15);
                c2296381Enp.LIZ.LJIILLIIL = Calendar.getInstance();
                c2296381Enp.LIZ.LJIILLIIL.setTime(date2);
            } catch (ParseException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ie.xe.pic.bui4.DatePickerBuilder", "buildDatePickerView", "java/text/ParseException", ProfileManager.VERSION);
            }
        }
        String str16 = c2296381Enp.LIZJ;
        if (str16 != null) {
            try {
                Date date3 = simpleDateFormat.parse(str16);
                c2296381Enp.LIZ.LJIILJJIL = Calendar.getInstance();
                c2296381Enp.LIZ.LJIILJJIL.setTime(date3);
            } catch (ParseException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.ie.xe.pic.bui4.DatePickerBuilder", "buildDatePickerView", "java/text/ParseException", ProfileManager.VERSION);
            }
        }
        new ViewOnClickListenerC2296261End(c2296381Enp.LIZ).LJII(this.mView);
    }

    private final void showTimePicker(Context context, String str, String str2, String str3, String str4, String str5) throws ParseException {
        LocalizeAdapter localizeAdapter;
        SimpleDateFormat simpleDateFormat;
        C2296371Eno c2296371Eno = new C2296371Eno(context);
        if (this.confirmString != null || this.cancelString != null || (localizeAdapter = this.localizeAdapter) == null) {
            localizeAdapter = new LocalizeAdapter() { // from class: X.1Ent
                @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
                public final Map<String, String> localize() {
                    Pair[] pairArr = new Pair[2];
                    String str6 = this.LIZ.confirmString;
                    if (str6 == null) {
                        str6 = "Confirm";
                    }
                    pairArr[0] = TuplesKt.to("confirm", str6);
                    String str7 = this.LIZ.cancelString;
                    if (str7 == null) {
                        str7 = "Cancel";
                    }
                    pairArr[1] = TuplesKt.to("cancel", str7);
                    return MapsKt__MapsKt.mapOf(pairArr);
                }
            };
        }
        C2296311Eni c2296311Eni = c2296371Eno.LIZ;
        c2296311Eni.LJIIZILJ = localizeAdapter;
        c2296311Eni.LJIIJJI = new InterfaceC2296361Enn() { // from class: X.1Enx
            @Override // X.InterfaceC2296361Enn
            public final void LIZ(View view, String str6) {
                LynxPickerView.m545showTimePicker$lambda33(this.LIZ, str6, view);
            }
        };
        c2296371Eno.LIZIZ().LIZ = new InterfaceC2296201EnX() { // from class: X.1Eny
            @Override // X.InterfaceC2296201EnX
            public final void onCancel() {
                LynxPickerView.m546showTimePicker$lambda34(this.LIZ);
            }
        };
        if (str5 == null) {
            c2296371Eno.LIZIZ = Constants.COLON_SEPARATOR;
        } else {
            c2296371Eno.LIZIZ = str5;
        }
        if ("hour".equals(str4)) {
            c2296371Eno.LIZ.LJIILIIL = new boolean[]{true, false, false};
        } else if ("minute".equals(str4)) {
            c2296371Eno.LIZ.LJIILIIL = new boolean[]{true, true, false};
        } else if ("second".equals(str4)) {
            c2296371Eno.LIZ.LJIILIIL = new boolean[]{true, true, true};
        } else {
            c2296371Eno.LIZ.LJIILIIL = new boolean[]{true, true, false};
        }
        c2296371Eno.LIZLLL = str;
        c2296371Eno.LJ = str2;
        c2296371Eno.LIZJ = str3;
        String str6 = this.confirmColor;
        if (str6 != null) {
            c2296371Eno.LIZIZ().LJ = ColorUtils.parse(str6);
        }
        String str7 = this.cancelColor;
        if (str7 != null) {
            c2296371Eno.LIZIZ().LJFF = ColorUtils.parse(str7);
        }
        String str8 = this.title;
        if (str8 != null) {
            c2296371Eno.LIZIZ().LIZLLL = str8;
        }
        String str9 = this.titleColor;
        if (str9 != null) {
            c2296371Eno.LIZIZ().LJI = ColorUtils.parse(str9);
        }
        String str10 = this.titleFontSize;
        if (str10 != null) {
            c2296371Eno.LIZIZ().LJII = (int) UnitUtils.toPx(str10);
        }
        c2296371Eno.LIZ.LJIJ = c2296371Eno.LIZIZ;
        try {
            simpleDateFormat = new SimpleDateFormat(c2296371Eno.LIZ(), Locale.getDefault());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.pic.bui4.TimePickerBuilder", "buildTimePickerView", "java/lang/Exception", ProfileManager.VERSION);
            String str11 = c2296371Eno.LIZLLL;
            if (str11 != null) {
                c2296371Eno.LIZLLL = str11.replace(c2296371Eno.LIZIZ, Constants.COLON_SEPARATOR);
            }
            String str12 = c2296371Eno.LJ;
            if (str12 != null) {
                c2296371Eno.LJ = str12.replace(c2296371Eno.LIZIZ, Constants.COLON_SEPARATOR);
            }
            String str13 = c2296371Eno.LIZJ;
            if (str13 != null) {
                c2296371Eno.LIZJ = str13.replace(c2296371Eno.LIZIZ, Constants.COLON_SEPARATOR);
            }
            c2296371Eno.LIZIZ = Constants.COLON_SEPARATOR;
            simpleDateFormat = new SimpleDateFormat(c2296371Eno.LIZ(), Locale.getDefault());
        }
        String str14 = c2296371Eno.LIZLLL;
        if (str14 != null) {
            try {
                Date date = simpleDateFormat.parse(str14);
                c2296371Eno.LIZ.LJIILL = Calendar.getInstance();
                c2296371Eno.LIZ.LJIILL.setTime(date);
            } catch (ParseException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.xe.pic.bui4.TimePickerBuilder", "buildTimePickerView", "java/text/ParseException", ProfileManager.VERSION);
            }
        }
        C2296311Eni c2296311Eni2 = c2296371Eno.LIZ;
        if (c2296311Eni2.LJIILL == null) {
            c2296311Eni2.LJIILL = Calendar.getInstance();
            c2296371Eno.LIZ.LJIILL.set(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 1, 0, 0, 0);
        }
        String str15 = c2296371Eno.LJ;
        if (str15 != null) {
            try {
                Date date2 = simpleDateFormat.parse(str15);
                c2296371Eno.LIZ.LJIILLIIL = Calendar.getInstance();
                c2296371Eno.LIZ.LJIILLIIL.setTimeInMillis(date2.getTime());
            } catch (ParseException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.ie.xe.pic.bui4.TimePickerBuilder", "buildTimePickerView", "java/text/ParseException", ProfileManager.VERSION);
            }
        }
        C2296311Eni c2296311Eni3 = c2296371Eno.LIZ;
        if (c2296311Eni3.LJIILLIIL == null) {
            c2296311Eni3.LJIILLIIL = Calendar.getInstance();
            c2296371Eno.LIZ.LJIILLIIL.set(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 1, 23, 59, 59);
        }
        String str16 = c2296371Eno.LIZJ;
        if (str16 != null) {
            try {
                Date date3 = simpleDateFormat.parse(str16);
                c2296371Eno.LIZ.LJIILJJIL = Calendar.getInstance();
                c2296371Eno.LIZ.LJIILJJIL.setTime(date3);
            } catch (ParseException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.ie.xe.pic.bui4.TimePickerBuilder", "buildTimePickerView", "java/text/ParseException", ProfileManager.VERSION);
            }
        }
        C2296311Eni c2296311Eni4 = c2296371Eno.LIZ;
        if (c2296311Eni4.LJIILJJIL == null) {
            c2296311Eni4.LJIILJJIL = Calendar.getInstance();
        }
        new ViewOnClickListenerC2296251Enc(c2296371Eno.LIZ).LJII(this.mView);
    }
}
