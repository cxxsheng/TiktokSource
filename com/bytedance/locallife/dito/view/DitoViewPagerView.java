package com.bytedance.locallife.dito.view;

import X.C0XNL;
import X.C1007100cCn;
import X.C16WO;
import X.C16WQ;
import X.C1906080zal;
import X.C1908800zf9;
import X.C1912680zlP;
import X.C1913040zlz;
import Y.AObserverS267S0100000_37;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.view.DitoPagerData;
import com.bytedance.locallife.dito.view.DitoViewPagerData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class DitoViewPagerView extends BaseDitoView<C1908800zf9> implements C16WQ {
    public final Lazy A;
    public final Lazy B;
    public final ViewPager2 C;
    public final DitoViewPagerView v;
    public C1913040zlz w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.C16WQ
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.C16WQ
    public final boolean LJFF() {
        return false;
    }

    @Override // X.C16WQ
    public final boolean LJI() {
        return true;
    }

    @Override // X.C16WQ
    public final boolean LJIILIIL() {
        return false;
    }

    @Override // X.C16WQ
    public final List<C16WO> LJIIZILJ() {
        return null;
    }

    @Override // X.C16WQ
    public final void LJIJ() {
    }

    @Override // X.C16WQ
    public final NestedJudgmentEdge LJIILJJIL() {
        return NestedJudgmentEdge.Both;
    }

    public final C1913040zlz getAdapter() {
        return this.w;
    }

    @Override // X.C16WQ
    public View getNestedContainerView() {
        return this.v;
    }

    public final ViewPager2 getViewPager() {
        return this.C;
    }

    @Override // X.C16WQ
    public final boolean LJIIJ() {
        Dito dito = Dito.LIZ;
        return C1912680zlP.LJIIJ().getFixNestedV2ScrollError();
    }

    @Override // X.C16WQ
    public View getNestedScrollTarget() {
        getNestedContainerView();
        return LJIILL(getNestedContainerView());
    }

    @Override // X.C16WQ
    public String getNodeTagWhenNestedScroll() {
        C1908800zf9 model = getModel();
        if (model != null) {
            return model.LIZIZ.LIZIZ;
        }
        return null;
    }

    public final Map<String, Function1<Map<String, ? extends Object>, Fragment>> getPageMap() {
        return getDitoViewModel().a.T;
    }

    public final MutableLiveData<JSONObject> getPageScrollStateLiveData() {
        return (MutableLiveData) this.z.getValue();
    }

    public final MutableLiveData<JSONObject> getPageScrolledLiveData() {
        return (MutableLiveData) this.y.getValue();
    }

    public final MutableLiveData<JSONObject> getPageSelectLiveData() {
        return (MutableLiveData) this.x.getValue();
    }

    public final MutableLiveData<JSONObject> getSetCurrentLiveData() {
        return (MutableLiveData) this.A.getValue();
    }

    public final MutableLiveData<JSONObject> getViewPagerReady() {
        return (MutableLiveData) this.B.getValue();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        ViewGroup.LayoutParams layoutParams;
        int iLIZIZ;
        super.onCreate();
        addView(this.C);
        Dito dito = Dito.LIZ;
        if (C1912680zlP.LJIIJ().getEnableViewPagerFullHeight()) {
            addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0QfE
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (this.a.getParent() instanceof View) {
                        Object parent = this.a.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                        View view = (View) parent;
                        if (view.getLayoutParams() != null) {
                            view.getLayoutParams().width = -1;
                            view.getLayoutParams().height = -1;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, view.getLayoutParams());
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new RecyclerView.LayoutParams(-1, -1));
                    }
                }
            });
        }
        DitoFragment ditoFragment = getDitoViewModel().a;
        if (C1912680zlP.LJIIJ().getEnableViewPagerFullHeight()) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        } else {
            RecyclerView recyclerView = ditoFragment.l;
            if (recyclerView != null) {
                iLIZIZ = recyclerView.getHeight();
            } else {
                iLIZIZ = C1906080zal.LIZIZ(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
            }
            layoutParams = new ViewGroup.LayoutParams(-1, iLIZIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        this.C.setOffscreenPageLimit(C1912680zlP.LJIIJ().getPagerOffscreenLimit());
        this.C.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0zly
            public int a = -1;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                this.b.getPageScrollStateLiveData().setValue(new JSONObject().put("state", i));
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) throws JSONException {
                DitoViewPagerData ditoViewPagerDataLIZJ;
                List<DitoPagerData> pageData;
                InterfaceC1913200zmF interfaceC1913200zmF;
                if (i == this.a) {
                    return;
                }
                C1913040zlz adapter = this.b.getAdapter();
                DitoPagerData ditoPagerData = null;
                if (adapter != null) {
                    Collection<Fragment> collectionValues = adapter.c.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "fragmentMap.values");
                    for (ActivityResultCaller activityResultCaller : collectionValues) {
                        if ((activityResultCaller instanceof InterfaceC1913200zmF) && (interfaceC1913200zmF = (InterfaceC1913200zmF) activityResultCaller) != null) {
                            interfaceC1913200zmF.Z0();
                        }
                    }
                }
                this.a = i;
                MutableLiveData<JSONObject> pageSelectLiveData = this.b.getPageSelectLiveData();
                JSONObject jSONObjectPut = new JSONObject().put("position", i);
                C1908800zf9 model = this.b.getModel();
                if (model != null && (ditoViewPagerDataLIZJ = model.LIZJ()) != null && (pageData = ditoViewPagerDataLIZJ.getPageData()) != null) {
                    ditoPagerData = pageData.get(i);
                }
                pageSelectLiveData.setValue(jSONObjectPut.put("page_data", ditoPagerData));
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) {
                InterfaceC1913200zmF interfaceC1913200zmF;
                C1913040zlz adapter = this.b.getAdapter();
                if (adapter != null) {
                    Collection<Fragment> collectionValues = adapter.c.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "fragmentMap.values");
                    for (ActivityResultCaller activityResultCaller : collectionValues) {
                        if ((activityResultCaller instanceof InterfaceC1913200zmF) && (interfaceC1913200zmF = (InterfaceC1913200zmF) activityResultCaller) != null) {
                            interfaceC1913200zmF.LLJJL();
                        }
                    }
                }
                this.b.getPageScrolledLiveData().setValue(new JSONObject().put("position", i).put("positionOffset", Float.valueOf(f)).put("positionOffsetPixels", i2));
            }
        });
        getSetCurrentLiveData().observe(this, new AObserverS267S0100000_37(this, 96));
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() {
        DitoViewPagerData ditoViewPagerDataLIZJ;
        List<DitoPagerData> pageData;
        String defaultPageID;
        DitoViewPagerData ditoViewPagerDataLIZJ2;
        List<DitoPagerData> pageData2;
        DitoViewPagerData ditoViewPagerDataLIZJ3;
        DitoViewPagerConfig config;
        DitoViewPagerData ditoViewPagerDataLIZJ4;
        super.LJJIL();
        if (this.C.getAdapter() == null) {
            DitoFragment ditoFragment = getDitoViewModel().a;
            if (ditoFragment == null) {
                return;
            }
            ViewPager2 viewPager2 = this.C;
            Map<String, Function1<Map<String, ? extends Object>, Fragment>> pageMap = getPageMap();
            C1908800zf9 model = getModel();
            if (model != null) {
                ditoViewPagerDataLIZJ4 = model.LIZJ();
            } else {
                ditoViewPagerDataLIZJ4 = null;
            }
            C1913040zlz c1913040zlz = new C1913040zlz(pageMap, ditoViewPagerDataLIZJ4, ditoFragment);
            this.w = c1913040zlz;
            viewPager2.setAdapter(c1913040zlz);
            getViewPagerReady().setValue(new JSONObject().put("view", this.C));
        }
        C1908800zf9 model2 = getModel();
        int size = 0;
        if (model2 != null && (ditoViewPagerDataLIZJ = model2.LIZJ()) != null && (pageData = ditoViewPagerDataLIZJ.getPageData()) != null) {
            int i = 0;
            for (DitoPagerData ditoPagerData : pageData) {
                C1908800zf9 model3 = getModel();
                if (model3 != null && (ditoViewPagerDataLIZJ3 = model3.LIZJ()) != null && (config = ditoViewPagerDataLIZJ3.getConfig()) != null) {
                    defaultPageID = config.getDefaultPageID();
                } else {
                    defaultPageID = null;
                }
                if (Intrinsics.areEqual(defaultPageID, ditoPagerData.getPage_id())) {
                    if (i != -1) {
                        C1908800zf9 model4 = getModel();
                        if (model4 != null && (ditoViewPagerDataLIZJ2 = model4.LIZJ()) != null && (pageData2 = ditoViewPagerDataLIZJ2.getPageData()) != null) {
                            size = pageData2.size();
                        }
                        if (i < size) {
                            this.C.setCurrentItem(i);
                            return;
                        }
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    }

    public final void setAdapter(C1913040zlz c1913040zlz) {
        this.w = c1913040zlz;
    }

    @Override // X.C16WQ
    public final RecyclerView LJIILL(View view) {
        return C1007100cCn.LIZ(this, view);
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.v.DitoViewPagerView", "com_bytedance_locallife_dito_view_DitoViewPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C16WQ
    public final void LJJI(RecyclerView rv, ListEdge listEdge, int i) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(listEdge, "listEdge");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoViewPagerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = this;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 186));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 185));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 184));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 187));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 188));
        this.C = new ViewPager2(context);
    }
}
