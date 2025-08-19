package com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview;

import X.AbstractC1380220lub;
import X.AbstractC779980Ubx;
import X.C0X0R;
import X.C0XNL;
import X.C1373670lk2;
import X.C1379050lsi;
import X.C1379790ltu;
import X.C1379880lu3;
import X.C1379920lu7;
import X.C1379940lu9;
import X.C1380050luK;
import X.C1380120luR;
import X.C1380200luZ;
import X.C1380690lvM;
import X.C1395270mIs;
import X.C2268221DjV;
import X.C418520GMl;
import X.C690550Qw6;
import X.C739500Ssr;
import X.C908380ZdZ;
import X.InterfaceC1892800zFL;
import Y.ACListenerS57S0100000_20;
import Y.ASListenerS19S0100000_29;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.frescomonitor.AmeInfoStickerCoverUseFrescoSwitch;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListLoadState;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.InfoStickerListView;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerEffectExtra;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.StickerCircleProgressView;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS5S1301000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS9S0501000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public final class InfoStickerListView extends FrameLayout {
    public final int a;
    public final C1379050lsi b;
    public final MutableLiveData<Integer> c;
    public final C1379920lu7 d;
    public final String e;
    public final boolean f;
    public final int g;
    public RecyclerView h;
    public FrameLayout i;
    public DoubleColorBallAnimationView j;
    public ViewGroup k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f13487m;
    public TextView n;
    public final Lazy o;
    public C1379880lu3 p;
    public final Lazy q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13488t;
    public final Lazy u;
    public Integer v;
    public final Drawable w;
    public List<C1380200luZ> x;

    public InfoStickerListView() {
        throw null;
    }

    public final C1379050lsi getCategory() {
        return this.b;
    }

    public final int getCursor() {
        return this.r;
    }

    public final boolean getHasMore() {
        return this.f13488t;
    }

    @Override // android.view.View
    public final String getId() {
        return this.e;
    }

    public final MutableLiveData<Integer> getPageSelectStatus() {
        return this.c;
    }

    public final int getPosition() {
        return this.a;
    }

    public final int getSortingPosition() {
        return this.s;
    }

    public final List<C1380200luZ> getStickers() {
        return this.x;
    }

    public final C1379920lu7 getUiAction() {
        return this.d;
    }

    public final TextView getButton() {
        TextView textView = this.n;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("button");
        return null;
    }

    public final TextView getDesc() {
        TextView textView = this.f13487m;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("desc");
        return null;
    }

    public final ViewGroup getErrorView() {
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("errorView");
        return null;
    }

    public final GridLayoutManager getLayoutManager() {
        return (GridLayoutManager) this.o.getValue();
    }

    public final C1379940lu9 getLoadMoreListener() {
        return (C1379940lu9) this.q.getValue();
    }

    public final DoubleColorBallAnimationView getLoadingView() {
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.j;
        if (doubleColorBallAnimationView != null) {
            return doubleColorBallAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        return null;
    }

    public final FrameLayout getLoadingViewContainer() {
        FrameLayout frameLayout = this.i;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingViewContainer");
        return null;
    }

    public final Observer<Integer> getPageObserver() {
        return (Observer) this.u.getValue();
    }

    public final RecyclerView getRv() {
        RecyclerView recyclerView = this.h;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rv");
        return null;
    }

    public final TextView getTitle() {
        TextView textView = this.l;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.observeForever(getPageObserver());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.removeObserver(getPageObserver());
    }

    public final class FunctionalInfoStickerViewHolder extends AbstractC1380220lub {
        public final View a;
        public final SmartImageView b;
        public final TextView c;
        public final SmartImageView d;
        public final StickerCircleProgressView e;
        public final View f;
        public final Lazy g;
        public boolean h;
        public final /* synthetic */ InfoStickerListView i;

        public final void i2() {
            if (!AccountProxyService.get().userService().isLogin() || this.h || !C908380ZdZ.LIZ(this.a)) {
                return;
            }
            this.i.getUiAction().LJFF.invoke(new ALambdaS913S0100000_29(this, 1039));
            this.h = true;
        }

        public final void k2(int i) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(i);
            lightenImageRequestBuilderLoad.resize((int) UIUtils.dip2Px(26.0f), (int) UIUtils.dip2Px(26.0f));
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.LJJJJJ = (C1380120luR) this.g.getValue();
            lightenImageRequestBuilderLoad.display();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FunctionalInfoStickerViewHolder(InfoStickerListView infoStickerListView, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.i = infoStickerListView;
            this.a = view;
            this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4g);
            this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4w);
            this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y25);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kf__res_0x7f0a4712);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.e = (StickerCircleProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4u);
            this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(infoStickerListView, this, 113));
        }

        @Override // X.AbstractC1380220lub
        public final void h2(C1380200luZ contentModel, int i) {
            InfoStickerEffectExtra infoStickerEffectExtra;
            String extra;
            Intrinsics.checkNotNullParameter(contentModel, "contentModel");
            InfoStickerEffect infoStickerEffect = contentModel.LIZ;
            Intrinsics.checkNotNullParameter(infoStickerEffect, "<this>");
            Effect effectLIZ = C1379790ltu.LIZ(infoStickerEffect);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            try {
                Integer source = infoStickerEffect.getSource();
                if (source != null && source.intValue() == 2) {
                    extra = infoStickerEffect.getSticker().getExtra();
                } else {
                    extra = infoStickerEffect.getLoki_effect().getExtra();
                }
                infoStickerEffectExtra = (InfoStickerEffectExtra) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(extra, InfoStickerEffectExtra.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.pa.fea.ui.listview.InfoStickerListView$FunctionalInfoStickerViewHolder", "bivhol", "java/lang/Exception", ProfileManager.VERSION);
                C418520GMl c418520GMl = C418520GMl.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Parse effect extra failed, e: ");
                sb.append(e.getMessage());
                ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
                infoStickerEffectExtra = null;
            }
            if (C739500Ssr.LIZLLL(effectLIZ)) {
                j2(infoStickerEffectExtra, infoStickerEffect, R.drawable.__res_0x7f0832f1);
                l2(infoStickerEffectExtra, infoStickerEffect, "导入");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                C1395270mIs.LIZJ(0L, new ALambdaS860S0100000_29(this, 1103));
                objectRef.element = "custom";
            } else if (C739500Ssr.LJIIIZ(effectLIZ)) {
                j2(infoStickerEffectExtra, infoStickerEffect, R.drawable.__res_0x7f0833ad);
                l2(infoStickerEffectExtra, infoStickerEffect, "歌词");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "lyric";
            } else if (C739500Ssr.LJIILJJIL(effectLIZ)) {
                j2(infoStickerEffectExtra, infoStickerEffect, R.drawable.__res_0x7f0833e8);
                l2(infoStickerEffectExtra, infoStickerEffect, "位置");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "poi";
            } else if (C739500Ssr.LJIIJJI(effectLIZ)) {
                j2(infoStickerEffectExtra, infoStickerEffect, R.drawable.__res_0x7f0833c3);
                l2(infoStickerEffectExtra, infoStickerEffect, "朋友");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "at";
            } else if (C739500Ssr.LJII(effectLIZ)) {
                j2(infoStickerEffectExtra, infoStickerEffect, R.drawable.__res_0x7f083353);
                l2(infoStickerEffectExtra, infoStickerEffect, "话题");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "hashtag";
            } else if (C739500Ssr.LJIIJ(effectLIZ)) {
                j2(infoStickerEffectExtra, infoStickerEffect, R.drawable.__res_0x7f0833af);
                l2(infoStickerEffectExtra, infoStickerEffect, "放大");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "zoom_in";
            } else if (C739500Ssr.LJIILLIIL(effectLIZ)) {
                j2(infoStickerEffectExtra, infoStickerEffect, R.drawable.__res_0x7f08341f);
                l2(infoStickerEffectExtra, infoStickerEffect, "搜索");
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "search";
            } else if (C739500Ssr.LJFF(effectLIZ)) {
                j2(infoStickerEffectExtra, infoStickerEffect, R.drawable.__res_0x7f08333d);
                l2(infoStickerEffectExtra, infoStickerEffect, C690550Qw6.LIZ().LIZJ());
                this.d.setVisibility(8);
                this.f.setVisibility(8);
                objectRef.element = "flash_mob";
            }
            View view = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) this.c.getText());
            sb2.append(this.a.getResources().getString(R.string.__res_0x7f1185e8));
            view.setContentDescription(StringBuilderCache.release(sb2));
            C1373670lk2.LJ(this.a, 300, new ALambdaS9S0501000_29(this.i, (InfoStickerListView) effectLIZ, (Effect) contentModel, (C1380200luZ) objectRef, (Ref.ObjectRef<String>) i, (int) this, (FunctionalInfoStickerViewHolder) 0));
        }

        public final void l2(InfoStickerEffectExtra infoStickerEffectExtra, InfoStickerEffect infoStickerEffect, String str) {
            if (infoStickerEffectExtra != null) {
                if (infoStickerEffectExtra.getStickerType() == 2) {
                    TextView textView = this.c;
                    String name = infoStickerEffect.getName();
                    if (name != null && name.length() != 0) {
                        str = infoStickerEffect.getName();
                    }
                    textView.setText(str);
                    return;
                }
                TextView textView2 = this.c;
                String functionalName = infoStickerEffectExtra.getFunctionalName();
                if (functionalName != null && functionalName.length() != 0) {
                    str = infoStickerEffectExtra.getFunctionalName();
                }
                textView2.setText(str);
                return;
            }
            this.c.setText(str);
        }

        public final void j2(InfoStickerEffectExtra infoStickerEffectExtra, InfoStickerEffect infoStickerEffect, int i) {
            List<String> url_list;
            String str;
            if (infoStickerEffectExtra != null) {
                if (infoStickerEffectExtra.getStickerType() == 2) {
                    UrlModel iconUrl = infoStickerEffect.getIconUrl();
                    if (iconUrl != null && (url_list = iconUrl.getUrl_list()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(url_list, 0)) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                        lightenImageRequestBuilderLoad.into(this.b);
                        lightenImageRequestBuilderLoad.LJJJJJ = (C1380120luR) this.g.getValue();
                        lightenImageRequestBuilderLoad.display();
                        return;
                    }
                    k2(i);
                    return;
                }
                String functionalIconUrl = infoStickerEffectExtra.getFunctionalIconUrl();
                if (functionalIconUrl != null && functionalIconUrl.length() > 0) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) infoStickerEffectExtra.getFunctionalIconUrl());
                    lightenImageRequestBuilderLoad2.into(this.b);
                    lightenImageRequestBuilderLoad2.LJJJJJ = (C1380120luR) this.g.getValue();
                    lightenImageRequestBuilderLoad2.display();
                    return;
                }
                k2(i);
                return;
            }
            k2(i);
        }
    }

    public final void setCursor(int i) {
        this.r = i;
    }

    public final void setHasMore(boolean z) {
        this.f13488t = z;
    }

    public final void setSortingPosition(int i) {
        this.s = i;
    }

    public final void setButton(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.n = textView;
    }

    public final void setDesc(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.f13487m = textView;
    }

    public final void setErrorView(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.k = viewGroup;
    }

    public final void setLoadingView(DoubleColorBallAnimationView doubleColorBallAnimationView) {
        Intrinsics.checkNotNullParameter(doubleColorBallAnimationView, "<set-?>");
        this.j = doubleColorBallAnimationView;
    }

    public final void setLoadingViewContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.i = frameLayout;
    }

    public final void setRv(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
        this.h = recyclerView;
    }

    public final void setStickers(List<C1380200luZ> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.x = list;
    }

    public final void setTitle(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.l = textView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.pa.fea.ui.listview.InfoStickerListView", "com_ss_android_ugc_aweme_tools_infini_sticker_panel_feature_ui_listview_InfoStickerListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(StickerListLoadState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C1380050luK.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    getLoadingView().e = false;
                    getLoadingViewContainer().setVisibility(4);
                    getErrorView().setVisibility(0);
                    return;
                }
                return;
            }
            getLoadingView().e = false;
            getLoadingViewContainer().setVisibility(4);
            return;
        }
        getLoadingView().LIZIZ();
        getLoadingViewContainer().setVisibility(0);
        getErrorView().setVisibility(4);
    }

    public final class DefaultInfoStickerViewHolder extends AbstractC1380220lub {
        public final View a;
        public final SmartImageView b;
        public final StickerCircleProgressView c;
        public final int d;
        public final /* synthetic */ InfoStickerListView e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DefaultInfoStickerViewHolder(InfoStickerListView infoStickerListView, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            this.e = infoStickerListView;
            this.a = view;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y3i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.b = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kf__res_0x7f0a4712);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.c = (StickerCircleProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.d = (int) UIUtils.dip2Px(context, 13.0f);
        }

        @Override // X.AbstractC1380220lub
        public final void h2(C1380200luZ contentModel, int i) {
            List<String> url_list;
            final String url;
            Intrinsics.checkNotNullParameter(contentModel, "contentModel");
            InfoStickerEffect infoStickerEffect = contentModel.LIZ;
            View view = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(infoStickerEffect.getName());
            sb.append(this.a.getResources().getString(R.string.__res_0x7f1185e8));
            view.setContentDescription(StringBuilderCache.release(sb));
            if (this.e.f) {
                SmartImageView smartImageView = this.b;
                int i2 = this.d;
                smartImageView.setPadding(i2, i2, i2, i2);
            } else {
                this.b.setPadding(0, 0, 0, 0);
            }
            Integer source = infoStickerEffect.getSource();
            if (source != null && source.intValue() == 2) {
                ProviderEffect.StickerBean thumbnailSticker = infoStickerEffect.getThumbnailSticker();
                if (thumbnailSticker != null) {
                    url = thumbnailSticker.getUrl();
                } else {
                    return;
                }
            } else {
                UrlModel iconUrl = infoStickerEffect.getIconUrl();
                if (iconUrl == null || (url_list = iconUrl.getUrl_list()) == null) {
                    return;
                } else {
                    url = (String) CollectionsKt___CollectionsKt.getOrNull(url_list, 0);
                }
            }
            if (url != null && url.length() != 0) {
                final Ref.LongRef longRef = new Ref.LongRef();
                longRef.element = System.currentTimeMillis();
                if (((Boolean) AmeInfoStickerCoverUseFrescoSwitch.LIZ.getValue()).booleanValue()) {
                    C1380690lvM c1380690lvM = new C1380690lvM();
                    if (c1380690lvM.LJI) {
                        c1380690lvM.LIZJ();
                    }
                    GenericDraweeHierarchy hierarchy = this.b.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setPlaceholderImage(this.e.w);
                        hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                    }
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.b.getController());
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(url));
                    final InfoStickerListView infoStickerListView = this.e;
                    imageRequestBuilderNewBuilderWithSource.setRequestListener(new AbstractC779980Ubx() { // from class: X.0lu6
                        @Override // X.AbstractC779980Ubx, com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                            C1379940lu9 loadMoreListener = infoStickerListView.getLoadMoreListener();
                            InfoStickerListView.DefaultInfoStickerViewHolder defaultInfoStickerViewHolder = this;
                            loadMoreListener.LIZIZ(defaultInfoStickerViewHolder.getAdapterPosition(), defaultInfoStickerViewHolder);
                            infoStickerListView.getUiAction().LJIIIIZZ.invoke(Boolean.TRUE, url, Long.valueOf(System.currentTimeMillis() - longRef.element), "");
                        }

                        @Override // X.AbstractC779980Ubx, com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
                            longRef.element = System.currentTimeMillis();
                        }

                        @Override // X.AbstractC779980Ubx, com.facebook.imagepipeline.listener.RequestListener
                        public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                            String message;
                            Function4<Boolean, String, Long, String, Unit> function4 = infoStickerListView.getUiAction().LJIIIIZZ;
                            Boolean bool = Boolean.FALSE;
                            String str2 = url;
                            Long lValueOf = Long.valueOf(System.currentTimeMillis() - longRef.element);
                            if (th == null || (message = th.getMessage()) == null) {
                                message = "";
                            }
                            function4.invoke(bool, str2, lValueOf, message);
                        }
                    });
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
                    if (c1380690lvM.LJI) {
                        c1380690lvM.LIZIZ();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) c1380690lvM);
                    }
                    this.b.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                } else {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
                    lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad.into(this.b);
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                    final InfoStickerListView infoStickerListView2 = this.e;
                    lightenImageRequestBuilderLoad.LJIIZILJ = infoStickerListView2.w;
                    lightenImageRequestBuilderLoad.LJJJJJ = new InterfaceC1892800zFL() { // from class: X.0lu5
                        @Override // X.InterfaceC1892800zFL
                        public final void onRequestCancellation(String str) {
                        }

                        @Override // X.InterfaceC1892800zFL
                        public final void onUltimateProducerReached(String str, String str2, boolean z) {
                        }

                        @Override // X.InterfaceC1892800zFL
                        public final void onRequestSuccess(Uri uri, C1892360zEd c1892360zEd, String str, boolean z) {
                            C1379940lu9 loadMoreListener = infoStickerListView2.getLoadMoreListener();
                            InfoStickerListView.DefaultInfoStickerViewHolder defaultInfoStickerViewHolder = this;
                            loadMoreListener.LIZIZ(defaultInfoStickerViewHolder.getAdapterPosition(), defaultInfoStickerViewHolder);
                            infoStickerListView2.getUiAction().LJIIIIZZ.invoke(Boolean.TRUE, url, Long.valueOf(System.currentTimeMillis() - longRef.element), "");
                        }

                        @Override // X.InterfaceC1892800zFL
                        public final void onRequestStart(Uri uri, C1892360zEd c1892360zEd, Object obj, String str, boolean z) {
                            longRef.element = System.currentTimeMillis();
                        }

                        @Override // X.InterfaceC1892800zFL
                        public final void onRequestFailure(Uri uri, C1892360zEd c1892360zEd, String str, Throwable th, boolean z) {
                            String message;
                            Function4<Boolean, String, Long, String, Unit> function4 = infoStickerListView2.getUiAction().LJIIIIZZ;
                            Boolean bool = Boolean.FALSE;
                            String str2 = url;
                            Long lValueOf = Long.valueOf(System.currentTimeMillis() - longRef.element);
                            if (th == null || (message = th.getMessage()) == null) {
                                message = "";
                            }
                            function4.invoke(bool, str2, lValueOf, message);
                        }
                    };
                    lightenImageRequestBuilderLoad.display();
                }
                C1373670lk2.LJ(this.a, 300, new ALambdaS5S1301000_29(this.e, contentModel, i, url, this, 0));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoStickerListView(Context context, int i, C1379050lsi c1379050lsi, MutableLiveData pageSelectStatus, C1379920lu7 uiAction, String id, boolean z) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageSelectStatus, "pageSelectStatus");
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
        Intrinsics.checkNotNullParameter(id, "id");
        this.a = i;
        this.b = c1379050lsi;
        this.c = pageSelectStatus;
        this.d = uiAction;
        this.e = id;
        this.f = z;
        this.g = 4;
        FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d1fca, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.py2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setLoadingViewContainer((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.loading_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setLoadingView((DoubleColorBallAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.error_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        setErrorView((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        setTitle((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        setDesc((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_button);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        setButton((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        getTitle().setText(R.string.__res_0x7f11b48d);
        getDesc().setText(R.string.__res_0x7f11b489);
        getButton().setText(R.string.__res_0x7f11b495);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getButton(), new ACListenerS57S0100000_20(this, 191));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lu9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        setRv((RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
        getRv().addOnScrollListener(new ASListenerS19S0100000_29(this, 17));
        if (z) {
            getRv().setPadding(0, 0, 0, 0);
        }
        getRv().setNestedScrollingEnabled(true);
        uiAction.LIZIZ.invoke(c1379050lsi, Integer.valueOf(this.r), Integer.valueOf(this.s), new ALambdaS860S0100000_29(this, 1105));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS554S0200000_29(context, this, 114));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1106));
        this.f13488t = true;
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1107));
        this.w = C0X0R.LJ(getResources().getDrawable(R.drawable.__res_0x7f0840d4), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c27));
        this.x = new ArrayList();
    }
}
