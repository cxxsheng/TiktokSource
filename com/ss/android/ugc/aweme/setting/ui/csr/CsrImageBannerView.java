package com.ss.android.ugc.aweme.setting.ui.csr;

import X.C0W6T;
import X.C0XNL;
import X.C1865690yXc;
import X.C829940WaL;
import X.InterfaceC841620WtB;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CsrImageBannerView extends RelativeLayout {
    public final ViewPager a;
    public final LinearLayout b;
    public InterfaceC841620WtB c;

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f7, code lost:
    
        r4.add(r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<java.lang.String> getImageResList() {
        /*
            r14 = this;
            com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectResManager r0 = com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectResManager.LIZ
            java.lang.String r1 = r0.LIZJ()
            java.lang.String r0 = r0.LIZJ()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto Lfd
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.io.File[] r1 = r0.listFiles()
            r5 = 2
            r13 = 0
            r10 = 0
            if (r1 == 0) goto L57
            int r0 = r1.length
            if (r0 == 0) goto L57
            java.util.Iterator r3 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r1)
        L2a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L57
            java.lang.Object r1 = r3.next()
            java.io.File r1 = (java.io.File) r1
            java.lang.String r2 = r1.getAbsolutePath()
            boolean r0 = r1.exists()
            if (r0 == 0) goto L2a
            java.lang.String r1 = r1.getAbsolutePath()
            java.lang.String r0 = "getAbsolutePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = ".png"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r1, r0, r10, r5, r13)
            if (r0 == 0) goto L2a
            if (r2 == 0) goto L2a
            r4.add(r2)
            goto L2a
        L57:
            java.util.List r8 = kotlin.collections.CollectionsKt.sorted(r4)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r8.iterator()
        L64:
            boolean r0 = r2.hasNext()
            java.lang.String r7 = "-night"
            if (r0 == 0) goto L7d
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r7, r10, r5, r13)
            if (r0 != 0) goto L64
            r3.add(r1)
            goto L64
        L7d:
            java.util.List r6 = kotlin.collections.CollectionsKt.sorted(r3)
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto Lfc
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r8.iterator()
        L95:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lac
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r7, r10, r5, r13)
            if (r0 == 0) goto L95
            r3.add(r1)
            goto L95
        Lac:
            java.util.List r7 = kotlin.collections.CollectionsKt.sorted(r3)
            java.util.Iterator r6 = r6.iterator()
        Lb4:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lfb
            java.lang.Object r8 = r6.next()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r9 = "/"
            r12 = 6
            r11 = r10
            int r0 = kotlin.text.StringsKt.lastIndexOf$default(r8, r9, r10, r11, r12, r13)
            int r1 = r0 + 1
            java.lang.String r9 = "."
            r11 = r10
            int r0 = kotlin.text.StringsKt.lastIndexOf$default(r8, r9, r10, r11, r12, r13)
            java.lang.String r3 = r8.substring(r1, r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.util.Iterator r2 = r7.iterator()
        Lde:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lf7
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = kotlin.text.StringsKt.contains$default(r0, r3, r10, r5, r13)
            if (r0 == 0) goto Lde
            if (r1 == 0) goto Lf7
            r4.add(r1)
            goto Lb4
        Lf7:
            r4.add(r8)
            goto Lb4
        Lfb:
            return r4
        Lfc:
            return r6
        Lfd:
            java.util.List r6 = kotlin.collections.CollectionsKt.emptyList()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.setting.ui.csr.CsrImageBannerView.getImageResList():java.util.List");
    }

    public final void setOnBannerViewStatusListener(InterfaceC841620WtB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = listener;
    }

    public static int LIZ(int i) {
        AhaUtil.Companion.getClass();
        return C1865690yXc.LIZ(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.cs.CsrImageBannerView", "com_ss_android_ugc_aweme_setting_ui_csr_CsrImageBannerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSelectedImgBitmap(Function1<? super Bitmap, Bitmap> applyLut) {
        Drawable drawable;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(applyLut, "applyLut");
        ViewPager viewPager = this.a;
        if (viewPager != null) {
            int currentItem = viewPager.getCurrentItem();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("csr_custom_tag_top_imageview_");
            sb.append(currentItem);
            ImageView imageView = (ImageView) findViewWithTag(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("csr_custom_tag_under_imageview_");
            sb2.append(currentItem);
            ImageView imageView2 = (ImageView) findViewWithTag(StringBuilderCache.release(sb2));
            Bitmap bitmapInvoke = null;
            if (imageView2 != null) {
                drawable = imageView2.getDrawable();
            } else {
                drawable = null;
            }
            if ((drawable instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable) != null && (bitmap = bitmapDrawable.getBitmap()) != null) {
                bitmapInvoke = applyLut.invoke(bitmap);
            }
            if (imageView != null) {
                imageView.setImageBitmap(bitmapInvoke);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CsrImageBannerView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        ImageView imageView;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3292, this);
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.znt);
        this.a = viewPager;
        this.b = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pg3);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C0W6T c0w6t = new C0W6T(context2, getImageResList());
        c0w6t.c = new ALambdaS851S0100000_20(this, 701);
        if (viewPager != null) {
            viewPager.setAdapter(c0w6t);
        }
        int count = c0w6t.getCount();
        for (int i = 0; i < count; i++) {
            ImageView imageView2 = new ImageView(getContext());
            AhaUtil.Companion.getClass();
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            imageView2.setImageDrawable(C829940WaL.LIZIZ(context3, R.drawable.__res_0x7f085784));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(LIZ(6), LIZ(6));
            layoutParams.setMargins(LIZ(3), 0, LIZ(3), 0);
            LinearLayout linearLayout = this.b;
            if (linearLayout != null) {
                linearLayout.addView(imageView2, i, layoutParams);
            }
        }
        LinearLayout linearLayout2 = this.b;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = linearLayout2 != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, 0) : null;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ImageView) && (imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
            AhaUtil.Companion.getClass();
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            imageView.setImageDrawable(C829940WaL.LIZIZ(context4, R.drawable.__res_0x7f085783));
        }
        ViewPager viewPager2 = this.a;
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0WtA
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i2, float f, int i3) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i2) {
                    int childCount;
                    ImageView imageView3;
                    int i3;
                    InterfaceC841620WtB interfaceC841620WtB = this.a.c;
                    if (interfaceC841620WtB != null) {
                        interfaceC841620WtB.LIZ();
                    }
                    LinearLayout linearLayout3 = this.a.b;
                    int i4 = 0;
                    if (linearLayout3 != null) {
                        childCount = linearLayout3.getChildCount();
                        if (childCount < 0) {
                            return;
                        }
                    } else {
                        childCount = 0;
                    }
                    while (true) {
                        LinearLayout linearLayout4 = this.a.b;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = null;
                        if (linearLayout4 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout4, i4);
                        }
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof ImageView) && (imageView3 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2) != null) {
                            AhaUtil.Companion.getClass();
                            Context context5 = this.a.getContext();
                            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                            if (i4 == i2) {
                                i3 = R.drawable.__res_0x7f085783;
                            } else {
                                i3 = R.drawable.__res_0x7f085784;
                            }
                            imageView3.setImageDrawable(C829940WaL.LIZIZ(context5, i3));
                        }
                        if (i4 != childCount) {
                            i4++;
                        } else {
                            return;
                        }
                    }
                }
            });
        }
    }
}
