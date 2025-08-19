package com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond;

import O.O;
import X.AbstractC989350bkA;
import X.AbstractC992250boq;
import X.C01AQ;
import X.C0US1;
import X.C0WTV;
import X.C1001030c30;
import X.C1002590c5W;
import X.C1907590zdC;
import X.C20741315zE;
import X.C405770Foq;
import X.C507760Jox;
import X.C972480bIx;
import X.C972830bJW;
import X.C976390bPG;
import X.C979490bUG;
import X.C979750bUg;
import X.C980840bWR;
import X.C980850bWS;
import X.C985020bdB;
import X.C988940bjV;
import X.C989080bjj;
import X.C989560bkV;
import X.C989600bkZ;
import X.C989720bkl;
import X.C989780bkr;
import X.C989790bks;
import X.C989860bkz;
import X.C989900bl3;
import X.C990610bmC;
import X.C992410bp6;
import X.C992520bpH;
import X.C992550bpK;
import X.C992970bq0;
import X.C992980bq1;
import X.C992990bq2;
import X.C993000bq3;
import X.C993420bqj;
import X.C993430bqk;
import X.C993700brB;
import X.C993850brQ;
import X.C993960brb;
import X.C994360bsF;
import X.C995090btQ;
import X.C996690bw0;
import X.C998980bzh;
import X.C998990bzi;
import X.C999000bzj;
import X.C999310c0E;
import X.C999330c0G;
import X.C999350c0I;
import X.InterfaceC973680bKt;
import X.InterfaceC983800bbD;
import Y.AObjectS161S0100000_23;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basic.mob.NearbyMobCommonManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.AnchorViewProps;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DialogProps;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheData;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.SwitchFeedStyleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.basic.experiment.NearbyHalfFmpOptV2;
import com.ss.android.ugc.aweme.basic.monitor.NearbyFeedFMPManager;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.NearbyCommonDialogContainer;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.BaseGlobalConfig;
import com.ss.android.ugc.aweme.bizmodule.diamond.monitor.DopDiamondTraceHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbySkyLightEnterManager;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.animation.utils.NearbyDiamondAnimationHelper;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.FeedStyleSwitchAnimParams;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait.DiamondUserPortraitViewModel;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.GuideTypeModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public final class NearbySkylightDiamondPresenterV2 extends AbstractC992250boq<C992410bp6> {
    public static final /* synthetic */ int LJJJI = 0;
    public final NearbyHalfDialogManager LIZLLL;
    public final InterfaceC983800bbD LJ;
    public NearbyContainerViewModel LJFF;
    public C989600bkZ LJI;
    public FrameLayout LJII;
    public LinearLayout LJIIIIZZ;
    public final HashMap<String, JsEventSubscriber> LJIIIZ;
    public final SparseArray<BulletContainerView> LJIIJ;
    public final HashSet<Integer> LJIIJJI;
    public C999310c0E LJIIL;
    public DiamondUserPortraitViewModel LJIILIIL;
    public C990610bmC LJIILJJIL;
    public C999350c0I LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public final Map<Integer, Integer> LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public final C995090btQ LJIJJLI;
    public final C980840bWR LJIL;
    public BulletContainerView LJJ;
    public volatile boolean LJJI;
    public C992410bp6 LJJIFFI;
    public final Lazy LJJII;
    public final BaseGlobalConfig LJJIII;
    public final BaseGlobalConfig LJJIIJ;
    public final AObjectS161S0100000_23 LJJIIJZLJL;
    public XReadableMap LJJIIZ;
    public final AObjectS161S0100000_23 LJJIIZI;
    public final AObjectS161S0100000_23 LJJIJ;
    public final AObjectS161S0100000_23 LJJIJIIJI;
    public final AObjectS161S0100000_23 LJJIJIIJIL;
    public final AObjectS161S0100000_23 LJJIJIL;
    public final AObjectS161S0100000_23 LJJIJL;
    public final NearbyPageType LJJIJLIJ;
    public final AObjectS161S0100000_23 LJJIL;
    public int LJJIZ;
    public final SparseIntArray LJJJ;

    public final void LIZLLL() {
        MutableLiveData<Boolean> mutableLiveData;
        C999310c0E c999310c0E;
        MutableLiveData<C1001030c30> mutableLiveData2;
        C999310c0E c999310c0E2 = this.LJIIL;
        if (c999310c0E2 != null && (mutableLiveData = c999310c0E2.n) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE) && (c999310c0E = this.LJIIL) != null && (mutableLiveData2 = c999310c0E.A) != null) {
            mutableLiveData2.getValue();
        }
    }

    public final boolean LJ() {
        BulletContainerView bulletContainerView = this.LJJ;
        if (bulletContainerView != null) {
            LinearLayout linearLayout = null;
            ViewParent parent = bulletContainerView.getParent();
            LinearLayout linearLayout2 = this.LJIIIIZZ;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLynxContainer");
            } else {
                linearLayout = linearLayout2;
            }
            if (Intrinsics.areEqual(parent, linearLayout)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void onLifeEntranceShowEvent() {
        final JSONObject jSONObjectLJIIIZ = LJIIIZ(6);
        BulletContainerView bulletContainerView = this.LJIIJ.get(6);
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(new IEvent(jSONObjectLJIIIZ) { // from class: X.0bps
                public final JSONObject LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "showLifeEntranceGuide";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    this.LIZ = jSONObjectLJIIIZ;
                }
            });
        }
    }

    public final void LJIILIIL() {
        if (C20741315zE.LIZ(NearbyPageType.TAB_NEARBY)) {
            this.LJJIII.LJIIIIZZ.LIZJ.clear();
        }
        LJIIIZ(6).put("show", false);
        C1002590c5W.LIZ(this.LJJIJLIJ).post(new C989780bkr(1));
        EventBusWrapper.post(new C989780bkr(1));
        SparseArray<BulletContainerView> sparseArray = this.LJIIJ;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                if (size == sparseArray.size()) {
                    int iKeyAt = sparseArray.keyAt(i);
                    BulletContainerView bulletContainerViewValueAt = sparseArray.valueAt(i);
                    if (bulletContainerViewValueAt.getParent() != null) {
                        final JSONObject jSONObjectLJIIIZ = LJIIIZ(iKeyAt);
                        jSONObjectLJIIIZ.put("show", false);
                        bulletContainerViewValueAt.onEvent(new IEvent(jSONObjectLJIIIZ) { // from class: X.0bpi
                            public final JSONObject LIZ;

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final String getName() {
                                return "onSkylightShowChanged";
                            }

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final Object getParams() {
                                return this.LIZ;
                            }

                            {
                                this.LIZ = jSONObjectLJIIIZ;
                            }
                        });
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
        }
        LJIJ(false, true);
    }

    @Subscribe
    public final void onDiamondLoadEvent(C993000bq3 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    public final void LJIILLIIL(XReadableMap renderParam) {
        C999310c0E c999310c0E;
        MutableLiveData<Pair<Integer, C994360bsF>> mutableLiveData;
        Intrinsics.checkNotNullParameter(renderParam, "renderParam");
        C994360bsF c994360bsFLJIIL = LJIIL(renderParam, false);
        if (c994360bsFLJIIL != null && (c999310c0E = this.LJIIL) != null && (mutableLiveData = c999310c0E.r) != null) {
            mutableLiveData.setValue(new Pair<>(2, c994360bsFLJIIL));
        }
    }

    @Subscribe
    public final void onNearbyLoadingEvent(C992970bq0 event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", event.LIZ);
        SparseArray<BulletContainerView> sparseArray = this.LJIIJ;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            if (size == sparseArray.size()) {
                sparseArray.keyAt(i);
                sparseArray.valueAt(i).onEvent(new IEvent(jSONObject) { // from class: X.0bpu
                    public final JSONObject LIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "loadingLifeEntranceGuide";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZ;
                    }

                    {
                        this.LIZ = jSONObject;
                    }
                });
            } else {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Subscribe
    public final void onNearbyRefreshEndEvent(C989860bkz event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("from", event.LIZ);
        SparseArray<BulletContainerView> sparseArray = this.LJIIJ;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            if (size == sparseArray.size()) {
                sparseArray.keyAt(i);
                sparseArray.valueAt(i).onEvent(new IEvent(jSONObject) { // from class: X.0bpk
                    public final JSONObject LIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "onYellowDotChanged";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZ;
                    }

                    {
                        this.LIZ = jSONObject;
                    }
                });
            } else {
                throw new ConcurrentModificationException();
            }
        }
    }

    public final JSONObject LJIIIZ(int i) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        try {
            NearbyPageType nearbyPageType = this.LJJIJLIJ;
            Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
            NewNearbyUndertakeManager.Companion.getClass();
            NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageType);
            if (newNearbyUndertakeManagerLIZ == null || (jSONObject = newNearbyUndertakeManagerLIZ.getDrainageParamsToJSON()) == null) {
                jSONObject = new JSONObject();
            }
            jSONObject2.put("guide_inject_params", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.dia.nea3", "gnatpartly", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.log(e.toString());
        }
        jSONObject2.put("show", true);
        LIZJ(jSONObject2);
        jSONObject2.put("common_params", LJI(i));
        jSONObject2.put("common_schema_params", LJIIJ(i));
        return jSONObject2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJIIJ(int r7) {
        /*
            r6 = this;
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LJJIJLIJ
            boolean r0 = X.C989900bl3.LJIILJJIL(r0)
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LJJIJLIJ
            X.0brK r2 = X.C989900bl3.LJIIL(r0)
            if (r2 == 0) goto L2f
            com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager r0 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LJJIJLIJ
            int r1 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LJIIJJI(r0)
            int r0 = r2.LJJI
            if (r1 != r0) goto L2f
            r0 = 1
        L22:
            if (r0 == 0) goto L79
            com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager r0 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r6.LJJIJLIJ
            java.util.HashMap r0 = com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager.LJII(r0)
            if (r0 == 0) goto L79
            goto L31
        L2f:
            r0 = 0
            goto L22
        L31:
            org.json.JSONObject r0 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONObject(r0)     // Catch: java.lang.Throwable -> L5d
            java.util.HashMap r0 = LJIIJJI(r7, r0)     // Catch: java.lang.Throwable -> L5d
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L5d
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L5d
        L41:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L5d
            if (r0 == 0) goto L79
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L5d
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L5d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L5d
            r5.put(r1, r0)     // Catch: java.lang.Throwable -> L5d
            goto L41
        L5d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bi.fu.sky.dia.nea3"
            java.lang.String r2 = "gnatscpar"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "getNativeMobParamFormJson error. "
            java.lang.String r0 = r4.getMessage()
            java.lang.String r2 = O.O.C(r1, r0)
            r1 = 4
            java.lang.String r0 = "NearbySkylightDiamondV2"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
        L79:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2.LJIIJ(int):org.json.JSONObject");
    }

    public final void LJIJI(final boolean z) {
        int i = this.LJJIZ + 1;
        this.LJJIZ = i;
        if (i >= 2) {
            this.LJIJI = false;
        }
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        FrameLayout frameLayout = null;
        if (!C20741315zE.LIZ(nearbyPageType) && (z || this.LJIIZILJ)) {
            FrameLayout frameLayout2 = this.LJII;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                frameLayout2 = null;
            }
            TimonTransmit.android_view_View_postDelayed(frameLayout2, new Runnable() { // from class: X.0bot
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    boolean z2;
                    NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = this.a;
                    SparseArray<BulletContainerView> sparseArray = nearbySkylightDiamondPresenterV2.LJIIJ;
                    boolean z3 = z;
                    int size = sparseArray.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (size == sparseArray.size()) {
                            int iKeyAt = sparseArray.keyAt(i2);
                            BulletContainerView bulletContainerViewValueAt = sparseArray.valueAt(i2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("mobLynxView: parent == null is ");
                            if (bulletContainerViewValueAt.getParent() == null) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            sb.append(z2);
                            sb.append(" key = ");
                            sb.append(iKeyAt);
                            StringBuilderCache.release(sb);
                            if (bulletContainerViewValueAt.getParent() != null && (z3 || !nearbySkylightDiamondPresenterV2.LJIIJJI.contains(Integer.valueOf(iKeyAt)))) {
                                final JSONObject jSONObjectLJIIIZ = nearbySkylightDiamondPresenterV2.LJIIIZ(iKeyAt);
                                bulletContainerViewValueAt.onEvent(new IEvent(jSONObjectLJIIIZ) { // from class: X.0bpn
                                    public final JSONObject LIZ;

                                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                    public final String getName() {
                                        return "onSkylightShowChanged";
                                    }

                                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                                    public final Object getParams() {
                                        return this.LIZ;
                                    }

                                    {
                                        this.LIZ = jSONObjectLJIIIZ;
                                    }
                                });
                            }
                        } else {
                            throw new ConcurrentModificationException();
                        }
                    }
                    this.a.LJIIJJI.clear();
                    NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV22 = this.a;
                    SparseArray<BulletContainerView> sparseArray2 = nearbySkylightDiamondPresenterV22.LJIIJ;
                    int size2 = sparseArray2.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        if (size2 == sparseArray2.size()) {
                            int iKeyAt2 = sparseArray2.keyAt(i3);
                            if (sparseArray2.valueAt(i3).getParent() != null) {
                                nearbySkylightDiamondPresenterV22.LJIIJJI.add(Integer.valueOf(iKeyAt2));
                            }
                        } else {
                            throw new ConcurrentModificationException();
                        }
                    }
                }
            }, 300L);
        }
        FrameLayout frameLayout3 = this.LJII;
        if (frameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
        } else {
            frameLayout = frameLayout3;
        }
        TimonTransmit.android_view_View_postDelayed(frameLayout, new Runnable() { // from class: X.0bpZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.LJIIIZ(6).put("show", true);
                this.a.LJIJ(true, false);
            }
        }, 300L);
        C1002590c5W.LIZ(this.LJJIJLIJ).post(new C989790bks(1));
        C979490bUG.LIZ(new C405770Foq(true), nearbyPageType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDiamondUpdateEvent(C988940bjV event) {
        BulletContainerView bulletContainerView;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZJ.isFull() && event.LIZLLL == C979750bUg.LJI(NearbyPageType.TAB_NEARBY)) {
            double d = event.LIZ;
            int i = event.LIZIZ;
            C992410bp6 c992410bp6 = (C992410bp6) this.LIZ;
            if (c992410bp6 != null && c992410bp6.LJII != null && (bulletContainerView = this.LJIIJ.get(i)) != null) {
                bulletContainerView.getLayoutParams().height = this.LJJJ.get(i) + UnitUtils.dp2px(d);
                bulletContainerView.requestLayout();
                this.LJIJ.put(Integer.valueOf(i), Integer.valueOf(UnitUtils.dp2px(d)));
            }
        }
    }

    @Subscribe
    public final void onEnterHomePageFresh(C992990bq2 event) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        SparseArray<BulletContainerView> sparseArray = this.LJIIJ;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                if (size == sparseArray.size()) {
                    sparseArray.keyAt(i);
                    BulletContainerView bulletContainerViewValueAt = sparseArray.valueAt(i);
                    if (bulletContainerViewValueAt.getParent() != null) {
                        final JSONObject jSONObject = new JSONObject();
                        try {
                            C972830bJW<NearbyMobCommonManager> c972830bJW = NearbyMobCommonManager.LJI;
                            NearbyMobCommonManager nearbyMobCommonManagerLIZ = C985020bdB.LIZ(NearbyPageType.TAB_NEARBY);
                            if (nearbyMobCommonManagerLIZ == null || (str = nearbyMobCommonManagerLIZ.LJFF) == null) {
                                str = "";
                            }
                            jSONObject.put("enter_homepage_fresh_id", str);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.dia.nea3", "onEnterHomePageFresh", "org/json/JSONException", ProfileManager.VERSION);
                            CrashlyticsWrapper.log(e.toString());
                        }
                        bulletContainerViewValueAt.onEvent(new IEvent(jSONObject) { // from class: X.0bpj
                            public final JSONObject LIZ;

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final String getName() {
                                return "triggerEnterHomepageFresh";
                            }

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final Object getParams() {
                                return this.LIZ;
                            }

                            {
                                this.LIZ = jSONObject;
                            }
                        });
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onLiveEndEvent(C0US1 event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        SparseArray<BulletContainerView> sparseArray = this.LJIIJ;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                if (size == sparseArray.size()) {
                    int iKeyAt = sparseArray.keyAt(i);
                    BulletContainerView bulletContainerViewValueAt = sparseArray.valueAt(i);
                    if (iKeyAt == 17) {
                        final JSONObject jSONObjectLJIIIZ = LJIIIZ(iKeyAt);
                        jSONObjectLJIIIZ.put("room_id", String.valueOf(event.LIZ));
                        bulletContainerViewValueAt.onEvent(new IEvent(jSONObjectLJIIIZ) { // from class: X.0bpt
                            public final Object LIZ;

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final String getName() {
                                return "LiveEndEvent";
                            }

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final Object getParams() {
                                return this.LIZ;
                            }

                            {
                                this.LIZ = jSONObjectLJIIIZ;
                            }
                        });
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
        }
    }

    public final void LIZJ(JSONObject jSONObject) throws JSONException {
        WeakReference<NearbySkyLightEnterManager> weakReference;
        NearbySkyLightEnterManager nearbySkyLightEnterManager;
        HashMap<String, String> mapLIZIZ;
        C999330c0G.LIZ.getClass();
        if (C999330c0G.LJIIIZ && (weakReference = C999330c0G.LJIIJ) != null && (nearbySkyLightEnterManager = weakReference.get()) != null && (mapLIZIZ = nearbySkyLightEnterManager.LIZIZ()) != null) {
            for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        if (C989900bl3.LJIILJJIL(this.LJJIJLIJ)) {
            Iterator<C993850brQ> it = C989900bl3.LIZJ(this.LJJIJLIJ).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C993850brQ next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C993850brQ c993850brQ = next;
                jSONObject.put(c993850brQ.LIZ, c993850brQ.LIZIZ);
            }
            Iterator it2 = C989900bl3.LIZIZ(this.LJJIJLIJ).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next2 = it2.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                C993850brQ c993850brQ2 = (C993850brQ) next2;
                jSONObject.put(c993850brQ2.LIZ, c993850brQ2.LIZIZ);
            }
        }
    }

    public final View LJFF(GuideTypeModel guideTypeModel) {
        C980850bWS c980850bWS;
        Integer numLIZIZ;
        MutableLiveData<NearbySettingResponse> mutableLiveData;
        NearbySettingResponse value;
        C980850bWS c980850bWS2;
        MutableLiveData<NearbySettingResponse> mutableLiveData2;
        NearbySettingResponse value2;
        Intrinsics.checkNotNullParameter(guideTypeModel, "guideTypeModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGuideTargetViewR ");
        C999310c0E c999310c0E = this.LJIIL;
        if (c999310c0E != null && (mutableLiveData2 = c999310c0E.f) != null && (value2 = mutableLiveData2.getValue()) != null) {
            c980850bWS = value2.diamondControlInfo;
        } else {
            c980850bWS = null;
        }
        sb.append(GsonUtil.toJson(c980850bWS));
        StringBuilderCache.release(sb);
        C999310c0E c999310c0E2 = this.LJIIL;
        if (c999310c0E2 != null && (mutableLiveData = c999310c0E2.f) != null && (value = mutableLiveData.getValue()) != null && (c980850bWS2 = value.diamondControlInfo) != null) {
            numLIZIZ = c980850bWS2.LIZIZ();
            if (numLIZIZ != null && numLIZIZ.intValue() == 0) {
                return null;
            }
        } else {
            numLIZIZ = null;
        }
        if (guideTypeModel.getGuideType() == 5) {
            return this.LJIIJ.get(6);
        }
        if (numLIZIZ == null || numLIZIZ.intValue() == 0 || numLIZIZ.intValue() == 2) {
            return null;
        }
        if (numLIZIZ.intValue() == 1) {
            return this.LJIIJ.get(6);
        }
        if (numLIZIZ.intValue() != 4) {
            return null;
        }
        return this.LJJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJI(int r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.NearbySkylightDiamondPresenterV2.LJI(int):org.json.JSONObject");
    }

    public final void LJIILL(C992410bp6 model) {
        int i;
        GuideTypeModel guideTypeModelNearbySecondGuide;
        String lynxUrl;
        Object objFirstOrNull;
        UrlModel urlModel;
        List<String> urlList;
        C989560bkV c989560bkVLIZJ;
        MutableLiveData mutableLiveData;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(model, "model");
        this.LJJIFFI = model;
        GuideTypeModel guideTypeModelNearbyFirstGuide = null;
        if (!this.LJIILLIIL) {
            this.LJIILLIIL = true;
            Fragment fragment = model.LJ;
            if (fragment != null && fragment.isAdded()) {
                C999310c0E c999310c0ELIZ = C992520bpH.LIZ(fragment);
                c999310c0ELIZ.u1.observe(model.LIZ, this.LJJIIJZLJL);
                c999310c0ELIZ.k.observe(model.LIZ, this.LJJIL);
                c999310c0ELIZ.o.observe(model.LIZ, this.LJJIIZI);
                c999310c0ELIZ.u.observe(model.LIZ, this.LJJIJ);
                c999310c0ELIZ.v.observe(model.LIZ, this.LJJIJIIJI);
                c999310c0ELIZ.A.observe(model.LIZ, this.LJJIJIIJIL);
                c999310c0ELIZ.n.observe(model.LIZ, this.LJJIJIL);
                c999310c0ELIZ.w.observe(model.LIZ, this.LJJIJL);
                this.LJIIL = c999310c0ELIZ;
                this.LJIILJJIL = (C990610bmC) ViewModelProviders.of(fragment).get(C990610bmC.class);
                this.LJIILL = (C999350c0I) ViewModelProviders.of(fragment).get(C999350c0I.class);
            }
            Fragment fragment2 = model.LJ;
            if (fragment2 != null && (activity = fragment2.getActivity()) != null) {
                this.LJIILIIL = C992980bq1.LIZ(activity);
            }
            C990610bmC c990610bmC = this.LJIILJJIL;
            if (c990610bmC != null && (mutableLiveData = c990610bmC.e) != null) {
                mutableLiveData.observe(model.LIZ, new C507760Jox(new ALambdaS907S0100000_23(this, 291)));
            }
            EventBusWrapper.register(this);
            LJIIZILJ("onNearbyFeedParamsUpdate", new AbstractC989350bkA(this) { // from class: X.0bz5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    MutableLiveData<C998620bz7> mutableLiveData2;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    XReadableMap params = jsEvent.getParams();
                    if (params != null) {
                        String string = params.getString("nearby_scope_list");
                        boolean z = params.getBoolean("force_refresh");
                        C999310c0E c999310c0E = this.a.LJIIL;
                        if (c999310c0E != null && (mutableLiveData2 = c999310c0E.C1) != null) {
                            mutableLiveData2.setValue(new C998620bz7(string, z));
                        }
                    }
                }
            });
            LJIIZILJ("onCapsuleTextUpdate", new AbstractC989350bkA(this) { // from class: X.0bz6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    MutableLiveData<C998630bz8> mutableLiveData2;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    XReadableMap params = jsEvent.getParams();
                    if (params != null) {
                        String string = params.getString("tag_capsule_text");
                        boolean z = params.getBoolean("enable_reset");
                        C999310c0E c999310c0E = this.a.LJIIL;
                        if (c999310c0E != null && (mutableLiveData2 = c999310c0E.y1) != null) {
                            mutableLiveData2.setValue(new C998630bz8(string, z));
                        }
                    }
                }
            });
            LJIIZILJ("diamondUpdateHeight", new AbstractC989350bkA(this) { // from class: X.0bov
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    XReadableMap params = jsEvent.getParams();
                    if (params != null) {
                        double dOptDouble = XCollectionsKt.optDouble(params, "height", 0.0d);
                        int iOptInt = XCollectionsKt.optInt(params, "type", 0);
                        int iOptInt2 = XCollectionsKt.optInt(params, "nearby_request_mode", -1);
                        int iOptInt3 = XCollectionsKt.optInt(params, "page_type", -1);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onReceiveJsEvent: diamondUpdateEvent, height=");
                        sb.append(dOptDouble);
                        sb.append(", type=");
                        sb.append(iOptInt);
                        CrashlyticsWrapper.log("FullscreenEvent", StringBuilderCache.release(sb));
                        this.a.onDiamondUpdateEvent(new C988940bjV(dOptDouble, iOptInt, C992510bpG.LIZ(iOptInt2), iOptInt3));
                    }
                }
            });
            LJIIZILJ("showPopView", new AbstractC989350bkA(this) { // from class: X.0bjG
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    XReadableMap params;
                    String string;
                    Integer numValueOf;
                    Integer numValueOf2;
                    Integer numValueOf3;
                    String string2;
                    Integer numValueOf4;
                    String strOptString;
                    MutableLiveData<C984020bbZ> mutableLiveData2;
                    MutableLiveData<C1001030c30> mutableLiveData3;
                    C1001030c30 value;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    C999310c0E c999310c0E = this.a.LJIIL;
                    if ((c999310c0E == null || (mutableLiveData3 = c999310c0E.A) == null || (value = mutableLiveData3.getValue()) == null || value.LIZ()) && (params = jsEvent.getParams()) != null) {
                        int i2 = params.getInt("card_type");
                        String string3 = params.getString("show_name");
                        XReadableMap map = params.getMap("pop_props");
                        Map<String, Object> map2 = null;
                        int iOptInt = XCollectionsKt.optInt(params, "bubble_type", 0);
                        String strOptString2 = XCollectionsKt.optString(params, "anchor_view_name", "");
                        if (map != null) {
                            string = map.getString("message");
                            numValueOf = Integer.valueOf(XCollectionsKt.optInt(map, "rectangle_offsetX_new", 0));
                            numValueOf2 = Integer.valueOf(map.getInt("rectangle_offsetY"));
                            numValueOf3 = Integer.valueOf(map.getInt("arrow_offsetX"));
                            string2 = map.getString("bg_color");
                            numValueOf4 = Integer.valueOf(map.getInt("duration"));
                            strOptString = XCollectionsKt.optString(map, "icon", "");
                        } else {
                            string = null;
                            numValueOf = null;
                            numValueOf2 = null;
                            numValueOf3 = null;
                            string2 = null;
                            numValueOf4 = null;
                            strOptString = null;
                        }
                        XReadableMap params2 = jsEvent.getParams();
                        if (params2 != null) {
                            map2 = params2.toMap();
                        }
                        C994410bsK c994410bsK = new C994410bsK(string, numValueOf, numValueOf2, numValueOf3, string2, numValueOf4, strOptString, strOptString2, Integer.valueOf(iOptInt), FormatExtensionKtKt.toJSONString(map2));
                        C999310c0E c999310c0E2 = this.a.LJIIL;
                        if (c999310c0E2 != null && (mutableLiveData2 = c999310c0E2.f7929m) != null) {
                            mutableLiveData2.setValue(new C984020bbZ(i2, string3, c994410bsK));
                        }
                    }
                }
            });
            LJIIZILJ("sendSkylightStayTime", new AbstractC989350bkA(this) { // from class: X.0bpA
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    XReadableMap params = jsEvent.getParams();
                    if (params != null) {
                        C993700brB.LIZ(params.getString("module_name"));
                    }
                }
            });
            LJIIZILJ("skylightStayTimeTrack", new AbstractC989350bkA(this) { // from class: X.0bp7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    XReadableMap xReadableMapOptMap;
                    Map<String, Object> objectMap;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    XReadableMap params = jsEvent.getParams();
                    if (params != null && (xReadableMapOptMap = XCollectionsKt.optMap(params, "event_params", null)) != null && (objectMap = XCollectionsKt.toObjectMap(xReadableMapOptMap)) != null) {
                        boolean z = C993700brB.LIZJ;
                        C993700brB.LJIIIIZZ.putAll(objectMap);
                    }
                }
            });
            LJIIZILJ("renderCompleted", new AbstractC989350bkA(this) { // from class: X.0bou
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    C994360bsF c994360bsFLJIIL;
                    MutableLiveData<Pair<Integer, C994360bsF>> mutableLiveData2;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    XReadableMap params = jsEvent.getParams();
                    if (params == null || (c994360bsFLJIIL = this.a.LJIIL(params, true)) == null) {
                        return;
                    }
                    C999310c0E c999310c0E = this.a.LJIIL;
                    if (c999310c0E != null && (mutableLiveData2 = c999310c0E.r) != null) {
                        mutableLiveData2.setValue(new Pair<>(1, c994360bsFLJIIL));
                    }
                    C1002590c5W.LIZ(NearbyPageType.TAB_NEARBY).post(new C318830CVa(c994360bsFLJIIL.LIZ));
                }
            });
            LJIIZILJ("openNearbyDialog", new AbstractC989350bkA(this) { // from class: X.0bjH
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    XReadableMap params = jsEvent.getParams();
                    if (params != null) {
                        XReadableMap map = params.getMap("render_completed_params");
                        params.getString("guide_context");
                        params.getString("diamond_update_info");
                        if (map == null) {
                            return;
                        }
                        try {
                            this.a.LIZLLL();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.dia.ope167", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("openNearbyDialog: ");
                            sb.append(e.getMessage());
                            CrashlyticsWrapper.log("FullscreenEvent", StringBuilderCache.release(sb));
                        }
                    }
                }
            });
            LJIIZILJ("sendLifeServiceIconLayoutInfo", new AbstractC989350bkA(this) { // from class: X.0bp0
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    ArrayList arrayList;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    XReadableMap params = jsEvent.getParams();
                    if (params != null) {
                        XReadableArray xReadableArrayOptArray = XCollectionsKt.optArray(params, "icon_coordinates", null);
                        int iOptInt = XCollectionsKt.optInt(params, "card_type", 0);
                        if (xReadableArrayOptArray == null) {
                            return;
                        }
                        try {
                            arrayList = new ArrayList();
                            int size = xReadableArrayOptArray.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                XReadableMap map = xReadableArrayOptArray.getMap(i2);
                                Map<Integer, List<C01IL>> map2 = NearbyDiamondAnimationHelper.LIZ;
                                arrayList.add(i2, C992370bp2.LIZ(map));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.dia.dia33", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onReceiveJsEvent: sendLifeServiceIconLayoutInfo, e=");
                            sb.append(e);
                            CrashlyticsWrapper.log("FullscreenEvent", StringBuilderCache.release(sb));
                            arrayList = new ArrayList();
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("(For AnimationComponent Debug) onReceiveJsEvent: sendLifeServiceIconLayoutInfo, iconCoordinates=");
                        sb2.append(arrayList);
                        CrashlyticsWrapper.log("FullscreenEvent", StringBuilderCache.release(sb2));
                        Map<Integer, List<C01IL>> map3 = NearbyDiamondAnimationHelper.LIZ;
                        NearbyPageType pageType = NearbyPageType.TAB_NEARBY;
                        Intrinsics.checkNotNullParameter(pageType, "pageType");
                        if (NearbyDiamondAnimationHelper.LIZIZ.LIZ(pageType, true) != null) {
                            NearbyDiamondAnimationHelper.LIZ.put(Integer.valueOf(iOptInt), arrayList);
                        }
                    }
                }
            });
            LJIIZILJ("nearbyHalfLynxRenderParam", new AbstractC989350bkA(this) { // from class: X.0bow
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    XReadableMap params;
                    Boolean boolValueOf;
                    MutableLiveData<C1001030c30> mutableLiveData2;
                    C1001030c30 value;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    if (Intrinsics.areEqual(jsEvent.getEventName(), "nearbyHalfLynxRenderParam") && (params = jsEvent.getParams()) != null) {
                        C999310c0E c999310c0E = this.a.LJIIL;
                        if (c999310c0E != null && (mutableLiveData2 = c999310c0E.A) != null && (value = mutableLiveData2.getValue()) != null) {
                            boolValueOf = Boolean.valueOf(value.LIZIZ());
                        } else {
                            boolValueOf = null;
                        }
                        if (C547560LSt.LIZLLL(boolValueOf, false)) {
                            this.a.LJIILLIIL(params);
                            this.a.LJJIIZ = null;
                        } else {
                            this.a.LJJIIZ = params;
                        }
                    }
                }
            });
            LJIIZILJ("onDiamondUserOperation", new AbstractC989350bkA(this) { // from class: X.1IJT
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    Object next;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    C1IJV c1ijv = new C1IJV();
                    XReadableMap params = jsEvent.getParams();
                    if (params != null) {
                        String string = params.getString("operation_type");
                        Intrinsics.checkNotNullParameter(string, "<set-?>");
                        c1ijv.LIZ = string;
                        c1ijv.LIZJ = (long) params.getDouble("operation_time");
                        String string2 = params.getString("entrance_name");
                        Intrinsics.checkNotNullParameter(string2, "<set-?>");
                        c1ijv.LJI = string2;
                        String string3 = params.getString("show_name");
                        Intrinsics.checkNotNullParameter(string3, "<set-?>");
                        c1ijv.LJIIIIZZ = string3;
                        String string4 = params.getString("module_name");
                        Intrinsics.checkNotNullParameter(string4, "<set-?>");
                        c1ijv.LJ = string4;
                    }
                    DiamondUserPortraitViewModel diamondUserPortraitViewModel = this.a.LJIILIIL;
                    if (diamondUserPortraitViewModel != null) {
                        C1IJV c1ijv2 = diamondUserPortraitViewModel.l;
                        if (c1ijv2 == null) {
                            C1IJV c1ijv3 = new C1IJV();
                            String str = c1ijv.LIZ;
                            Intrinsics.checkNotNullParameter(str, "<set-?>");
                            c1ijv3.LIZ = str;
                            String str2 = c1ijv.LJI;
                            Intrinsics.checkNotNullParameter(str2, "<set-?>");
                            c1ijv3.LJI = str2;
                            String str3 = c1ijv.LJIIIIZZ;
                            Intrinsics.checkNotNullParameter(str3, "<set-?>");
                            c1ijv3.LJIIIIZZ = str3;
                            long j = c1ijv.LIZJ;
                            c1ijv3.LIZLLL = j - diamondUserPortraitViewModel.b;
                            c1ijv3.LIZJ = j;
                            String str4 = c1ijv.LJ;
                            Intrinsics.checkNotNullParameter(str4, "<set-?>");
                            c1ijv3.LJ = str4;
                            c1ijv3.LJFF = "";
                            c1ijv3.LIZIZ = "";
                            c1ijv3.LJII = "";
                            c1ijv3.LJIIIZ = "";
                            diamondUserPortraitViewModel.l = c1ijv3;
                        } else {
                            String str5 = c1ijv2.LIZ;
                            Intrinsics.checkNotNullParameter(str5, "<set-?>");
                            c1ijv2.LIZIZ = str5;
                            String str6 = c1ijv2.LJI;
                            Intrinsics.checkNotNullParameter(str6, "<set-?>");
                            c1ijv2.LJII = str6;
                            String str7 = c1ijv2.LJIIIIZZ;
                            Intrinsics.checkNotNullParameter(str7, "<set-?>");
                            c1ijv2.LJIIIZ = str7;
                            String str8 = c1ijv2.LJ;
                            Intrinsics.checkNotNullParameter(str8, "<set-?>");
                            c1ijv2.LJFF = str8;
                            String str9 = c1ijv.LIZ;
                            Intrinsics.checkNotNullParameter(str9, "<set-?>");
                            c1ijv2.LIZ = str9;
                            String str10 = c1ijv.LJI;
                            Intrinsics.checkNotNullParameter(str10, "<set-?>");
                            c1ijv2.LJI = str10;
                            String str11 = c1ijv.LJIIIIZZ;
                            Intrinsics.checkNotNullParameter(str11, "<set-?>");
                            c1ijv2.LJIIIIZZ = str11;
                            String str12 = c1ijv.LJ;
                            Intrinsics.checkNotNullParameter(str12, "<set-?>");
                            c1ijv2.LJ = str12;
                            long j2 = c1ijv.LIZJ;
                            c1ijv2.LIZLLL = j2 - c1ijv2.LIZJ;
                            c1ijv2.LIZJ = j2;
                        }
                        C1IJV c1ijv4 = diamondUserPortraitViewModel.l;
                        HashMap map = new HashMap();
                        if (c1ijv4 != null) {
                            map.put("operation_type", c1ijv4.LIZ);
                            map.put("operation_interval", String.valueOf(c1ijv4.LIZLLL));
                            map.put("entrance_name", c1ijv4.LJI);
                            map.put("show_name", c1ijv4.LJIIIIZZ);
                            map.put("module_name", c1ijv4.LJ);
                            map.put("last_operation_type", c1ijv4.LIZIZ);
                            map.put("last_entrance_name", c1ijv4.LJII);
                            map.put("last_show_name", c1ijv4.LJIIIZ);
                            map.put("last_module_name", c1ijv4.LJFF);
                        }
                        C1002310c54.LIZJ("diamond_user_operation", map);
                        C1IJW c1ijwAl1 = diamondUserPortraitViewModel.al1();
                        if (c1ijwAl1 != null) {
                            if (Intrinsics.areEqual(c1ijv.LIZ, "click") && c1ijwAl1.LIZJ <= 0) {
                                c1ijwAl1.LIZIZ = c1ijv.LIZJ - diamondUserPortraitViewModel.a;
                            }
                            c1ijwAl1.LIZJ += Intrinsics.areEqual(c1ijv.LIZ, "click") ? 1L : 0L;
                            long j3 = c1ijwAl1.LIZLLL + (Intrinsics.areEqual(c1ijv.LIZ, "scroll") ? 1L : 0L);
                            c1ijwAl1.LIZLLL = j3;
                            c1ijwAl1.LJII = c1ijwAl1.LIZJ + j3;
                            long j4 = c1ijwAl1.LJ;
                            if (Intrinsics.areEqual(c1ijv.LIZ, "click") || Intrinsics.areEqual(c1ijv.LIZ, "scroll")) {
                                long jCurrentTimeMillis = System.currentTimeMillis() - j4;
                                c1ijwAl1.LJ = System.currentTimeMillis();
                                c1ijwAl1.LJFF = (jCurrentTimeMillis / 86400000) + 1;
                            }
                        }
                        List<C1IJY> listZk1 = diamondUserPortraitViewModel.Zk1();
                        if (listZk1 != null) {
                            Iterator<T> it = listZk1.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (TextUtils.equals(((C1IJY) next).LIZIZ, c1ijv.LJI)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C1IJY c1ijy = (C1IJY) next;
                            if (c1ijy != null) {
                                if (System.currentTimeMillis() - c1ijy.LIZ > ((C1IJX) diamondUserPortraitViewModel.e.getValue()).LIZ().getOperationIntervalThresh() * 86400000) {
                                    c1ijy.LIZJ = 1;
                                    c1ijy.LIZ = c1ijv.LIZJ;
                                    Intrinsics.checkNotNullParameter(c1ijv.LJIIIIZZ, "<set-?>");
                                    String str13 = c1ijv.LJI;
                                    Intrinsics.checkNotNullParameter(str13, "<set-?>");
                                    c1ijy.LIZIZ = str13;
                                    Intrinsics.checkNotNullParameter(c1ijv.LJ, "<set-?>");
                                    return;
                                }
                                c1ijy.LIZJ++;
                                return;
                            }
                        }
                        List<C1IJY> listZk12 = diamondUserPortraitViewModel.Zk1();
                        if (listZk12 == null) {
                            return;
                        }
                        C1IJY c1ijy2 = new C1IJY();
                        Intrinsics.checkNotNullParameter(c1ijv.LIZ, "<set-?>");
                        c1ijy2.LIZ = c1ijv.LIZJ;
                        String str14 = c1ijv.LJI;
                        Intrinsics.checkNotNullParameter(str14, "<set-?>");
                        c1ijy2.LIZIZ = str14;
                        Intrinsics.checkNotNullParameter(c1ijv.LJIIIIZZ, "<set-?>");
                        Intrinsics.checkNotNullParameter(c1ijv.LJ, "<set-?>");
                        c1ijy2.LIZJ = 1;
                        listZk12.add(c1ijy2);
                    }
                }
            });
            LJIIZILJ("nearby_feed_style_switch_anim_event", new AbstractC989350bkA(this) { // from class: X.0bzN
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    FeedStyleSwitchAnimParams c999660c0n;
                    FeedStyleSwitchAnimParams c999770c0y;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    C990610bmC c990610bmC2 = this.a.LJIILJJIL;
                    if (c990610bmC2 != null) {
                        XReadableMap params = jsEvent.getParams();
                        FeedStyleSwitchAnimParams feedStyleSwitchAnimParams = null;
                        if (params != null) {
                            try {
                                String upperCase = params.getString("anim_action").toUpperCase();
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                final FeedStyleSwitchAnimParams.Action actionValueOf = FeedStyleSwitchAnimParams.Action.valueOf(upperCase);
                                final int i2 = params.getInt("card_type");
                                final int i3 = params.getInt("nearby_request_mode");
                                final String string = params.getString("view_name");
                                int i4 = C999450c0S.LIZ[actionValueOf.ordinal()];
                                if (i4 != 1) {
                                    if (i4 != 2) {
                                        if (i4 != 3) {
                                            if (i4 != 4) {
                                                if (i4 == 5) {
                                                    c999770c0y = new FeedStyleSwitchAnimParams(actionValueOf, i2, i3, string) { // from class: X.0c0x
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(actionValueOf, i2, i3, string);
                                                            Intrinsics.checkNotNullParameter(actionValueOf, "animAction");
                                                            Intrinsics.checkNotNullParameter(string, "viewName");
                                                        }
                                                    };
                                                } else {
                                                    throw new NoWhenBranchMatchedException();
                                                }
                                            } else {
                                                XReadableMap map = params.getMap(MiPushMessage.KEY_EXTRA);
                                                if (map != null) {
                                                    c999660c0n = new C999710c0s(actionValueOf, i2, i3, string, map.getInt("alpha_duration"));
                                                    feedStyleSwitchAnimParams = c999660c0n;
                                                }
                                            }
                                        } else {
                                            c999770c0y = new C999770c0y(actionValueOf, i2, i3, string);
                                        }
                                        feedStyleSwitchAnimParams = c999770c0y;
                                    } else {
                                        XReadableMap map2 = params.getMap(MiPushMessage.KEY_EXTRA);
                                        if (map2 != null) {
                                            c999660c0n = new C999630c0k(actionValueOf, i2, i3, string, map2.getInt("offset_x"), map2.getInt("offset_y"), map2.getInt("hide_mask_alpha_duration"));
                                            feedStyleSwitchAnimParams = c999660c0n;
                                        }
                                    }
                                } else {
                                    XReadableMap map3 = params.getMap(MiPushMessage.KEY_EXTRA);
                                    if (map3 != null) {
                                        c999660c0n = new C999660c0n(actionValueOf, i2, i3, string, map3.getInt("highlight_radius"), map3.getInt("alpha_duration"));
                                        feedStyleSwitchAnimParams = c999660c0n;
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.dia.tri4", "gen1festyswani1p", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        c990610bmC2.f.setValue(feedStyleSwitchAnimParams);
                    }
                }
            });
            LJIIZILJ("nearby_switch_feed_style", new AbstractC989350bkA(this) { // from class: X.0bmD
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    SwitchFeedStyleEvent event = C988830bjK.LIZ(jsEvent.getParams());
                    C990610bmC c990610bmC2 = this.a.LJIILJJIL;
                    if (c990610bmC2 != null) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        C988020bi1 c988020bi1 = c990610bmC2.a;
                        if (c988020bi1 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("guideManager");
                            c988020bi1 = null;
                        }
                        c988020bi1.LIZ(NearbyFeedStyle.FULL);
                    }
                    C999350c0I c999350c0I = this.a.LJIILL;
                    if (c999350c0I != null) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        c999350c0I.g.setValue(event);
                    }
                }
            });
            LJIIZILJ("nearby_feed_style_switch_did_mount", new AbstractC989350bkA(this) { // from class: X.0bp3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    C994200brz c994200brz;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    XReadableMap params = jsEvent.getParams();
                    NearbyContainerViewModel nearbyContainerViewModel = null;
                    if (params == null) {
                        c994200brz = null;
                    } else {
                        c994200brz = new C994200brz(params.getInt("card_type"), params.getInt("nearby_request_mode"), params.getString("view_name"));
                    }
                    NearbyContainerViewModel nearbyContainerViewModel2 = this.a.LJFF;
                    if (nearbyContainerViewModel2 != null) {
                        nearbyContainerViewModel = nearbyContainerViewModel2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("nearbyContainerVM");
                    }
                    nearbyContainerViewModel.sendFullSwitchDidMountEvent(c994200brz);
                }
            });
            LJIIZILJ("nearbyMoveBannerShow", new AbstractC989350bkA(this) { // from class: X.0box
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "presenter");
                }

                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    String strOptString;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    this.a.LJJI = true;
                    XReadableMap params = jsEvent.getParams();
                    int i2 = 2;
                    if (params != null && (strOptString = XCollectionsKt.optString(params, "remind_type", "")) != null && strOptString.length() != 0) {
                        i2 = 6;
                    }
                    this.a.getClass();
                    NearbySkylightDiamondPresenterV2.LJIILJJIL(i2, null, true);
                    C1002590c5W.LIZ(NearbyPageType.TAB_NEARBY).post(new C318830CVa("offline_move_banner"));
                }
            });
        }
        SparseArray<BulletContainerView> sparseArray = this.LJIIJ;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (size == sparseArray.size()) {
                sparseArray.keyAt(i2);
                BulletContainerView bulletContainerViewValueAt = sparseArray.valueAt(i2);
                if ((bulletContainerViewValueAt instanceof C996690bw0) && bulletContainerViewValueAt != null) {
                    ViewExtensionsKt.LJIIIZ(bulletContainerViewValueAt);
                }
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (!this.LJJI || !LJ()) {
            LinearLayout linearLayout = this.LJIIIIZZ;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLynxContainer");
                linearLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        C993700brB.LJ.clear();
        C993700brB.LJFF.clear();
        ((LinkedHashMap) C993700brB.LJIIIIZZ).clear();
        String str = model.LIZIZ;
        Lazy lazy = SharkMobHelper.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        SharkMobHelper.LIZIZ = str;
        FrameLayout frameLayout = this.LJII;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
            frameLayout = null;
        }
        Context context = frameLayout.getContext();
        if ((context instanceof Activity) && (model.LJII != null || model.LJI != null)) {
            FrameLayout frameLayout2 = this.LJII;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                frameLayout2 = null;
            }
            Activity activity2 = (Activity) context;
            if (!this.LJIIZILJ) {
                C972830bJW<DopDiamondTraceHelper> c972830bJW = DopDiamondTraceHelper.LJIIIIZZ;
                DopDiamondTraceHelper dopDiamondTraceHelperLIZ = C989080bjj.LIZ(this.LJJIJLIJ);
                if (dopDiamondTraceHelperLIZ != null) {
                    dopDiamondTraceHelperLIZ.LIZLLL();
                }
            } else {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                Window window = activity2.getWindow();
                Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
                final C1907590zdC c1907590zdC = new C1907590zdC("nearby_diamond", frameLayout2, window, 0L, 50, 2.0f, true, null, false, 1864);
                c1907590zdC.LIZ(new FmpCallback() { // from class: X.0blS
                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final boolean canStartCalculate() {
                        return FmpCallback.DefaultImpls.canStartCalculate(this);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final String getViewGroupName(View view) {
                        return FmpCallback.DefaultImpls.getViewGroupName(this, view);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
                    public final boolean isViewValid(View view) {
                        return FmpCallback.DefaultImpls.isViewValid(this, view);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final boolean needCalculateCardFmp(View view) {
                        return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) throws JSONException {
                        String strLJ;
                        C989560bkV c989560bkVLIZJ2;
                        String strLJ2;
                        boolean z;
                        C989560bkV c989560bkVLIZJ3;
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(metrics, "metrics");
                        FmpCallback.DefaultImpls.onFmpResult(this, type, j, j2, metrics);
                        if (type == FmpCallback.Type.Normal) {
                            JSONObject jSONObject = new JSONObject();
                            NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = this;
                            jSONObject.put("duration", j);
                            jSONObject.put("page_type", C979750bUg.LJI(NearbyPageType.TAB_NEARBY));
                            jSONObject.put("calculate_time", metrics.LIZ);
                            jSONObject.put("calculate_count", metrics.LIZIZ);
                            C972830bJW<DopDiamondTraceHelper> c972830bJW2 = DopDiamondTraceHelper.LJIIIIZZ;
                            DopDiamondTraceHelper dopDiamondTraceHelperLIZ2 = C989080bjj.LIZ(nearbySkylightDiamondPresenterV2.LJJIJLIJ);
                            if (dopDiamondTraceHelperLIZ2 != null && (c989560bkVLIZJ3 = dopDiamondTraceHelperLIZ2.LIZJ()) != null) {
                                strLJ2 = c989560bkVLIZJ3.LJ();
                            } else {
                                strLJ2 = null;
                            }
                            jSONObject.put("reuse_element_id", strLJ2);
                            jSONObject.put("diamond_fmp_sdk_success", 1);
                            NearbyFeedFMPManager nearbyFeedFMPManager = NearbyFeedFMPManager.LIZ;
                            long j3 = jCurrentTimeMillis + j;
                            C999310c0E c999310c0E = this.LJIIL;
                            if (c999310c0E != null) {
                                z = c999310c0E.U;
                            } else {
                                z = false;
                            }
                            if (!NearbyFeedFMPManager.LJJIFFI) {
                                NearbyFeedFMPManager.LJJIFFI = true;
                                long j4 = NearbyFeedFMPManager.LJFF;
                                if (j4 > 0) {
                                    long j5 = NearbyFeedFMPManager.LJIILLIIL;
                                    if (j5 > 0 && j3 >= j5 && j3 >= j4) {
                                        if (NearbyFeedFMPManager.LJII <= 0) {
                                            NearbyFeedFMPManager.LJII = j3 - j5;
                                        }
                                        jSONObject.put("total_time_create", j3 - j5);
                                        jSONObject.put("total_time_visible", j3 - NearbyFeedFMPManager.LJFF);
                                        jSONObject.put("diamond_show_skylight", z);
                                        if (C012N.LIZ) {
                                            if (NearbyFeedFMPManager.LJJII) {
                                                nearbyFeedFMPManager.getClass();
                                                NearbyFeedFMPManager.LJIIIZ(1, j3, 0, "", false);
                                            } else {
                                                NearbyFeedFMPManager.LJIIIIZZ(2, j3, "", false);
                                            }
                                        }
                                    }
                                }
                            }
                            C993420bqj.LIZ("nearby_diamond_dsl_fmp", jSONObject);
                        } else {
                            NearbyFeedFMPManager nearbyFeedFMPManager2 = NearbyFeedFMPManager.LIZ;
                            String reason = type.name();
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            if (!NearbyFeedFMPManager.LJJIFFI) {
                                NearbyFeedFMPManager.LJJIFFI = true;
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                if (NearbyFeedFMPManager.LJII <= 0) {
                                    NearbyFeedFMPManager.LJII = jCurrentTimeMillis2 - NearbyFeedFMPManager.LJIILLIIL;
                                }
                                NearbyFeedFMPManager.LJJIII = reason;
                                NearbyFeedFMPManager.LJJI = true;
                                if (C012N.LIZ) {
                                    if (!NearbyFeedFMPManager.LJJII) {
                                        NearbyFeedFMPManager.LJIIIIZZ(2, jCurrentTimeMillis2, reason, true);
                                        NearbyFeedFMPManager.LJIIIZ(2, jCurrentTimeMillis2, 1, reason, true);
                                    } else {
                                        NearbyFeedFMPManager.LJIIIZ(2, jCurrentTimeMillis2, 3, reason, true);
                                    }
                                }
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV22 = this;
                            jSONObject2.put("duration", j);
                            jSONObject2.put("calculate_time", metrics.LIZ);
                            jSONObject2.put("page_type", C979750bUg.LJI(NearbyPageType.TAB_NEARBY));
                            C972830bJW<DopDiamondTraceHelper> c972830bJW3 = DopDiamondTraceHelper.LJIIIIZZ;
                            DopDiamondTraceHelper dopDiamondTraceHelperLIZ3 = C989080bjj.LIZ(nearbySkylightDiamondPresenterV22.LJJIJLIJ);
                            if (dopDiamondTraceHelperLIZ3 != null && (c989560bkVLIZJ2 = dopDiamondTraceHelperLIZ3.LIZJ()) != null) {
                                strLJ = c989560bkVLIZJ2.LJ();
                            } else {
                                strLJ = null;
                            }
                            jSONObject2.put("reuse_element_id", strLJ);
                            jSONObject2.put("calculate_count", metrics.LIZIZ);
                            jSONObject2.put("diamond_fmp_sdk_success", 0);
                            jSONObject2.put("diamond_fmp_sdk_result", type.name());
                            C993420bqj.LIZ("nearby_diamond_dsl_fmp", jSONObject2);
                        }
                        DopDiamondTraceHelper dopDiamondTraceHelperLIZ4 = C989080bjj.LIZ(this.LJJIJLIJ);
                        if (dopDiamondTraceHelperLIZ4 != null) {
                            dopDiamondTraceHelperLIZ4.LIZ("sdk_process", Long.valueOf(j2), null);
                        }
                        c1907590zdC.LIZJ();
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onCardStateChange(View view, boolean z, boolean z2, long j, long j2) {
                        FmpCallback.DefaultImpls.onCardStateChange(this, view, z, z2, j, j2);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onCalculateLayoutChange(long j, long j2, int i3, int i4, int i5, int i6, float f, float f2, boolean z) {
                        FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i3, i4, i5, i6, f, f2, z);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i3, int i4, int i5, int i6, float f, float f2, boolean z, DiffResult diffResult) {
                        FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i3, i4, i5, i6, f, f2, z, diffResult);
                    }
                });
                c1907590zdC.LIZIZ();
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C993420bqj.LIZIZ(Long.valueOf(jElapsedRealtime), "perf_diamond_render");
        String str3 = model.LJII;
        if (str3 != null) {
            this.LJJIII.LJII.LIZ = System.currentTimeMillis();
            C972830bJW<DopDiamondTraceHelper> c972830bJW2 = DopDiamondTraceHelper.LJIIIIZZ;
            DopDiamondTraceHelper dopDiamondTraceHelperLIZ2 = C989080bjj.LIZ(this.LJJIJLIJ);
            if (dopDiamondTraceHelperLIZ2 != null) {
                dopDiamondTraceHelperLIZ2.LIZ("before_sdk_process", null, null);
            }
            DopDiamondTraceHelper dopDiamondTraceHelperLIZ3 = C989080bjj.LIZ(this.LJJIJLIJ);
            if (dopDiamondTraceHelperLIZ3 != null) {
                dopDiamondTraceHelperLIZ3.LJFF("sdk_process");
            }
            C989720bkl c989720bkl = new C989720bkl(model, this);
            FrameLayout frameLayout3 = this.LJII;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                frameLayout3 = null;
            }
            Context context2 = frameLayout3.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            BaseGlobalConfig config = this.LJJIII;
            ALambdaS904S0100000_20 aLambdaS904S0100000_20 = new ALambdaS904S0100000_20(this, 98);
            Intrinsics.checkNotNullParameter(config, "config");
            try {
                JSONObject jSONObjectLIZJ = C992550bpK.LIZJ(str3);
                if (jSONObjectLIZJ != null) {
                    C992550bpK.LIZ(context2, config, c989720bkl, jSONObjectLIZJ, aLambdaS904S0100000_20);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.im.ui.sha35", "cv", "java/lang/Exception", ProfileManager.VERSION);
                SharkMobHelper.LIZJ("unknown", "", "parse dsl response failed", MapsKt__MapsKt.mapOf(TuplesKt.to("sdk_version", "0.0.3"), TuplesKt.to("dsl", str3), TuplesKt.to("error", String.valueOf(e.getMessage()))));
            }
            BulletContainerView bulletContainerView = this.LJIIJ.get(22);
            if (bulletContainerView == null) {
                i = 6;
            } else {
                C976390bPG c976390bPG = NearbyPageConfig.Companion;
                NearbyPageType nearbyPageType = this.LJJIJLIJ;
                c976390bPG.getClass();
                NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
                if (nearbyPageConfigLIZ != null && nearbyPageConfigLIZ.nearbyDiamondOfflineGuide() != null) {
                    i = 6;
                    this.LJJ = bulletContainerView;
                } else {
                    i = 6;
                    LJIILJJIL(6, "empty_url", false);
                }
            }
        } else {
            i = 6;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        C993420bqj.LIZLLL(i, Long.valueOf(jElapsedRealtime2), "perf_diamond_render");
        ConcurrentHashMap<String, C993430bqk> concurrentHashMap = C993420bqj.LIZ;
        SharkMobHelper.LJFF("nearby_diamond_dsl_performance", FormatExtensionKtKt.toJSONObject(concurrentHashMap));
        concurrentHashMap.clear();
        C972830bJW<DopDiamondTraceHelper> c972830bJW3 = DopDiamondTraceHelper.LJIIIIZZ;
        DopDiamondTraceHelper dopDiamondTraceHelperLIZ4 = C989080bjj.LIZ(this.LJJIJLIJ);
        if (dopDiamondTraceHelperLIZ4 != null && (c989560bkVLIZJ = dopDiamondTraceHelperLIZ4.LIZJ()) != null) {
            c989560bkVLIZJ.LIZ = jElapsedRealtime2 - jElapsedRealtime;
        }
        boolean z = GrouponTabMovingReminder.LJII;
        Pair pairLJI = C998980bzh.LJI();
        if (!((Boolean) pairLJI.getFirst()).booleanValue()) {
            Object second = pairLJI.getSecond();
            if (!Intrinsics.areEqual(second, "mis_type") && !Intrinsics.areEqual(second, "group_not_exist")) {
                LJIILJJIL(2, (String) pairLJI.getSecond(), false);
                return;
            }
            return;
        }
        if (this.LJJI && LJ()) {
            LJIILJJIL(2, "has_bounded", false);
            return;
        }
        C976390bPG c976390bPG2 = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageType2 = this.LJJIJLIJ;
        c976390bPG2.getClass();
        NearbyPageConfig nearbyPageConfigLIZ2 = C976390bPG.LIZ(nearbyPageType2);
        if (nearbyPageConfigLIZ2 != null && (guideTypeModelNearbySecondGuide = nearbyPageConfigLIZ2.nearbySecondGuide()) != null && (lynxUrl = guideTypeModelNearbySecondGuide.getLynxUrl()) != null && lynxUrl.length() != 0) {
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<UrlModel> images = guideTypeModelNearbySecondGuide.getImages();
            if (images == null || (urlModel = images.get(0)) == null || (urlList = urlModel.getUrlList()) == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) == null) {
                objFirstOrNull = "";
            }
            linkedHashMap.put("image", objFirstOrNull);
            String tittle = guideTypeModelNearbySecondGuide.getTittle();
            if (tittle == null) {
                tittle = "";
            }
            linkedHashMap.put(MiPushMessage.KEY_TITLE, tittle);
            String button = guideTypeModelNearbySecondGuide.getButton();
            if (button == null) {
                button = "";
            }
            linkedHashMap.put("button", button);
            String schema = guideTypeModelNearbySecondGuide.getSchema();
            if (schema == null) {
                schema = "";
            }
            linkedHashMap.put("schema", schema);
            companion.getClass();
            contextProviderFactory.registerHolder(LynxInitDataWrapper.class, LynxInitDataWrapper.Companion.LIZ(linkedHashMap));
            FrameLayout frameLayout4 = this.LJII;
            if (frameLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                frameLayout4 = null;
            }
            Context context3 = frameLayout4.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            final BulletContainerView bulletContainerView2 = new BulletContainerView(context3, null, 0);
            IBulletLifeCycle.Base base = new IBulletLifeCycle.Base() { // from class: X.0bpF
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onLoadUriSuccess(uri, iKitViewService);
                    this.a.LJJ = bulletContainerView2;
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri, Throwable e2) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e2, "e");
                    super.onLoadFail(uri, e2);
                    NearbySkylightDiamondPresenterV2 nearbySkylightDiamondPresenterV2 = this.a;
                    String message = e2.getMessage();
                    nearbySkylightDiamondPresenterV2.getClass();
                    NearbySkylightDiamondPresenterV2.LJIILJJIL(2, message, false);
                }
            };
            String lynxUrl2 = guideTypeModelNearbySecondGuide.getLynxUrl();
            if (lynxUrl2 != null) {
                str2 = lynxUrl2;
            }
            bulletContainerView2.loadUri(BulletUriBuilder.oldToNew(str2), null, contextProviderFactory, base);
            LinearLayout linearLayout2 = this.LJIIIIZZ;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLynxContainer");
                linearLayout2 = null;
            }
            linearLayout2.addView(bulletContainerView2);
            NearbyPageConfig nearbyPageConfigLIZ3 = C976390bPG.LIZ(NearbyPageType.TAB_NEARBY);
            if (nearbyPageConfigLIZ3 != null) {
                guideTypeModelNearbyFirstGuide = nearbyPageConfigLIZ3.nearbyFirstGuide();
            }
            String strLIZJ = C998980bzh.LIZJ(guideTypeModelNearbyFirstGuide, false);
            Keva keva = GrouponTabMovingReminder.LJIIIZ;
            if (keva.getLong(strLIZJ, 0L) != 0) {
                return;
            }
            keva.storeLong(strLIZJ, System.currentTimeMillis());
            return;
        }
        LJIILJJIL(2, "empty_url", false);
    }

    public final void LJIIZILJ(String eventName, AbstractC989350bkA subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        EventCenter.registerJsEventSubscriber(eventName, new C993960brb(subscriber));
        this.LJIIIZ.put(eventName, subscriber);
    }

    public static HashMap LJII(int i, JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("globalTrackParams");
            if (jSONObjectOptJSONObject != null) {
                return LJIIIIZZ(i, jSONObjectOptJSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.sky.dia.nea3", "gnatmparfor4j", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "NearbySkylightDiamondV2", O.C("getNativeMobParamFormJson error. ", th.getMessage()));
        }
        return new HashMap();
    }

    public static HashMap LJIIJJI(int i, JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("globalSchemaParams");
            if (jSONObjectOptJSONObject != null) {
                return LJIIIIZZ(i, jSONObjectOptJSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.sky.dia.nea3", "gnatscparfor4j", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "NearbySkylightDiamondV2", O.C("getNativeSchemaParamFormJson error. ", th.getMessage()));
        }
        return new HashMap();
    }

    public final void LJIJ(boolean z, boolean z2) throws JSONException {
        BulletContainerView bulletContainerView = this.LJJ;
        if (bulletContainerView != null) {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("show", z);
            bulletContainerView.onEvent(new IEvent(jSONObject) { // from class: X.0bpl
                public final JSONObject LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "onSkylightShowChanged";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    this.LIZ = jSONObject;
                }
            });
        }
        if (z2) {
            C979490bUG.LIZ(new C405770Foq(z), NearbyPageType.TAB_NEARBY);
        }
    }

    public static HashMap LJIIIIZZ(int i, JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            if (jSONObject.has("common")) {
                map.putAll((HashMap) GsonUtil.fromJson(jSONObject.optString("common"), (Class) new HashMap().getClass()));
            }
            if (jSONObject.has(String.valueOf(i))) {
                map.putAll((HashMap) GsonUtil.fromJson(jSONObject.optString(String.valueOf(i)), (Class) new HashMap().getClass()));
                return map;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.sky.dia.nea3", "gnatparfor4j", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(4, "NearbySkylightDiamondV2", O.C("getNativeParamFormJson error. ", th.getMessage()));
        }
        return map;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0bKt, X.0btQ] */
    public NearbySkylightDiamondPresenterV2(NearbyHalfDialogManager halfDialogManager, final InterfaceC983800bbD nearbyContext) {
        Intrinsics.checkNotNullParameter(halfDialogManager, "halfDialogManager");
        Intrinsics.checkNotNullParameter(nearbyContext, "nearbyContext");
        this.LIZLLL = halfDialogManager;
        this.LJ = nearbyContext;
        this.LJIIIZ = new HashMap<>();
        this.LJIIJ = new SparseArray<>();
        this.LJIIJJI = new HashSet<>();
        this.LJIJ = new LinkedHashMap();
        this.LJIJI = true;
        this.LJIJJ = true;
        ?? r1 = new InterfaceC973680bKt(nearbyContext, this) { // from class: X.0btQ
            public final InterfaceC983800bbD a;

            @Override // X.InterfaceC981150bWw
            public final InterfaceC981650bXk LIZ() {
                return null;
            }

            @Override // X.InterfaceC981150bWw
            public final NearbyCommonDialogContainer LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC980190bVO
            public final InterfaceC987450bh6 LJ() {
                return null;
            }

            @Override // X.InterfaceC980190bVO
            public final InterfaceC980030bV8 LJFF() {
                return null;
            }

            @Override // X.InterfaceC981150bWw
            public final Integer LJI() {
                return null;
            }

            @Override // X.InterfaceC980190bVO
            public final NearbyContainerViewModel LJII() {
                return null;
            }

            @Override // X.InterfaceC980190bVO
            public final InterfaceC975600bNz LJIIIIZZ() {
                return null;
            }

            @Override // X.InterfaceC980190bVO
            public final C1B2O getFragment() {
                return this.a.getFragment();
            }

            @Override // X.InterfaceC980190bVO
            public final C990460blx getLifecycleOwner() {
                return this.a.getLifecycleOwner();
            }

            @Override // X.InterfaceC980190bVO
            public final NearbyPageType getPageType() {
                return this.a.getPageType();
            }

            @Override // X.InterfaceC981150bWw
            public final int getPaddingBottom() {
                int i = C14HE.LJIIL;
                C14HE c14he = C920003bv.LIZ;
                FragmentActivity activity = getFragment().getActivity();
                c14he.getClass();
                return C14HE.LJ(activity);
            }

            @Override // X.InterfaceC981150bWw
            public final int getPaddingTop() throws Resources.NotFoundException {
                int statusBarHeight;
                int iLIZLLL;
                if (getFragment().getActivity() == null) {
                    statusBarHeight = ScreenUtils.getStatusBarHeight();
                    iLIZLLL = ViewUtilsKt.LIZLLL(R.dimen.__res_0x7f070748);
                } else {
                    statusBarHeight = StatusBarUtils.getStatusBarHeight(getFragment().getActivity());
                    iLIZLLL = ViewUtilsKt.LIZLLL(R.dimen.__res_0x7f070748);
                }
                return statusBarHeight + iLIZLLL;
            }

            @Override // X.InterfaceC980190bVO
            public final <T extends ViewModel> T LIZJ(Class<T> clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                return (T) C0BML.LIZ(this, clazz);
            }

            @Override // X.InterfaceC980190bVO
            public final void LIZLLL(Object event) {
                Intrinsics.checkNotNullParameter(event, "event");
                C979490bUG.LIZ(event, getPageType());
            }

            {
                Intrinsics.checkNotNullParameter(nearbyContext, "nearbyContext");
                Intrinsics.checkNotNullParameter(this, "presenter");
                this.a = nearbyContext;
            }
        };
        this.LJIJJLI = r1;
        this.LJIL = new C980840bWR(r1);
        this.LJJII = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(129));
        BaseGlobalConfig baseGlobalConfig = new BaseGlobalConfig();
        baseGlobalConfig.LIZ = "diamond";
        baseGlobalConfig.LIZJ = C01AQ.LIZ;
        this.LJJIII = baseGlobalConfig;
        BaseGlobalConfig baseGlobalConfig2 = new BaseGlobalConfig();
        baseGlobalConfig2.LIZ = "diamond_refresh";
        baseGlobalConfig2.LJFF = false;
        this.LJJIIJ = baseGlobalConfig2;
        this.LJJIIJZLJL = new AObjectS161S0100000_23(this, 45);
        this.LJJIIZI = new AObjectS161S0100000_23(this, 42);
        this.LJJIJ = new AObjectS161S0100000_23(this, 43);
        this.LJJIJIIJI = new AObjectS161S0100000_23(this, 40);
        this.LJJIJIIJIL = new AObjectS161S0100000_23(this, 44);
        this.LJJIJIL = new AObjectS161S0100000_23(this, 41);
        this.LJJIJL = new AObjectS161S0100000_23(this, 46);
        this.LJJIJLIJ = NearbyPageType.TAB_NEARBY;
        this.LJJIL = new AObjectS161S0100000_23(this, 39);
        this.LJJJ = new SparseIntArray();
    }

    public final C994360bsF LJIIL(XReadableMap xReadableMap, boolean z) {
        int i;
        int i2;
        int i3;
        View viewRealView;
        LynxView lynxView;
        View viewFindViewByName;
        Context context;
        Context context2;
        IKitViewService kitView;
        if (xReadableMap != null) {
            String string = xReadableMap.getString("anchor_view_name");
            int i4 = xReadableMap.getInt("card_type");
            String string2 = xReadableMap.getString("view_id");
            XReadableMap map = xReadableMap.getMap("dialog_props");
            if (map != null) {
                i = map.getInt("y_offset");
            } else {
                i = 0;
            }
            XReadableMap map2 = xReadableMap.getMap("dialog_props");
            if (map2 != null) {
                i2 = map2.getInt("x_radius");
            } else {
                i2 = 0;
            }
            XReadableMap map3 = xReadableMap.getMap("dialog_props");
            if (map3 != null) {
                i3 = map3.getInt("y_radius");
            } else {
                i3 = 0;
            }
            BulletContainerView bulletContainerView = this.LJIIJ.get(i4);
            if (bulletContainerView != null && (kitView = bulletContainerView.getKitView()) != null) {
                viewRealView = kitView.realView();
            } else {
                viewRealView = null;
            }
            if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null && (viewFindViewByName = lynxView.findViewByName(string)) != null) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByName, iArr);
                FrameLayout frameLayout = this.LJII;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                    context = null;
                } else {
                    context = frameLayout.getContext();
                }
                int iLIZ = C0WTV.LIZ(context);
                FrameLayout frameLayout2 = this.LJII;
                if (frameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                    context2 = null;
                } else {
                    context2 = frameLayout2.getContext();
                }
                Integer numValueOf = Integer.valueOf((((ScreenUtils.getScreenHeight(context2) - iLIZ) - iArr[1]) - viewFindViewByName.getHeight()) - DuxUnitExtensionKt.dp2px(i));
                Integer numValueOf2 = Integer.valueOf(iArr[0] + (viewFindViewByName.getWidth() / 2));
                Integer numValueOf3 = Integer.valueOf(iArr[0]);
                Integer numValueOf4 = Integer.valueOf(iArr[1]);
                Integer numValueOf5 = Integer.valueOf(iArr[0] + viewFindViewByName.getWidth());
                Integer numValueOf6 = Integer.valueOf(iArr[1] + viewFindViewByName.getHeight());
                C994360bsF c994360bsF = new C994360bsF(string2, numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, Integer.valueOf(DuxUnitExtensionKt.dp2px(i2)), Integer.valueOf(DuxUnitExtensionKt.dp2px(i3)));
                if (NearbyHalfFmpOptV2.LIZ() && z) {
                    String string3 = xReadableMap.getString("group_id");
                    String str = "";
                    if (string2 != null) {
                        str = string2;
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NearbySkylightDiamondPresenterV2$cacheDiamondInfo$1(new DiamondPropsCacheData(str, string, string3, new AnchorViewProps(numValueOf3, numValueOf4, numValueOf5, numValueOf6), new DialogProps(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3))), null), 2, null);
                }
                return c994360bsF;
            }
            return null;
        }
        return null;
    }

    public static void LJIILJJIL(int i, String str, boolean z) {
        HashSet<Integer> hashSet = C998990bzi.LIZ;
        C999000bzj c999000bzj = new C999000bzj(null, null, 5, null);
        c999000bzj.LJII = str;
        C998990bzi.LJ(z, i, c999000bzj);
    }
}
