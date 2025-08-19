package com.ss.android.ugc.aweme.tools.infini.selectframe.preview;

import X.C0SYK;
import X.C677930Qbk;
import X.C680150QfK;
import X.C680170QfM;
import X.C766730Tvg;
import X.InterfaceC680210QfQ;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.selectframe.SelectFrameEditData;
import com.ss.android.ugc.aweme.tools.infini.selectframe.preview.SelectFramePreviewScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes11.dex */
public final class SelectFramePreviewScene extends UIScene<C766730Tvg, C677930Qbk> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public SurfaceView b;
    public ViewGroup c;
    public final C680150QfK d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SelectFramePreviewScene.class, "selectFrameEditData", "getSelectFrameEditData()Lcom/ss/android/ugc/aweme/shortvideo/selectframe/SelectFrameEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    public SelectFramePreviewScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.d = C680170QfM.LIZ(diContainer, SelectFrameEditData.class);
    }

    @Override // com.bytedance.als.ui.UIScene, X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.selectframe.preview.SelectFramePreviewScene.onCreate.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C766730Tvg) obj).LIZJ);
            }
        }).observe(this, Lifecycle.State.STARTED, new ALambdaS902S0100000_18(this, 753));
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(final View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (ViewGroup) findViewById(R.id.zki);
        SurfaceView surfaceView = (SurfaceView) findViewById(R.id.u8m);
        this.b = surfaceView;
        if (surfaceView != null) {
            getUiActions().LIZ.invoke(surfaceView);
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Tvf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Pair pair;
                SelectFramePreviewScene selectFramePreviewScene = this.a;
                int height = view.getHeight();
                int width = view.getWidth();
                float f = width;
                float f2 = height;
                float f3 = f / f2;
                C680150QfK c680150QfK = selectFramePreviewScene.d;
                KProperty<?>[] kPropertyArr = SelectFramePreviewScene.e;
                float videoWidth = ((SelectFrameEditData) c680150QfK.getValue(selectFramePreviewScene, kPropertyArr[0])).getVideoWidth() / ((SelectFrameEditData) selectFramePreviewScene.d.getValue(selectFramePreviewScene, kPropertyArr[0])).getVideoHeight();
                if (videoWidth < f3) {
                    pair = TuplesKt.to(Integer.valueOf(height), Integer.valueOf((int) (f2 * videoWidth)));
                } else {
                    pair = TuplesKt.to(Integer.valueOf((int) (f / videoWidth)), Integer.valueOf(width));
                }
                int iIntValue = ((Number) pair.getFirst()).intValue();
                int iIntValue2 = ((Number) pair.getSecond()).intValue();
                ViewGroup viewGroup = selectFramePreviewScene.c;
                if (viewGroup != null) {
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = iIntValue;
                        layoutParams.width = iIntValue2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                ViewGroup viewGroup2 = selectFramePreviewScene.c;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, selectFramePreviewScene.b);
                    SurfaceView surfaceView2 = new SurfaceView(selectFramePreviewScene.getSceneContext());
                    viewGroup2.addView(surfaceView2);
                    selectFramePreviewScene.getUiActions().LIZIZ.invoke(surfaceView2);
                    selectFramePreviewScene.b = surfaceView2;
                }
            }
        });
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Application application;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        Activity activity = getActivity();
        if (activity != null && (application = activity.getApplication()) != null) {
            C0SYK.LIZIZ(application);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e37, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
