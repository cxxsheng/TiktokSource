package com.bytedance.android.shopping.mall.homepage.card.common;

import X.C0N28;
import X.C0NFK;
import X.C2269908oA;
import X.C2270208oD;
import X.C588990Mwg;
import X.C589050Mwm;
import X.C589520MxX;
import X.C589700Mxp;
import X.C589800Mxz;
import X.C590100MyT;
import X.C591980N3p;
import X.InterfaceC586110Ms2;
import X.InterfaceC590800Mzb;
import X.ViewOnLayoutChangeListenerC590650MzM;
import Y.AObjectS152S0100000_14;
import android.animation.Animator;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.hybrid.ECHybridSettings;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListLynxItemConfigVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECTrackDataVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.holder.PreloadStatus;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.android.ec.hybrid.tools.UIToolsKt;
import com.bytedance.android.ec.hybrid.ui.ApertureView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECLynxCardMonitorHolder extends ECLynxCardHolder implements InterfaceC590800Mzb {
    public static final int g2 = C589700Mxp.LIZLLL(2);
    public static final int p2 = C589700Mxp.LIZLLL(5);
    public static final int u2 = C589700Mxp.LIZLLL(25);
    public boolean C1;
    public boolean H0;
    public boolean H1;
    public C589520MxX L0;
    public ViewOnLayoutChangeListenerC590650MzM L1;
    public final Lazy P0;
    public final AObjectS152S0100000_14 P1;
    public final /* synthetic */ C0N28 R;
    public final ViewGroup S;
    public final String T;
    public final Lazy T1;
    public final Long U;
    public final Integer V;
    public String V0;
    public final Lazy V1;
    public final Integer W;

    /* renamed from: X, reason: collision with root package name */
    public final MutableLiveData<Float> f7168X;

    /* renamed from: Y, reason: collision with root package name */
    public final Function2<View, ECHybridListItemVO, Unit> f7169Y;
    public final InterfaceC586110Ms2 Z;
    public boolean b1;
    public final Lazy b2;
    public long g1;
    public float p1;
    public ViewGroup u1;
    public C2269908oA v1;
    public ApertureView x1;
    public C2270208oD y1;

    public ECLynxCardMonitorHolder() {
        throw null;
    }

    @Override // X.InterfaceC590800Mzb
    public final View LLLJL() {
        return this.R.LLLJL();
    }

    @Override // X.InterfaceC590800Mzb
    public final void c(LottieAnimationView view, FrameLayout.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lp, "lp");
        this.R.c(view, lp);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public final void j2() {
        F2();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void lifeCycleOnPause() {
        this.C1 = true;
        w2();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void lifeCycleOnStop() {
        this.C1 = true;
        w2();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onHide() {
        super.onHide();
        w2();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder
    public final Integer p2() {
        return this.L0.LIZJ();
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadSuccess() {
        super.onLoadSuccess();
        if (this.b1) {
            this.H0 = true;
            this.b1 = false;
            setPreLoadStatus(new PreloadStatus(this.V0, false, System.currentTimeMillis() - this.g1));
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onUnbind() {
        super.onUnbind();
        View view = this.itemView;
        Set<String> set = C588990Mwg.LIZ;
        if (view == null) {
            view = this.itemView;
        }
        view.setTag(R.id.x_5, null);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onRelease() {
        ECHybridListAdapter adapter;
        ECHybridListEngine eCHybridListEngine;
        ECHybridRecyclerView recyclerView;
        MutableLiveData<Float> mutableLiveData;
        super.onRelease();
        if (((Boolean) this.T1.getValue()).booleanValue() && (mutableLiveData = this.f7168X) != null) {
            mutableLiveData.removeObserver(this.P1);
        }
        w2();
        ViewOnLayoutChangeListenerC590650MzM viewOnLayoutChangeListenerC590650MzM = this.L1;
        if (viewOnLayoutChangeListenerC590650MzM != null && (adapter = getAdapter()) != null && (eCHybridListEngine = adapter.b) != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
            recyclerView.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC590650MzM);
        }
    }

    public final void w2() {
        if (this.v1 == null && this.x1 == null && this.y1 == null) {
            return;
        }
        if (((Boolean) this.b2.getValue()).booleanValue()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ECLynxCardMonitorHolder_clearAnimView");
            transmitHandler.post(new Runnable() { // from class: X.0MzK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.x2();
                }
            });
            return;
        }
        x2();
    }

    public final void x2() {
        try {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C591980N3p.LIZIZ, "clear all animation view");
            C2269908oA c2269908oA = this.v1;
            if (c2269908oA != null) {
                UIToolsKt.LIZIZ(c2269908oA);
            }
            ApertureView apertureView = this.x1;
            if (apertureView != null) {
                UIToolsKt.LIZIZ(apertureView);
            }
            C2270208oD c2270208oD = this.y1;
            if (c2270208oD != null) {
                UIToolsKt.LIZIZ(c2270208oD);
            }
            this.v1 = null;
            this.x1 = null;
            this.y1 = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.ecl9", "cleani1vimm", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public final void F2() {
        Integer num;
        C589800Mxz c589800Mxz;
        Double d;
        ECRoundedFrameLayout eCRoundedFrameLayout;
        ECRoundedFrameLayout eCRoundedFrameLayout2;
        float fLIZLLL;
        float fLIZLLL2;
        float fLIZLLL3;
        C589800Mxz c589800Mxz2;
        C589800Mxz c589800Mxz3;
        List<Float> list = null;
        v2(null);
        ECHybridListItemVO itemData = getItemData();
        if (itemData != null && (c589800Mxz3 = itemData.f5305J) != null) {
            num = c589800Mxz3.c;
        } else {
            num = null;
        }
        ECHybridListItemVO itemData2 = getItemData();
        if (itemData2 != null && (c589800Mxz2 = itemData2.f5305J) != null) {
            list = c589800Mxz2.b;
        }
        if (num != null && list != null && list.size() == 4) {
            int iLJFF = ToolsKt.LJFF(this);
            if (num.intValue() == -1 || (num.intValue() > 0 && iLJFF >= 0 && iLJFF < num.intValue())) {
                ViewGroup viewGroup = this.S;
                if ((viewGroup instanceof ECRoundedFrameLayout) && (eCRoundedFrameLayout2 = (ECRoundedFrameLayout) viewGroup) != null) {
                    float fLIZLLL4 = 0.0f;
                    if (((Number) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                        fLIZLLL = C589700Mxp.LIZLLL(r1) * this.p1;
                    } else {
                        fLIZLLL = 0.0f;
                    }
                    if (((Number) CollectionsKt___CollectionsKt.getOrNull(list, 1)) != null) {
                        fLIZLLL2 = C589700Mxp.LIZLLL(r1) * this.p1;
                    } else {
                        fLIZLLL2 = 0.0f;
                    }
                    if (((Number) CollectionsKt___CollectionsKt.getOrNull(list, 2)) != null) {
                        fLIZLLL3 = C589700Mxp.LIZLLL(r1) * this.p1;
                    } else {
                        fLIZLLL3 = 0.0f;
                    }
                    if (((Number) CollectionsKt___CollectionsKt.getOrNull(list, 3)) != null) {
                        fLIZLLL4 = this.p1 * C589700Mxp.LIZLLL(r1);
                    }
                    eCRoundedFrameLayout2.LIZ(fLIZLLL, fLIZLLL2, fLIZLLL3, fLIZLLL4);
                    return;
                }
                return;
            }
        }
        ECHybridListItemVO itemData3 = getItemData();
        if (itemData3 != null && (c589800Mxz = itemData3.f5305J) != null && (d = c589800Mxz.a) != null) {
            double dDoubleValue = d.doubleValue();
            ViewGroup viewGroup2 = this.S;
            if ((viewGroup2 instanceof ECRoundedFrameLayout) && (eCRoundedFrameLayout = (ECRoundedFrameLayout) viewGroup2) != null) {
                eCRoundedFrameLayout.setRadius(C589700Mxp.LIZLLL(Double.valueOf(dDoubleValue)) * this.p1);
            }
        }
    }

    public final void C2() throws JSONException {
        Object obj;
        int iIntValue;
        Integer itemType;
        ECTrackDataVO trackData;
        HashMap<String, Object> trackCommonData;
        C589520MxX c589520MxX = this.L0;
        if (c589520MxX.LJIL) {
            return;
        }
        this.L0 = C589520MxX.LIZ(c589520MxX, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, true, 4194303);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "LYNX_RENDER_LOG");
        jSONObject.put("res_version", this.U);
        C0NFK c0nfk = C0NFK.LIZ;
        String str = (String) this.P0.getValue();
        c0nfk.getClass();
        C0NFK.LJ(str, jSONObject);
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        ECHybridListItemVO itemData = getItemData();
        if (itemData != null && (trackData = itemData.getTrackData()) != null && (trackCommonData = trackData.getTrackCommonData()) != null) {
            obj = trackCommonData.get("request_id");
        } else {
            obj = null;
        }
        jSONObject.put("log_id", obj);
        jSONObject.put("lynx_schema", this.L0.LJFF());
        jSONObject.put("error_msg", this.L0.LIZIZ());
        jSONObject.put("perf_dict", this.L0.LJ());
        jSONObject.put("pre_decode", this.L0.LIZLLL());
        String str2 = this.u.get("na_page_name");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.putOpt("page_name", str2);
        String str4 = this.u.get("enter_from");
        if (str4 != null) {
            str3 = str4;
        }
        jSONObject.putOpt("enter_from", str3);
        JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C589520MxX.LIZ(this.L0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 8387054));
        Map<String, Object> mapLJI = this.L0.LJI();
        if (mapLJI != null) {
            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
            for (String str5 : mapLJI.keySet()) {
                Object obj2 = mapLJI.get(str5);
                if (obj2 != null) {
                    jSONObjectAnyToJSONObject.putOpt(str5, obj2);
                }
            }
        }
        ECHybridListItemVO itemData2 = getItemData();
        if (itemData2 != null && (itemType = itemData2.getItemType()) != null) {
            iIntValue = itemType.intValue();
        } else {
            iIntValue = -2;
        }
        jSONObjectAnyToJSONObject.putOpt("item_type", Integer.valueOf(iIntValue));
        jSONObject.put("detail", jSONObjectAnyToJSONObject);
        C589050Mwm.LIZIZ(C589050Mwm.LIZ, jSONObject, this.V, false, 12);
    }

    public final void D2(View view) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null && (listener = duration.setListener(new Animator.AnimatorListener() { // from class: X.0MzL
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.w2();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.w2();
            }
        })) != null) {
            listener.start();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onCreateKitViewEnd(long j) {
        this.L0 = C589520MxX.LIZ(this.L0, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), null, null, null, null, null, null, null, null, 0, false, 8384511);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onReceivedError(LynxServiceError lynxServiceError) {
        String str;
        ECHybridListLynxItemConfigVO lynxConfig;
        IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema: ");
        ECHybridListVO.ECHybridListItemConfig itemConfig = getItemConfig();
        Integer itemType = null;
        if (itemConfig != null && (lynxConfig = itemConfig.getLynxConfig()) != null) {
            str = lynxConfig.a;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" , itemType: ");
        ECHybridListItemVO itemData = getItemData();
        if (itemData != null) {
            itemType = itemData.getItemType();
        }
        sb.append(itemType);
        Logger.d("puffone-ECLynxCardMonitorHolder.onReceivedError()", StringBuilderCache.release(sb));
    }

    public final ViewGroup z2(String str) {
        if (this.u1 == null) {
            if (Intrinsics.areEqual(str, "5")) {
                ViewGroup viewGroup = this.S;
                ViewGroup viewGroup2 = null;
                if (viewGroup != null) {
                    ViewParent parent = viewGroup.getParent();
                    int i = 0;
                    while (true) {
                        if (parent == null || i >= 10) {
                            break;
                        }
                        if (parent instanceof ECHybridListContainer) {
                            viewGroup2 = (ViewGroup) parent;
                            break;
                        }
                        parent = parent.getParent();
                        i++;
                    }
                }
                this.u1 = viewGroup2;
            } else {
                this.u1 = this.Z.oF();
            }
        }
        return this.u1;
    }

    public final void G2(String str) {
        if (this.v1 == null && this.x1 == null && this.y1 == null) {
            return;
        }
        ViewGroup viewGroupZ2 = z2(str);
        Point pointA2 = A2(this.S, viewGroupZ2);
        if (viewGroupZ2 != null && pointA2 != null) {
            C2269908oA c2269908oA = this.v1;
            if (c2269908oA != null) {
                c2269908oA.LIZ(pointA2.x, pointA2.y + 2, this.S.getWidth(), this.S.getHeight());
            }
            ApertureView apertureView = this.x1;
            if (apertureView != null) {
                int i = pointA2.x;
                int i2 = g2;
                ToolsKt.LJJI(apertureView, 0.0f, null, null, null, Integer.valueOf(i - i2), Integer.valueOf((pointA2.y - i2) + 2), null, null, false, null, 975);
            }
            C2270208oD c2270208oD = this.y1;
            if (c2270208oD != null) {
                ToolsKt.LJJI(c2270208oD, 0.0f, null, null, null, Integer.valueOf(pointA2.x - p2), Integer.valueOf((pointA2.y - u2) + 2), null, null, false, null, 975);
                return;
            }
            return;
        }
        w2();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d9  */
    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTimingSetup(java.util.Map<java.lang.String, ? extends java.lang.Object> r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.common.ECLynxCardMonitorHolder.onTimingSetup(java.util.Map):void");
    }

    public static Point A2(View view, View view2) {
        if (view != null && view2 != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
            return new Point(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTransDataTime(long j, long j2) {
        this.L0 = C589520MxX.LIZ(this.L0, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(j), Long.valueOf(j2), null, null, null, null, null, null, 0, false, 8364031);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onPageVisibleChange(boolean z, String source, String pageSource) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        super.onPageVisibleChange(z, source, pageSource);
        if (!z) {
            this.C1 = true;
            if (!this.H1) {
                w2();
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void preLoad(String scheme, Integer num, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        this.V0 = scheme;
        this.b1 = true;
        this.g1 = System.currentTimeMillis();
        super.preLoad(ToolsKt.LJIIL(this.W, scheme), num, function0);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onListScroll(int i, int i2, double d) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        super.onListScroll(i, i2, d);
        C2269908oA c2269908oA = this.v1;
        if (c2269908oA != null) {
            c2269908oA.b.offset(-i, -i2);
            c2269908oA.invalidate();
        }
        ApertureView apertureView = this.x1;
        if (apertureView != null) {
            ViewGroup.LayoutParams layoutParams = apertureView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.leftMargin -= i;
                marginLayoutParams2.topMargin -= i2;
                apertureView.requestLayout();
            }
        }
        C2270208oD c2270208oD = this.y1;
        if (c2270208oD != null) {
            ViewGroup.LayoutParams layoutParams2 = c2270208oD.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.leftMargin -= i;
                marginLayoutParams.topMargin -= i2;
                c2270208oD.requestLayout();
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) throws JSONException {
        int i;
        Intrinsics.checkNotNullParameter(type, "type");
        super.onLoadFailed(type, num, str);
        C589520MxX c589520MxX = this.L0;
        if (this.H0) {
            i = 1;
        } else {
            i = 2;
        }
        this.L0 = C589520MxX.LIZ(c589520MxX, null, null, 0, num, str, null, null, Integer.valueOf(i), null, null, null, null, null, null, null, null, null, null, null, null, 0, false, 8388451);
        C2();
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [X.0MzM] */
    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        String str;
        Integer itemType;
        String str2;
        Integer itemType2;
        final String cardAnimationType;
        ECHybridListItemVO itemData;
        ECHybridListEngine eCHybridListEngine;
        ECHybridRecyclerView recyclerView;
        ECNAMallCardExtra eCNAMallCardExtraLIZJ;
        ECNAMallCardExtra eCNAMallCardExtraLIZJ2;
        ECHybridListLynxItemConfigVO lynxConfig;
        ECHybridListLynxItemConfigVO lynxConfig2;
        ECHybridListLynxItemConfigVO lynxConfig3;
        ECHybridListLynxItemConfigVO lynxConfig4;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        String str3 = null;
        String str4 = null;
        this.L0 = C589520MxX.LIZ(this.L0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Long.valueOf(System.currentTimeMillis()), null, null, null, 0, false, 8257535);
        if (eCHybridListItemConfig != null && (lynxConfig4 = eCHybridListItemConfig.getLynxConfig()) != null) {
            str3 = lynxConfig4.a;
        }
        this.V0 = str3;
        if (ECHybridSettings.LIZIZ()) {
            this.E = new ALambdaS898S0100000_14(this, 253);
        }
        LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
        if (eCHybridListItemConfig != null && (lynxConfig3 = eCHybridListItemConfig.getLynxConfig()) != null) {
            str4 = lynxConfig3.a;
        }
        if (loaderUtils.isNotNullOrEmpty(str4)) {
            Intrinsics.checkNotNull(eCHybridListItemConfig);
            ECHybridListLynxItemConfigVO lynxConfig5 = eCHybridListItemConfig.getLynxConfig();
            Intrinsics.checkNotNull(lynxConfig5);
            ECHybridListLynxItemConfigVO lynxConfig6 = eCHybridListItemConfig.getLynxConfig();
            Intrinsics.checkNotNull(lynxConfig6);
            String str5 = lynxConfig6.a;
            Intrinsics.checkNotNull(str5);
            lynxConfig5.setLynxSchema(ToolsKt.LJIIL(this.W, str5));
        }
        if (!ECHybridSettings.LIZIZ() && eCHybridListItemConfig != null) {
            eCHybridListItemConfig.b = new ALambdaS898S0100000_14(this, 254);
        }
        super.onBind(obj, itemId, eCHybridListItemConfig);
        Function2<View, ECHybridListItemVO, Unit> function2 = this.f7169Y;
        if (function2 != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            function2.invoke(itemView, getItemData());
        }
        C588990Mwg.LIZIZ(this, null, this.itemView);
        C589520MxX c589520MxX = this.L0;
        if (eCHybridListItemConfig != null && (lynxConfig2 = eCHybridListItemConfig.getLynxConfig()) != null) {
            str = lynxConfig2.a;
        } else {
            str = null;
        }
        ECHybridListItemVO itemData2 = getItemData();
        if (itemData2 != null) {
            itemType = itemData2.getItemType();
        } else {
            itemType = null;
        }
        this.L0 = C589520MxX.LIZ(c589520MxX, str, itemType, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Integer.valueOf(this.Q.ordinal()), this.l, false, 5242876);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema: ");
        if (eCHybridListItemConfig != null && (lynxConfig = eCHybridListItemConfig.getLynxConfig()) != null) {
            str2 = lynxConfig.a;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(" , itemType: ");
        ECHybridListItemVO itemData3 = getItemData();
        if (itemData3 != null) {
            itemType2 = itemData3.getItemType();
        } else {
            itemType2 = null;
        }
        sb.append(itemType2);
        Logger.d("puffone-ECLynxCardMonitorHolder.onBind()", StringBuilderCache.release(sb));
        F2();
        ECHybridListItemVO itemData4 = getItemData();
        if (itemData4 != null && (eCNAMallCardExtraLIZJ2 = itemData4.LIZJ()) != null) {
            cardAnimationType = eCNAMallCardExtraLIZJ2.getCardAnimationType();
        } else {
            cardAnimationType = null;
        }
        if (loaderUtils.isNotNullOrEmpty(cardAnimationType) && CollectionsKt___CollectionsKt.contains(SetsKt__SetsKt.setOf((Object[]) new String[]{ProfileManager.VERSION, "2", "5"}), cardAnimationType) && (itemData = getItemData()) != null && !itemData.v) {
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C591980N3p.LIZIZ, "enter to handle animation process");
            ECHybridListItemVO itemData5 = getItemData();
            if (itemData5 != null && (eCNAMallCardExtraLIZJ = itemData5.LIZJ()) != null) {
                eCNAMallCardExtraLIZJ.setCardAnimationType(null);
            }
            this.L1 = new View.OnLayoutChangeListener() { // from class: X.0MzM
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    this.a.G2(cardAnimationType);
                }
            };
            ECHybridListAdapter adapter = getAdapter();
            if (adapter != null && (eCHybridListEngine = adapter.b) != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null) {
                recyclerView.addOnLayoutChangeListener(this.L1);
            }
            try {
                TimonTransmit.android_view_View_post(this.S, new Runnable() { // from class: X.0MzH
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:57:0x00f5  */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x0135  */
                    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r1v2 */
                    /* JADX WARN: Type inference failed for: r1v3 */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 322
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC590600MzH.run():void");
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.com.ecl9", "obi", "java/lang/Exception", ProfileManager.VERSION);
                w2();
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLynxCardMonitorHolder(ECRoundedFrameLayout viewGroup, String sceneID, Long l, Integer num, Integer num2, C590100MyT pageType, String str, Lifecycle lifecycle, ECLynxCardHolder.BuiltinResourceMatchParams builtinResourceMatchParams, Map lynxConsumerMonitor, String str2, ECAppStateManager eCAppStateManager, MutableLiveData mutableLiveData, Function2 function2, LifecycleOwner lifecycleOwner, InterfaceC586110Ms2 containerAbility) {
        super(viewGroup, sceneID, pageType, str, lifecycle, builtinResourceMatchParams, lynxConsumerMonitor, str2, eCAppStateManager, false);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lynxConsumerMonitor, "lynxConsumerMonitor");
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
        this.R = new C0N28(viewGroup);
        this.S = viewGroup;
        this.T = sceneID;
        this.U = l;
        this.V = num;
        this.W = num2;
        this.f7168X = mutableLiveData;
        this.f7169Y = function2;
        this.Z = containerAbility;
        this.L0 = new C589520MxX(null, null, null, null, null, null, null, null, "feed", null, null, null, null, null, null, null, null, null, null, null, null, -1, false);
        this.P0 = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.bytedance.android.shopping.mall.homepage.card.common.ECLynxCardMonitorHolder$defaultBTM$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                C0NFK c0nfk = C0NFK.LIZ;
                ViewGroup viewGroup2 = this.this$0.S;
                c0nfk.getClass();
                return C0NFK.LIZ("c0.d0", false, viewGroup2, null);
            }
        });
        this.g1 = -1L;
        this.p1 = 1.0f;
        AObjectS152S0100000_14 aObjectS152S0100000_14 = new AObjectS152S0100000_14(this, 20);
        this.P1 = aObjectS152S0100000_14;
        this.T1 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(279));
        this.V1 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(278));
        this.b2 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(280));
        if (lifecycleOwner != null && mutableLiveData != null) {
            mutableLiveData.observe(lifecycleOwner, aObjectS152S0100000_14);
        }
    }
}
