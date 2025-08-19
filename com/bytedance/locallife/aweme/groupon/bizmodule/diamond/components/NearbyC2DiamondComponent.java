package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.components;

import X.AbstractC981210bX2;
import X.AnonymousClass0185;
import X.C0GAP;
import X.C1000490c28;
import X.C1002590c5W;
import X.C1009660cGv;
import X.C1010240cHr;
import X.C20744015zf;
import X.C547560LSt;
import X.C635702Tg;
import X.C776390UQw;
import X.C788130Up6;
import X.C847503Cs;
import X.C895400Yxj;
import X.C959690ayK;
import X.C965410b7Y;
import X.C972830bJW;
import X.C973460bKX;
import X.C973590bKk;
import X.C973600bKl;
import X.C975700bO9;
import X.C975900bOT;
import X.C976240bP1;
import X.C978060bRx;
import X.C979490bUG;
import X.C979530bUK;
import X.C979750bUg;
import X.C980850bWS;
import X.C984700bcf;
import X.C985180bdR;
import X.C988560bit;
import X.C988600bix;
import X.C988610biy;
import X.C988770bjE;
import X.C988940bjV;
import X.C988970bjY;
import X.C988990bja;
import X.C989110bjm;
import X.C989120bjn;
import X.C989140bjp;
import X.C989600bkZ;
import X.C989620bkb;
import X.C989680bkh;
import X.C989860bkz;
import X.C989900bl3;
import X.C989910bl4;
import X.C990320blj;
import X.C990460blx;
import X.C992010boS;
import X.C992330boy;
import X.C993750brG;
import X.C995490bu4;
import X.InterfaceC973680bKt;
import X.InterfaceC973700bKv;
import X.InterfaceC975600bNz;
import X.InterfaceC978770bT6;
import X.InterfaceC978810bTA;
import X.InterfaceC980900bWX;
import X.InterfaceC980940bWb;
import X.InterfaceC983710bb4;
import X.InterfaceC985860beX;
import X.InterfaceC987890bho;
import X.InterfaceC988490bim;
import X.InterfaceC989220bjx;
import X.InterfaceC989700bkj;
import X.InterfaceC990440blv;
import X.InterfaceC992870bpq;
import X.InterfaceC995530bu8;
import Y.AObjectS161S0100000_23;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.LruCache;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.event.UpdateDataEvent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.aweme.groupon.basic.session.SessionParamsType;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshScene;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.DiamondPositionComponent;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.components.NearbyC2DiamondComponent;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.card.CardContainerManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.refresh.mob.RefreshMonitor;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2Const$NearbyC2FragmentEvent;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.container.impl.model.HomepageRefreshParams;
import com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2HomepageInfo;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.SwitchFeedStyleEvent;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.manager.NearbyOrderManager;
import com.ss.android.ugc.aweme.commercialize.model.OrderMessage;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbyC2DiamondComponent extends AbstractC981210bX2 implements InterfaceC973700bKv, InterfaceC990440blv, InterfaceC988490bim {
    public final AObjectS161S0100000_23 A;
    public final AObjectS161S0100000_23 B;
    public final NearbyPageType i;
    public NearbyDiamondVM j;
    public final Lazy k;
    public final C988990bja l;

    /* renamed from: m, reason: collision with root package name */
    public long f7921m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f7922t;
    public final Lazy u;
    public boolean v;
    public final C992010boS w;
    public C988610biy x;
    public final DiamondPositionComponent y;
    public final AObjectS161S0100000_23 z;

    @Override // X.InterfaceC989220bjx
    public final void Ls0(NearbySettingResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC989220bjx
    public final void U10(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.InterfaceC989220bjx
    public final void er0(C993750brG requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
    }

    @Override // X.InterfaceC988490bim
    public final DiamondPositionComponent lj0() {
        return this.y;
    }

    @Override // X.InterfaceC988490bim
    public final String h00() {
        InterfaceC983710bb4 interfaceC983710bb4LIZJ = C988970bjY.LIZIZ.LIZJ(this.a);
        if (interfaceC983710bb4LIZJ != null) {
            return interfaceC983710bb4LIZJ.qm0();
        }
        return null;
    }

    public final void LJIIZILJ() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f7921m;
        C989140bjp.LIZ.getClass();
        SettingsManager settingsManager = SettingsManager.getInstance();
        C959690ayK c959690ayK = C989140bjp.LIZIZ;
        C959690ayK c959690ayK2 = (C959690ayK) settingsManager.getValueSafely("nearby_order_service_config", C959690ayK.class, c959690ayK);
        if (c959690ayK2 != null) {
            c959690ayK = c959690ayK2;
        }
        if (jCurrentTimeMillis >= c959690ayK.LIZJ() && this.f && this.o && !this.q) {
            this.q = true;
            C979490bUG.LIZ(new C973600bKl(RefreshScene.DIAMOND_VISIBLE, RefreshType.COLLECT, new C776390UQw(1), null, null, null, false, null, 0, BuildConfig.VERSION_CODE), this.i);
        }
    }

    public final void LJIJ() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f7921m;
        C989140bjp.LIZ.getClass();
        SettingsManager settingsManager = SettingsManager.getInstance();
        C959690ayK c959690ayK = C989140bjp.LIZIZ;
        C959690ayK c959690ayK2 = (C959690ayK) settingsManager.getValueSafely("nearby_order_service_config", C959690ayK.class, c959690ayK);
        if (c959690ayK2 != null) {
            c959690ayK = c959690ayK2;
        }
        if (jCurrentTimeMillis >= c959690ayK.LIZJ() && this.f && this.n && !this.p) {
            this.p = true;
            C979490bUG.LIZ(new C973600bKl(RefreshScene.DIAMOND_VISIBLE, RefreshType.ORDER_MSG, new C776390UQw(2), null, null, null, false, null, 0, BuildConfig.VERSION_CODE), this.i);
            C979530bUK c979530bUK = new C979530bUK(0);
            c979530bUK.LIZIZ("type", "diamond_order_msg", NearbyMonitorParameterType.METRIC);
            c979530bUK.report();
        }
    }

    @Override // X.InterfaceC988490bim
    public final List<LynxView> VY0() {
        Pair<Integer, Integer> pairRi;
        RecyclerView recyclerViewKp;
        LynxView lynxView;
        C988970bjY c988970bjY = C988970bjY.LIZIZ;
        InterfaceC983710bb4 interfaceC983710bb4LIZJ = c988970bjY.LIZJ(this.a);
        if (interfaceC983710bb4LIZJ != null) {
            pairRi = interfaceC983710bb4LIZJ.Ri();
        } else {
            pairRi = null;
        }
        InterfaceC983710bb4 interfaceC983710bb4LIZJ2 = c988970bjY.LIZJ(this.a);
        if (interfaceC983710bb4LIZJ2 != null) {
            recyclerViewKp = interfaceC983710bb4LIZJ2.kp();
        } else {
            recyclerViewKp = null;
        }
        ArrayList arrayList = new ArrayList();
        if (recyclerViewKp != null && pairRi != null) {
            int iIntValue = pairRi.getSecond().intValue() + 1;
            for (int iIntValue2 = pairRi.getFirst().intValue(); iIntValue2 < iIntValue; iIntValue2++) {
                Object objFindViewHolderForAdapterPosition = recyclerViewKp.findViewHolderForAdapterPosition(iIntValue2);
                if (objFindViewHolderForAdapterPosition instanceof InterfaceC985860beX) {
                    KeyEvent.Callback callbackD0 = ((InterfaceC985860beX) objFindViewHolderForAdapterPosition).d0();
                    if (!(callbackD0 instanceof InterfaceC995530bu8)) {
                        callbackD0 = null;
                    }
                    InterfaceC995530bu8 interfaceC995530bu8 = (InterfaceC995530bu8) callbackD0;
                    if (interfaceC995530bu8 != null && (lynxView = interfaceC995530bu8.getLynxView()) != null) {
                        arrayList.add(lynxView);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIIIZZ(InterfaceC988490bim.class, this);
        this.w.LIZIZ();
        C988610biy c988610biy = this.x;
        if (c988610biy != null) {
            C995490bu4.LJ("nearby_switch_feed_style", c988610biy);
        }
        NearbyDiamondVM nearbyDiamondVM = this.j;
        if (nearbyDiamondVM != null) {
            nearbyDiamondVM.B.removeObserver(this.z);
            nearbyDiamondVM.o.removeObserver(this.A);
            nearbyDiamondVM.N.removeObserver(this.B);
            nearbyDiamondVM.Zk1();
        }
        ((C989600bkZ) this.k.getValue()).LJI(this.l);
        C1009660cGv.LIZJ(this);
        C1002590c5W.LIZ(this.i).unregister(this);
        NearbyOrderManager.LIZJ.remove(this);
        C972830bJW<CardContainerManager> c972830bJW = CardContainerManager.LIZIZ;
        CardContainerManager cardContainerManagerLIZ = C989110bjm.LIZ(this.i);
        if (cardContainerManagerLIZ != null) {
            cardContainerManagerLIZ.LIZ.remove(Integer.valueOf(C0GAP.LIZ(this.i)));
        }
    }

    @Override // X.InterfaceC990440blv
    public final void LJ(OrderMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.n = true;
        LJIJ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void tryRequestNearbySetting(C975900bOT event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJJLI(event, null);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC989880bl1
    public final void LJI(View view) {
        InterfaceC987890bho interfaceC987890bhoLIZ;
        NearbyDiamondVM nearbyDiamondVM = this.j;
        if (nearbyDiamondVM != null && (interfaceC987890bhoLIZ = C847503Cs.LIZIZ.LIZ(this.d)) != null) {
            interfaceC987890bhoLIZ.gz(nearbyDiamondVM);
        }
    }

    @Override // X.InterfaceC989520bkR
    public final void LJIIIZ(InterfaceC978770bT6 event) {
        MutableLiveData<InterfaceC978770bT6> mutableLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        NearbyDiamondVM nearbyDiamondVM = this.j;
        if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.G) != null) {
            mutableLiveData.setValue(event);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNearbyEnterCollectionEvent(C989860bkz event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("from", event.LIZ);
        LJIIIZ(new InterfaceC978770bT6(jSONObject) { // from class: X.0bkE
            public final Object LIZ;

            @Override // X.InterfaceC978770bT6
            public final String getName() {
                return "onYellowDotChanged";
            }

            @Override // X.InterfaceC978770bT6
            public final Object getParams() {
                return this.LIZ;
            }

            {
                this.LIZ = jSONObject;
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveCloseFloatingBackEvent(C989910bl4 event) {
        NearbyHalfDialogManager nearbyHalfDialogManagerFj;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC987890bho interfaceC987890bhoLIZ = C847503Cs.LIZIZ.LIZ(this.d);
        if (interfaceC987890bhoLIZ != null && (nearbyHalfDialogManagerFj = interfaceC987890bhoLIZ.fj()) != null) {
            nearbyHalfDialogManagerFj.LJI();
        }
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJLL(C973590bKk<C975700bO9> params) {
        HomepageRefreshParams homepageRefreshParams;
        InterfaceC987890bho interfaceC987890bhoLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        C975700bO9 c975700bO9 = params.LIZJ;
        if (c975700bO9 != null && (homepageRefreshParams = c975700bO9.LIZ) != null && homepageRefreshParams.requestDiamond()) {
            ((C989600bkZ) this.k.getValue()).LIZIZ(C0GAP.LIZ(this.i));
            if (!AnonymousClass0185.LIZ && (interfaceC987890bhoLIZ = C847503Cs.LIZIZ.LIZ(this.d)) != null) {
                interfaceC987890bhoLIZ.Ks0();
            }
            this.f7921m = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleResumeP(X.C1690660tzJ r3) {
        /*
            r2 = this;
            super.handleResumeP(r3)
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r2.i
            boolean r0 = X.C989900bl3.LJIILJJIL(r0)
            if (r0 != 0) goto L15
            com.bytedance.keva.Keva r0 = X.C1003980c7l.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r2.i
            boolean r0 = X.C1003980c7l.LJIIL(r0)
            if (r0 == 0) goto L26
        L15:
            kotlin.Lazy r0 = r2.k
            java.lang.Object r1 = r0.getValue()
            X.0bkZ r1 = (X.C989600bkZ) r1
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r2.i
            int r0 = X.C0GAP.LIZ(r0)
            r1.LIZIZ(r0)
        L26:
            boolean r0 = r2.v
            if (r0 == 0) goto L3c
            r0 = 0
            r2.v = r0
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r2.i
            X.0brK r0 = X.C989900bl3.LJIIL(r0)
            if (r0 == 0) goto L3c
            X.0bzo r0 = r0.LJIJJ
            if (r0 == 0) goto L3c
            r0.LIZJ()
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.components.NearbyC2DiamondComponent.handleResumeP(X.0tzJ):void");
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onConfigurationChanged(Configuration newConfig) {
        final int foldStatusV2;
        MutableLiveData<InterfaceC978770bT6> mutableLiveData;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (C1000490c28.LIZ() && (foldStatusV2 = IFoldCommonServiceDelegate.INSTANCE.getFoldStatusV2()) != this.r) {
            this.r = foldStatusV2;
            NearbyDiamondVM nearbyDiamondVM = this.j;
            if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.G) != null) {
                mutableLiveData.setValue(new InterfaceC978770bT6(foldStatusV2) { // from class: X.0bk4
                    public final Object LIZ;

                    @Override // X.InterfaceC978770bT6
                    public final String getName() {
                        return "grouponFoldStatusChange";
                    }

                    @Override // X.InterfaceC978770bT6
                    public final Object getParams() {
                        return this.LIZ;
                    }

                    {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", foldStatusV2);
                        this.LIZ = jSONObject;
                    }
                });
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDiamondUpdateEvent(C988940bjV event) {
        NearbyDiamondVM nearbyDiamondVM;
        MutableLiveData<C988940bjV> mutableLiveData;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ.isDual() && event.LIZLLL == C979750bUg.LJI(this.i) && (nearbyDiamondVM = this.j) != null && (mutableLiveData = nearbyDiamondVM.I) != null) {
            mutableLiveData.setValue(event);
        }
    }

    @Override // X.InterfaceC988490bim
    public void onNearbyFragmentEvent(NearbyC2Const$NearbyC2FragmentEvent type) {
        NearbyDiamondVM nearbyDiamondVM;
        MutableLiveData<InterfaceC978770bT6> mutableLiveData;
        Intrinsics.checkNotNullParameter(type, "type");
        final int iLJI = C979750bUg.LJI(this.i);
        if (type == NearbyC2Const$NearbyC2FragmentEvent.TOUCH_EVENT && this.f && (nearbyDiamondVM = this.j) != null && (mutableLiveData = nearbyDiamondVM.G) != null) {
            mutableLiveData.setValue(new InterfaceC978770bT6(iLJI) { // from class: X.0bk2
                public final Object LIZ;

                @Override // X.InterfaceC978770bT6
                public final String getName() {
                    return "nearbyTouchEvent";
                }

                @Override // X.InterfaceC978770bT6
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("page_type", iLJI);
                    this.LIZ = jSONObject;
                }
            });
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveShowFloatingBackEvent(C895400Yxj event) {
        NearbyHalfDialogManager nearbyHalfDialogManagerFj;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC987890bho interfaceC987890bhoLIZ = C847503Cs.LIZIZ.LIZ(this.d);
        if (interfaceC987890bhoLIZ != null && (nearbyHalfDialogManagerFj = interfaceC987890bhoLIZ.fj()) != null) {
            Context currentActivity = event.LIZ.get();
            if (currentActivity == null) {
                currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            }
            nearbyHalfDialogManagerFj.LJIILJJIL(currentActivity);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void updatePoiCollectStatus(C20744015zf c20744015zf) {
        String str;
        if (c20744015zf != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PoiCollectEvent() event = [id=");
            PoiStruct poiStruct = c20744015zf.LIZIZ;
            String str2 = null;
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(", name=");
            PoiStruct poiStruct2 = c20744015zf.LIZIZ;
            if (poiStruct2 != null) {
                str2 = poiStruct2.poiName;
            }
            sb.append(str2);
            sb.append(']');
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            this.o = true;
            LJIIZILJ();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void updatePoiComboCollectStatus(C1010240cHr c1010240cHr) {
        String str;
        if (c1010240cHr != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PoiComboCollectEvent() event = [id=");
            PoiStruct poiStruct = c1010240cHr.LIZIZ;
            String str2 = null;
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(", name=");
            PoiStruct poiStruct2 = c1010240cHr.LIZIZ;
            if (poiStruct2 != null) {
                str2 = poiStruct2.poiName;
            }
            sb.append(str2);
            sb.append(']');
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            this.o = true;
            LJIIZILJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC988490bim
    public final int Dp0(int i) {
        Pair<Integer, Integer> pairRi;
        C988970bjY c988970bjY = C988970bjY.LIZIZ;
        InterfaceC983710bb4 interfaceC983710bb4LIZJ = c988970bjY.LIZJ(this.a);
        RecyclerView recyclerViewKp = null;
        if (interfaceC983710bb4LIZJ != null) {
            pairRi = interfaceC983710bb4LIZJ.Ri();
        } else {
            pairRi = null;
        }
        InterfaceC983710bb4 interfaceC983710bb4LIZJ2 = c988970bjY.LIZJ(this.a);
        if (interfaceC983710bb4LIZJ2 != null) {
            recyclerViewKp = interfaceC983710bb4LIZJ2.kp();
        }
        int iLIZ = C985180bdR.LIZ(i, this.i);
        if (recyclerViewKp != null && pairRi != null) {
            int iIntValue = pairRi.getSecond().intValue() + 1;
            for (int iIntValue2 = pairRi.getFirst().intValue(); iIntValue2 < iIntValue; iIntValue2++) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerViewKp.findViewHolderForAdapterPosition(iIntValue2);
                if ((viewHolderFindViewHolderForAdapterPosition instanceof InterfaceC985860beX) && ((InterfaceC985860beX) viewHolderFindViewHolderForAdapterPosition).getCardType() == iLIZ) {
                    return (int) viewHolderFindViewHolderForAdapterPosition.itemView.getY();
                }
            }
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC988490bim
    public final View Hh0(int i) {
        Pair<Integer, Integer> pairRi;
        RecyclerView recyclerViewKp;
        C988970bjY c988970bjY = C988970bjY.LIZIZ;
        InterfaceC983710bb4 interfaceC983710bb4LIZJ = c988970bjY.LIZJ(this.a);
        if (interfaceC983710bb4LIZJ != null) {
            pairRi = interfaceC983710bb4LIZJ.Ri();
        } else {
            pairRi = null;
        }
        InterfaceC983710bb4 interfaceC983710bb4LIZJ2 = c988970bjY.LIZJ(this.a);
        if (interfaceC983710bb4LIZJ2 != null) {
            recyclerViewKp = interfaceC983710bb4LIZJ2.kp();
        } else {
            recyclerViewKp = null;
        }
        int iLIZ = C985180bdR.LIZ(i, this.i);
        if (recyclerViewKp != null && pairRi != null) {
            int iIntValue = pairRi.getSecond().intValue() + 1;
            for (int iIntValue2 = pairRi.getFirst().intValue(); iIntValue2 < iIntValue; iIntValue2++) {
                Object objFindViewHolderForAdapterPosition = recyclerViewKp.findViewHolderForAdapterPosition(iIntValue2);
                if (objFindViewHolderForAdapterPosition instanceof InterfaceC985860beX) {
                    InterfaceC985860beX interfaceC985860beX = (InterfaceC985860beX) objFindViewHolderForAdapterPosition;
                    if (interfaceC985860beX.getCardType() == iLIZ) {
                        return interfaceC985860beX.d0();
                    }
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC973700bKv
    public final void LJJII(C973460bKX data) {
        C978060bRx controlInfo;
        Integer numValueOf;
        NearbyHalfDialogManager nearbyHalfDialogManagerFj;
        C978060bRx controlInfo2;
        NearbyDiamondVM nearbyDiamondVM;
        MutableLiveData<C980850bWS> mutableLiveData;
        Intrinsics.checkNotNullParameter(data, "data");
        HomepageRefreshParams homepageRefreshParams = data.d;
        if (homepageRefreshParams != null && homepageRefreshParams.requestDiamond()) {
            NearbyC2HomepageInfo nearbyC2HomepageInfo = data.s;
            if (nearbyC2HomepageInfo != null && (controlInfo2 = nearbyC2HomepageInfo.getControlInfo()) != null && controlInfo2.LJ() > 0 && (nearbyDiamondVM = this.j) != null && (mutableLiveData = nearbyDiamondVM.f7928O) != null) {
                mutableLiveData.setValue(new C980850bWS(controlInfo2.LJ(), null, -1, -1, null));
            }
            NearbyC2HomepageInfo nearbyC2HomepageInfo2 = data.s;
            FrequencyInfo frequencyInfoLIZIZ = null;
            if (nearbyC2HomepageInfo2 != null) {
                controlInfo = nearbyC2HomepageInfo2.getControlInfo();
            } else {
                controlInfo = null;
            }
            if (controlInfo != null) {
                numValueOf = Integer.valueOf(controlInfo.LIZJ());
                frequencyInfoLIZIZ = controlInfo.LIZIZ();
            } else {
                numValueOf = null;
            }
            Pair<Integer, FrequencyInfo> pair = new Pair<>(numValueOf, frequencyInfoLIZIZ);
            InterfaceC987890bho interfaceC987890bhoLIZ = C847503Cs.LIZIZ.LIZ(this.a.getLifecycleOwner());
            if (interfaceC987890bhoLIZ != null && (nearbyHalfDialogManagerFj = interfaceC987890bhoLIZ.fj()) != null) {
                nearbyHalfDialogManagerFj.LJIIL(pair);
            }
            NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.e);
            if (nearbyOpenSubPageHandlerLJIIJ != null) {
                nearbyOpenSubPageHandlerLJIIJ.LJIIIZ(pair);
            }
        }
    }

    public static void LJJ(NearbyC2DiamondComponent nearbyC2DiamondComponent, C988600bix c988600bix) {
        C988560bit c988560bit = (C988560bit) nearbyC2DiamondComponent.s.getValue();
        if (c988560bit != null) {
            c988560bit.fl1("diamond", "diamond_lifecycle_event", c988600bix, SessionParamsType.COMMON_PARAMS);
        }
    }

    @Override // X.InterfaceC988490bim
    public final View zE0(int i, String targetViewName) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(targetViewName, "targetViewName");
        KeyEvent.Callback callbackHh0 = Hh0(i);
        if (!(callbackHh0 instanceof InterfaceC995530bu8)) {
            callbackHh0 = null;
        }
        InterfaceC995530bu8 interfaceC995530bu8 = (InterfaceC995530bu8) callbackHh0;
        if (interfaceC995530bu8 == null || (lynxView = interfaceC995530bu8.getLynxView()) == null) {
            return null;
        }
        return lynxView.findViewByName(targetViewName);
    }

    public static final void LJIL(NearbyC2DiamondComponent nearbyC2DiamondComponent, JSONArray jSONArray) {
        MutableLiveData<List<Pair<JSONObject, Integer>>> mutableLiveData;
        JSONObject jSONObjectOptJSONObject;
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = jSONArray.opt(i);
            if (!(objOpt instanceof JSONObject)) {
                objOpt = null;
            }
            JSONObject jSONObject = (JSONObject) objOpt;
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("params")) != null) {
                arrayList.add(new Pair(jSONObjectOptJSONObject, 1));
            }
        }
        NearbyDiamondVM nearbyDiamondVM = nearbyC2DiamondComponent.j;
        if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.K) != null) {
            mutableLiveData.setValue(arrayList);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2DiamondComponent(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        this.i = nearbyC2Context.getPageType();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 36));
        this.l = new C988990bja(nearbyC2Context);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 37));
        this.f7922t = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 35));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 34));
        this.w = new C992010boS();
        this.y = new DiamondPositionComponent(nearbyC2Context.getPageType());
        this.z = new AObjectS161S0100000_23(this, 3);
        this.A = new AObjectS161S0100000_23(this, 2);
        this.B = new AObjectS161S0100000_23(this, 1);
    }

    @Override // X.InterfaceC988490bim
    public final C990320blj F61(int i, String targetViewName) {
        View viewFindViewByName;
        Integer numLJII;
        Integer value;
        Integer numValueOf;
        boolean zBooleanValue;
        MutableLiveData<Boolean> mutableLiveDataIsAppBarHeaderTouchScrolling;
        Boolean value2;
        MutableLiveData<Integer> appBarVerticalOffset;
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(targetViewName, "targetViewName");
        KeyEvent.Callback callbackHh0 = Hh0(i);
        RecyclerView recyclerViewKp = null;
        if (!(callbackHh0 instanceof InterfaceC995530bu8)) {
            callbackHh0 = null;
        }
        InterfaceC995530bu8 interfaceC995530bu8 = (InterfaceC995530bu8) callbackHh0;
        if (interfaceC995530bu8 != null && (lynxView = interfaceC995530bu8.getLynxView()) != null) {
            viewFindViewByName = lynxView.findViewByName(targetViewName);
        } else {
            viewFindViewByName = null;
        }
        InterfaceC980900bWX interfaceC980900bWXLIZ = C984700bcf.LIZIZ.LIZ(this.a);
        if (interfaceC980900bWXLIZ != null) {
            numLJII = interfaceC980900bWXLIZ.LJII();
        } else {
            numLJII = null;
        }
        NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
        if (nearbyContainerViewModelLJII != null && (appBarVerticalOffset = nearbyContainerViewModelLJII.getAppBarVerticalOffset()) != null) {
            value = appBarVerticalOffset.getValue();
        } else {
            value = null;
        }
        int iAbs = Math.abs(C547560LSt.LIZIZ(0, value));
        InterfaceC980900bWX interfaceC980900bWXQy = this.b.Qy();
        if (interfaceC980900bWXQy != null) {
            numValueOf = Integer.valueOf(interfaceC980900bWXQy.getScrollOffset());
        } else {
            numValueOf = null;
        }
        int iLIZIZ = iAbs + C547560LSt.LIZIZ(0, numValueOf);
        NearbyContainerViewModel nearbyContainerViewModelLJII2 = this.a.LJII();
        if (nearbyContainerViewModelLJII2 != null && (mutableLiveDataIsAppBarHeaderTouchScrolling = nearbyContainerViewModelLJII2.isAppBarHeaderTouchScrolling()) != null && (value2 = mutableLiveDataIsAppBarHeaderTouchScrolling.getValue()) != null) {
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean z = true;
        if (viewFindViewByName == null) {
            int iLIZIZ2 = C547560LSt.LIZIZ(0, Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(iLIZIZ))));
            if (numLJII == null || numLJII.intValue() != 0) {
                z = false;
            }
            return new C990320blj(null, iLIZIZ2, z, false);
        }
        if (numLJII != null && numLJII.intValue() == 0 && !zBooleanValue) {
            if (iLIZIZ != 0) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByName, iArr);
                int i2 = iArr[1];
                InterfaceC983710bb4 interfaceC983710bb4LIZJ = C988970bjY.LIZIZ.LIZJ(this.a);
                if (interfaceC983710bb4LIZJ != null) {
                    recyclerViewKp = interfaceC983710bb4LIZJ.kp();
                }
                int[] iArr2 = new int[2];
                if (recyclerViewKp != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerViewKp, iArr2);
                }
                int i3 = i2 - iArr2[1];
                int px2Dp = DimensUtilKt.getPx2Dp(Integer.valueOf(iLIZIZ));
                if (iLIZIZ <= i3) {
                    z = false;
                }
                return new C990320blj(viewFindViewByName, px2Dp, false, z);
            }
            return new C990320blj(viewFindViewByName, 0, false, false);
        }
        return new C990320blj(viewFindViewByName, 0, true, true);
    }

    public final void LJIJJLI(C975900bOT event, InterfaceC989220bjx interfaceC989220bjx) {
        C989620bkb c989620bkb;
        Integer numLIZIZ;
        int iIntValue;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        C989680bkh c989680bkh = event.LIZ;
        if (c989680bkh != null && (c989620bkb = c989680bkh.LIZJ) != null && (numLIZIZ = c989620bkb.LIZIZ()) != null && numLIZIZ.intValue() == 3) {
            C989620bkb c989620bkb2 = event.LIZ.LIZJ;
            Integer numLIZJ = c989620bkb2.LIZJ();
            if (numLIZJ != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 0;
            }
            C965410b7Y c965410b7YLJIIIZ = event.LIZ.LIZJ.LJIIIZ();
            String str = "";
            if (c965410b7YLJIIIZ == null || (strLIZIZ = c965410b7YLJIIIZ.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            if (iIntValue > 0 && strLIZIZ.length() != 0) {
                LruCache<String, C989620bkb> lruCache = C988770bjE.LIZ;
                if (!C988770bjE.LIZ(c989620bkb2.LJFF())) {
                    String strLJFF = c989620bkb2.LJFF();
                    if (strLJFF != null) {
                        str = strLJFF;
                    }
                    C972830bJW<RefreshMonitor> c972830bJW = RefreshMonitor.LIZIZ;
                    RefreshMonitor refreshMonitorLIZ = C989120bjn.LIZ(this.i);
                    if (refreshMonitorLIZ != null) {
                        RefreshMonitor.LJFF(refreshMonitorLIZ, str);
                    }
                    C972830bJW<CardContainerManager> c972830bJW2 = CardContainerManager.LIZIZ;
                    CardContainerManager cardContainerManagerLIZ = C989110bjm.LIZ(this.i);
                    if (cardContainerManagerLIZ != null) {
                        cardContainerManagerLIZ.LIZIZ(C0GAP.LIZ(this.i), iIntValue, strLIZIZ, str);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        C979490bUG.LIZ(new C973600bKl(RefreshScene.NOW, RefreshType.DIAMOND_UPDATE, event, null, null, null, false, null, 0, BuildConfig.VERSION_CODE), this.i);
    }

    /* JADX WARN: Type inference failed for: r2v6, types: [X.0biy, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC978810bTA interfaceC978810bTAUj;
        NearbyC2DialogHelper nearbyC2DialogHelperLIZIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C990460blx c990460blx = this.d;
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC988490bim.class, this, c990460blx);
        this.w.LIZ(new C992330boy(new InterfaceC992870bpq() { // from class: X.0bT5
            @Override // X.InterfaceC992870bpq
            public final String getName() {
                return "showPopView";
            }

            @Override // X.InterfaceC992870bpq
            public void onEvent(InterfaceC978770bT6 event) {
                String string;
                Integer numValueOf;
                Integer numValueOf2;
                Integer numValueOf3;
                String string2;
                Integer numValueOf4;
                MutableLiveData<C984020bbZ> mutableLiveData;
                Intrinsics.checkNotNullParameter(event, "event");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEvent ");
                sb.append(event.getName());
                sb.append(" params ");
                sb.append(event.getParams());
                StringBuilderCache.release(sb);
                Object params = event.getParams();
                String strOptString = null;
                if (!(params instanceof JSONObject)) {
                    params = null;
                }
                JSONObject jSONObject = (JSONObject) params;
                if (jSONObject != null) {
                    NearbyC2DiamondComponent nearbyC2DiamondComponent = this.LIZ;
                    int i = JSONObjectProtectorUtils.getInt(jSONObject, "card_type");
                    String string3 = JSONObjectProtectorUtils.getString(jSONObject, "show_name");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pop_props");
                    int iOptInt = jSONObject.optInt("bubble_type");
                    String strOptString2 = jSONObject.optString("anchor_view_name");
                    if (jSONObjectOptJSONObject != null) {
                        string = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "message");
                        numValueOf = Integer.valueOf(jSONObjectOptJSONObject.optInt("rectangle_offsetX_new"));
                        numValueOf2 = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "rectangle_offsetY"));
                        numValueOf3 = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "arrow_offsetX"));
                        string2 = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, "bg_color");
                        numValueOf4 = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "duration"));
                        strOptString = jSONObjectOptJSONObject.optString("icon");
                    } else {
                        string = null;
                        numValueOf = null;
                        numValueOf2 = null;
                        numValueOf3 = null;
                        string2 = null;
                        numValueOf4 = null;
                    }
                    C994410bsK c994410bsK = new C994410bsK(string, numValueOf, numValueOf2, numValueOf3, string2, numValueOf4, strOptString, strOptString2, Integer.valueOf(iOptInt), C021S.LJIIIIZZ(C021S.LJIIJ(jSONObject)));
                    NearbyDiamondVM nearbyDiamondVM = nearbyC2DiamondComponent.j;
                    if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.f7929m) != null) {
                        Intrinsics.checkNotNull(string3);
                        mutableLiveData.setValue(new C984020bbZ(i, string3, c994410bsK));
                    }
                }
            }
        }, this.i));
        this.w.LIZ(new C992330boy(new InterfaceC992870bpq() { // from class: X.0bjN
            @Override // X.InterfaceC992870bpq
            public final String getName() {
                return "sendSkylightStayTime";
            }

            @Override // X.InterfaceC992870bpq
            public void onEvent(InterfaceC978770bT6 event) {
                Intrinsics.checkNotNullParameter(event, "event");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEvent ");
                sb.append(event.getName());
                sb.append(" params ");
                sb.append(event.getParams());
                StringBuilderCache.release(sb);
                Object params = event.getParams();
                if (!(params instanceof JSONObject)) {
                    params = null;
                }
                JSONObject jSONObject = (JSONObject) params;
                if (jSONObject != null) {
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "module_name");
                    boolean z = C993700brB.LIZJ;
                    Intrinsics.checkNotNull(string);
                    C993700brB.LIZ(string);
                }
            }
        }, this.i));
        InterfaceC992870bpq interfaceC992870bpq = new InterfaceC992870bpq() { // from class: X.0bjC
            @Override // X.InterfaceC992870bpq
            public final String getName() {
                return "skylightStayTimeTrack";
            }

            @Override // X.InterfaceC992870bpq
            public void onEvent(InterfaceC978770bT6 event) throws JSONException {
                JSONObject jSONObjectOptJSONObject;
                Intrinsics.checkNotNullParameter(event, "event");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEvent ");
                sb.append(event.getName());
                sb.append(" params ");
                sb.append(event.getParams());
                StringBuilderCache.release(sb);
                Object params = event.getParams();
                if (!(params instanceof JSONObject)) {
                    params = null;
                }
                JSONObject jSONObject = (JSONObject) params;
                if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("event_params")) != null) {
                    Map<String, Object> mapLJIIJ = C021S.LJIIJ(jSONObjectOptJSONObject);
                    boolean z = C993700brB.LIZJ;
                    C993700brB.LJIIIIZZ.putAll(mapLJIIJ);
                }
            }
        };
        C992010boS c992010boS = this.w;
        if (c992010boS != null) {
            c992010boS.LIZ(new C992330boy(interfaceC992870bpq, this.i));
        }
        InterfaceC992870bpq interfaceC992870bpq2 = new InterfaceC992870bpq() { // from class: X.0bgQ
            @Override // X.InterfaceC992870bpq
            public final String getName() {
                return "calculateLynxCardFrame";
            }

            @Override // X.InterfaceC992870bpq
            public void onEvent(InterfaceC978770bT6 event) {
                NearbyDiamondVM nearbyDiamondVM;
                LiveData liveData;
                Intrinsics.checkNotNullParameter(event, "event");
                Object params = event.getParams();
                if ((params instanceof JSONObject) && params != null && (nearbyDiamondVM = this.LIZ.j) != null && (liveData = nearbyDiamondVM.M) != null) {
                    liveData.setValue(params);
                }
            }
        };
        C992010boS c992010boS2 = this.w;
        if (c992010boS2 != null) {
            c992010boS2.LIZ(new C992330boy(interfaceC992870bpq2, this.i));
        }
        InterfaceC992870bpq interfaceC992870bpq3 = new InterfaceC992870bpq() { // from class: X.0bj2
            @Override // X.InterfaceC992870bpq
            public final String getName() {
                return "onDiamondDialogStateChange";
            }

            @Override // X.InterfaceC992870bpq
            public void onEvent(InterfaceC978770bT6 event) {
                C999050bzo c999050bzo;
                Intrinsics.checkNotNullParameter(event, "event");
                Object params = event.getParams();
                if (!(params instanceof JSONObject)) {
                    params = null;
                }
                JSONObject jSONObject = (JSONObject) params;
                if (jSONObject != null) {
                    final NearbyC2DiamondComponent nearbyC2DiamondComponent = this.LIZ;
                    int iOptInt = jSONObject.optInt("type");
                    int iOptInt2 = jSONObject.optInt("state");
                    String strOptString = jSONObject.optString("click_area");
                    Intrinsics.checkNotNull(strOptString);
                    nearbyC2DiamondComponent.getClass();
                    if (iOptInt2 == 0 && iOptInt == 1) {
                        if (Intrinsics.areEqual(strOptString, MiPushMessage.KEY_CONTENT)) {
                            nearbyC2DiamondComponent.v = true;
                            View view2 = nearbyC2DiamondComponent.h;
                            if (view2 != null) {
                                TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.0bjZ
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C999050bzo c999050bzo2;
                                        NearbyC2DiamondComponent nearbyC2DiamondComponent2 = nearbyC2DiamondComponent;
                                        if (nearbyC2DiamondComponent2.f && nearbyC2DiamondComponent2.v) {
                                            nearbyC2DiamondComponent2.v = false;
                                            C993790brK c993790brKLJIIL = C989900bl3.LJIIL(nearbyC2DiamondComponent2.i);
                                            if (c993790brKLJIIL != null && (c999050bzo2 = c993790brKLJIIL.LJIJJ) != null) {
                                                c999050bzo2.LIZJ();
                                            }
                                        }
                                    }
                                }, PageSessionHandleDelay.DEFAULT);
                                return;
                            }
                            return;
                        }
                        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(nearbyC2DiamondComponent.i);
                        if (c993790brKLJIIL == null || (c999050bzo = c993790brKLJIIL.LJIJJ) == null) {
                            return;
                        }
                        c999050bzo.LIZJ();
                    }
                }
            }
        };
        C992010boS c992010boS3 = this.w;
        if (c992010boS3 != null) {
            c992010boS3.LIZ(new C992330boy(interfaceC992870bpq3, this.i));
        }
        ?? r2 = new JsEventSubscriber() { // from class: X.0biy
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                NearbyContainerViewModel nearbyContainerViewModelLJII;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                SwitchFeedStyleEvent switchFeedStyleEventLIZ = C988830bjK.LIZ(jsEvent.getParams());
                C987930bhs c987930bhs = (C987930bhs) this.a.f7922t.getValue();
                if (c987930bhs != null) {
                    c987930bhs.al1(switchFeedStyleEventLIZ.LIZIZ, new HashMap<>());
                }
                C983130ba8 c983130ba8 = (C983130ba8) this.a.u.getValue();
                if (c983130ba8 != null) {
                    c983130ba8.a.setValue(Unit.INSTANCE);
                }
                InterfaceC973680bKt interfaceC973680bKt = this.a.a;
                if (interfaceC973680bKt != null && (nearbyContainerViewModelLJII = interfaceC973680bKt.LJII()) != null) {
                    nearbyContainerViewModelLJII.switchFeedStyle(new SwitchFeedStyleEvent(switchFeedStyleEventLIZ.LIZIZ), null);
                }
            }
        };
        this.x = r2;
        C995490bu4.LIZ("nearby_switch_feed_style", r2, this.i);
        InterfaceC992870bpq interfaceC992870bpq4 = new InterfaceC992870bpq() { // from class: X.0bW5
            @Override // X.InterfaceC992870bpq
            public final String getName() {
                return "renderCompleted";
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x0039 A[Catch: all -> 0x004e, TryCatch #0 {all -> 0x004e, blocks: (B:8:0x0015, B:10:0x001d, B:12:0x0025, B:14:0x0030, B:15:0x0033, B:16:0x0039, B:18:0x003d, B:20:0x0041), top: B:25:0x0015 }] */
            @Override // X.InterfaceC992870bpq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onEvent(X.InterfaceC978770bT6 r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "event"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.Object r3 = r6.getParams()
                    boolean r1 = r3 instanceof org.json.JSONObject
                    r0 = 0
                    if (r1 != 0) goto Lf
                    r3 = r0
                Lf:
                    org.json.JSONObject r3 = (org.json.JSONObject) r3
                    if (r3 == 0) goto L64
                    com.bytedance.locallife.aweme.groupon.bizmodule.diamond.components.NearbyC2DiamondComponent r2 = r5.LIZ
                    java.lang.String r0 = "event_params"
                    org.json.JSONObject r1 = r3.optJSONObject(r0)     // Catch: java.lang.Throwable -> L4e
                    if (r1 == 0) goto L39
                    java.lang.String r0 = "render_completed_merged"
                    org.json.JSONArray r1 = r1.optJSONArray(r0)     // Catch: java.lang.Throwable -> L4e
                    if (r1 == 0) goto L39
                    com.ss.android.ugc.aweme.basic.experiment.NearbyMainThreadBusyOpt r0 = com.ss.android.ugc.aweme.basic.experiment.NearbyMainThreadBusyOpt.LIZ     // Catch: java.lang.Throwable -> L4e
                    r0.getClass()     // Catch: java.lang.Throwable -> L4e
                    boolean r0 = com.ss.android.ugc.aweme.basic.experiment.NearbyMainThreadBusyOpt.LIZ()     // Catch: java.lang.Throwable -> L4e
                    if (r0 == 0) goto L39
                    com.bytedance.locallife.aweme.groupon.bizmodule.diamond.components.NearbyC2DiamondComponent.LJIL(r2, r1)     // Catch: java.lang.Throwable -> L4e
                L33:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4e
                    kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L4e
                    goto L61
                L39:
                    com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM r0 = r2.j     // Catch: java.lang.Throwable -> L4e
                    if (r0 == 0) goto L33
                    androidx.lifecycle.MutableLiveData<kotlin.Pair<org.json.JSONObject, java.lang.Integer>> r1 = r0.f7927J     // Catch: java.lang.Throwable -> L4e
                    if (r1 == 0) goto L33
                    r0 = 1
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L4e
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)     // Catch: java.lang.Throwable -> L4e
                    r1.setValue(r0)     // Catch: java.lang.Throwable -> L4e
                    goto L33
                L4e:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.lo.aw.groupon.bi.dia.com7.NearbyC2DiamondComponent$registerHalfScreenSubscriber$renderCompletedEventSubscriber$1"
                    java.lang.String r2 = "oe"
                    java.lang.String r1 = "java/lang/Throwable"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
                    kotlin.Result.m1866constructorimpl(r0)
                L61:
                    kotlin.Result.m1865boximpl(r0)
                L64:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C980620bW5.onEvent(X.0bT6):void");
            }
        };
        C992010boS c992010boS4 = this.w;
        if (c992010boS4 != null) {
            c992010boS4.LIZ(new C992330boy(interfaceC992870bpq4, this.i));
        }
        InterfaceC992870bpq interfaceC992870bpq5 = new InterfaceC992870bpq() { // from class: X.0bT4
            @Override // X.InterfaceC992870bpq
            public final String getName() {
                return "openNearbyDialog";
            }

            @Override // X.InterfaceC992870bpq
            public void onEvent(InterfaceC978770bT6 event) {
                MutableLiveData<Triple<NearbyBottomDialogStruct, JSONObject, String>> mutableLiveData;
                Intrinsics.checkNotNullParameter(event, "event");
                Object params = event.getParams();
                NearbyHalfScreenStruct nearbyHalfScreenStructCopy = null;
                if (!(params instanceof JSONObject)) {
                    params = null;
                }
                JSONObject jSONObject = (JSONObject) params;
                if (jSONObject != null) {
                    NearbyC2DiamondComponent nearbyC2DiamondComponent = this.LIZ;
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("render_completed_params");
                    String strOptString = jSONObject.optString("guide_context");
                    String strOptString2 = jSONObject.optString("diamond_update_info");
                    if (jSONObjectOptJSONObject == null) {
                        return;
                    }
                    try {
                        NearbyBottomDialogStruct nearbyBottomDialogStruct = (NearbyBottomDialogStruct) C021T.LIZ(strOptString, NearbyBottomDialogStruct.class);
                        if (C1000490c28.LIZJ() && nearbyBottomDialogStruct != null) {
                            NearbyHalfScreenStruct halfScreen = nearbyBottomDialogStruct.getHalfScreen();
                            if (halfScreen != null) {
                                nearbyHalfScreenStructCopy = halfScreen.copy(halfScreen.contentUrl, halfScreen.nativeViewType, halfScreen.originHeightPercent, halfScreen.maxHeightPercent, 0, halfScreen.id, halfScreen.requestSource, halfScreen.fixHeight, halfScreen.arrowXOffset, 1, halfScreen.arrowColor, halfScreen.nativeCloseBtn, halfScreen.groupId, halfScreen.nativeCloseStyle, halfScreen.diamondCardHeight, halfScreen.sendViewAppeared, halfScreen.needHighlightFeed, halfScreen.sendBackEvent, halfScreen.halfClosedAction, halfScreen.halfShowedAction, null, halfScreen.bubbleGuideScene, halfScreen.appendCommonParams, halfScreen.forceDragBarStyle, halfScreen.gesturesInfo, halfScreen.paddingTop, halfScreen.windowHeightConfig, halfScreen.trackParams, halfScreen.moduleId, halfScreen.containerType);
                            }
                            nearbyBottomDialogStruct.setHalfScreen(nearbyHalfScreenStructCopy);
                        }
                        NearbyDiamondVM nearbyDiamondVM = nearbyC2DiamondComponent.j;
                        if (nearbyDiamondVM != null && (mutableLiveData = nearbyDiamondVM.F) != null) {
                            mutableLiveData.setValue(new Triple<>(nearbyBottomDialogStruct, jSONObjectOptJSONObject, strOptString2));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.dia.com7.NearbyC2DiamondComponent$registerHalfScreenSubscriber$openNearbyDialogEventSubscriber$1", "oe", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("openNearbyDialog: ");
                        sb.append(e.getMessage());
                        CrashlyticsWrapper.log("NearbyC2Diamond", StringBuilderCache.release(sb));
                    }
                }
            }
        };
        C992010boS c992010boS5 = this.w;
        if (c992010boS5 != null) {
            c992010boS5.LIZ(new C992330boy(interfaceC992870bpq5, this.i));
        }
        InterfaceC992870bpq interfaceC992870bpq6 = new InterfaceC992870bpq() { // from class: X.0bjg
            @Override // X.InterfaceC992870bpq
            public final String getName() {
                return "grouponServiceEntranceSlip";
            }

            @Override // X.InterfaceC992870bpq
            public void onEvent(InterfaceC978770bT6 event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Object params = event.getParams();
                if (!(params instanceof JSONObject)) {
                    params = null;
                }
                JSONObject jSONObject = (JSONObject) params;
                if (jSONObject != null) {
                    boolean zOptBoolean = jSONObject.optBoolean("service_slip", false);
                    C1002490c5M c1002490c5M = NLynxShotHelper.LIZ;
                    NLynxShotHelper.LJIIJJI = zOptBoolean;
                }
            }
        };
        C992010boS c992010boS6 = this.w;
        if (c992010boS6 != null) {
            c992010boS6.LIZ(new C992330boy(interfaceC992870bpq6, this.i));
        }
        InterfaceC992870bpq interfaceC992870bpq7 = new InterfaceC992870bpq() { // from class: X.0bTP
            @Override // X.InterfaceC992870bpq
            public final String getName() {
                return "nearbyHalfLynxRenderParam";
            }

            @Override // X.InterfaceC992870bpq
            public void onEvent(InterfaceC978770bT6 event) {
                NearbyDiamondVM nearbyDiamondVM;
                MutableLiveData<Pair<JSONObject, Integer>> mutableLiveData;
                Intrinsics.checkNotNullParameter(event, "event");
                Object params = event.getParams();
                if ((params instanceof JSONObject) && params != null && (nearbyDiamondVM = this.LIZ.j) != null && (mutableLiveData = nearbyDiamondVM.f7927J) != null) {
                    mutableLiveData.setValue(TuplesKt.to(params, 2));
                }
            }
        };
        C992010boS c992010boS7 = this.w;
        if (c992010boS7 != null) {
            c992010boS7.LIZ(new C992330boy(interfaceC992870bpq7, this.i));
        }
        this.w.LIZ(new C992330boy(new InterfaceC992870bpq() { // from class: X.0bT9
            @Override // X.InterfaceC992870bpq
            public final String getName() {
                return "transformerRenderCompleted";
            }

            @Override // X.InterfaceC992870bpq
            public void onEvent(InterfaceC978770bT6 event) {
                NearbyDiamondVM nearbyDiamondVM;
                MutableLiveData<Pair<JSONObject, Integer>> mutableLiveData;
                Intrinsics.checkNotNullParameter(event, "event");
                Object params = event.getParams();
                if ((params instanceof JSONObject) && params != null && (nearbyDiamondVM = this.LIZ.j) != null && (mutableLiveData = nearbyDiamondVM.L) != null) {
                    mutableLiveData.setValue(TuplesKt.to(params, 1));
                }
            }
        }, this.i));
        if (this.c.isAdded()) {
            NearbyDiamondVM nearbyDiamondVMLIZ = C976240bP1.LIZ(this.c);
            nearbyDiamondVMLIZ.B.observeForever(this.z);
            nearbyDiamondVMLIZ.o.observe(this.d, this.A);
            nearbyDiamondVMLIZ.N.observe(this.d, this.B);
            if (!ABManager.getInstance().getBooleanValue(true, "nearby_undertake_observer_opt_precise", 31744, false) && (interfaceC978810bTAUj = this.b.uj()) != null && (nearbyC2DialogHelperLIZIZ = interfaceC978810bTAUj.LIZIZ()) != null) {
                nearbyC2DialogHelperLIZIZ.LIZJ(this.a, nearbyDiamondVMLIZ);
            }
            C635702Tg.LIZ(nearbyDiamondVMLIZ.P, this.y);
            this.j = nearbyDiamondVMLIZ;
            nearbyDiamondVMLIZ.Yk1(this);
        }
        InterfaceC975600bNz interfaceC975600bNzLJIIIIZZ = this.a.LJIIIIZZ();
        if (interfaceC975600bNzLJIIIIZZ != null) {
            interfaceC975600bNzLJIIIIZZ.LJIIIIZZ(this);
        }
        ((C989600bkZ) this.k.getValue()).LIZ(this.l);
        C1009660cGv.LIZIZ(this);
        C1002590c5W.LIZ(this.i).register(this);
        NearbyOrderManager.LIZIZ();
        NearbyOrderManager.LIZ(this);
        C972830bJW<CardContainerManager> c972830bJW = CardContainerManager.LIZIZ;
        CardContainerManager cardContainerManagerLIZ = C989110bjm.LIZ(this.i);
        if (cardContainerManagerLIZ != null) {
            cardContainerManagerLIZ.LIZ(new InterfaceC989700bkj() { // from class: X.0bis
                @Override // X.InterfaceC989700bkj
                public final void LIZ(String dsl) {
                    Intrinsics.checkNotNullParameter(dsl, "dsl");
                }

                @Override // X.InterfaceC989700bkj
                public final int getSceneId() {
                    return C0GAP.LIZ(this.LIZ.i);
                }

                @Override // X.InterfaceC989700bkj
                public final InterfaceC995530bu8<?> LIZJ(int i) {
                    KeyEvent.Callback callbackHh0 = this.LIZ.Hh0(i);
                    if (callbackHh0 instanceof InterfaceC995530bu8) {
                        return (InterfaceC995530bu8) callbackHh0;
                    }
                    return null;
                }

                @Override // X.InterfaceC989700bkj
                public final void LIZIZ(int i, String initData, String logId) throws JSONException {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(initData, "initData");
                    Intrinsics.checkNotNullParameter(logId, "logId");
                    try {
                        objCreateFailure = new JSONObject(initData);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.dia.com7.NearbyC2DiamondComponent$onViewCreated$1", "ulyvbid", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    JSONObject jSONObject = new JSONObject();
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = jSONObject;
                    }
                    JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                    jSONObject2.put("update_time", System.currentTimeMillis());
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    InterfaceC995530bu8<?> interfaceC995530bu8LIZJ = LIZJ(i);
                    if (interfaceC995530bu8LIZJ != null) {
                        NearbyC2DiamondComponent nearbyC2DiamondComponent = this.LIZ;
                        interfaceC995530bu8LIZJ.LJIIZILJ(new UpdateDataEvent(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                        NearbyC2DiamondComponent.LJJ(nearbyC2DiamondComponent, new C988600bix("update", C997300bwz.LIZIZ(nearbyC2DiamondComponent.i), String.valueOf(System.currentTimeMillis()), C979750bUg.LJIIJ(nearbyC2DiamondComponent.i), "other", "partly_refresh", ProfileManager.VERSION, "0"));
                    }
                }
            });
        }
    }
}
