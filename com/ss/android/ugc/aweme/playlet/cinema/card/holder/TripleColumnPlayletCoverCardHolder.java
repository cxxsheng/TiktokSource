package com.ss.android.ugc.aweme.playlet.cinema.card.holder;

import X.C06AR;
import X.C09HB;
import X.C0URC;
import X.C1218520hhn;
import X.C1233810i6S;
import X.C1297240jkl;
import X.C1297660jlR;
import X.C1692760u2h;
import X.C1694610u5g;
import X.C1694940u6D;
import X.C1698990uCk;
import X.C1700390uF0;
import X.C1700620uFN;
import X.C1758760vl9;
import X.C1B1A;
import X.C1FFC;
import X.C510620JtZ;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.ImageInfo;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService;
import com.ss.android.ugc.aweme.playlet.cinema.common.PlayletCardScene;
import com.ss.android.ugc.aweme.playlet.exp.PlayletCinemaCoverPreloadExperiment;
import com.ss.android.ugc.aweme.playlet.exp.PlayletCinemaFirstAppearOptExperiment;
import com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.SeriesContentStruct;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes28.dex */
public final class TripleColumnPlayletCoverCardHolder extends C2ItemViewHolder implements IC2ClickListener {
    public final C1B1A h;
    public final String i;
    public Integer j;
    public SeriesStructV2 k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final RemoteImageView f11617m;
    public final DuxTextView n;
    public final DmtTextView o;
    public final DuxTextView p;
    public final DuxTextView q;
    public final View r;
    public final ViewGroup s;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final boolean onLongClick(C2Model c2Model, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return false;
    }

    public final void m2() {
        C1700390uF0 c1700390uF0J2;
        SeriesStructV2 seriesStructV2;
        String str;
        if (Intrinsics.areEqual(this.h.h.getValue(), Boolean.TRUE)) {
            C1B1A c1b1a = this.h;
            C1700390uF0 c1700390uF0J22 = j2(getMCurrentData());
            String str2 = "";
            if (c1700390uF0J22 != null && (seriesStructV2 = c1700390uF0J22.a.seriesInfo) != null && (str = seriesStructV2.seriesId) != null) {
                str2 = str;
            }
            c1b1a.getClass();
            if (!c1b1a.j.contains(str2) && (c1700390uF0J2 = j2(getMCurrentData())) != null && c1700390uF0J2.c) {
                LJJIL();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIL() {
        int i;
        int i2;
        int iAreEqual;
        String str;
        SeriesStructV2 seriesStructV2;
        String str2;
        SeriesStructV2 seriesStructV22 = this.k;
        String enterFrom = this.i;
        if (seriesStructV22 != null && C1694940u6D.LJIIIIZZ(seriesStructV22)) {
            i = 1;
        } else {
            i = 0;
        }
        SeriesStructV2 seriesStructV23 = this.k;
        if (seriesStructV23 != null && C1694940u6D.LJFF(seriesStructV23)) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        SeriesStructV2 seriesStructV24 = this.k;
        if (seriesStructV24 != null) {
            iAreEqual = Intrinsics.areEqual(seriesStructV24.isExclusive, Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        boolean zEquals = TextUtils.equals(this.i, "homepage_playlet_cinema");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str3 = "";
        if (seriesStructV22 == null || (str = seriesStructV22.seriesId) == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("playlet_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("is_paid", i);
        eventMapBuilderNewBuilder.appendParam("is_jili", i2);
        eventMapBuilderNewBuilder.appendParam("is_dubo", iAreEqual);
        eventMapBuilderNewBuilder.appendParam("ce_content_pany_type", C1694610u5g.LIZIZ.LIZ(seriesStructV22));
        if (zEquals) {
            IPlayletCinemaService.LIZ.getClass();
            eventMapBuilderNewBuilder.appendParam("rank_num", C1700620uFN.LIZ().LJIJ(false));
            String strLJIILLIIL = C1700620uFN.LIZ().LJIILLIIL();
            if (strLJIILLIIL.length() > 0) {
                eventMapBuilderNewBuilder.appendParam("first_page_openway", strLJIILLIIL);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.cinema.mob.PlayletCinemaCardLogger", "com.ss.android.ugc.aweme.playlet.cinema.mob.PlayletCinemaCardLogger", "reportPlayletCardShow", "(Lcom/ss/ugc/aweme/SeriesStructV2;Ljava/lang/String;ZZZZ)V", ProfileManager.VERSION);
        C1B1A c1b1a = this.h;
        C1700390uF0 c1700390uF0J2 = j2(getMCurrentData());
        if (c1700390uF0J2 != null && (seriesStructV2 = c1700390uF0J2.a.seriesInfo) != null && (str2 = seriesStructV2.seriesId) != null) {
            str3 = str2;
        }
        c1b1a.getClass();
        c1b1a.j.add(str3);
    }

    public final C1700390uF0 j2(C2Model c2Model) {
        if (c2Model instanceof C1700390uF0) {
            return (C1700390uF0) c2Model;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState);
        C1700390uF0 c1700390uF0J2 = j2(getMCurrentData());
        if (c1700390uF0J2 != null) {
            c1700390uF0J2.c = false;
        }
    }

    public final void l2(BreakPointClass windowSizeWithPageSize) {
        Float fValueOf;
        int i;
        Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
        if (!IPadCommonServiceDelegate.INSTANCE.LJII()) {
            return;
        }
        float f = 4;
        LayoutParamsExtKt.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this.p);
        C1FFC c1ffc = C1FFC.LIZIZ;
        C1758760vl9 c1758760vl9LJFF = c1ffc.LJFF(windowSizeWithPageSize);
        this.p.setTextSpec(c1ffc.LIZIZ(windowSizeWithPageSize));
        IMExtKt.setLeftMargin(this.r, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        IMExtKt.LJIILL(this.q, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.q.setIncludeFontPadding(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("textsize = ");
        if (c1758760vl9LJFF != null) {
            fValueOf = Float.valueOf(c1758760vl9LJFF.LIZ);
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        StringBuilderCache.release(sb);
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        C1758760vl9 c1758760vl9LJFF2 = c1ffc.LJFF(breakPointClassLJIIIZ);
        float fLJFF = DuxWindowAdaptManager.LJFF(null);
        this.s.setBackground(this.itemView.getContext().getDrawable(R.drawable.__res_0x7f084b56));
        IMExtKt.setHeight(this.s, (int) ((this.f11617m.getHeight() / 226.0d) * 50.0d));
        if (c1758760vl9LJFF2 != null) {
            i = c1758760vl9LJFF2.LIZIZ;
        } else {
            i = 1;
        }
        int i2 = (((int) fLJFF) * i) + ((i - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ);
        int i3 = (int) ((i2 * 3.0d) / 2.0f);
        RemoteImageView remoteImageView = this.f11617m;
        if (remoteImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, new ConstraintLayout.LayoutParams(i2, i3));
        }
        this.n.setTextSpec(DuxTextView.TextSpec.P3);
        this.n.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this.n.getPaddingTop(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), this.n.getPaddingBottom());
        this.n.setBackground(this.itemView.getContext().getDrawable(R.drawable.__res_0x7f084c02));
        View view = this.itemView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = i2;
            layoutParams.height = -2;
            view.requestLayout();
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0kul] */
    public final void k2(C1700390uF0 model) {
        String aid;
        UrlModel urlModel;
        MixChargeStruct mixChargeStruct;
        String uid;
        SeriesStructV2 seriesStructV2;
        long j;
        String strReplace$default;
        String strRelease;
        SeriesStatsStruct seriesStatsStruct;
        List<SeriesContentStruct> list;
        String str;
        SeriesStatsStruct seriesStatsStruct2;
        Intrinsics.checkNotNullParameter(model, "model");
        this.h.h.observeForever(new C510620JtZ(new ALambdaS917S0100000_33(this, 543)));
        this.h.i.observeForever(new C510620JtZ(new ALambdaS917S0100000_33(this, 544)));
        this.j = Integer.valueOf(model.a.cardScene);
        Aweme aweme = model.a.aweme;
        String strJoinToString$default = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        this.l = aid;
        SeriesStructV2 seriesStructV22 = model.a.seriesInfo;
        this.k = seriesStructV22;
        if (seriesStructV22 != null) {
            urlModel = seriesStructV22.coverUrl;
        } else {
            urlModel = null;
        }
        ?? r6 = new ControllerListener<ImageInfo>() { // from class: X.0kul
            public long LIZ;

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str2, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String str2, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str2) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str2, ImageInfo imageInfo) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str2, Object obj) {
                this.LIZ = System.currentTimeMillis();
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str2, ImageInfo imageInfo, Animatable animatable) {
                if (this.LIZ != 0) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZIZ.i);
                    eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.LIZ);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("playlet_card_cover_load", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.cinema.card.holder.TripleColumnPlayletCoverCardHolder", "com.ss.android.ugc.aweme.playlet.cinema.card.holder.TripleColumnPlayletCoverCardHolder$bindCover$controllerListener$1", "onFinalImageSet", "(Ljava/lang/String;Lcom/facebook/imagepipeline/image/ImageInfo;Landroid/graphics/drawable/Animatable;)V", "0");
                    this.LIZ = 0L;
                }
            }
        };
        if (!((C0URC) PlayletCinemaCoverPreloadExperiment.LIZIZ.getValue()).LIZIZ()) {
            RemoteImageView remoteImageView = this.f11617m;
            C1218520hhn.LIZ(remoteImageView, urlModel, remoteImageView.getWidth(), this.f11617m.getHeight(), Priority.MEDIUM, r6);
        } else {
            RemoteImageView remoteImageView2 = this.f11617m;
            C1218520hhn.LIZ(remoteImageView2, urlModel, remoteImageView2.getWidth(), this.f11617m.getHeight(), Priority.HIGH, r6);
        }
        ViewExtensionsKt.makeGone(this.n);
        if (model.a.isRecentlyWatching.booleanValue()) {
            DuxTextView duxTextView = this.n;
            duxTextView.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f084c09));
            duxTextView.setText(this.itemView.getContext().getString(R.string.__res_0x7f11680d));
            synchronized (C1692760u2h.LIZ()) {
            }
            duxTextView.setTypeface(null);
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextReverse));
            ViewExtensionsKt.LJIIIIZZ(duxTextView);
        } else {
            IMixPaymentTagService iMixPaymentTagServiceLIZIZ = C1698990uCk.LIZIZ();
            DuxTextView duxTextView2 = this.n;
            SeriesStructV2 seriesStructV23 = model.a.seriesInfo;
            if (seriesStructV23 != null) {
                mixChargeStruct = seriesStructV23.chargeInfo;
                User user = seriesStructV23.author;
                if (user != null) {
                    uid = user.getUid();
                }
                iMixPaymentTagServiceLIZIZ.LJ(duxTextView2, mixChargeStruct, uid, false);
                if (this.n.getVisibility() == 8 && (seriesStructV2 = model.a.seriesInfo) != null && Intrinsics.areEqual(seriesStructV2.isExclusive, Boolean.TRUE)) {
                    DuxTextView duxTextView3 = this.n;
                    duxTextView3.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f084c01));
                    duxTextView3.setText(this.itemView.getContext().getString(R.string.__res_0x7f1167c2));
                    C1692760u2h.LIZ().LIZIZ();
                    duxTextView3.setTypeface(null);
                    duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.ConstTextInverse));
                    ViewExtensionsKt.LJIIIIZZ(duxTextView3);
                }
            } else {
                mixChargeStruct = null;
            }
            uid = null;
            iMixPaymentTagServiceLIZIZ.LJ(duxTextView2, mixChargeStruct, uid, false);
            if (this.n.getVisibility() == 8) {
                DuxTextView duxTextView32 = this.n;
                duxTextView32.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f084c01));
                duxTextView32.setText(this.itemView.getContext().getString(R.string.__res_0x7f1167c2));
                C1692760u2h.LIZ().LIZIZ();
                duxTextView32.setTypeface(null);
                duxTextView32.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.ConstTextInverse));
                ViewExtensionsKt.LJIIIIZZ(duxTextView32);
            }
        }
        SeriesStructV2 seriesStructV24 = model.a.seriesInfo;
        long j2 = 0;
        if (seriesStructV24 != null && (seriesStatsStruct2 = seriesStructV24.stats) != null) {
            j = seriesStatsStruct2.playVv;
        } else {
            j = 0;
        }
        this.o.setText(StringsKt__StringsJVMKt.replace$default(C06AR.LIZ(j), "w", "万", false, 4, (Object) null));
        DuxTextView duxTextView4 = this.p;
        SeriesStructV2 seriesStructV25 = model.a.seriesInfo;
        if (seriesStructV25 != null && (str = seriesStructV25.seriesName) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "短剧 · ", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        duxTextView4.setText(strReplace$default);
        SeriesStructV2 seriesStructV26 = model.a.seriesInfo;
        if (seriesStructV26 != null && (list = seriesStructV26.seriesContentTypes) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (StringExtKt.isNotNullOrEmpty(((SeriesContentStruct) obj).name)) {
                    arrayList.add(obj);
                }
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "/", null, null, 0, null, AFLambdaS391S0000000_33.get$arr$(223), 30, null);
        }
        SeriesStructV2 seriesStructV27 = model.a.seriesInfo;
        if (seriesStructV27 != null && (seriesStatsStruct = seriesStructV27.stats) != null) {
            j2 = seriesStatsStruct.updatedToEpisode;
        }
        if (StringExtKt.isNotNullOrEmpty(strJoinToString$default)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strJoinToString$default);
            sb.append((char) 183);
            sb.append(j2);
            sb.append((char) 38598);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j2);
            sb2.append((char) 38598);
            strRelease = StringBuilderCache.release(sb2);
        }
        this.q.setText(strRelease);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardVisiblePercent(contextState, f);
        if (f >= 0.51f) {
            C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(this.i);
            if (!c1297660jlRLIZIZ.LJIIZILJ) {
                c1297660jlRLIZIZ.LJFF(System.currentTimeMillis());
                c1297660jlRLIZIZ.LIZ();
                if (PlayletCinemaFirstAppearOptExperiment.LIZ().LIZLLL()) {
                    EventBusWrapper.postUseMainThread(new C1233810i6S(this.i));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        String str;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        super.onCardDisplay(contextState, cardCallback);
        C1700390uF0 c1700390uF0J2 = j2(getMCurrentData());
        if (c1700390uF0J2 != null) {
            c1700390uF0J2.c = true;
        }
        m2();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        SeriesStructV2 seriesStructV2 = this.k;
        if (seriesStructV2 != null) {
            str = seriesStructV2.seriesId;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("series_id", str);
        Integer num = this.j;
        int value = PlayletCardScene.SeriesWithAweme.getValue();
        if (num != null && num.intValue() == value) {
            eventMapBuilderNewBuilder.appendParam("aweme_id", this.l);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("series_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.cinema.card.holder.TripleColumnPlayletCoverCardHolder", "com.ss.android.ugc.aweme.playlet.cinema.card.holder.TripleColumnPlayletCoverCardHolder", "onCardDisplay", "(Lcom/ss/android/ugc/aweme/o/focusplay/common/CardContextState;Lcom/ss/android/ugc/aweme/o/focusplay/common/OICardActionCallback;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r23, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder r24) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.cinema.card.holder.TripleColumnPlayletCoverCardHolder.onClick(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TripleColumnPlayletCoverCardHolder(C1B1A viewModel, String mPageName, View itemView, IC2DisplayListener mDisplayListener) {
        super(itemView, mDisplayListener);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(mPageName, "mPageName");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        this.h = viewModel;
        this.i = mPageName;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tnk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f11617m = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tnm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.n = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tnn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.o = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tnq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.p = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tnl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.q = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tno);
        this.s = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tnp);
    }
}
