package com.ss.android.ugc.aweme.editSticker.text.effect;

import X.C02D4;
import X.C0T11;
import X.C0X0R;
import X.C1361860lQz;
import X.C1827820xYX;
import X.C287150B7e;
import X.C287160B7f;
import X.C744200T1b;
import X.InterfaceC744210T1c;
import Y.ACListenerS19S0200000_6;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextFontBean;
import com.ss.android.ugc.tools.AVViewConfig;
import com.ss.android.ugc.tools.effectplatform.api.DownloadUIState;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EffectTextAdapter extends RecyclerView.Adapter<EffectTextViewHolder> {
    public final List<EffectTextBean> a;
    public final InterfaceC744210T1c<EffectTextBean> b;
    public final InterfaceC744210T1c<EffectTextFontBean> c;
    public final Function2<EffectTextBean, EffectTextBean, Unit> d;
    public int e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    /* loaded from: classes52.dex */
    public final class EffectTextViewHolder extends RecyclerView.ViewHolder {
        public final C1827820xYX a;
        public final ImageView b;
        public DownloadUIState c;
        public final Lazy d;
        public final /* synthetic */ EffectTextAdapter e;

        public final void h2() {
            Object value = this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((ValueAnimator) value).cancel();
            this.b.setRotation(0.0f);
            this.b.setImageResource(R.drawable.__res_0x7f082796);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EffectTextViewHolder(EffectTextAdapter effectTextAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.e = effectTextAdapter;
            C1827820xYX c1827820xYX = (C1827820xYX) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.myb);
            this.a = c1827820xYX;
            this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mya);
            this.c = DownloadUIState.NOT_DOWNLOAD;
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 293));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1827820xYX, new ACListenerS19S0200000_6(this, effectTextAdapter, 85));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fca, parent, false);
        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 300);
        C1361860lQz c1361860lQz = new C1361860lQz(context);
        aLambdaS913S0100000_29.invoke(c1361860lQz);
        final Context context2 = c1361860lQz.LIZ;
        final boolean z = c1361860lQz.LIZIZ;
        final int i2 = c1361860lQz.LIZJ;
        final int i3 = c1361860lQz.LIZLLL;
        final int i4 = c1361860lQz.LJ;
        final boolean z2 = c1361860lQz.LJFF;
        final int i5 = c1361860lQz.LJI;
        final int i6 = c1361860lQz.LJII;
        final int i7 = c1361860lQz.LJIIIIZZ;
        final boolean z3 = c1361860lQz.LJIIIZ;
        final boolean z4 = c1361860lQz.LJIIJ;
        final int i8 = c1361860lQz.LJIIJJI;
        final int i9 = c1361860lQz.LJIIL;
        final int i10 = c1361860lQz.LJIILIIL;
        final int i11 = c1361860lQz.LJIILJJIL;
        C1827820xYX c1827820xYX = new C1827820xYX(context2, z, i2, i3, i4, z2, i5, i6, i7, z3, z4, i8, i9, i10, i11) { // from class: X.0OAH
            @Override // X.C1827820xYX
            public final View LJII(Context context3) {
                Intrinsics.checkNotNullParameter(context3, "context");
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                StyleTextView styleTextView = new StyleTextView(context3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(styleTextView, layoutParams);
                styleTextView.setGravity(17);
                styleTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context3.getResources(), R.color.__res_0x7f061c0f));
                return styleTextView;
            }

            @Override // X.C1827820xYX, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.ef.EffectTextImageTextView", "com_ss_android_ugc_aweme_editSticker_text_effect_EffectTextImageTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context2, z, 0, i2, i3, 0, 0, i4, z2, 0, 0, i5, i6, 0, 0, i7, 0, false, z3, z4, i8, i9, i10, i11, 0, false, false, false, 0, 0, false, false, false, false, false, false, false, false, null, false, -16554400, 255);
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        };
        if (AVViewConfig.LJII.LIZ().LIZIZ) {
            TextView textView = c1827820xYX.getTextView();
            if (textView != null) {
                textView.setTextSize(12.0f);
            }
            TextView textView2 = c1827820xYX.getTextView();
            if (textView2 != null) {
                C0X0R.LIZJ(textView2);
            }
        } else {
            TextView textView3 = c1827820xYX.getTextView();
            if (textView3 != null) {
                textView3.setTextSize(11.0f);
            }
            TextView textView4 = c1827820xYX.getTextView();
            if (textView4 != null) {
                textView4.setTypeface(Typeface.defaultFromStyle(0));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1827820xYX, new ViewGroup.LayoutParams(-2, -2));
        c1827820xYX.setId(R.id.myb);
        SceneContextHookUtil.setViewInvokePoint(c1827820xYX, "com.ss.android.ugc.aweme.editSticker.text.effect.EffectTextAdapter.onCreateViewHolder()");
        ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iyz)).addView(c1827820xYX, 0);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new EffectTextViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        DownloadUIState downloadUIState;
        EffectTextViewHolder viewHolder2 = (EffectTextViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        if (this.a.size() > i) {
            EffectTextBean effectTextBean = viewHolder2.e.a.get(i);
            C0T11 c0t11 = effectTextBean.LJ;
            if (c0t11.LIZIZ) {
                AVFrescoHelper.bindDrawableResource(viewHolder2.a.getImageView(), R.drawable.__res_0x7f082799);
            } else if (c0t11.LIZ()) {
                AVFrescoHelper.bindDrawableResource(viewHolder2.a.getImageView(), R.drawable.__res_0x7f08279b);
            } else {
                UrlModel urlModel = new UrlModel();
                com.ss.android.ugc.effectmanager.common.model.UrlModel iconUrl = effectTextBean.LIZ.getIconUrl();
                urlModel.setUri(iconUrl.getUri());
                urlModel.setUrlList(iconUrl.getUrlList());
                AVFrescoHelper.bindImage(viewHolder2.a.getImageView(), urlModel);
            }
            viewHolder2.a.setText(effectTextBean.LIZ.getName());
            viewHolder2.a.getImageView().setBackgroundResource(R.drawable.__res_0x7f081c91);
            C1827820xYX c1827820xYX = viewHolder2.a;
            if (viewHolder2.getAdapterPosition() == viewHolder2.e.e) {
                z = true;
            } else {
                z = false;
            }
            c1827820xYX.setCustomSelected(z);
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(viewHolder2.e.b.LIZ(effectTextBean)));
            Set<EffectTextFontBean> set = effectTextBean.LIZLLL;
            EffectTextAdapter effectTextAdapter = viewHolder2.e;
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(effectTextAdapter.c.LIZ((C744200T1b) it.next())));
            }
            C287160B7f c287160B7f = DownloadUIState.Companion;
            int iLIZ = C02D4.LIZ(arrayList);
            c287160B7f.getClass();
            if (iLIZ == 8) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                downloadUIState = DownloadUIState.DOWNLOADING;
            } else if (iLIZ != 2 && iLIZ != 1 && iLIZ != 32) {
                if (iLIZ != 4 && iLIZ != 16) {
                    downloadUIState = DownloadUIState.NOT_DOWNLOAD;
                } else {
                    downloadUIState = DownloadUIState.DOWNLOADED;
                }
            } else {
                downloadUIState = DownloadUIState.NOT_DOWNLOAD;
            }
            viewHolder2.c = downloadUIState;
            int i2 = C287150B7e.LIZ[downloadUIState.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        viewHolder2.b.setVisibility(0);
                        viewHolder2.h2();
                        return;
                    }
                    viewHolder2.b.setVisibility(0);
                    viewHolder2.b.setImageResource(R.drawable.__res_0x7f082797);
                    Object value = viewHolder2.d.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((ObjectAnimator) value).start();
                    return;
                }
                viewHolder2.b.setVisibility(8);
                viewHolder2.h2();
                return;
            }
            viewHolder2.b.setVisibility(0);
            viewHolder2.h2();
        }
    }

    public EffectTextAdapter(List data, EffectDownloadMgr textDownloader, EffectDownloadMgr fontDownloader, Function2 function2) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(textDownloader, "textDownloader");
        Intrinsics.checkNotNullParameter(fontDownloader, "fontDownloader");
        this.a = data;
        this.b = textDownloader;
        this.c = fontDownloader;
        this.d = function2;
        this.e = -1;
    }
}
