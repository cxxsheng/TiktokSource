package com.ss.android.ugc.aweme.jingxuan;

import X.C1251104oE;
import X.C764000TrH;
import Y.ACListenerS40S0100000_2;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.drawable.ArrayDrawable;
import com.facebook.drawee.drawable.ForwardingDrawable;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RootDrawable;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.EditorNextStepOpt;
import com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public final class JingXuanVideoPublishCoverScene extends UIScene<C764000TrH, C1251104oE> {
    public SmartImageView a;
    public View b;
    public SmartImageView c;
    public View d;
    public View e;
    public View f;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
    }

    public final void LLJJIJIIJIL(SimpleDraweeView simpleDraweeView) {
        GenericDraweeHierarchy hierarchy;
        Drawable topLevelDrawable;
        Drawable drawable;
        if (simpleDraweeView != null && EditorNextStepOpt.LIZ().getPublishBackupCoverOpt() && (hierarchy = simpleDraweeView.getHierarchy()) != null && (topLevelDrawable = hierarchy.getTopLevelDrawable()) != null && (topLevelDrawable instanceof RootDrawable)) {
            Drawable current = ((ForwardingDrawable) topLevelDrawable).getCurrent();
            if ((current instanceof ArrayDrawable) && (drawable = ((ArrayDrawable) current).getDrawable(2)) != null && simpleDraweeView.getWidth() != 0 && simpleDraweeView.getHeight() != 0) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(simpleDraweeView.getWidth(), simpleDraweeView.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                drawable.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                BitmapDrawable bitmapDrawable = new BitmapDrawable(simpleDraweeView.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                GenericDraweeHierarchy hierarchy2 = simpleDraweeView.getHierarchy();
                if (hierarchy2 != null) {
                    hierarchy2.setFadeDuration(0);
                    hierarchy2.setPlaceholderImage(bitmapDrawable);
                }
            }
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        View view = this.f;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3010));
        }
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.jingxuan.JingXuanVideoPublishCoverScene.onActivityCreated.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C764000TrH) obj).LIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 57), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.jingxuan.JingXuanVideoPublishCoverScene.onActivityCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C764000TrH) obj).LIZIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 58), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.jingxuan.JingXuanVideoPublishCoverScene.onActivityCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C764000TrH) obj).LIZJ;
            }
        }, null, new ALambdaS902S0100000_18(this, 59), 2, null);
        if (PublishSelectedCoverOptExperiment.LIZJ()) {
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.jingxuan.JingXuanVideoPublishCoverScene.onActivityCreated.8
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C764000TrH) obj).LJ;
                }
            }, null, new ALambdaS902S0100000_18(this, 60), 2, null);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.a = (SmartImageView) requireViewById(R.id.fdu);
        this.b = requireViewById(R.id.phd);
        this.c = (SmartImageView) requireViewById(R.id.vlb);
        this.d = requireViewById(R.id.dn_);
        this.e = requireViewById(R.id.ppq);
        this.f = requireViewById(R.id.ixx);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e81, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
