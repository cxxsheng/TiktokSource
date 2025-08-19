package com.bytedance.ies.ugc.aweme.dito.view;

import X.C0XNL;
import X.C1002980c69;
import X.C16WN;
import X.C16WP;
import X.C1913250zmK;
import X.C945403g1;
import X.C945603g3;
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
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.view.DitoPagerData;
import com.bytedance.ies.ugc.aweme.dito.view.DitoViewPagerData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class DitoViewPagerView extends BaseDitoView<C945403g1> implements C16WP {
    public final Lazy A;
    public final Lazy B;
    public final ViewPager2 C;
    public final DitoViewPagerView v;
    public C1913250zmK w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.C16WP
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.C16WP
    public final boolean LJFF() {
        return false;
    }

    @Override // X.C16WP
    public final boolean LJI() {
        return true;
    }

    @Override // X.C16WP
    public final boolean LJIILIIL() {
        return false;
    }

    @Override // X.C16WP
    public final List<C16WN> LJIIZILJ() {
        return null;
    }

    @Override // X.C16WP
    public final void LJIJ() {
    }

    @Override // X.C16WP
    public final NestedJudgmentEdge LJIILJJIL() {
        return NestedJudgmentEdge.Both;
    }

    public final C1913250zmK getAdapter() {
        return this.w;
    }

    @Override // X.C16WP
    public View getNestedContainerView() {
        return this.v;
    }

    public final ViewPager2 getViewPager() {
        return this.C;
    }

    @Override // X.C16WP
    public final boolean LJIIJ() {
        Dito dito = Dito.LIZ;
        return Dito.LIZJ().getFixNestedV2ScrollError();
    }

    @Override // X.C16WP
    public View getNestedScrollTarget() {
        getNestedContainerView();
        return LJIILL(getNestedContainerView());
    }

    @Override // X.C16WP
    public String getNodeTagWhenNestedScroll() {
        C945403g1 model = getModel();
        if (model != null) {
            return model.LIZIZ.LIZIZ;
        }
        return null;
    }

    public final Map<String, Function1<Map<String, ? extends Object>, Fragment>> getPageMap() {
        return getDitoViewModel().a.U;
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

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        ViewGroup.LayoutParams layoutParams;
        int iLIZ;
        super.onCreate();
        addView(this.C);
        Dito dito = Dito.LIZ;
        if (Dito.LIZJ().getEnableViewPagerFullHeight()) {
            addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0437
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
        if (Dito.LIZJ().getEnableViewPagerFullHeight()) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        } else {
            RecyclerView recyclerView = ditoFragment.l;
            if (recyclerView != null) {
                iLIZ = recyclerView.getHeight();
            } else {
                iLIZ = DimensUtilKt.LIZ(Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
            }
            layoutParams = new ViewGroup.LayoutParams(-1, iLIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        this.C.setOffscreenPageLimit(Dito.LIZJ().getPagerOffscreenLimit());
        this.C.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0zmL
            public int a = -1;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                this.b.getPageScrollStateLiveData().setValue(new JSONObject().put("state", i));
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) throws JSONException {
                DitoViewPagerData ditoViewPagerDataLIZJ;
                List<DitoPagerData> pageData;
                InterfaceC1913270zmM interfaceC1913270zmM;
                if (i == this.a) {
                    return;
                }
                C1913250zmK adapter = this.b.getAdapter();
                DitoPagerData ditoPagerData = null;
                if (adapter != null) {
                    Collection<Fragment> collectionValues = adapter.c.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    for (ActivityResultCaller activityResultCaller : collectionValues) {
                        if ((activityResultCaller instanceof InterfaceC1913270zmM) && (interfaceC1913270zmM = (InterfaceC1913270zmM) activityResultCaller) != null) {
                            interfaceC1913270zmM.Z0();
                        }
                    }
                }
                this.a = i;
                MutableLiveData<JSONObject> pageSelectLiveData = this.b.getPageSelectLiveData();
                JSONObject jSONObjectPut = new JSONObject().put("position", i);
                C945403g1 model = this.b.getModel();
                if (model != null && (ditoViewPagerDataLIZJ = model.LIZJ()) != null && (pageData = ditoViewPagerDataLIZJ.getPageData()) != null) {
                    ditoPagerData = pageData.get(i);
                }
                pageSelectLiveData.setValue(jSONObjectPut.put("page_data", ditoPagerData));
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) {
                InterfaceC1913270zmM interfaceC1913270zmM;
                C1913250zmK adapter = this.b.getAdapter();
                if (adapter != null) {
                    Collection<Fragment> collectionValues = adapter.c.values();
                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                    for (ActivityResultCaller activityResultCaller : collectionValues) {
                        if ((activityResultCaller instanceof InterfaceC1913270zmM) && (interfaceC1913270zmM = (InterfaceC1913270zmM) activityResultCaller) != null) {
                            interfaceC1913270zmM.LLJJL();
                        }
                    }
                }
                this.b.getPageScrolledLiveData().setValue(new JSONObject().put("position", i).put("positionOffset", Float.valueOf(f)).put("positionOffsetPixels", i2));
            }
        });
        getSetCurrentLiveData().observe(this, new C945603g3(new ALambdaS921S0100000_37(this, 204)));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        DitoViewPagerData ditoViewPagerDataLIZJ;
        List<DitoPagerData> pageData;
        String defaultPageID;
        DitoViewPagerData ditoViewPagerDataLIZJ2;
        List<DitoPagerData> pageData2;
        DitoViewPagerData ditoViewPagerDataLIZJ3;
        DitoViewPagerConfig config;
        DitoViewPagerData ditoViewPagerDataLIZJ4;
        super.LJJJJI();
        if (this.C.getAdapter() == null) {
            DitoFragment ditoFragment = getDitoViewModel().a;
            if (ditoFragment == null) {
                return;
            }
            ViewPager2 viewPager2 = this.C;
            Map<String, Function1<Map<String, ? extends Object>, Fragment>> pageMap = getPageMap();
            C945403g1 model = getModel();
            if (model != null) {
                ditoViewPagerDataLIZJ4 = model.LIZJ();
            } else {
                ditoViewPagerDataLIZJ4 = null;
            }
            C1913250zmK c1913250zmK = new C1913250zmK(pageMap, ditoViewPagerDataLIZJ4, ditoFragment);
            this.w = c1913250zmK;
            viewPager2.setAdapter(c1913250zmK);
            getViewPagerReady().setValue(new JSONObject().put("view", this.C));
        }
        C945403g1 model2 = getModel();
        int size = 0;
        if (model2 != null && (ditoViewPagerDataLIZJ = model2.LIZJ()) != null && (pageData = ditoViewPagerDataLIZJ.getPageData()) != null) {
            int i = 0;
            for (DitoPagerData ditoPagerData : pageData) {
                C945403g1 model3 = getModel();
                if (model3 != null && (ditoViewPagerDataLIZJ3 = model3.LIZJ()) != null && (config = ditoViewPagerDataLIZJ3.getConfig()) != null) {
                    defaultPageID = config.getDefaultPageID();
                } else {
                    defaultPageID = null;
                }
                if (Intrinsics.areEqual(defaultPageID, ditoPagerData.getPage_id())) {
                    if (i != -1) {
                        C945403g1 model4 = getModel();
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

    public final void setAdapter(C1913250zmK c1913250zmK) {
        this.w = c1913250zmK;
    }

    @Override // X.C16WP
    public final RecyclerView LJIILL(View view) {
        return C1002980c69.LIZ(this, view);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.v.DitoViewPagerView", "com_bytedance_ies_ugc_aweme_dito_view_DitoViewPagerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C16WP
    public final void LJJIIJZLJL(RecyclerView rv, ListEdge listEdge, int i) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(listEdge, "listEdge");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DitoViewPagerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.v = this;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 73));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 72));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 71));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 74));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 75));
        this.C = new ViewPager2(context);
    }
}
