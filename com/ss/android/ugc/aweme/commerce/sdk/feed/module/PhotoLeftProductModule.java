package com.ss.android.ugc.aweme.commerce.sdk.feed.module;

import X.C818380Vwn;
import X.C818410Vwq;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.ugc.aweme.ProductImagePriceInfo;
import com.ss.ugc.aweme.SpecialImageStruct;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class PhotoLeftProductModule extends QUIModule {
    public final QGroupPresenter a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PhotoLeftProductModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    public PhotoLeftProductModule() {
        super(R.id.fkp);
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C818380Vwn() { // from class: X.0d7M

            /* renamed from: m, reason: collision with root package name */
            public TextView f2837m;
            public TextView n;
            public View o;
            public TextView p;
            public TextView q;

            static {
                new HashMap();
            }

            @Override // X.C818380Vwn
            public final void initView(View rootView) {
                Intrinsics.checkNotNullParameter(rootView, "rootView");
                this.f2837m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3l1_res_0x7f0ac040);
                this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.xkx);
                this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._3lx_res_0x7f0ac03c);
                this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.uuv);
                this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.x84);
            }

            public static String V(long j) {
                long j2 = 100;
                long j3 = j - ((j / j2) * j2);
                if (j3 >= 10) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('.');
                    long j4 = 10;
                    if (j3 % j4 == 0) {
                        j3 /= j4;
                    }
                    sb.append(j3);
                    return StringBuilderCache.release(sb);
                }
                if (j3 > 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(".0");
                    sb2.append(j3);
                    return StringBuilderCache.release(sb2);
                }
                return "";
            }

            @Override // X.C818380Vwn
            public final void bind(VideoItemParams videoItemParams) {
                SpecialImageStruct specialImageStruct;
                ProductImagePriceInfo productImagePriceInfo;
                String str;
                if (videoItemParams == null) {
                    View view = this.o;
                    if (view != null) {
                        view.setVisibility(8);
                        return;
                    }
                    return;
                }
                Aweme aweme = this.j;
                if (aweme != null && (specialImageStruct = aweme.specialImageInfo) != null && (productImagePriceInfo = specialImageStruct.productInfo) != null) {
                    long j = productImagePriceInfo.minPrice;
                    if (j <= 0) {
                        View view2 = this.o;
                        if (view2 != null) {
                            view2.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    View view3 = this.o;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    long j2 = productImagePriceInfo.maxPrice;
                    String str2 = productImagePriceInfo.header;
                    TextView textView = this.p;
                    if (textView != null) {
                        SpannableString spannableString = new SpannableString("¥");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(13, true), 0, 1, 33);
                        textView.setText(spannableString);
                    }
                    TextView textView2 = this.n;
                    if (textView2 != null) {
                        textView2.setText(str2);
                    }
                    long j3 = 100;
                    long j4 = j / j3;
                    long j5 = j2 / j3;
                    String str3 = "";
                    if (j5 > j4 || (j5 == 0 && j4 == 0 && j2 > 0)) {
                        TextView textView3 = this.f2837m;
                        if (textView3 != null) {
                            String strValueOf = String.valueOf(j4);
                            String strV = V(j);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('-');
                            sb.append(j5);
                            textView3.setText(W(strValueOf, strV, StringBuilderCache.release(sb), V(j2)));
                        }
                    } else {
                        TextView textView4 = this.f2837m;
                        if (textView4 != null) {
                            textView4.setText(W(String.valueOf(j4), V(j), "", ""));
                        }
                    }
                    View view4 = this.o;
                    if (view4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS42S0100000_4(videoItemParams, 198));
                    }
                    ProductImagePriceInfo productImagePriceInfo2 = specialImageStruct.productInfo;
                    if (productImagePriceInfo2 != null && productImagePriceInfo2.salesDesc != null) {
                        TextView textView5 = this.q;
                        if (textView5 != null) {
                            textView5.setVisibility(0);
                        }
                        TextView textView6 = this.q;
                        if (textView6 != null) {
                            ProductImagePriceInfo productImagePriceInfo3 = specialImageStruct.productInfo;
                            if (productImagePriceInfo3 != null && (str = productImagePriceInfo3.salesDesc) != null) {
                                str3 = str;
                            }
                            textView6.setText(str3);
                            return;
                        }
                        return;
                    }
                    TextView textView7 = this.q;
                    if (textView7 == null) {
                        return;
                    }
                    textView7.setVisibility(8);
                    return;
                }
                View view5 = this.o;
                if (view5 != null) {
                    view5.setVisibility(8);
                }
            }

            public static SpannableString W(String str, String str2, String str3, String str4) {
                boolean z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(str2);
                sb.append(str3);
                sb.append(str4);
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                if (str2.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    int length = str.length();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(17, true), length, str2.length() + length, 33);
                }
                if (str4.length() > 0) {
                    int length2 = str.length() + str2.length() + str3.length();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(17, true), length2, str4.length() + length2, 33);
                }
                return spannableString;
            }
        });
        qGroupPresenter2.add(new C818410Vwq());
        this.a = qGroupPresenter2;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x014c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02ad A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0100 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0113  */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int visibility(com.ss.android.ugc.aweme.kiwi.model.QModel r17) {
        /*
            Method dump skipped, instructions count: 691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.module.PhotoLeftProductModule.visibility(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d27ba, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
