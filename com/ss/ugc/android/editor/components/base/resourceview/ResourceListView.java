package com.ss.ugc.android.editor.components.base.resourceview;

import X.C0BR0;
import X.C0SV0;
import X.C0SV8;
import X.C0SV9;
import X.C0SVA;
import X.C0XNL;
import X.C723210SIi;
import X.C726360SUl;
import X.C726370SUm;
import X.C726380SUn;
import X.InterfaceC726420SUr;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.EditorSDK;
import com.ss.ugc.android.editor.base.resource.ResourceItem;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes10.dex */
public final class ResourceListView extends FrameLayout implements CoroutineScope {
    public Map<Integer, View> a;
    public RecyclerView b;
    public final InterfaceC726420SUr c;
    public final C0BR0 d;
    public C726360SUl e;
    public ResourceListAdapter f;
    public C0SVA g;
    public C0SV9 h;
    public C0SV8 i;
    public String j;
    public int k;
    public final Function1<SparseArray<View>, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final CoroutineContext f14140m;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResourceListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.f14140m;
    }

    public final RecyclerView getRecyclerView() {
        return this.b;
    }

    public final ResourceListAdapter getResourceListAdapter() {
        return this.f;
    }

    public final void LIZJ() {
        LIZ(R.id.pws).setVisibility(8);
        ((ImageView) LIZ(R.id.p8o)).setVisibility(8);
        LIZ(R.id.hu__res_0x7f0a369e).setVisibility(8);
        LIZ(R.id.v5s).setVisibility(0);
    }

    public final void LJ() {
        LIZ(R.id.pws).setVisibility(8);
        LIZ(R.id.hu__res_0x7f0a369e).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.hu__res_0x7f0a369e), new ACListenerS40S0100000_2(this, 4497));
        LIZ(R.id.v5s).setVisibility(8);
    }

    public final void LJFF() {
        LIZ(R.id.pws).setVisibility(0);
        LIZ(R.id.hu__res_0x7f0a369e).setVisibility(8);
        LIZ(R.id.v5s).setVisibility(8);
        ((ImageView) LIZ(R.id.p8o)).setVisibility(0);
        LottieCompositionFactory.fromAsset(getContext(), ThemeStore.LJIIIIZZ().LJ).addListener(new LottieListener() { // from class: X.0SV5
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                LottieComposition lottieComposition = (LottieComposition) obj;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) this.LIZ.LIZ(R.id.p8o);
                if (lottieAnimationView != null) {
                    lottieAnimationView.setComposition(lottieComposition);
                }
                LottieAnimationView lottieAnimationView2 = (LottieAnimationView) this.LIZ.LIZ(R.id.p8o);
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.playAnimation();
                }
            }
        });
    }

    public final void LIZIZ() {
        List<ResourceItem> listLIZJ;
        C726360SUl c726360SUl = this.e;
        if (c726360SUl != null && this.c != null) {
            if (!Intrinsics.areEqual(c726360SUl.LIZJ, "ratio") && !Intrinsics.areEqual(c726360SUl.LIZJ, "adjust") && !Intrinsics.areEqual(c726360SUl.LIZJ, "canvas_blur")) {
                if (c726360SUl.LIZLLL) {
                    Intrinsics.checkNotNull(c726360SUl.LJ);
                    if (!StringsKt__StringsKt.isBlank(r0)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        InterfaceC726420SUr interfaceC726420SUr = this.c;
                        String str = c726360SUl.LIZJ;
                        Intrinsics.checkNotNull(str);
                        interfaceC726420SUr.LJI(str, c726360SUl.LJ, new C726370SUm(this, jCurrentTimeMillis));
                        return;
                    }
                    return;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                InterfaceC726420SUr interfaceC726420SUr2 = this.c;
                String str2 = c726360SUl.LIZJ;
                Intrinsics.checkNotNull(str2);
                interfaceC726420SUr2.LIZ(str2, c726360SUl.LJFF, new C726380SUn(this, jCurrentTimeMillis2));
                return;
            }
            String str3 = c726360SUl.LIZJ;
            if (Intrinsics.areEqual(str3, "ratio")) {
                listLIZJ = this.c.LJIIIIZZ(c726360SUl.LJIILIIL);
            } else if (Intrinsics.areEqual(str3, "canvas_blur")) {
                listLIZJ = this.c.LJIIIZ();
            } else {
                listLIZJ = this.c.LIZJ();
            }
            LIZJ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
            Iterator<T> it = listLIZJ.iterator();
            while (it.hasNext()) {
                arrayList.add(new C0SV0((ResourceItem) it.next(), 14));
            }
            setupList(arrayList);
            C0SVA c0sva = this.g;
            if (c0sva == null) {
                return;
            }
            c0sva.LIZ();
        }
    }

    public final void setOnItemClickListener(C0SV9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    public final void setResourceListInitListener(C0SVA initListener) {
        Intrinsics.checkNotNullParameter(initListener, "initListener");
        this.g = initListener;
    }

    public final void setResourceListMobListener(C0SV8 mobListener) {
        Intrinsics.checkNotNullParameter(mobListener, "mobListener");
        this.i = mobListener;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.com7.ba.resourceview.ResourceListView", "com_ss_ugc_android_editor_components_base_resourceview_ResourceListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setupList(List<C0SV0> list) {
        ResourceListAdapter resourceListAdapter = this.f;
        if (resourceListAdapter != null) {
            Intrinsics.checkNotNullParameter(list, "list");
            resourceListAdapter.e.clear();
            if (resourceListAdapter.a.LJI.LIZ) {
                ResourceItem resourceItem = new ResourceItem();
                resourceItem.setName("无");
                resourceItem.setIcon("");
                resourceItem.setPath("");
                resourceListAdapter.e.add(new C0SV0(resourceItem, 10));
            }
            resourceListAdapter.e.addAll(list);
            if (resourceListAdapter.a.LJIIJJI.LIZ) {
                ResourceItem resourceItem2 = new ResourceItem();
                resourceItem2.setName("自定义");
                resourceItem2.setIcon("");
                resourceItem2.setPath("");
                C0SV0 c0sv0 = new C0SV0(resourceItem2, 10);
                if (resourceListAdapter.a.LJI.LIZ) {
                    resourceListAdapter.e.add(1, c0sv0);
                } else {
                    resourceListAdapter.e.add(0, c0sv0);
                }
            }
            resourceListAdapter.notifyDataSetChanged();
        }
    }

    public static void LIZLLL(ResourceListView resourceListView, String currentResourcePath) {
        resourceListView.getClass();
        Intrinsics.checkNotNullParameter(currentResourcePath, "currentResourcePath");
        ResourceListAdapter resourceListAdapter = resourceListView.f;
        if (resourceListAdapter != null) {
            Iterator<C0SV0> it = resourceListAdapter.e.iterator();
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                C0SV0 next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0SV0 c0sv0 = next;
                if (Intrinsics.areEqual(c0sv0.LIZ.getPath(), currentResourcePath)) {
                    c0sv0.LIZJ = true;
                    i = i2;
                } else {
                    c0sv0.LIZJ = false;
                }
                i2 = i3;
            }
            resourceListAdapter.notifyItemChanged(i);
            int i4 = resourceListView.k;
            if (i != i4) {
                resourceListAdapter.notifyItemChanged(i4);
                resourceListView.k = i;
                RecyclerView recyclerView = resourceListView.b;
                if (recyclerView != null) {
                    recyclerView.scrollToPosition(i);
                }
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ResourceListView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = new LinkedHashMap();
        Lazy<EditorSDK> lazy = EditorSDK.LIZLLL;
        this.c = C723210SIi.LIZ().LIZ().LIZ;
        this.d = new C0BR0();
        this.k = -1;
        this.l = new ALambdaS901S0100000_17(this, 986);
        this.f14140m = Dispatchers.getMain().plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null));
    }
}
