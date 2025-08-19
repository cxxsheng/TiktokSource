package com.bytedance.android.shopping.store.home.presenter.preview;

import X.AbstractC601570Nbs;
import X.C0DU9;
import X.C0NV6;
import X.C0XNL;
import X.C357840Dtj;
import X.C362780E4b;
import X.C601580Nbt;
import X.C601590Nbu;
import X.C602170Ncq;
import X.C602430NdG;
import X.InterfaceC601600Nbv;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.store.view.ECHeaderSlideIndicator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.ECShopHeaderVideoManager;
import com.bytedance.android.shopping.store.repository.vo.ShopHeaderVideoVO;
import com.bytedance.android.shopping.store.viewmodel.ShopStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ECShopVideoPreviewPresenter extends AbstractC601570Nbs<ShopHeaderVideoVO> implements View.OnClickListener, InterfaceC601600Nbv, ByteXGenericLifecycleObserver {
    public final int e;
    public ViewGroup f;
    public ViewGroup g;
    public ViewGroup h;
    public SimpleDraweeView i;
    public ViewGroup j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f7240m;
    public View n;
    public ECHeaderSlideIndicator o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final List<String> s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, String> f7241t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public ShopHeaderVideoVO x;
    public boolean y;

    @Override // X.AbstractC601570Nbs
    public final void LLJLLL() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final C601580Nbt LLL() {
        return (C601580Nbt) this.u.getValue();
    }

    public final ECShopHeaderVideoManager LLLFF() {
        return (ECShopHeaderVideoManager) this.w.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        ECShopHeaderVideoManager eCShopHeaderVideoManagerLLLFF;
        if (this.p && (eCShopHeaderVideoManagerLLLFF = LLLFF()) != null) {
            eCShopHeaderVideoManagerLLLFF.LJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ECShopHeaderVideoManager eCShopHeaderVideoManagerLLLFF = LLLFF();
        if (eCShopHeaderVideoManagerLLLFF != null) {
            ViewGroup viewGroup = this.h;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoSceneContainer");
                viewGroup = null;
            }
            eCShopHeaderVideoManagerLLLFF.LJI(viewGroup);
        }
        LLJL().removeObserver(this);
    }

    public final int LLLFFI() {
        int i;
        C601580Nbt c601580NbtLLL = LLL();
        if (c601580NbtLLL == null) {
            return 0;
        }
        if (c601580NbtLLL.LIZIZ.Cl1() && C0NV6.LIZ) {
            i = R.dimen.__res_0x7f070541;
        } else {
            i = R.dimen.__res_0x7f070540;
        }
        return PluginResourcesKt.pluginContext(c601580NbtLLL.LIZ, true).getResources().getDimensionPixelSize(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    @androidx.lifecycle.OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_RESUME)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResume() {
        /*
            r7 = this;
            X.0Nbt r0 = r7.LLL()
            r6 = 0
            if (r0 == 0) goto L5e
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r0 = r0.LIZIZ
            X.0NdG<java.lang.Float> r0 = r0.C1
            java.lang.Object r0 = r0.getValue()
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto L5c
            float r0 = r0.floatValue()
        L17:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            float r1 = r0.floatValue()
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L5e
            r5 = 1
        L26:
            r7.q = r6
            boolean r0 = r7.y
            if (r0 == 0) goto L4c
            boolean r0 = r7.r
            if (r0 == 0) goto L4c
            kotlin.Lazy r0 = r7.v
            java.lang.Object r0 = r0.getValue()
            X.0Nbu r0 = (X.C601590Nbu) r0
            if (r0 == 0) goto L4a
            com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel r0 = r0.LIZ
            X.0NdG<X.0Ncq> r4 = r0.z
            X.0Ncq r3 = new X.0Ncq
            com.bytedance.android.shopping.store.viewmodel.ShopStatus r2 = com.bytedance.android.shopping.store.viewmodel.ShopStatus.PREVIEW_EXPANDED
            r1 = 2
            r0 = 4
            r3.<init>(r0, r2, r1)
            r4.setValue(r3)
        L4a:
            r7.r = r6
        L4c:
            boolean r0 = r7.p
            if (r0 == 0) goto L5b
            if (r5 == 0) goto L5b
            com.bytedance.android.shopping.store.home.ECShopHeaderVideoManager r0 = r7.LLLFF()
            if (r0 == 0) goto L5b
            r0.LJII()
        L5b:
            return
        L5c:
            r0 = 0
            goto L17
        L5e:
            r5 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.preview.ECShopVideoPreviewPresenter.onResume():void");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJZ(this, view);
        } else {
            OperateMonitor.onClick(view, ECShopVideoPreviewPresenter.class.getName());
            LLJZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopVideoPreviewPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNull(fragment);
        this.e = C357840Dtj.LIZIZ(100);
        this.s = new ArrayList();
        this.f7241t = new LinkedHashMap();
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 425));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 424));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 426));
    }

    public final void LLJZIJLIL(int i) throws JSONException {
        String str;
        String str2;
        if (this.r) {
            return;
        }
        this.r = true;
        Context context = getQContext().context();
        if (i != 0 && i == 1) {
            str = "slide";
        } else {
            str = "click";
        }
        int i2 = 2;
        ViewGroup viewGroup = null;
        if (i == 1) {
            if (!this.q) {
                this.q = true;
                C601590Nbu c601590Nbu = (C601590Nbu) this.v.getValue();
                if (c601590Nbu != null) {
                    c601590Nbu.LIZ.z.setValue(new C602170Ncq(5, ShopStatus.HIDE, i2));
                }
                ECShopHeaderVideoManager eCShopHeaderVideoManagerLLLFF = LLLFF();
                if (eCShopHeaderVideoManagerLLLFF != null) {
                    ViewGroup viewGroup2 = this.h;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("videoSceneContainer");
                    } else {
                        viewGroup = viewGroup2;
                    }
                    eCShopHeaderVideoManagerLLLFF.LIZ(context, viewGroup, getFragment());
                }
            }
        } else {
            ECShopHeaderVideoManager eCShopHeaderVideoManagerLLLFF2 = LLLFF();
            if (eCShopHeaderVideoManagerLLLFF2 != null) {
                ViewGroup viewGroup3 = this.h;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoSceneContainer");
                } else {
                    viewGroup = viewGroup3;
                }
                eCShopHeaderVideoManagerLLLFF2.LIZ(context, viewGroup, getFragment());
            }
        }
        ECShopHeaderVideoManager eCShopHeaderVideoManagerLLLFF3 = LLLFF();
        Object obj = "";
        if (eCShopHeaderVideoManagerLLLFF3 == null || (str2 = eCShopHeaderVideoManagerLLLFF3.LIZIZ) == null) {
            str2 = "";
        }
        Object obj2 = ((LinkedHashMap) this.f7241t).get(str2);
        if (obj2 != null) {
            obj = obj2;
        }
        C601590Nbu c601590Nbu2 = (C601590Nbu) this.v.getValue();
        if (c601590Nbu2 != null) {
            c601590Nbu2.LIZ.u2.LJII.setValue(Boolean.TRUE);
            c601590Nbu2.LIZ.doEventAction("store_video_click", TuplesKt.to("video_id", str2), TuplesKt.to("click_type", str), TuplesKt.to("author_id", obj));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x027b  */
    @Override // X.AbstractC601570Nbs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLILLLLZIIL(com.bytedance.android.shopping.store.repository.vo.ShopHeaderVideoVO r19) {
        /*
            Method dump skipped, instructions count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.home.presenter.preview.ECShopVideoPreviewPresenter.LLJLILLLLZIIL(java.lang.Object):void");
    }

    public static void LLJZ(ECShopVideoPreviewPresenter eCShopVideoPreviewPresenter, View v) throws JSONException {
        C601580Nbt c601580NbtLLL;
        Boolean value;
        String str;
        C602430NdG<Boolean> c602430NdG;
        eCShopVideoPreviewPresenter.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C362780E4b.LIZ(v.getId()) && ((c601580NbtLLL = eCShopVideoPreviewPresenter.LLL()) == null || (!c601580NbtLLL.LIZIZ.f.isPreview()))) {
            int id = v.getId();
            if (id == R.id.g33) {
                ECShopHeaderVideoManager eCShopHeaderVideoManagerLLLFF = eCShopVideoPreviewPresenter.LLLFF();
                if (eCShopHeaderVideoManagerLLLFF != null) {
                    if (eCShopHeaderVideoManagerLLLFF.LIZJ()) {
                        eCShopHeaderVideoManagerLLLFF.LJIIIIZZ();
                    } else {
                        eCShopHeaderVideoManagerLLLFF.LIZLLL();
                    }
                }
                ECShopHeaderVideoManager eCShopHeaderVideoManagerLLLFF2 = eCShopVideoPreviewPresenter.LLLFF();
                String str2 = null;
                if (eCShopHeaderVideoManagerLLLFF2 != null && (c602430NdG = eCShopHeaderVideoManagerLLLFF2.LJFF) != null) {
                    value = c602430NdG.getValue();
                } else {
                    value = null;
                }
                C601590Nbu c601590Nbu = (C601590Nbu) eCShopVideoPreviewPresenter.v.getValue();
                if (c601590Nbu != null) {
                    Pair[] pairArr = new Pair[2];
                    ECShopHeaderVideoManager eCShopHeaderVideoManagerLLLFF3 = eCShopVideoPreviewPresenter.LLLFF();
                    if (eCShopHeaderVideoManagerLLLFF3 != null) {
                        str2 = eCShopHeaderVideoManagerLLLFF3.LIZIZ;
                    }
                    pairArr[0] = TuplesKt.to("video_id", str2);
                    if (Intrinsics.areEqual(value, Boolean.FALSE)) {
                        str = "on";
                    } else {
                        str = "off";
                    }
                    pairArr[1] = TuplesKt.to("status_to", str);
                    c601590Nbu.LIZ.doEventAction("store_video_audio_click", (Pair[]) Arrays.copyOf(pairArr, 2));
                }
            } else if (id == R.id.g32) {
                eCShopVideoPreviewPresenter.LLJZIJLIL(0);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + eCShopVideoPreviewPresenter.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.pre.pre2.ECShopVideoPreviewPresenter", "com_bytedance_android_shopping_store_home_presenter_preview_ECShopVideoPreviewPresenter_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC601600Nbv
    public final void LJLJI(float f, int i, int i2, boolean z, boolean z2) throws JSONException {
        int i3;
        int i4;
        if (f >= 1.0f) {
            i3 = 4;
        } else {
            i3 = 0;
        }
        ViewGroup viewGroup = this.f;
        ViewGroup viewGroup2 = null;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
            viewGroup = null;
        }
        if (viewGroup.getVisibility() != i3) {
            ViewGroup viewGroup3 = this.f;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
                viewGroup3 = null;
            }
            viewGroup3.setVisibility(i3);
        }
        ViewGroup viewGroup4 = this.g;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoContainerLayer");
            viewGroup4 = null;
        }
        if (viewGroup4.getVisibility() != i3) {
            ViewGroup viewGroup5 = this.g;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoContainerLayer");
                viewGroup5 = null;
            }
            viewGroup5.setVisibility(i3);
        }
        if (i3 == 0) {
            ECShopHeaderVideoManager eCShopHeaderVideoManagerLLLFF = LLLFF();
            if (eCShopHeaderVideoManagerLLLFF != null) {
                eCShopHeaderVideoManagerLLLFF.LJII();
            }
        } else {
            ECShopHeaderVideoManager eCShopHeaderVideoManagerLLLFF2 = LLLFF();
            if (eCShopHeaderVideoManagerLLLFF2 != null) {
                eCShopHeaderVideoManagerLLLFF2.LJ();
            }
        }
        if (f <= 0.0f && (i4 = -i) >= 0) {
            if (i4 > this.e && !this.r && i2 == 1) {
                LLJZIJLIL(1);
            }
            ViewGroup viewGroup6 = this.f;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoContainer");
            } else {
                viewGroup2 = viewGroup6;
            }
            C0DU9.LIZLLL(viewGroup2, LLLFFI() + i4);
        }
    }
}
