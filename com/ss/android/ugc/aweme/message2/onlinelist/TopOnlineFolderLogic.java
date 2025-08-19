package com.ss.android.ugc.aweme.message2.onlinelist;

import X.C1390100mAX;
import X.C1850800y9b;
import X.C1851020y9x;
import X.C1852810yCq;
import X.C1852820yCr;
import X.C1853560yE3;
import X.C1864940yWP;
import X.C2280508ps;
import X.C504990JkU;
import X.C969000bDL;
import X.InterfaceC1852830yCs;
import X.InterfaceC1853090yDI;
import Y.AConsumerS123S0100000_36;
import Y.AFunctionS468S0100000_36;
import Y.AObjectS173S0100000_36;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message2.onlinelist.fold.SkylightFolderRepository;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS104S0110000_36;
import kotlin.jvm.internal.ALambdaS117S1200000_36;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS87S1000000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes31.dex */
public final class TopOnlineFolderLogic extends BasicRipsLogic<C1853560yE3> implements TopOnlineFolderApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1390100mAX Companion;
    public static volatile HashMap<Integer, InterfaceC1852830yCs> preloadInterceptorMap;
    public Observer<Integer> activeStatusObserver;
    public String cacheText;
    public final Context context;
    public Disposable dispose;
    public boolean first;
    public final ReadOnlyProperty fragmentCompactApi$delegate;
    public final HashMap<Integer, InterfaceC1852830yCs> interceptorMap;
    public boolean isRequest;
    public final InterfaceC1853090yDI onChangeListener;
    public final SkylightFolderRepository skylightRepository;
    public final C1852820yCr textProvider;
    public final ReadOnlyProperty topBottomEmptyApi$delegate;
    public final ReadOnlyProperty topOnlineApi$delegate;

    @Override // com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderApi
    public void onInitData() {
    }

    private final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final TopBottomEmptyApi getTopBottomEmptyApi() {
        return (TopBottomEmptyApi) this.topBottomEmptyApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final TopOnlineApi getTopOnlineApi() {
        return (TopOnlineApi) this.topOnlineApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderApi
    public Boolean isFold() {
        C1853560yE3 state = getState();
        if (state != null) {
            return Boolean.valueOf(state.b);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        if (!this.first) {
            reRefresh("onResume", null);
        }
        this.first = false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TopOnlineFolderLogic.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TopOnlineFolderLogic.class, "topOnlineApi", "getTopOnlineApi()Lcom/ss/android/ugc/aweme/message2/onlinelist/TopOnlineApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TopOnlineFolderLogic.class, "topBottomEmptyApi", "getTopBottomEmptyApi()Lcom/ss/android/ugc/aweme/message2/onlinelist/TopBottomEmptyApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new C1390100mAX();
    }

    private final void openSkylight() {
        setState(AFLambdaS394S0000000_36.get$arr$(146));
        SkylightFolderRepository skylightFolderRepository = this.skylightRepository;
        ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 452);
        skylightFolderRepository.getClass();
        if (skylightFolderRepository.LIZLLL) {
            C1852810yCq c1852810yCq = skylightFolderRepository.LJFF;
            c1852810yCq.LJ = "request is consumed already";
            aLambdaS920S0100000_36.invoke(c1852810yCq);
            return;
        }
        C1852810yCq c1852810yCq2 = skylightFolderRepository.LIZ;
        if (c1852810yCq2 != null) {
            c1852810yCq2.LJ = null;
        } else {
            c1852810yCq2 = skylightFolderRepository.LJFF;
            c1852810yCq2.LJ = "last request is null";
        }
        aLambdaS920S0100000_36.invoke(c1852810yCq2);
        skylightFolderRepository.LIZLLL = true;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        FragmentActivity fragmentActivity;
        super.onDestroy();
        EventBusWrapper.unregister(this);
        InterfaceC1853090yDI interfaceC1853090yDI = this.onChangeListener;
        if (interfaceC1853090yDI != null) {
            PlatformAbility.LIZIZ.getMoment().LJJJLL(interfaceC1853090yDI);
        }
        Context context = this.context;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C504990JkU.LIZ(fragmentActivity).Zk1().removeObserver(this.activeStatusObserver);
        }
    }

    private final void foldIfMeetTime() throws NumberFormatException {
        long j;
        String str;
        System.currentTimeMillis();
        HashMap<String, String> map = this.skylightRepository.LIZIZ;
        HashMap<String, String> map2 = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
            map = null;
        }
        if (map != null && (str = map.get("lastTimeClickSkylight")) != null) {
            j = Long.parseLong(str);
        } else {
            j = 0;
        }
        HashMap<String, String> map3 = this.skylightRepository.LIZIZ;
        if (map3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
            map3 = null;
        }
        this.cacheText = map3.get("lastText");
        if (j <= 0) {
            this.skylightRepository.LIZ("oncreate");
            return;
        }
        HashMap<String, String> map4 = this.skylightRepository.LIZIZ;
        if (map4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("map");
        } else {
            map2 = map4;
        }
        if (!C969000bDL.LIZ(map2)) {
            return;
        }
        hideSkylight("oncreate", false);
        C1850800y9b.LJIIJ = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.rips.State r2 = r4.getState()
            X.0yE3 r2 = (X.C1853560yE3) r2
            X.0yCr r0 = r4.textProvider
            X.0yCs r1 = r0.LIZIZ
            r0 = 0
            r4.mobShowOrClick(r0, r2, r1)
            com.ss.android.ugc.aweme.rips.State r0 = r4.getState()
            X.0yE3 r0 = (X.C1853560yE3) r0
            if (r0 == 0) goto L53
            boolean r1 = r0.b
            r0 = 1
            if (r1 != r0) goto L53
        L1b:
            r3 = 0
            if (r0 == 0) goto L4c
            r4.openSkylight()
        L21:
            com.ss.android.ugc.aweme.rips.State r0 = r4.getState()
            X.0yE3 r0 = (X.C1853560yE3) r0
            if (r0 == 0) goto L32
            boolean r1 = r0.b
            com.ss.android.ugc.aweme.message2.onlinelist.fold.SkylightFolderRepository r0 = r4.skylightRepository
            if (r0 == 0) goto L32
            r0.LIZIZ(r1)
        L32:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.TOP_ONLINE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "xxxx wyh folder click , new state: "
            r1.append(r0)
            com.ss.android.ugc.aweme.rips.State r0 = r4.getState()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r3)
            return
        L4c:
            java.lang.String r1 = "onclick"
            r0 = 1
            r4.hideSkylight(r1, r0)
            goto L21
        L53:
            r0 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderLogic.onClick():void");
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() throws NumberFormatException {
        FragmentActivity fragmentActivity;
        super.onCreate();
        SkylightFolderRepository skylightFolderRepository = this.skylightRepository;
        if (skylightFolderRepository != null) {
            skylightFolderRepository.LIZJ(this.context);
        }
        foldIfMeetTime();
        TopBottomEmptyApi topBottomEmptyApi = getTopBottomEmptyApi();
        if (topBottomEmptyApi != null) {
            topBottomEmptyApi.setShow(false);
        }
        EventBusWrapper.register(this);
        InterfaceC1853090yDI interfaceC1853090yDI = this.onChangeListener;
        if (interfaceC1853090yDI != null) {
            PlatformAbility.LIZIZ.getMoment().LJJJI(interfaceC1853090yDI);
        }
        Context context = this.context;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C504990JkU.LIZ(fragmentActivity).Zk1().observe(getOwner(), this.activeStatusObserver);
        }
        LiveData<Boolean> hiddenChangedLiveData = getFragmentCompactApi().getHiddenChangedLiveData();
        if (hiddenChangedLiveData != null) {
            hiddenChangedLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2280508ps(new ALambdaS920S0100000_36(this, 451)));
        }
    }

    @Override // com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderApi
    public void notifySkylightClicked(String str) {
        this.skylightRepository.LIZ(str);
    }

    private final Observable<String> observeText(List<? extends BaseInfo> list) {
        return Observable.just(new ArrayList(list)).map(new AFunctionS468S0100000_36(new ALambdaS509S0200000_36(this, (TopOnlineFolderLogic) list, (List<? extends BaseInfo>) 82), 10)).subscribeOn(this.skylightRepository.LIZJ).observeOn(AndroidSchedulers.mainThread());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendsActionEvent(C1851020y9x event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getFriends().LJJI();
        if (i != 1) {
            int i2 = event.LIZ;
            platformAbility.getFriends().LJIILLIIL();
            if (i2 != 0) {
                return;
            }
        }
        reRefresh("close-ring", new ALambdaS920S0100000_36(this, 450));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopOnlineFolderLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        HashMap<Integer, InterfaceC1852830yCs> mapLIZ = preloadInterceptorMap;
        if (mapLIZ == null) {
            Companion.getClass();
            mapLIZ = C1390100mAX.LIZ();
        }
        this.interceptorMap = mapLIZ;
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        ArrayList arrayList = new ArrayList();
        for (int i : C1864940yWP.LJI) {
            InterfaceC1852830yCs interfaceC1852830yCs = this.interceptorMap.get(Integer.valueOf(i));
            if (interfaceC1852830yCs != null) {
                arrayList.add(0, interfaceC1852830yCs);
            }
        }
        this.textProvider = new C1852820yCr(arrayList);
        this.topOnlineApi$delegate = getInjectionAware().LJI(this, TopOnlineApi.class, null);
        this.topBottomEmptyApi$delegate = getInjectionAware().LJI(this, TopBottomEmptyApi.class, null);
        this.skylightRepository = new SkylightFolderRepository();
        this.activeStatusObserver = new AObjectS173S0100000_36(this, 77);
        this.context = (Context) getInjectionAware().get(Context.class, null);
        this.onChangeListener = new InterfaceC1853090yDI() { // from class: X.0yCt
            @Override // X.InterfaceC1853090yDI
            public final void onChanged() {
                this.LIZ.reRefresh("color-ring-change", null);
            }
        };
        this.first = true;
    }

    private final void hideSkylight(String str, boolean z) {
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xxxx wyh folder hideSkylight, from: ");
        sb.append(str);
        sb.append(", cacheText is ");
        sb.append(this.cacheText);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        setState(new ALambdaS104S0110000_36(this, z, 11));
        TopOnlineApi topOnlineApi = getTopOnlineApi();
        if (topOnlineApi != null) {
            topOnlineApi.changeFoldStatus(true);
        }
    }

    public final void reRefresh(String str, Function1<? super String, Unit> function1) {
        C1852810yCq c1852810yCq = this.skylightRepository.LIZ;
        if (c1852810yCq == null) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xxxx wyh folder reRefresh, from: ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        refreshFoldText(c1852810yCq.LIZ, str, function1);
    }

    private final void setFoldText(String str, String str2) {
        C1853560yE3 state;
        IMModuleTag iMModuleTag = IMModuleTag.TOP_ONLINE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xxxx wyh folder refresh text: ");
        sb.append(str);
        sb.append(" from: ");
        sb.append(str2);
        sb.append(", origin state: ");
        sb.append(getState());
        String strRelease = StringBuilderCache.release(sb);
        String str3 = null;
        IMLog2.LJIIJ(iMModuleTag, strRelease, null);
        C1853560yE3 state2 = getState();
        if (state2 != null) {
            str3 = state2.c;
        }
        if (!Intrinsics.areEqual(str, str3) && (state = getState()) != null && state.b) {
            setState(new ALambdaS87S1000000_36(str, 7));
        }
    }

    public final void mobShowOrClick(final boolean z, final C1853560yE3 c1853560yE3, final InterfaceC1852830yCs interfaceC1852830yCs) {
        if (c1853560yE3 == null) {
            return;
        }
        Task.callInBackground(new Callable() { // from class: X.0yCp
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                if (z) {
                    str = "online_board_bubble_show";
                } else {
                    str = "online_board_bubble_click";
                }
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                C1853560yE3 c1853560yE32 = c1853560yE3;
                InterfaceC1852830yCs interfaceC1852830yCs2 = interfaceC1852830yCs;
                boolean z2 = z;
                if (c1853560yE32.b && interfaceC1852830yCs2 != null) {
                    Integer numLIZIZ = interfaceC1852830yCs2.LIZIZ();
                    if (numLIZIZ != null) {
                        ((C1849320y7D) interfaceC559030LpSLIZLLL).LJIL(numLIZIZ.intValue(), "hint_cnt");
                    }
                    String strName = interfaceC1852830yCs2.name();
                    if (strName != null) {
                        ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("hint_content", strName);
                    }
                }
                String str2 = "off";
                if (!z2) {
                    if (c1853560yE32.b) {
                        str2 = "on";
                    }
                    ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("to_status", str2);
                } else {
                    if (!c1853560yE32.b) {
                        str2 = "on";
                    }
                    ((C1849320y7D) interfaceC559030LpSLIZLLL).LJJIFFI("online_board_status", str2);
                }
                C1866710yZG.LJFF(str, ((C1849320y7D) interfaceC559030LpSLIZLLL).builder());
                return Unit.INSTANCE;
            }
        });
    }

    public final void refreshFoldText(List<BaseInfo> data, String str, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(data, "data");
        Disposable disposable = this.dispose;
        if (disposable != null) {
            disposable.dispose();
        }
        this.dispose = observeText(data).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS117S1200000_36(this, (TopOnlineFolderLogic) str, (String) function1, (Function1<? super String, Unit>) 9), 79));
    }

    @Override // com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineFolderApi
    public void onRequestSuccess(List<BaseInfo> data, boolean z, int i, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!Intrinsics.areEqual(str, "init_fake_data_directly") && !Intrinsics.areEqual(str, "fake_data_action")) {
            Disposable disposable = this.dispose;
            if (disposable != null) {
                disposable.dispose();
            }
            SkylightFolderRepository skylightFolderRepository = this.skylightRepository;
            skylightFolderRepository.getClass();
            skylightFolderRepository.LIZ = new C1852810yCq(str, i, z, data, null);
            skylightFolderRepository.LIZLLL = false;
            refreshFoldText(data, str, new ALambdaS161S1100000_36(str, this, 21));
        }
    }

    public static /* synthetic */ void setFoldText$default(TopOnlineFolderLogic topOnlineFolderLogic, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        topOnlineFolderLogic.setFoldText(str, str2);
    }
}
