package com.bytedance.android.livesdk.livecommerce.messagev2;

import X.C06KZ;
import X.C0OGA;
import X.C0OGQ;
import X.C0OGU;
import X.C0OTH;
import X.C0OVH;
import X.C0OXR;
import X.C0OYK;
import X.C2214451Bey;
import X.C2214461Bez;
import X.C2214481Bf1;
import X.C2335311GMs;
import X.C2344201Gil;
import X.C2344211Gim;
import X.C624560OUx;
import X.InterfaceC2344221Gin;
import X.InterfaceC2344301Giv;
import X.InterfaceC2344321Gix;
import X.InterfaceC624380OUf;
import X.InterfaceC624400OUh;
import X.InterfaceC625260OXp;
import X.InterfaceC625350OXy;
import Y.AConsumerS124S0100000_37;
import android.content.Context;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.handler.IECExternalMessageListener;
import com.bytedance.android.ec.adapter.api.message.wrapper.IWrapperMessage;
import com.bytedance.android.ec.adapter.api.messagev2.ILiveEcomGeneralMessage;
import com.bytedance.android.ec.adapter.api.messagev2.IMessageManagerService;
import com.bytedance.android.ec.adapter.api.messagev2.IPlatformMessageManagerAdapter;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MessageV2Controller extends C0OXR implements IECExternalMessageListener, C06KZ, C0OGQ {
    public static final /* synthetic */ int k = 0;
    public final /* synthetic */ C0OGA c;
    public final InterfaceC625350OXy d;
    public InterfaceC2344301Giv e;
    public C2344201Gil f;
    public final List<InterfaceC2344221Gin> g;
    public final Map<String, List<InterfaceC2344321Gix>> h;
    public final List<InterfaceC624400OUh> i;
    public final C624560OUx j;

    @Override // X.C0OGQ
    public void LJLLILLLL() {
        this.c.LJLLILLLL();
    }

    @Override // X.C0OGQ
    public Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.c.add(disposable);
        return disposable;
    }

    public final List<InterfaceC624400OUh> LJJJ() {
        return this.i;
    }

    public final InterfaceC624380OUf LJJJI() {
        return this.j;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onExitRoom() {
        super.onExitRoom();
        LJJIJIL();
        LJJJJJL();
    }

    private final synchronized void LJJIJIL() {
        ((ArrayList) this.g).clear();
        ((HashMap) this.h).clear();
        ((ArrayList) this.i).clear();
    }

    private final List<InterfaceC2344221Gin> LJJJIL() {
        if (((ArrayList) this.g).isEmpty()) {
            ((ArrayList) this.g).addAll(C0OVH.LIZ(true, LJJIIJ()));
        }
        return this.g;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onDestroy() {
        super.onDestroy();
        LJLLILLLL();
        InterfaceC2344301Giv interfaceC2344301Giv = this.e;
        if (interfaceC2344301Giv != null) {
            InterfaceC2344301Giv interfaceC2344301Giv2 = null;
            interfaceC2344301Giv.removeListener(this);
            InterfaceC2344301Giv interfaceC2344301Giv3 = this.e;
            if (interfaceC2344301Giv3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("messageHandler");
            } else {
                interfaceC2344301Giv2 = interfaceC2344301Giv3;
            }
            interfaceC2344301Giv2.LIZIZ(this);
        }
        LJJJJJL();
    }

    public final void LJJJJI() {
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZIZ = "MsgDecode";
        c2214451Bey.LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("detail", "msg decode return null, pls check cause message before"));
        C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("Live").LJ(5, c2214461BezLIZ);
    }

    private final synchronized void LJJJJJL() {
        C2344201Gil c2344201Gil = this.f;
        if (c2344201Gil != null) {
            c2344201Gil.LIZIZ();
            C2214451Bey c2214451Bey = new C2214451Bey();
            c2214451Bey.LIZIZ = "VirtualMsgChannel";
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseVirtualMessageManager: virturalMsgManager: ");
            sb.append(this.f);
            c2214451Bey.LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("detail", StringBuilderCache.release(sb)));
            C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
            C2214481Bf1.LIZ.getClass();
            C2214481Bf1.LIZ("Live").LJ(4, c2214461BezLIZ);
        }
        this.f = null;
    }

    @Override // X.C06KZ
    public void onMessage(IMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof ILiveEcomGeneralMessage) {
            onMessage((IWrapperMessage) message, false);
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void LIZLLL(InterfaceC2344301Giv messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        super.LIZLLL(messageHandler);
        this.e = messageHandler;
        messageHandler.addListener(1003, this);
        messageHandler.LIZ(this);
    }

    public final void LJJIJLIJ(long j) {
        if (j > 0) {
            LJJIJL(j);
        } else {
            if (j != -1) {
                return;
            }
            LJJJJJL();
        }
    }

    public void LJJJJL(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        C0OGA c0oga = this.c;
        c0oga.getClass();
        CompositeDisposable compositeDisposable = c0oga.a;
        if (compositeDisposable != null) {
            compositeDisposable.remove(disposable);
        }
    }

    public final void LJJIZ(C0OTH c0oth) {
        C2335311GMs c2335311GMs;
        String str;
        List list;
        if (c0oth != null && (c2335311GMs = c0oth.a) != null && (str = c2335311GMs.LIZIZ) != null && !LJJJJ(c0oth) && (list = (List) ((HashMap) this.h).get(str)) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC2344321Gix) it.next()).onReceive(c0oth);
            }
        }
    }

    private final boolean LJJJJ(C0OTH c0oth) {
        boolean zLIZ;
        C0OYK c0oyk;
        try {
            synchronized (this) {
                List<InterfaceC2344221Gin> listLJJJIL = LJJJIL();
                for (InterfaceC2344221Gin interfaceC2344221Gin : listLJJJIL) {
                    if ((interfaceC2344221Gin instanceof C0OYK) && (c0oyk = (C0OYK) interfaceC2344221Gin) != null) {
                        InterfaceC625350OXy provider = this.d;
                        Intrinsics.checkNotNullParameter(provider, "provider");
                        c0oyk.LIZIZ = provider;
                        c0oyk.LIZJ = provider.roomId();
                        c0oyk.LIZLLL = provider.LIZ();
                        c0oyk.LJFF(c0oyk.LIZJ, provider.isAnchor());
                    }
                }
                zLIZ = new C2344211Gim(listLJJJIL, 0, c0oth).LIZ(c0oth);
            }
            return zLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.mes12.mes27", "hmewint5", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return false;
        }
    }

    private final synchronized void LJJIJL(long j) {
        IMessageManagerService messageManagerService;
        IPlatformMessageManagerAdapter iPlatformMessageManagerAdapterCreateMessageManagerByVirtualRoomID;
        C2344201Gil c2344201Gil = this.f;
        IMessageManager iMessageManagerCreateCustomSceneMessageManager = null;
        if (c2344201Gil != null) {
            if (c2344201Gil.LIZ == j) {
                C2214451Bey c2214451Bey = new C2214451Bey();
                c2214451Bey.LIZIZ = "VirtualMsgChannel";
                StringBuilder sb = StringBuilderCache.get();
                sb.append("virtualMessageManager already created, VirtualID: ");
                sb.append(j);
                c2214451Bey.LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("detail", StringBuilderCache.release(sb)));
                C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
                C2214481Bf1.LIZ.getClass();
                C2214481Bf1.LIZ("Live").LJ(3, c2214461BezLIZ);
                return;
            }
            LJJJJJL();
            C2214451Bey c2214451Bey2 = new C2214451Bey();
            c2214451Bey2.LIZIZ = "VirtualMsgChannel";
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Warning: an unreleased VirtualMessageManager before create new: ");
            sb2.append(this.f);
            c2214451Bey2.LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("detail", StringBuilderCache.release(sb2)));
            C2214461Bez c2214461BezLIZ2 = c2214451Bey2.LIZ();
            C2214481Bf1.LIZ.getClass();
            C2214481Bf1.LIZ("Live").LJ(5, c2214461BezLIZ2);
        }
        if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null) {
                iMessageManagerCreateCustomSceneMessageManager = liveService.createCustomSceneMessageManager("ecom_live_virtual", j, LJIIIZ(), new LinkedHashMap());
            }
            this.f = new C2344201Gil(j, iMessageManagerCreateCustomSceneMessageManager);
        } else {
            IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService != null && (messageManagerService = iAdapterService.getMessageManagerService()) != null && (iPlatformMessageManagerAdapterCreateMessageManagerByVirtualRoomID = messageManagerService.createMessageManagerByVirtualRoomID(LJIIIZ(), j)) != null) {
                this.f = new C2344201Gil(j, iPlatformMessageManagerAdapterCreateMessageManagerByVirtualRoomID);
            }
        }
        C2344201Gil c2344201Gil2 = this.f;
        if (c2344201Gil2 != null) {
            c2344201Gil2.LIZJ();
        }
        C2344201Gil c2344201Gil3 = this.f;
        if (c2344201Gil3 != null) {
            c2344201Gil3.LIZ(this);
        }
        C2214451Bey c2214451Bey3 = new C2214451Bey();
        c2214451Bey3.LIZIZ = "VirtualMsgChannel";
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("createMessageManagerByVirtualID: ");
        sb3.append(j);
        sb3.append(", virturalMsgManager: ");
        sb3.append(this.f);
        c2214451Bey3.LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("detail", StringBuilderCache.release(sb3)));
        C2214461Bez c2214461BezLIZ3 = c2214451Bey3.LIZ();
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("Live").LJ(4, c2214461BezLIZ3);
    }

    @JvmStatic
    public static final MessageV2Controller LJJJJIZL(String str, String str2) {
        return ControllerCenter.LIZJ(str, str2).LJJIJIIJIL();
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onLiveFinished(Context context, ECRoomState eCRoomState) {
        super.onLiveFinished(context, eCRoomState);
        LJJIJIL();
        LJJJJJL();
    }

    public final void LJJJJLI(String contentType, InterfaceC2344321Gix observer) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(observer, "observer");
        List list = (List) ((HashMap) this.h).get(contentType);
        if (list != null && !list.isEmpty()) {
            list.remove(observer);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0OUx] */
    public MessageV2Controller(InterfaceC625260OXp roomResources, InterfaceC625350OXy roomStateProvider) {
        super(roomResources);
        Intrinsics.checkNotNullParameter(roomResources, "roomResources");
        Intrinsics.checkNotNullParameter(roomStateProvider, "roomStateProvider");
        this.c = new C0OGA();
        this.d = roomStateProvider;
        this.g = new ArrayList();
        this.h = new HashMap();
        this.i = new ArrayList();
        this.j = new InterfaceC624380OUf() { // from class: X.0OUx
            @Override // X.InterfaceC624380OUf
            public final List<InterfaceC624400OUh> LIZ(String str) {
                List<InterfaceC624400OUh> listLJJJ = this.LIZ.LJJJ();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJJJ) {
                    InterfaceC624400OUh interfaceC624400OUh = (InterfaceC624400OUh) obj;
                    if (str == null || str.length() == 0 || (str.length() != 0 && Intrinsics.areEqual(str, interfaceC624400OUh.getTargetRoomId()))) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        };
    }

    public final void LJJJJJ(String contentType, InterfaceC2344321Gix observer) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(observer, "observer");
        List list = (List) ((HashMap) this.h).get(contentType);
        if (list == null) {
            ((HashMap) this.h).put(contentType, CollectionsKt__CollectionsKt.mutableListOf(observer));
        } else {
            if (list.contains(observer)) {
                return;
            }
            list.add(observer);
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECExternalMessageListener
    public void onMessage(final IWrapperMessage iWrapperMessage, final boolean z) {
        if (iWrapperMessage instanceof ILiveEcomGeneralMessage) {
            Disposable disposableSubscribe = Single.fromCallable(new Callable() { // from class: X.1GNj
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.LJJIL((ILiveEcomGeneralMessage) iWrapperMessage, z);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS935S0100000_51(this, 55), 18), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 66), 18));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C0OGU.LIZ(disposableSubscribe, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0131 A[Catch: Exception -> 0x0162, TryCatch #1 {Exception -> 0x0162, blocks: (B:38:0x010d, B:40:0x0117, B:46:0x0128, B:45:0x0122, B:47:0x012d, B:49:0x0131), top: B:63:0x010d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0OTH LJJIL(com.bytedance.android.ec.adapter.api.messagev2.ILiveEcomGeneralMessage r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.messagev2.MessageV2Controller.LJJIL(com.bytedance.android.ec.adapter.api.messagev2.ILiveEcomGeneralMessage, boolean):X.0OTH");
    }
}
