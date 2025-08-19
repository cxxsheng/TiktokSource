package com.bytedance.android.livesdk.revenue.datacenter;

import X.AbstractC21253117za;
import X.C21253017zZ;
import X.C21253417zd;
import X.InterfaceC20880616gb;
import X.InterfaceC20996416zH;
import Y.AOSubscribeS377S0200000_43;
import android.graphics.Bitmap;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;

/* loaded from: classes39.dex */
public final class LinkDataCenterEnvImpl implements InterfaceC20996416zH {
    public static final /* synthetic */ KProperty<Object>[] LJIIZILJ;
    public final C21253417zd LIZ;
    public final Map<String, String> LIZIZ;
    public final C21253017zZ LIZJ;
    public final C21253017zZ LIZLLL;
    public final C21253017zZ LJ;
    public final C21253017zZ LJFF;
    public final C21253017zZ LJI;
    public final C21253017zZ LJII;
    public final C21253017zZ LJIIIIZZ;
    public final C21253017zZ LJIIIZ;
    public final C21253017zZ LJIIJ;
    public final C21253017zZ LJIIJJI;
    public final C21253017zZ LJIIL;
    public final C21253017zZ LJIILIIL;
    public final C21253017zZ LJIILJJIL;
    public final C21253017zZ LJIILL;
    public final C21253017zZ LJIILLIIL;

    @Override // X.InterfaceC20996416zH
    public final InterfaceC20880616gb LJFF() {
        return (InterfaceC20880616gb) this.LJFF.getValue(this, LJIIZILJ[3]);
    }

    @Override // X.InterfaceC20996416zH
    public final String LJIIIZ() {
        return (String) this.LJIILLIIL.getValue(this, LJIIZILJ[14]);
    }

    @Override // X.InterfaceC20996416zH
    public final int LJIJJLI() {
        return ((Number) this.LIZLLL.getValue(this, LJIIZILJ[1])).intValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LinkDataCenterEnvImpl.class, "hasStatusBar", "getHasStatusBar()Z", 0);
        Reflection.property1(propertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "linkState", "getLinkState()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "multiSei", "getMultiSei()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "enterRoomLaunchPanel", "getEnterRoomLaunchPanel()Lcom/bytedance/android/livesdk/datacenter/model/IPreviewClickBundle;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "enterRoomFeedViewData", "getEnterRoomFeedViewData()Lcom/bytedance/android/live/link/feed/RevFeedViewState;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "pkStateChangeFoldScreen", "getPkStateChangeFoldScreen()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "interactAnchorParam", "getInteractAnchorParam()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "beforeStartPk", "getBeforeStartPk()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "beforeMultiLink", "getBeforeMultiLink()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "joinChannelFinished", "getJoinChannelFinished()Ljava/lang/Object;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "leaveRoomShowViewMock", "getLeaveRoomShowViewMock()Landroid/graphics/Bitmap;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "adjustPreview4RandomRematch", "getAdjustPreview4RandomRematch()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "multiSeiClose", "getMultiSeiClose()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "multiPkStateChange", "getMultiPkStateChange()Ljava/lang/Boolean;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(LinkDataCenterEnvImpl.class, "pkEntranceText", "getPkEntranceText()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        LJIIZILJ = new KProperty[]{propertyReference1Impl, mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14};
    }

    @Override // X.InterfaceC20996416zH
    public final void LIZIZ(String str) {
        this.LJIILJJIL.setValue(this, LJIIZILJ[12], str);
    }

    @Override // X.InterfaceC20996416zH
    public final void LIZJ(String str) {
        this.LJ.setValue(this, LJIIZILJ[2], str);
    }

    @Override // X.InterfaceC20996416zH
    public final void LIZLLL(InterfaceC20880616gb interfaceC20880616gb) {
        this.LJFF.setValue(this, LJIIZILJ[3], interfaceC20880616gb);
    }

    @Override // X.InterfaceC20996416zH
    public final void LJ(Integer num) {
        this.LJIILIIL.setValue(this, LJIIZILJ[11], num);
    }

    @Override // X.InterfaceC20996416zH
    public final void LJI(int i) {
        this.LIZLLL.setValue(this, LJIIZILJ[1], Integer.valueOf(i));
    }

    @Override // X.InterfaceC20996416zH
    public final void LJII(Bitmap bitmap) {
        this.LJIIL.setValue(this, LJIIZILJ[10], bitmap);
    }

    @Override // X.InterfaceC20996416zH
    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIILLIIL.setValue(this, LJIIZILJ[14], str);
    }

    @Override // X.InterfaceC20996416zH
    public final Observable<KVData> LIZ(KProperty1<InterfaceC20996416zH, ? extends Object> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (LIZ(property).length() == 0) {
            return null;
        }
        Observable observableCreate = Observable.create(new AOSubscribeS377S0200000_43(this, property, 2));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return RxCompatKt.LIZLLL(observableCreate);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.17zd] */
    public LinkDataCenterEnvImpl(final DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = new AbstractC21253117za<InterfaceC20996416zH>(dataCenter) { // from class: X.17zd
            @Override // X.AbstractC21253117za
            public final String LIZ(KProperty1<InterfaceC20996416zH, ? extends Object> property) {
                Intrinsics.checkNotNullParameter(property, "property");
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = this.LIZIZ;
                linkDataCenterEnvImpl.getClass();
                String str = (String) ((HashMap) linkDataCenterEnvImpl.LIZIZ).get(property.getName());
                if (str == null) {
                    return "";
                }
                return str;
            }
        };
        this.LIZIZ = new HashMap();
        this.LIZJ = LJIIJ(new PropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$hasStatusBar$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                return Boolean.valueOf(((Boolean) linkDataCenterEnvImpl.LIZJ.getValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[0])).booleanValue());
            }
        }, "status_bar_is_visible", Boolean.TRUE);
        this.LIZLLL = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$linkState$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Integer.valueOf(((LinkDataCenterEnvImpl) this.receiver).LJIJJLI());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((LinkDataCenterEnvImpl) this.receiver).LJI(((Number) obj).intValue());
            }
        }, "data_link_state", 0);
        this.LJ = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$multiSei$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                return linkDataCenterEnvImpl.LJ.getValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[2]);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((LinkDataCenterEnvImpl) this.receiver).LIZJ((String) obj);
            }
        }, "multi_anchor_sei_update", null);
        this.LJFF = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$enterRoomLaunchPanel$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((LinkDataCenterEnvImpl) this.receiver).LJFF();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((LinkDataCenterEnvImpl) this.receiver).LIZLLL((InterfaceC20880616gb) obj);
            }
        }, "feed_enter_room_launch_panel", null);
        this.LJI = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$enterRoomFeedViewData$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                return linkDataCenterEnvImpl.LJI.getValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[4]);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                linkDataCenterEnvImpl.LJI.setValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[4], obj);
            }
        }, "data_rev_enter_room_feed_view_data", null);
        this.LJII = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$pkStateChangeFoldScreen$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                return linkDataCenterEnvImpl.LJII.getValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[5]);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                linkDataCenterEnvImpl.LJII.setValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[5], obj);
            }
        }, "cmd_pk_state_change_fold_screen", null);
        this.LJIIIIZZ = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$interactAnchorParam$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                return linkDataCenterEnvImpl.LJIIIIZZ.getValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[6]);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                linkDataCenterEnvImpl.LJIIIIZZ.setValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[6], obj);
            }
        }, "data_interact_anchor_param_change", null);
        this.LJIIIZ = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$beforeStartPk$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                return linkDataCenterEnvImpl.LJIIIZ.getValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[7]);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                linkDataCenterEnvImpl.LJIIIZ.setValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[7], obj);
            }
        }, "cmd_link_cross_room_before_start_pk", null);
        this.LJIIJ = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$beforeMultiLink$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                return linkDataCenterEnvImpl.LJIIJ.getValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[8]);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                linkDataCenterEnvImpl.LJIIJ.setValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[8], obj);
            }
        }, "cmd_link_cross_room_before_multi_link", null);
        this.LJIIJJI = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$joinChannelFinished$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                return linkDataCenterEnvImpl.LJIIJJI.getValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[9]);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                linkDataCenterEnvImpl.LJIIJJI.setValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[9], obj);
            }
        }, "data_join_channel_finished", null);
        this.LJIIL = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$leaveRoomShowViewMock$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                return linkDataCenterEnvImpl.LJIIL.getValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[10]);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((LinkDataCenterEnvImpl) this.receiver).LJII((Bitmap) obj);
            }
        }, "cmd_rev_leave_room_show_view_mock", null);
        this.LJIILIIL = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$adjustPreview4RandomRematch$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                return linkDataCenterEnvImpl.LJIILIIL.getValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[11]);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((LinkDataCenterEnvImpl) this.receiver).LJ((Integer) obj);
            }
        }, "cmd_what_adjust_preview_4_random_rematch", null);
        this.LJIILJJIL = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$multiSeiClose$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                return linkDataCenterEnvImpl.LJIILJJIL.getValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[12]);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((LinkDataCenterEnvImpl) this.receiver).LIZIZ((String) obj);
            }
        }, "multi_anchor_sei_close", null);
        this.LJIILL = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$multiPkStateChange$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                return linkDataCenterEnvImpl.LJIILL.getValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[13]);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                LinkDataCenterEnvImpl linkDataCenterEnvImpl = (LinkDataCenterEnvImpl) this.receiver;
                linkDataCenterEnvImpl.LJIILL.setValue(linkDataCenterEnvImpl, LinkDataCenterEnvImpl.LJIIZILJ[13], obj);
            }
        }, "cmd_multi_room_pk_state_change", null);
        this.LJIILLIIL = LJIIJ(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.LinkDataCenterEnvImpl$pkEntranceText$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((LinkDataCenterEnvImpl) this.receiver).LJIIIZ();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((LinkDataCenterEnvImpl) this.receiver).LJIIIIZZ((String) obj);
            }
        }, "data_pk_entrance_text", "");
    }

    public final C21253017zZ LJIIJ(KProperty0 kProperty0, String key, Object obj) {
        C21253417zd c21253417zd = this.LIZ;
        c21253417zd.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        C21253017zZ c21253017zZ = new C21253017zZ(c21253417zd.LIZ, key, obj);
        ((HashMap) this.LIZIZ).put(kProperty0.getName(), key);
        return c21253017zZ;
    }
}
