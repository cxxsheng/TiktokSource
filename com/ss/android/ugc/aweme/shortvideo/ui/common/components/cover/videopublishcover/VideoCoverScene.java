package com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover;

import X.C1386500m4j;
import X.C759720TkN;
import X.C763990TrG;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.facebook.drawee.drawable.ArrayDrawable;
import com.facebook.drawee.drawable.ForwardingDrawable;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RootDrawable;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.property.PublishNewPreviewOptimizeExperiment;
import com.ss.android.ugc.aweme.settings.PublishSelectedCoverOptExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.panel.CoverDiagnosePanel;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS97S0201000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes11.dex */
public final class VideoCoverScene extends UIScene<C763990TrG, C759720TkN> {
    public static final /* synthetic */ int g = 0;
    public SimpleDraweeView a;
    public TextView b;
    public SimpleDraweeView c;
    public DmtTextView d;
    public View e;
    public View f;

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
    }

    public final Uri LLJJIJIIJIL(String str) {
        if (str != null && str.length() != 0) {
            if (FileAdapterUtils.LJIJJLI(str)) {
                return Uri.parse(str);
            }
            return Uri.fromFile(new File(str));
        }
        return null;
    }

    public final void LLJJIJIL(SimpleDraweeView simpleDraweeView) {
        GenericDraweeHierarchy hierarchy;
        Drawable topLevelDrawable;
        Drawable drawable;
        if (simpleDraweeView != null && (hierarchy = simpleDraweeView.getHierarchy()) != null && (topLevelDrawable = hierarchy.getTopLevelDrawable()) != null && (topLevelDrawable instanceof RootDrawable)) {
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
        SimpleDraweeView simpleDraweeView = this.a;
        if (simpleDraweeView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS40S0100000_2(this, 3969));
        }
        View view = this.f;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 3970));
        }
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.VideoCoverScene.onActivityCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C763990TrG) obj).LIZIZ;
            }
        }, null, new ALambdaS902S0100000_18(this, 239), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.VideoCoverScene.onActivityCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C763990TrG) obj).LIZJ;
            }
        }, null, new ALambdaS902S0100000_18(this, ReportExperiment.MASK_REPORT), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.VideoCoverScene.onActivityCreated.7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C763990TrG) obj).LIZLLL;
            }
        }, null, new ALambdaS902S0100000_18(this, 241), 2, null);
        if (getUiStates().getState().LIZ && !PublishNewPreviewOptimizeExperiment.LIZ()) {
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.VideoCoverScene.onActivityCreated.9
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C763990TrG) obj).LJIIIIZZ;
                }
            }, null, new ALambdaS902S0100000_18(this, 237), 2, null);
        }
        if (PublishSelectedCoverOptExperiment.LIZJ() || getUiStates().getState().LIZ) {
            UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.components.cover.videopublishcover.VideoCoverScene.onActivityCreated.11
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C763990TrG) obj).LJII;
                }
            }, null, new ALambdaS902S0100000_18(this, 238), 2, null);
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getUiStates().getState().LIZ) {
            View view3 = ViewGroupKt.get((ViewGroup) view, 0);
            this.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.lim);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.dnk);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.lio);
            this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            this.a = (SimpleDraweeView) requireViewById(R.id.fdu);
            this.b = (TextView) requireViewById(R.id.djn);
            this.c = (SimpleDraweeView) requireViewById(R.id.vlb);
            this.d = (DmtTextView) requireViewById(R.id._24d_res_0x7f0abcd5);
            this.e = requireViewById(R.id.kf__res_0x7f0a4712);
            this.f = requireViewById(R.id.dnk);
        }
        if (!getUiStates().getState().LJ && (view2 = this.f) != null) {
            ViewExtensionsKt.makeGone(view2);
        }
        DuxBasicPanel duxBasicPanel = CoverDiagnosePanel.LIZ;
        CoverDiagnosePanel.LJI = null;
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (getUiStates().getState().LIZ) {
            i = R.layout.__res_0x7f0d0332;
        } else {
            i = R.layout.__res_0x7f0d2e80;
        }
        if (C1386500m4j.LIZ(i, "VideoCoverScene")) {
            Activity activityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            View viewLIZIZ = C1386500m4j.LIZIZ(i, activityRequireActivity, "VideoCoverScene", new ALambdaS97S0201000_1(i, inflater, container, 4));
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            return (ViewGroup) viewLIZIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
