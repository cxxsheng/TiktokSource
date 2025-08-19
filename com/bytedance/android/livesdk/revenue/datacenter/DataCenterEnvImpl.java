package com.bytedance.android.livesdk.revenue.datacenter;

import X.AbstractC21253117za;
import X.C175Y;
import X.C21253017zZ;
import X.C21253317zc;
import Y.AOSubscribeS377S0200000_43;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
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
public final class DataCenterEnvImpl implements C175Y {
    public static final /* synthetic */ KProperty<Object>[] LJIIJ;
    public final C21253317zc LIZ;
    public final Map<String, String> LIZIZ;
    public final C21253017zZ LIZJ;
    public final C21253017zZ LIZLLL;
    public final C21253017zZ LJ;
    public final C21253017zZ LJFF;
    public final C21253017zZ LJI;
    public final C21253017zZ LJII;
    public final C21253017zZ LJIIIIZZ;
    public final C21253017zZ LJIIIZ;

    @Override // X.C175Y
    public final boolean LIZIZ() {
        return ((Boolean) this.LJIIIZ.getValue(this, LJIIJ[7])).booleanValue();
    }

    @Override // X.C175Y
    public final boolean LIZJ() {
        return ((Boolean) this.LJII.getValue(this, LJIIJ[5])).booleanValue();
    }

    @Override // X.C175Y
    public final int LIZLLL() {
        return ((Number) this.LIZLLL.getValue(this, LJIIJ[1])).intValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DataCenterEnvImpl.class, "giftDialogSwitch", "getGiftDialogSwitch()Lcom/bytedance/android/livesdk/chatroom/event/GiftDialogSwitchEvent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(DataCenterEnvImpl.class, "gamePanelHeight", "getGamePanelHeight()I", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(DataCenterEnvImpl.class, "userInRoom", "getUserInRoom()Lcom/bytedance/android/live/base/model/user/IBaseUser;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(DataCenterEnvImpl.class, "videoSize", "getVideoSize()Lkotlin/Pair;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(DataCenterEnvImpl.class, "stopLiveBroadcast", "getStopLiveBroadcast()Ljava/lang/Integer;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(DataCenterEnvImpl.class, "bigPartySupportSendGift2Linker", "getBigPartySupportSendGift2Linker()Z", 0);
        Reflection.property1(propertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DataCenterEnvImpl.class, "textMessageHeight", "getTextMessageHeight()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(DataCenterEnvImpl.class, "xplayRunStatus", "getXplayRunStatus()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LJIIJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    @Override // X.C175Y
    public final String LJ(KProperty1<C175Y, ? extends Object> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        String str = (String) ((HashMap) this.LIZIZ).get(property.getName());
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C175Y
    public final Observable<KVData> LIZ(KProperty1<C175Y, ? extends Object> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (LIZ(property).length() == 0) {
            return null;
        }
        Observable observableCreate = Observable.create(new AOSubscribeS377S0200000_43(this, property, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return RxCompatKt.LIZLLL(observableCreate);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.17zc] */
    public DataCenterEnvImpl(final DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = new AbstractC21253117za<C175Y>(dataCenter) { // from class: X.17zc
            @Override // X.AbstractC21253117za
            public final String LIZ(KProperty1<C175Y, ? extends Object> property) {
                Intrinsics.checkNotNullParameter(property, "property");
                return this.LIZIZ.LJ(property);
            }
        };
        this.LIZIZ = new HashMap();
        this.LIZJ = LJFF(new PropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.DataCenterEnvImpl$giftDialogSwitch$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                DataCenterEnvImpl dataCenterEnvImpl = (DataCenterEnvImpl) this.receiver;
                return dataCenterEnvImpl.LIZJ.getValue(dataCenterEnvImpl, DataCenterEnvImpl.LJIIJ[0]);
            }
        }, "cmd_gift_dialog_switch", null);
        this.LIZLLL = LJFF(new PropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.DataCenterEnvImpl$gamePanelHeight$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Integer.valueOf(((DataCenterEnvImpl) this.receiver).LIZLLL());
            }
        }, "cast_game_panel_height_change", 0);
        this.LJ = LJFF(new PropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.DataCenterEnvImpl$userInRoom$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                DataCenterEnvImpl dataCenterEnvImpl = (DataCenterEnvImpl) this.receiver;
                return dataCenterEnvImpl.LJ.getValue(dataCenterEnvImpl, DataCenterEnvImpl.LJIIJ[2]);
            }
        }, "data_user_in_room", new User());
        this.LJFF = LJFF(new PropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.DataCenterEnvImpl$videoSize$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                DataCenterEnvImpl dataCenterEnvImpl = (DataCenterEnvImpl) this.receiver;
                return dataCenterEnvImpl.LJFF.getValue(dataCenterEnvImpl, DataCenterEnvImpl.LJIIJ[3]);
            }
        }, "data_video_size_pair", new Pair(0, 0));
        this.LJI = LJFF(new PropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.DataCenterEnvImpl$stopLiveBroadcast$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                DataCenterEnvImpl dataCenterEnvImpl = (DataCenterEnvImpl) this.receiver;
                return dataCenterEnvImpl.LJI.getValue(dataCenterEnvImpl, DataCenterEnvImpl.LJIIJ[4]);
            }
        }, "cmd_stop_live_broadcast", null);
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.DataCenterEnvImpl$bigPartySupportSendGift2Linker$2
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Boolean.valueOf(((DataCenterEnvImpl) this.receiver).LIZJ());
            }
        };
        Boolean bool = Boolean.FALSE;
        this.LJII = LJFF(propertyReference0Impl, "data_big_party_support_send_gift_to_linker", bool);
        this.LJIIIIZZ = LJFF(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.DataCenterEnvImpl$textMessageHeight$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                DataCenterEnvImpl dataCenterEnvImpl = (DataCenterEnvImpl) this.receiver;
                return dataCenterEnvImpl.LJIIIIZZ.getValue(dataCenterEnvImpl, DataCenterEnvImpl.LJIIJ[6]);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                DataCenterEnvImpl dataCenterEnvImpl = (DataCenterEnvImpl) this.receiver;
                dataCenterEnvImpl.LJIIIIZZ.setValue(dataCenterEnvImpl, DataCenterEnvImpl.LJIIJ[6], obj);
            }
        }, "cmd_live_request_text_message_height_change", null);
        this.LJIIIZ = LJFF(new MutablePropertyReference0Impl(this) { // from class: com.bytedance.android.livesdk.revenue.datacenter.DataCenterEnvImpl$xplayRunStatus$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return Boolean.valueOf(((DataCenterEnvImpl) this.receiver).LIZIZ());
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                DataCenterEnvImpl dataCenterEnvImpl = (DataCenterEnvImpl) this.receiver;
                dataCenterEnvImpl.LJIIIZ.setValue(dataCenterEnvImpl, DataCenterEnvImpl.LJIIJ[7], Boolean.valueOf(((Boolean) obj).booleanValue()));
            }
        }, "xplay_run_status_change", bool);
    }

    public final C21253017zZ LJFF(KProperty0 kProperty0, String key, Object obj) {
        C21253317zc c21253317zc = this.LIZ;
        c21253317zc.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        C21253017zZ c21253017zZ = new C21253017zZ(c21253317zc.LIZ, key, obj);
        ((HashMap) this.LIZIZ).put(kProperty0.getName(), key);
        return c21253017zZ;
    }
}
