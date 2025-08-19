package com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C05U6;
import X.C0RSX;
import X.C1386310m4Q;
import X.C1386450m4e;
import X.C1386470m4g;
import X.C1386500m4j;
import X.C2268221DjV;
import X.C2276541Dwv;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.publish.EditorNextStepOpt;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishLayoutViewIds;
import com.ss.android.ugc.aweme.shortvideo.widget.AvDraftPublishView;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS119S0201000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes24.dex */
public final class BottomBarScene extends UIScene<C1386310m4Q, C1386450m4e> {
    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        super.onActivityCreated(bundle);
        if (getUiStates().getState().LIZ) {
            View viewInflate = ((ViewStub) requireViewById(R.id._46y_res_0x7f0ac9dc)).inflate();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ew8), new ACListenerS40S0100000_2(this, 3962));
            if (getUiStates().getState().LJ) {
                Drawable drawable = getResources().getDrawable(R.drawable.__res_0x7f08274a);
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ew9)).setCompoundDrawables(drawable, null, null, null);
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.he8)).setText(getUiStates().getState().LIZLLL);
            return;
        }
        final AvDraftPublishView avDraftPublishView = (AvDraftPublishView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((ViewStub) requireViewById(R.id._46u_res_0x7f0ac9d8)).inflate(), R.id.gh__res_0x7f0a2e4d);
        if (C2268221DjV.LIZ().LJJLIIIJLJLI().enableFontScaleModeInCamera() && !StudioCreateCameraSpecificationsRecord.LIZ()) {
            C0RSX c0rsxLJJLIIIJLJLI = C2268221DjV.LIZ().LJJLIIIJLJLI();
            Intrinsics.checkNotNull(avDraftPublishView);
            c0rsxLJJLIIIJLJLI.zoomView(avDraftPublishView, false);
        }
        if (!getUiStates().getState().LIZIZ && avDraftPublishView != null) {
            View view = avDraftPublishView.a;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = avDraftPublishView.c;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        if (getUiStates().getState().LJI && avDraftPublishView != null) {
            avDraftPublishView.LJ();
        }
        C1386470m4g c1386470m4g = getUiStates().getState().LIZJ;
        Intrinsics.checkNotNull(avDraftPublishView);
        LLJJIJIL(c1386470m4g, avDraftPublishView);
        avDraftPublishView.LIZJ(new ALambdaS860S0100000_29(this, 710));
        avDraftPublishView.LIZIZ(new ALambdaS860S0100000_29(this, 711));
        final ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 712);
        C05U6.LIZ(avDraftPublishView.f);
        View view3 = avDraftPublishView.f;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0TJD
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view4) {
                    avDraftPublishView.setClickPublishTime(System.currentTimeMillis());
                    aLambdaS860S0100000_29.invoke();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1000L);
                }
            });
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarScene$initViews$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1386310m4Q) obj).LIZJ;
            }
        }, null, new ALambdaS502S0200000_29(this, avDraftPublishView, 81), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarScene$initViews$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1386310m4Q) obj).LJII;
            }
        }, null, new ALambdaS913S0100000_29(avDraftPublishView, 538), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarScene$initViews$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1386310m4Q) obj).LJIIIIZZ);
            }
        }, null, new ALambdaS502S0200000_29(avDraftPublishView, this, 80), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.BottomBarScene$initViews$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1386310m4Q) obj).LJI);
            }
        }, null, new ALambdaS902S0100000_18(avDraftPublishView, 215), 2, null);
    }

    public static void LLJJIJIL(C1386470m4g c1386470m4g, AvDraftPublishView avDraftPublishView) {
        if (c1386470m4g == null) {
            return;
        }
        if (!c1386470m4g.LJI) {
            View view = avDraftPublishView.b;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        if (c1386470m4g.LJ) {
            if (c1386470m4g.LJII) {
                avDraftPublishView.setPublishIcon(c1386470m4g.LIZIZ);
                Integer num = c1386470m4g.LJIIIIZZ;
                if (num != null) {
                    avDraftPublishView.setPublishBackground(num.intValue());
                }
                avDraftPublishView.setPublishTextColor(c1386470m4g.LJIIJ);
            } else {
                avDraftPublishView.setPublishIcon(R.drawable.__res_0x7f082a1c);
            }
            avDraftPublishView.setPublishButtonText("发作品");
            avDraftPublishView.LIZLLL(c1386470m4g.LIZ, "发作品");
            if (c1386470m4g.LJIIIZ || c1386470m4g.LJIIJJI) {
                avDraftPublishView.setPublishButtonText(c1386470m4g.LIZ);
                avDraftPublishView.LIZLLL(c1386470m4g.LIZ, "");
            }
            if (c1386470m4g.LJFF) {
                avDraftPublishView.d.setCompoundDrawables(null, null, null, null);
                return;
            }
            return;
        }
        if (c1386470m4g.LIZJ) {
            avDraftPublishView.LJFF(c1386470m4g.LIZ, c1386470m4g.LIZLLL);
            return;
        }
        if (c1386470m4g.LJII) {
            avDraftPublishView.setPublishIcon(c1386470m4g.LIZIZ);
            Integer num2 = c1386470m4g.LJIIIIZZ;
            if (num2 != null) {
                avDraftPublishView.setPublishBackground(num2.intValue());
            }
            avDraftPublishView.setPublishTextColor(c1386470m4g.LJIIJ);
        } else {
            avDraftPublishView.setPublishIcon(R.drawable.__res_0x7f082a1c);
        }
        avDraftPublishView.setPublishButtonText(c1386470m4g.LIZ);
        avDraftPublishView.LIZLLL(c1386470m4g.LIZ, "");
    }

    public static final View LLJJIJIIJIL(int i, LayoutInflater layoutInflater, ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (EditorNextStepOpt.LIZ().getPublishBottomBarLoadOpt()) {
            if (!getUiStates().getState().LIZ && getUiStates().getState().LJFF) {
                View viewLLJJIJIIJIL = LLJJIJIIJIL(R.layout.__res_0x7f0d2e6c, inflater, container);
                Intrinsics.checkNotNull(viewLLJJIJIIJIL, "null cannot be cast to non-null type android.view.ViewGroup");
                viewGroup2 = (ViewGroup) viewLLJJIJIIJIL;
            } else {
                int iLIZ = PublishLayoutViewIds.LIZ("scene_publish_bottom_bar");
                if (C1386500m4j.LIZ(iLIZ, "BottomBarScene")) {
                    Activity activityRequireActivity = requireActivity();
                    Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
                    View viewLIZIZ = C1386500m4j.LIZIZ(iLIZ, activityRequireActivity, "BottomBarScene", new ALambdaS119S0201000_29(iLIZ, inflater, container, 2));
                    Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
                    viewGroup2 = (ViewGroup) viewLIZIZ;
                } else {
                    View viewLLJJIJIIJIL2 = LLJJIJIIJIL(iLIZ, inflater, container);
                    Intrinsics.checkNotNull(viewLLJJIJIIJIL2, "null cannot be cast to non-null type android.view.ViewGroup");
                    viewGroup2 = (ViewGroup) viewLLJJIJIIJIL2;
                }
            }
            Context sceneContext = getSceneContext();
            if (sceneContext != null && StudioCreateCameraSpecificationsRecord.LIZ() && !C2276541Dwv.LIZLLL(sceneContext)) {
                viewGroup2.setPadding(viewGroup2.getPaddingLeft(), viewGroup2.getPaddingTop(), viewGroup2.getPaddingRight(), 0);
            }
            return viewGroup2;
        }
        int iLIZ2 = PublishLayoutViewIds.LIZ("scene_publish_bottom_bar");
        if (C1386500m4j.LIZ(iLIZ2, "BottomBarScene")) {
            Activity activityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity2, "requireActivity(...)");
            View viewLIZIZ2 = C1386500m4j.LIZIZ(iLIZ2, activityRequireActivity2, "BottomBarScene", new ALambdaS119S0201000_29(iLIZ2, inflater, container, 1));
            Intrinsics.checkNotNull(viewLIZIZ2, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewLIZIZ2;
        } else {
            View viewLLJJIJIIJIL3 = LLJJIJIIJIL(iLIZ2, inflater, container);
            Intrinsics.checkNotNull(viewLLJJIJIIJIL3, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewLLJJIJIIJIL3;
        }
        if (!getUiStates().getState().LIZ && getUiStates().getState().LJFF) {
            viewGroup.setPadding((int) UIUtils.dip2Px(8.0f), (int) UIUtils.dip2Px(16.0f), (int) UIUtils.dip2Px(8.0f), (int) UIUtils.dip2Px(11.0f));
        }
        Context sceneContext2 = getSceneContext();
        if (sceneContext2 != null && StudioCreateCameraSpecificationsRecord.LIZ() && !C2276541Dwv.LIZLLL(sceneContext2)) {
            viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), 0);
        }
        return viewGroup;
    }
}
