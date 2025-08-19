package com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag;

import X.C0TMB;
import X.C1386500m4j;
import X.C2311141FRt;
import X.C680150QfK;
import X.C680170QfM;
import X.C770100U2r;
import X.C770120U2t;
import X.InterfaceC680210QfQ;
import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.FixCameraPerformanceStatistic;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishLayoutViewIds;
import com.ss.android.ugc.aweme.video.hashtag.RecommendHashTagListGuideLayout;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS110S0201000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class HorizontalHashTagScene extends UIScene<C770100U2r, C770120U2t> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public RecommendHashTagListGuideLayout c;
    public RecyclerView d;
    public final Lazy e;
    public Animator f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HorizontalHashTagScene.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    public HorizontalHashTagScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, C0TMB.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, CameraPositionSearchWaitTime.DEFAULT));
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View viewRequireViewById = requireViewById(R.id.vlo);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        RecommendHashTagListGuideLayout recommendHashTagListGuideLayout = (RecommendHashTagListGuideLayout) viewRequireViewById;
        this.c = recommendHashTagListGuideLayout;
        RecyclerView recyclerView = null;
        if (recommendHashTagListGuideLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideLayout");
            recommendHashTagListGuideLayout = null;
        }
        recommendHashTagListGuideLayout.setCreationId(getUiStates().getState().LIZ.getCreationId());
        View viewRequireViewById2 = requireViewById(R.id.kqr);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewRequireViewById2;
        this.d = recyclerView2;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hashTagList");
        } else {
            recyclerView = recyclerView2;
        }
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNull(context);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        recyclerView.setAdapter((RecyclerView.Adapter) this.e.getValue());
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Tg
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                float f;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (parent.getChildAdapterPosition(view) == 0) {
                    f = 16.0f;
                } else {
                    f = 8.0f;
                }
                outRect.set((int) UIUtils.dip2Px(f), 0, 0, (int) UIUtils.dip2Px(16.0f));
            }
        });
        if (FixCameraPerformanceStatistic.LIZ()) {
            recyclerView.addOnScrollListener(C2311141FRt.LIZIZ("publish_horizontal_hash_tag", "scroll-changed", "scroll_stop", null, new ALambdaS849S0100000_18(this, 201)));
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagScene.onActivityCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C770100U2r) obj).LIZIZ);
            }
        }, null, new ALambdaS902S0100000_18(this, 276), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagScene.onActivityCreated.9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C770100U2r) obj).LIZJ);
            }
        }, null, new ALambdaS902S0100000_18(this, 272), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagScene.onActivityCreated.11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C770100U2r) obj).LJFF;
            }
        }, null, new ALambdaS902S0100000_18(this, 273), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagScene.onActivityCreated.13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C770100U2r) obj).LIZLLL);
            }
        }, null, new ALambdaS902S0100000_18(this, 274), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag.HorizontalHashTagScene.onActivityCreated.15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C770100U2r) obj).LJ);
            }
        }, null, new ALambdaS902S0100000_18(this, 275), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        int iLIZ = PublishLayoutViewIds.LIZ("scene_publish_recommend_hashtag");
        if (C1386500m4j.LIZ(iLIZ, "HorizontalHashTagScene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C1386500m4j.LIZIZ(iLIZ, activityRequireActivity, "HorizontalHashTagScene", new ALambdaS110S0201000_18(iLIZ, inflater, container, 1));
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, iLIZ, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
