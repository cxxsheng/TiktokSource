package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom;

import X.AnonymousClass0701;
import X.AnonymousClass0762;
import X.C07JV;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C1756906nc;
import X.C1883507Je;
import X.C1883907Ji;
import X.C289910BHu;
import X.C951570alE;
import X.InterfaceC1129404Nd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import X.InterfaceC1784806s7;
import X.RunnableC1875907Gg;
import Y.AActionS571S0100000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObserverS237S0100000_3;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.model.MultiCameraUIConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraLinkedRoomContext;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.util.VSCameraApi;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEvent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class MultiCameraLinkedRoomContext extends C1627510sLS implements InterfaceC1784806s7, OnMessageListener, Observer<KVData> {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final DataCenter b;
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final Boolean f;
    public final CompositeDisposable g;
    public Disposable h;
    public final RunnableC1875907Gg i;
    public boolean j;
    public final AObserverS237S0100000_3 k;

    public final C07JV dl1() {
        return AnonymousClass0701.LJIJI(this.b, null);
    }

    public final IRoom getRoom() {
        return C1883907Ji.LJ(this.b);
    }

    @Override // X.InterfaceC1784806s7
    public final InterfaceC1616790s4A<Object> bE() {
        return (InterfaceC1616790s4A) this.c.LIZ(this, l[0]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, l[1]);
    }

    public final InterfaceC1162204Zt<Integer> cl1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, l[2]);
    }

    public final long Zk1() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtCameraId;
        C07JV c07jvDl1 = dl1();
        if (c07jvDl1 != null && (interfaceC1162204ZtCameraId = c07jvDl1.cameraId()) != null) {
            return interfaceC1162204ZtCameraId.getValue().longValue();
        }
        return 0L;
    }

    public final Long al1() {
        IEpisodeExtraInfo episodeComponentData = getRoom().getEpisodeComponentData();
        if (episodeComponentData != null) {
            return Long.valueOf(episodeComponentData.getDefaultCameraId());
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MultiCameraLinkedRoomContext.class, "dataChanged", "getDataChanged()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MultiCameraLinkedRoomContext.class, "openPanelFromUser", "getOpenPanelFromUser()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MultiCameraLinkedRoomContext.class, "portraitStyle", "getPortraitStyle()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void el1(String str) {
        if (DataCenterExtensionsKt.LIZJ(this.b)) {
            if (str == null || str.length() <= 0) {
                str = "该机位已结束，已为你默认切换至主机位";
            }
            ToastUtil.centerToast(str);
        }
        long jLongValue = 0;
        if (AnonymousClass0762.LIZ(C1883907Ji.LJ(this.b))) {
            InterfaceC1129404Nd interfaceC1129404NdLIZ = C1756906nc.LIZ();
            if (interfaceC1129404NdLIZ != null) {
                Long lAl1 = al1();
                if (lAl1 != null) {
                    jLongValue = lAl1.longValue();
                }
                interfaceC1129404NdLIZ.LLLLILI(Long.valueOf(jLongValue), null, false, null, null);
                return;
            }
            return;
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        VSJumpCameraEvent vSJumpCameraEvent = new VSJumpCameraEvent();
        Long lAl12 = al1();
        if (lAl12 != null) {
            jLongValue = lAl12.longValue();
        }
        vSJumpCameraEvent.setCameraId(jLongValue);
        rxBusLIZJ.LIZ(vSJumpCameraEvent);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData kVData) {
        KVData value = kVData;
        Intrinsics.checkNotNullParameter(value, "value");
        String key = value.getKey();
        if (key != null && key.hashCode() == 872172481 && key.equals("data_link_state") && C1883507Je.LIZIZ(this.b) != cl1().getValue().intValue()) {
            cl1().setValue(Integer.valueOf(C1883507Je.LIZIZ(this.b)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.07Gg] */
    public MultiCameraLinkedRoomContext(DataCenter dataCenter) {
        HashMap<String, Long> openPanelFromUser;
        String string;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJJII;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        this.c = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.d = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
        boolean zContainsKey = false;
        this.e = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.f = VSSettingKeys.LIVE_ROOM_LINK_LIVE_SUPPORT_UGC.getValue();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.g = compositeDisposable;
        this.i = new Runnable() { // from class: X.07Gg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jLongValue;
                Long id;
                Disposable disposable;
                MultiCameraLinkedRoomContext multiCameraLinkedRoomContext = this.a;
                Disposable disposable2 = multiCameraLinkedRoomContext.h;
                if (disposable2 != null && !disposable2.isDisposed() && (disposable = multiCameraLinkedRoomContext.h) != null) {
                    disposable.dispose();
                }
                VSCameraApi vSCameraApi = (VSCameraApi) AnonymousClass0701.LJIILIIL().getService(VSCameraApi.class);
                IEpisodeExtraInfo episodeComponentData = multiCameraLinkedRoomContext.getRoom().getEpisodeComponentData();
                if (episodeComponentData != null && (id = episodeComponentData.getId()) != null) {
                    jLongValue = id.longValue();
                } else {
                    jLongValue = 0;
                }
                multiCameraLinkedRoomContext.h = vSCameraApi.getCameraInfo(jLongValue, multiCameraLinkedRoomContext.getRoom().getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(multiCameraLinkedRoomContext, 864), 560), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(multiCameraLinkedRoomContext, 865), 560));
            }
        };
        this.k = new AObserverS237S0100000_3(this, 15);
        C07JV c07jvDl1 = dl1();
        if (c07jvDl1 != null && (interfaceC1702406epLJJII = c07jvDl1.LJJII()) != null) {
            interfaceC1702406epLJJII.LIZ(new ALambdaS887S0100000_3(this, 863));
        }
        compositeDisposable.add(Yk1().subscribe(new AActionS571S0100000_3(this, 17)));
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1 = bl1();
        MultiCameraUIConfig multiCameraUIConfigLIZ = LivePluginProperties.LIVE_VS_PAID_CAMERA_UI_SHOW_CONFIG.LIZ();
        if (multiCameraUIConfigLIZ != null && (openPanelFromUser = multiCameraUIConfigLIZ.getOpenPanelFromUser()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<Map.Entry<String, Long>> it = openPanelFromUser.entrySet().iterator();
            while (it.hasNext()) {
                if (jCurrentTimeMillis - it.next().getValue().longValue() > 604800000) {
                    it.remove();
                }
            }
            IRoom iRoomLJ = C1883907Ji.LJ(dataCenter);
            if (iRoomLJ != null && (string = Long.valueOf(iRoomLJ.getId()).toString()) != null) {
                PluginProperty<MultiCameraUIConfig> pluginProperty = LivePluginProperties.LIVE_VS_PAID_CAMERA_UI_SHOW_CONFIG;
                multiCameraUIConfigLIZ.setOpenPanelFromUser(openPanelFromUser);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, multiCameraUIConfigLIZ);
                zContainsKey = openPanelFromUser.containsKey(string);
            }
        }
        interfaceC1162204ZtBl1.setValue(Boolean.valueOf(zContainsKey));
        if (this.f.booleanValue()) {
            cl1().setValue(Integer.valueOf(C1883507Je.LIZIZ(this.b)));
            MutableLiveData<Boolean> mutableLiveDataLJFF = AnonymousClass0701.LJJIFFI().LJFF();
            if (mutableLiveDataLJFF != null) {
                mutableLiveDataLJFF.observeForever(this.k);
            }
            NextLiveData<Boolean> nextLiveDataLIZJ = AnonymousClass0701.LJJIFFI().LIZJ();
            if (nextLiveDataLIZJ != null) {
                nextLiveDataLIZJ.observeForever(this.k);
            }
            AnonymousClass0701.LJJIFFI().LIZ(this.b, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x033d, code lost:
    
        if (X.C1883707Jg.LJFF(r22.b) == false) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x033f, code lost:
    
        r11.setReturnMainMessage("当前节目已结束，自动播放另一场");
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0342, code lost:
    
        el1(r11.returnMainMessage());
        com.bytedance.android.live.core.log.ALogger.i("MultiCameraChange", "on camera message, current watch camera deleted, jump to main camera");
     */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04a1  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r23) {
        /*
            Method dump skipped, instructions count: 1220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraLinkedRoomContext.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }
}
