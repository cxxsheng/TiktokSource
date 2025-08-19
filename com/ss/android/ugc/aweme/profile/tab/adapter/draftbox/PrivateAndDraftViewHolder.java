package com.ss.android.ugc.aweme.profile.tab.adapter.draftbox;

import X.AbstractC1331410kds;
import X.C1044620dBJ;
import X.C1HGI;
import X.C2227308hI;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.ProfileDraftAndPrivateEntranceExp;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS119S1200000_38;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes2.dex */
public final class PrivateAndDraftViewHolder extends AbstractC1331410kds<AwemeDraft> {
    public final View f;
    public final boolean g;
    public final Lazy h;
    public LifecycleCoroutineScope i;
    public CombineMixListResponse j;
    public Integer k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11844m;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
    }

    public final Context k2() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Context) value;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivateAndDraftViewHolder(View view, boolean z) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f = view;
        this.g = z;
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS840S0100000_9(this, 78));
        this.f11844m = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 79));
    }

    public final void j2(final AwemeDraft awemeDraft, CombineMixListResponse combineMixListResponse, FragmentActivity fragmentActivity, String str) {
        LifecycleCoroutineScope coroutineScope;
        boolean z;
        UrlModel urlModel;
        Integer numValueOf;
        Lifecycle lifecycle;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            coroutineScope = LifecycleKt.getCoroutineScope(lifecycle);
        } else {
            coroutineScope = null;
        }
        this.i = coroutineScope;
        this.j = combineMixListResponse;
        if (ProfileDraftAndPrivateEntranceExp.LIZJ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gh0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(k2(), R.color.__res_0x7f060035)));
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghl);
            if (imageView != null) {
                imageView.setImageDrawable(ContextCompat.getDrawable(k2(), R.drawable.__res_0x7f085007));
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghp);
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(k2(), R.color.ConstTextInverse));
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghn);
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(k2(), R.color.ConstTextInverse));
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghm);
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(k2(), R.color.ConstTextInverse));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.upj);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(k2(), R.color.__res_0x7f060035)));
            }
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo4);
            if (imageView2 != null) {
                float f = 12;
                imageView2.setImageDrawable(PandaViewUtils.LIZLLL(k2(), R.drawable.__res_0x7f082d7f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(k2(), R.color.ConstTextInverse), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo7);
            if (textView4 != null) {
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(k2(), R.color.ConstTextInverse));
            }
            TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo6);
            if (textView5 != null) {
                textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(k2(), R.color.ConstTextInverse));
            }
            TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo5);
            if (textView6 != null) {
                textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(k2(), R.color.ConstTextInverse));
            }
        } else if (ProfileDraftAndPrivateEntranceExp.LIZLLL) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gh4);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.upk);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            }
            if (!this.g && awemeDraft != null && combineMixListResponse != null && combineMixListResponse.hasEntranceInList()) {
                float f2 = 20;
                C1044620dBJ.LJJJLZIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gh6));
                C1044620dBJ.LJJJLZIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.upl));
            } else {
                float f3 = 24;
                C1044620dBJ.LJJJLZIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gh6));
                C1044620dBJ.LJJJLZIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.upl));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gh0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.upj);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghb);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gha);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
            }
        } else if (ProfileDraftAndPrivateEntranceExp.LJ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gh0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(k2(), R.color.__res_0x7f060035)));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghl);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10);
            }
            TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghp);
            if (textView7 != null) {
                textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(k2(), R.color.ConstTextInverse));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghn);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghm);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghb);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gha);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.upj);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.ghs);
        if (awemeDraft != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18.setVisibility(0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18.setContentDescription(k2().getString(R.string.__res_0x7f11264d));
            Worker.postMain(new Runnable() { // from class: X.0GSF
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:36:0x008d  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x009b  */
                /* JADX WARN: Removed duplicated region for block: B:45:0x00b2  */
                /* JADX WARN: Removed duplicated region for block: B:55:0x00e5  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x00ea  */
                /* JADX WARN: Removed duplicated region for block: B:59:0x00ee  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x0117  */
                /* JADX WARN: Removed duplicated region for block: B:81:0x0156  */
                /* JADX WARN: Removed duplicated region for block: B:82:0x0159  */
                /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 404
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0GSF.run():void");
                }
            });
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.m55);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, new ALambdaS893S0100000_9(this, 286));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.uo8);
        if (combineMixListResponse != null && combineMixListResponse.hasEntranceInList()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20.setVisibility(0);
            final SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.m5__res_0x7f0a5843);
            List<UrlModel> coverList = combineMixListResponse.getCoverList();
            if (coverList != null && !coverList.isEmpty()) {
                Integer numValueOf2 = null;
                List<UrlModel> coverList2 = combineMixListResponse.getCoverList();
                if (coverList2 != null && (urlModel = coverList2.get(0)) != null) {
                    String uri = urlModel.getUri();
                    if (uri != null) {
                        numValueOf2 = Integer.valueOf(uri.hashCode());
                    }
                    if (!Intrinsics.areEqual(numValueOf2, this.l)) {
                        String uri2 = urlModel.getUri();
                        if (uri2 != null) {
                            numValueOf = Integer.valueOf(uri2.hashCode());
                        } else {
                            numValueOf = null;
                        }
                        this.l = numValueOf;
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
                        lightenImageRequestBuilderLoad.intoImageView(smartImageView);
                        lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f060040);
                        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0Gmv
                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onComplete(Uri uri3, View view, ImageInfo imageInfo, Animatable animatable) {
                            }

                            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                            public final void onFailed(Uri uri3, View view, Throwable th) {
                                SmartImageView smartImageView2 = smartImageView;
                                if (smartImageView2 != null) {
                                    smartImageView2.setImageResource(R.color.__res_0x7f060260);
                                }
                                this.l = null;
                            }
                        });
                    }
                }
            } else {
                if (smartImageView != null) {
                    smartImageView.setImageResource(R.color.__res_0x7f060260);
                }
                this.l = null;
            }
            String strLIZIZ = C1HGI.LIZIZ(combineMixListResponse.getTotalCount());
            String strRelease = "私密作品";
            if (ProfileDraftAndPrivateEntranceExp.LIZLLL) {
                TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.upm);
                if (combineMixListResponse.getTotalCount() > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("私密作品 ");
                    sb.append(strLIZIZ);
                    strRelease = StringBuilderCache.release(sb);
                }
                textView8.setText(strRelease);
            } else if (ProfileDraftAndPrivateEntranceExp.LJ) {
                TextView textView9 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.uo3);
                if (combineMixListResponse.getTotalCount() > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("私密作品 ");
                    sb2.append(strLIZIZ);
                    strRelease = StringBuilderCache.release(sb2);
                }
                textView9.setText(strRelease);
            } else if (combineMixListResponse.getTotalCount() > 0) {
                TextView textView10 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.uo5);
                if (textView10 != null) {
                    textView10.setText(strLIZIZ);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo6);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 != null) {
                    ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21);
                }
            } else {
                TextView textView11 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.f, R.id.uo5);
                if (textView11 != null) {
                    textView11.setText("");
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo6);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 != null) {
                    ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22);
                }
            }
            Intrinsics.checkNotNull(smartImageView);
            ViewExtensionFunctionsKt.onDebounceClick(500L, smartImageView, new ALambdaS119S1200000_38(this, combineMixListResponse, str, 9));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.space);
        FixedRatioFrameLayout fixedRatioFrameLayout = (FixedRatioFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.container);
        if (this.g) {
            RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghs);
            if (roundedFrameLayout != null) {
                roundedFrameLayout.setRadius((int) PostTabHolderHelper.LJI());
            }
            RoundedFrameLayout roundedFrameLayout2 = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo8);
            if (roundedFrameLayout2 != null) {
                roundedFrameLayout2.setRadius((int) PostTabHolderHelper.LJI());
            }
            if (awemeDraft != null && combineMixListResponse != null && combineMixListResponse.hasEntranceInList()) {
                if (fixedRatioFrameLayout != null) {
                    fixedRatioFrameLayout.LIZ(PostTabHolderHelper.LJIIJJI(), ((PostTabHolderHelper.LJIIJJI() * 3) / 2) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 != null) {
                    ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23);
                    PandaViewUtils.LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                if (fixedRatioFrameLayout != null) {
                    PostTabHolderHelper.LJIILLIIL(fixedRatioFrameLayout);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 != null) {
                    ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23);
                }
            }
        } else if (awemeDraft != null && combineMixListResponse != null && combineMixListResponse.hasEntranceInList()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23);
                PandaViewUtils.LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 != null) {
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23);
        }
        ProfileLargeFontModeUtil.LIZ.getClass();
        if (ProfileLargeFontModeUtil.LJIL()) {
            float f4 = 14;
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float fRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            TextView textView12 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghb);
            if (textView12 != null) {
                textView12.setTextSize(0, fRoundToInt);
            }
            TextView textView13 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo3);
            if (textView13 != null) {
                textView13.setTextSize(0, fRoundToInt);
            }
            TextView textView14 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gh7);
            if (textView14 != null) {
                textView14.setTextSize(0, fRoundToInt);
            }
            TextView textView15 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gh5);
            if (textView15 != null) {
                textView15.setTextSize(0, fRoundToInt2);
            }
            TextView textView16 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.upm);
            if (textView16 != null) {
                textView16.setTextSize(0, fRoundToInt);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.gh6);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.upl);
            if (this.g) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghl);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 != null) {
                    C1044620dBJ.LJJJLZIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26);
                }
                TextView textView17 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghp);
                if (textView17 != null) {
                    textView17.setTextSize(0, fRoundToInt);
                }
                TextView textView18 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghn);
                if (textView18 != null) {
                    textView18.setTextSize(0, fRoundToInt);
                }
                TextView textView19 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ghm);
                if (textView19 != null) {
                    textView19.setTextSize(0, fRoundToInt);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo4);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 != null) {
                    C1044620dBJ.LJJJLZIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27);
                }
                TextView textView20 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo7);
                if (textView20 != null) {
                    textView20.setTextSize(0, fRoundToInt);
                }
                TextView textView21 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo6);
                if (textView21 != null) {
                    textView21.setTextSize(0, fRoundToInt);
                }
                TextView textView22 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uo5);
                if (textView22 != null) {
                    textView22.setTextSize(0, fRoundToInt);
                    return;
                }
                return;
            }
            if (awemeDraft != null && combineMixListResponse != null && combineMixListResponse.hasEntranceInList()) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 != null) {
                    float f5 = 22;
                    C1044620dBJ.LJJJLZIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 == null) {
                    return;
                }
                float f6 = 22;
                C1044620dBJ.LJJJLZIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25);
                return;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 != null) {
                float f7 = 24;
                C1044620dBJ.LJJJLZIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 == null) {
                return;
            }
            float f8 = 24;
            C1044620dBJ.LJJJLZIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25);
        }
    }
}
