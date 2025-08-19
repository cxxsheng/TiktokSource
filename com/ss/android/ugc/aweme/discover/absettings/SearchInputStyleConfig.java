package com.ss.android.ugc.aweme.discover.absettings;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@SettingsKey("search_bar_style_config")
/* loaded from: classes20.dex */
public final class SearchInputStyleConfig {

    @Group(isDefault = true, value = "默认空")
    public static final SearchBarBorder LIZ;
    public static final Lazy LIZIZ;

    static {
        SearchBarBorder searchBarBorder = new SearchBarBorder();
        searchBarBorder.setEnterFrom(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"search_order_center", "search_order_center_ecom_live_channel"}));
        searchBarBorder.setBorderColor("FF161823");
        searchBarBorder.setButtonLeft("FF161823");
        searchBarBorder.setButtonRight("FF161823");
        LIZ = searchBarBorder;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(102));
    }

    public static Drawable LIZIZ(String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (z) {
            int[] iArr = {-1, -1};
            SearchBarBorder searchBarBorder = (SearchBarBorder) LIZIZ.getValue();
            if (searchBarBorder != null) {
                String buttonLeft = searchBarBorder.getButtonLeft();
                if (buttonLeft != null) {
                    try {
                        if (!StringsKt__StringsJVMKt.startsWith$default(buttonLeft, "#", false, 2, null)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append('#');
                            sb.append(buttonLeft);
                            buttonLeft = StringBuilderCache.release(sb);
                        }
                        iArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(buttonLeft);
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.abs1.sea68", "gecobutcol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    }
                }
                String buttonRight = searchBarBorder.getButtonRight();
                if (buttonRight != null) {
                    try {
                        if (!StringsKt__StringsJVMKt.startsWith$default(buttonRight, "#", false, 2, null)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append('#');
                            sb2.append(buttonRight);
                            buttonRight = StringBuilderCache.release(sb2);
                        }
                        iArr[1] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(buttonRight);
                    } catch (IllegalArgumentException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.abs1.sea68", "gecobutcol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    }
                }
            }
            int i = iArr[0];
            if (i == -1 && iArr[1] == -1) {
                return null;
            }
            if (i == -1) {
                iArr[0] = iArr[1];
            } else if (iArr[1] == -1) {
                iArr[1] = i;
            }
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArr);
            Lazy lazy = SearchTools.LIZ;
            gradientDrawable.setCornerRadius(SearchDensityTool.LIZ(13));
            return gradientDrawable;
        }
        if (!SearchInputStyleAB.LJ(enterFrom)) {
            return null;
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(Color.argb(87, 255, 255, 255));
        Lazy lazy2 = SearchTools.LIZ;
        gradientDrawable2.setCornerRadius(SearchDensityTool.LIZ(13));
        return gradientDrawable2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.drawable.Drawable LIZ(android.content.Context r10, boolean r11, boolean r12, java.lang.String r13, int r14) throws android.content.res.Resources.NotFoundException {
        /*
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r7 = 0
            if (r10 != 0) goto L9
            return r7
        L9:
            r9 = 1
            r8 = 16
            r4 = 0
            if (r12 == 0) goto L78
            if (r14 == 0) goto L4e
            android.content.res.Resources r0 = r10.getResources()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r0, r14)
        L19:
            android.graphics.drawable.GradientDrawable r5 = new android.graphics.drawable.GradientDrawable
            r5.<init>()
            r5.setColor(r0)
            if (r11 == 0) goto L6d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleConfig.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.discover.absettings.SearchBarBorder r0 = (com.ss.android.ugc.aweme.discover.absettings.SearchBarBorder) r0
            r6 = -1
            if (r0 == 0) goto L61
            java.lang.String r2 = r0.getBorderColor()
            if (r2 == 0) goto L61
            r1 = 2
            java.lang.String r0 = "#"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r2, r0, r4, r1, r7)
            if (r0 != 0) goto L50
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 35
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L50
        L4e:
            r0 = 0
            goto L19
        L50:
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r2)     // Catch: java.lang.IllegalArgumentException -> L55
            goto L62
        L55:
            r4 = move-exception
            java.lang.String r3 = "java/lang/IllegalArgumentException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.d.abs1.sea68"
            java.lang.String r0 = "gecoborcol"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L61:
            r1 = -1
        L62:
            if (r1 == r6) goto L6d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.utils.SearchTools.LIZ
            int r0 = com.ss.android.ugc.aweme.search.utils.SearchDensityTool.LIZ(r9)
            r5.setStroke(r0, r1)
        L6d:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.utils.SearchTools.LIZ
            int r0 = com.ss.android.ugc.aweme.search.utils.SearchDensityTool.LIZ(r8)
            float r0 = (float) r0
            r5.setCornerRadius(r0)
            return r5
        L78:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB.LIZIZ(r13)
            r3 = 255(0xff, float:3.57E-43)
            if (r0 == 0) goto La0
            android.graphics.drawable.GradientDrawable r2 = new android.graphics.drawable.GradientDrawable
            r2.<init>()
            r2.setColor(r4)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.utils.SearchTools.LIZ
            int r1 = com.ss.android.ugc.aweme.search.utils.SearchDensityTool.LIZ(r9)
            r0 = 87
            int r0 = android.graphics.Color.argb(r0, r3, r3, r3)
            r2.setStroke(r1, r0)
            int r0 = com.ss.android.ugc.aweme.search.utils.SearchDensityTool.LIZ(r8)
            float r0 = (float) r0
            r2.setCornerRadius(r0)
            return r2
        La0:
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB.LIZIZ(r13)
            if (r0 != 0) goto Lbf
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
            r1.<init>()
            r0 = 38
            int r0 = android.graphics.Color.argb(r0, r3, r3, r3)
            r1.setColor(r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.search.utils.SearchTools.LIZ
            int r0 = com.ss.android.ugc.aweme.search.utils.SearchDensityTool.LIZ(r8)
            float r0 = (float) r0
            r1.setCornerRadius(r0)
            return r1
        Lbf:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleConfig.LIZ(android.content.Context, boolean, boolean, java.lang.String, int):android.graphics.drawable.Drawable");
    }
}
