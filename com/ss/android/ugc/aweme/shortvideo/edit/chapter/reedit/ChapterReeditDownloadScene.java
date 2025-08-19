package com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit;

import X.AbstractC2274651Dts;
import X.C2259911DQs;
import X.C679090Qdc;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC763980TrF;
import Y.ACListenerS25S0200000_12;
import Y.ACListenerS31S0200000_18;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.CircleProgressDrawable;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterReeditData;
import com.ss.android.ugc.aweme.shortvideo.chapter.InfiniChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterAsyncV2Experiment;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class ChapterReeditDownloadScene extends AbstractC2274651Dts implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public static final float k;
    public static final float l;
    public final ObjectContainer a;
    public final InfiniChapterEditData b;
    public final C680150QfK c;
    public final C680150QfK d;
    public TextView e;
    public ImageView f;
    public CircleProgressDrawable g;
    public ViewGroup h;
    public ViewGroup i;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final ChapterVideoDownLoadComponent LLJJIJIIJIL() {
        return (ChapterVideoDownLoadComponent) this.d.getValue(this, j[1]);
    }

    public final void LLJJIJIL() {
        ((ArrayList) LLJJIJIIJIL().c).add(new ChapterReeditDownloadScene$initAction$1(this));
        ((ArrayList) LLJJIJIIJIL().d).add(new ChapterReeditDownloadScene$initAction$2(this));
        ((ArrayList) LLJJIJIIJIL().e).add(new ChapterReeditDownloadScene$initAction$3(this));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ChapterReeditDownloadScene.class, "naviApiComponent", "getNaviApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterNaviApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ChapterReeditDownloadScene.class, "downloadComponent", "getDownloadComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/reedit/ChapterVideoDownLoadComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 460, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 390, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public ChapterReeditDownloadScene(ObjectContainer diContainer, InfiniChapterEditData chapterEditData) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(chapterEditData, "chapterEditData");
        this.a = diContainer;
        this.b = chapterEditData;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC763980TrF.class);
        this.d = C680170QfM.LIZ(diContainer, ChapterVideoDownLoadComponent.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        String strLIZJ;
        UrlModel coverDownloadUrl;
        UrlModel coverDownloadUrl2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.i = (ViewGroup) findViewById(R.id.pu5);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) findViewById(R.id.m9k);
        ChapterReeditData chapterReeditData = this.b.getChapterReeditData();
        if (chapterReeditData != null && (coverDownloadUrl2 = chapterReeditData.getCoverDownloadUrl()) != null) {
            strLIZJ = C2259911DQs.LIZJ(coverDownloadUrl2);
        } else {
            strLIZJ = null;
        }
        ChapterReeditData chapterReeditData2 = this.b.getChapterReeditData();
        if (chapterReeditData2 != null && (coverDownloadUrl = chapterReeditData2.getCoverDownloadUrl()) != null) {
            float fIntValue = coverDownloadUrl.getWidth().intValue() / coverDownloadUrl.getHeight().intValue();
            if (fIntValue <= 1.0f) {
                if (simpleDraweeView != null) {
                    ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
                    if (layoutParams != null) {
                        float f = k;
                        layoutParams.height = (int) f;
                        layoutParams.width = (int) (f * fIntValue);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                if (SmartChapterAsyncV2Experiment.LIZ()) {
                    if (simpleDraweeView != null) {
                        C679090Qdc.LIZJ(simpleDraweeView, 0, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0, 0);
                    }
                } else if (simpleDraweeView != null) {
                    C679090Qdc.LIZJ(simpleDraweeView, 0, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + UIUtils.getStatusBarHeight(getActivity())), 0, 0);
                }
            } else if (simpleDraweeView != null) {
                ViewGroup.LayoutParams layoutParams2 = simpleDraweeView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = (int) (l / fIntValue);
                    layoutParams2.width = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
        }
        AVFrescoHelper.bindImage(simpleDraweeView, strLIZJ);
        this.e = (TextView) findViewById(R.id._1wu_res_0x7f0ab559);
        this.f = (ImageView) findViewById(R.id.mp9);
        View viewFindViewById = findViewById(R.id.cic);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS25S0200000_12(viewFindViewById, this, 27));
        }
        Context contextRequireSceneContext = requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        CircleProgressDrawable circleProgressDrawable = new CircleProgressDrawable(contextRequireSceneContext);
        this.g = circleProgressDrawable;
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setImageDrawable(circleProgressDrawable);
        }
        CircleProgressDrawable circleProgressDrawable2 = this.g;
        if (circleProgressDrawable2 != null) {
            circleProgressDrawable2.setProgress(0);
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setText("0%");
        }
        this.h = (ViewGroup) findViewById(R.id.wa1);
        View viewFindViewById2 = findViewById(R.id.ckc);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS25S0200000_12(viewFindViewById2, this, 28));
        }
        View viewFindViewById3 = findViewById(R.id.ckd);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS31S0200000_18(viewFindViewById3, this, 1));
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            ViewExtensionsKt.makeGone(viewGroup);
        }
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 != null) {
            ViewExtensionsKt.LJIIIIZZ(viewGroup2);
        }
        LLJJIJIL();
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0195, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
