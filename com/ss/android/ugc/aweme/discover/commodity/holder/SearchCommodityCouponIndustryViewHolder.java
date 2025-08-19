package com.ss.android.ugc.aweme.discover.commodity.holder;

import X.C0YJO;
import X.C0YQ3;
import X.C0YQ5;
import X.InterfaceC872890Y6a;
import Y.ACListenerS39S0200000_26;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.coupon.CouponActionButton;
import com.ss.android.ugc.aweme.discover.model.commodity.coupon.CouponActionIcon;
import com.ss.android.ugc.aweme.discover.model.commodity.coupon.CouponIndustry;
import com.ss.android.ugc.aweme.discover.model.commodity.coupon.CouponText;
import com.ss.android.ugc.aweme.search.mob.BaseSearchMobEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class SearchCommodityCouponIndustryViewHolder extends C0YJO implements InterfaceC872890Y6a {
    public static final /* synthetic */ int K = 0;
    public final SmartImageView A;
    public final LinearLayout B;
    public final TextView C;
    public final TextView D;
    public final LinearLayout E;
    public final LinearLayout F;
    public final TextView G;
    public final SmartImageView H;
    public CouponIndustry I;

    /* renamed from: J, reason: collision with root package name */
    public SearchAggregateCommodity f9362J;
    public final Fragment w;
    public final C0YQ5 x;
    public final boolean y;
    public final SmartImageView z;

    @Override // X.C0YJO
    public final void A2() {
    }

    public static final class Companion {

        public static final class CommodityCouponEventClick extends BaseSearchMobEvent<CommodityCouponEventClick> {
            public CommodityCouponEventClick() {
                super("top_banner_click");
            }
        }

        public static final class CommodityCouponEventShow extends BaseSearchMobEvent<CommodityCouponEventShow> {
            public CommodityCouponEventShow() {
                super("top_banner_show");
            }
        }

        public static SearchCommodityCouponIndustryViewHolder LIZ(ViewGroup parent, Fragment fragment) throws Throwable {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f4e, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new SearchCommodityCouponIndustryViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, fragment, new C0YQ3(), false);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        C0YQ5 c0yq5;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        SearchAggregateCommodity searchAggregateCommodity = this.f9362J;
        if (searchAggregateCommodity != null && (c0yq5 = this.x) != null) {
            c0yq5.LIZ(LJJJIL(), this.itemView.getContext(), searchAggregateCommodity);
        }
    }

    public final void J2(TextView textView, CouponText couponText) {
        textView.getVisibility();
        if (couponText == null) {
            return;
        }
        if (couponText.getTextColor() != null) {
            try {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(couponText.getTextColor()));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.hol.sea183", "secou1te", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (couponText.getText() != null) {
            textView.setText(couponText.getText());
        }
        textView.getPaint().setFakeBoldText(Intrinsics.areEqual(couponText.isBold(), Boolean.TRUE));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0 A[PHI: r2
      0x00c0: PHI (r2v2 java.lang.Float) = (r2v1 java.lang.Float), (r2v7 java.lang.Float) binds: [B:44:0x00bd, B:25:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void K2(com.bytedance.lighten.loader.SmartImageView r6, com.ss.android.ugc.aweme.discover.model.commodity.coupon.CouponActionIcon r7) {
        /*
            r2 = 1
            r5 = 0
            if (r7 == 0) goto Ldb
            java.util.List r0 = r7.getIcons()
            if (r0 == 0) goto Ldb
            java.util.Iterator r4 = r0.iterator()
            r3 = r5
        Lf:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r1 = r4.next()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto Lf
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            r0 = r0 ^ 1
            if (r0 == 0) goto Lf
            r3 = r1
            goto Lf
        L27:
            if (r3 == 0) goto Ldb
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            if (r0 != 0) goto Ldb
            java.lang.String r1 = ".gif"
            r4 = 0
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r3, r1, r4, r0, r5)
            if (r0 == 0) goto Lc2
            com.bytedance.lighten.core.converter.BaseImageUrlModel r1 = new com.bytedance.lighten.core.converter.BaseImageUrlModel
            java.lang.String[] r0 = new java.lang.String[r2]
            r0[r4] = r3
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r0)
            r1.<init>(r0)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r1)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            r1.autoPlayAnimations(r2)
            r1.into(r6)
            r1.display()
        L58:
            if (r7 == 0) goto Lbc
            java.lang.Integer r0 = r7.getWidth()
            if (r0 == 0) goto Lbc
            int r0 = r0.intValue()
            float r0 = (float) r0
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
        L69:
            java.lang.Integer r0 = r7.getHeight()
            if (r0 == 0) goto Lc0
            int r0 = r0.intValue()
            float r0 = (float) r0
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
        L78:
            android.view.ViewGroup$LayoutParams r0 = r6.getLayoutParams()
            if (r0 == 0) goto Lb4
            if (r2 == 0) goto Lba
            float r0 = r2.floatValue()
            int r0 = X.C23573095k.LIZJ(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L8c:
            if (r1 == 0) goto Lb8
            float r0 = r1.floatValue()
            int r0 = X.C23573095k.LIZJ(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L9a:
            if (r3 == 0) goto Lb4
            if (r2 == 0) goto Lb4
            android.view.ViewGroup$LayoutParams r1 = r6.getLayoutParams()
            if (r1 == 0) goto Lb1
            int r0 = r3.intValue()
            r1.width = r0
            int r0 = r2.intValue()
            r1.height = r0
            r5 = r1
        Lb1:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r6, r5)
        Lb4:
            r6.setVisibility(r4)
            return
        Lb8:
            r2 = r5
            goto L9a
        Lba:
            r3 = r5
            goto L8c
        Lbc:
            r2 = r5
            if (r7 == 0) goto Lc0
            goto L69
        Lc0:
            r1 = r5
            goto L78
        Lc2:
            com.bytedance.lighten.core.converter.BaseImageUrlModel r1 = new com.bytedance.lighten.core.converter.BaseImageUrlModel
            java.lang.String[] r0 = new java.lang.String[r2]
            r0[r4] = r3
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r0)
            r1.<init>(r0)
            com.bytedance.lighten.core.LightenImageRequestBuilder r0 = com.bytedance.lighten.core.Lighten.load(r1)
            r0.into(r6)
            r0.display()
            goto L58
        Ldb:
            r0 = 8
            r6.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityCouponIndustryViewHolder.K2(com.bytedance.lighten.loader.SmartImageView, com.ss.android.ugc.aweme.discover.model.commodity.coupon.CouponActionIcon):void");
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        String background;
        CouponText headText;
        CouponActionIcon headIcon;
        final List<CouponText> contentText;
        Unit unit;
        TextView textView;
        TextPaint paint;
        int i2;
        SmartImageView smartImageView;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.f9362J = searchAggregateCommodity;
        CouponIndustry couponIndustry = searchAggregateCommodity.getCouponIndustry();
        this.I = couponIndustry;
        int i3 = 8;
        if (couponIndustry == null) {
            this.itemView.setVisibility(8);
            return;
        }
        this.itemView.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS39S0200000_26(searchAggregateCommodity, this, 3));
        CouponIndustry couponIndustry2 = this.I;
        CouponActionButton actionButton = null;
        if (couponIndustry2 != null) {
            background = couponIndustry2.getBackground();
        } else {
            background = null;
        }
        if (background != null && !StringsKt__StringsKt.isBlank(background) && (smartImageView = this.z) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(background)));
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        CouponIndustry couponIndustry3 = this.I;
        if (couponIndustry3 != null) {
            headText = couponIndustry3.getHeadText();
        } else {
            headText = null;
        }
        LinearLayout linearLayout = this.B;
        if (linearLayout != null) {
            if (headText != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            linearLayout.setVisibility(i2);
        }
        if (headText != null) {
            TextView textView2 = this.C;
            if (textView2 != null) {
                J2(textView2, headText);
            }
            if (Intrinsics.areEqual(headText.isBold(), Boolean.TRUE) && (textView = this.D) != null && (paint = textView.getPaint()) != null) {
                paint.setFakeBoldText(true);
            }
            try {
                TextView textView3 = this.D;
                if (textView3 != null) {
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(headText.getTextColor()));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.hol.sea183", "bihea1te", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        CouponIndustry couponIndustry4 = this.I;
        if (couponIndustry4 != null) {
            headIcon = couponIndustry4.getHeadIcon();
        } else {
            headIcon = null;
        }
        SmartImageView smartImageView2 = this.A;
        if (smartImageView2 != null) {
            K2(smartImageView2, headIcon);
        }
        CouponIndustry couponIndustry5 = this.I;
        if (couponIndustry5 != null && (contentText = couponIndustry5.getContentText()) != null && !contentText.isEmpty()) {
            LinearLayout linearLayout2 = this.E;
            if (linearLayout2 != null) {
                TimonTransmit.android_view_View_post(linearLayout2, new Runnable() { // from class: X.0YSr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinearLayout linearLayout3 = this.a.E;
                        if (linearLayout3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
                        }
                        int width = (this.a.E.getWidth() - C1214150hak.LIZIZ(this.a.E)) - C1214150hak.LIZJ(this.a.E);
                        float f = 0.0f;
                        for (CouponText couponText : contentText) {
                            String text = couponText.getText();
                            if (text != null && text.length() != 0) {
                                TextView textView4 = new TextView(this.a.itemView.getContext());
                                this.a.J2(textView4, couponText);
                                textView4.setTextSize(2, 12.0f);
                                float f2 = width - f;
                                float fMeasureText = textView4.getPaint().measureText(text);
                                f += fMeasureText;
                                this.a.E.addView(textView4);
                                if (f2 < fMeasureText) {
                                    TextPaint paint2 = textView4.getPaint();
                                    StringBuilder sb = StringBuilderCache.get();
                                    String strSubstring = text.substring(0, 1);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    sb.append(strSubstring);
                                    sb.append("…");
                                    sb.append(' ');
                                    if (f2 <= paint2.measureText(StringBuilderCache.release(sb))) {
                                        textView4.setText("…");
                                    } else {
                                        textView4.setSingleLine();
                                        textView4.setEllipsize(TextUtils.TruncateAt.END);
                                        textView4.setMaxLines(1);
                                    }
                                    textView4.setWidth((int) f2);
                                    return;
                                }
                            }
                        }
                    }
                });
            }
        } else {
            LinearLayout linearLayout3 = this.E;
            if (linearLayout3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
            }
        }
        CouponIndustry couponIndustry6 = this.I;
        if (couponIndustry6 != null) {
            actionButton = couponIndustry6.getActionButton();
        }
        LinearLayout linearLayout4 = this.F;
        if (linearLayout4 != null) {
            if (actionButton != null) {
                i3 = 0;
            }
            linearLayout4.setVisibility(i3);
        }
        if (actionButton != null) {
            TextView textView4 = this.G;
            if (textView4 != null) {
                J2(textView4, actionButton.getActionText());
            }
            SmartImageView smartImageView3 = this.H;
            if (smartImageView3 != null) {
                K2(smartImageView3, actionButton.getActionIcon());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCommodityCouponIndustryViewHolder(View itemView, Fragment fragment, C0YQ3 c0yq3, boolean z) {
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.w = fragment;
        this.x = c0yq3;
        this.y = z;
        this.z = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_d_res_0x7f0a2672);
        this.A = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_f_res_0x7f0a2674);
        this.B = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_9);
        this.C = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_8);
        this.D = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e___res_0x7f0a266b);
        this.E = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_e_res_0x7f0a2673);
        this.F = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_b_res_0x7f0a2670);
        this.G = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_g_res_0x7f0a2675);
        this.H = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_c_res_0x7f0a2671);
    }
}
