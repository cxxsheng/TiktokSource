package com.ss.android.ugc.aweme.discover.tabguide;

import O.O;
import X.C0Y0G;
import X.C1180550giY;
import X.C1180560giZ;
import X.C1180620gif;
import X.C1180650gii;
import X.C1IUN;
import X.C563940LxN;
import X.InterfaceC1214770hbk;
import Y.ACallableS413S0100000_26;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.op.api.ISearchJson;
import com.ss.android.ugc.aweme.search.tabguide.TabGuideMobHelper;
import com.ss.android.ugc.aweme.search.tabguide.model.IconInfo;
import com.ss.android.ugc.aweme.widget.SearchTabAccessibilityOpt;
import com.ss.android.ugc.aweme.widget.SearchTabWithTagView;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ImageGuide {
    public final String LIZ;
    public final C1180550giY LIZIZ;
    public final InterfaceC1214770hbk LIZJ;
    public final Keva LIZLLL;
    public String LJ;
    public final NextLiveData<Bitmap> LJFF;
    public WeakReference<SearchTabWithTagView> LJI;
    public ImageType LJII;
    public volatile boolean LJIIIIZZ;
    public long LJIIIZ;
    public final C1180620gif LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ImageType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ImageType[] $VALUES;
        public static final ImageType COLOR;
        public static final ImageType COLOR_SELECTED;
        public static final ImageType NORMAL;

        public static EnumEntries<ImageType> getEntries() {
            return $ENTRIES;
        }

        public static ImageType[] values() {
            return (ImageType[]) $VALUES.clone();
        }

        static {
            ImageType imageType = new ImageType("NORMAL", 0);
            NORMAL = imageType;
            ImageType imageType2 = new ImageType("COLOR", 1);
            COLOR = imageType2;
            ImageType imageType3 = new ImageType("COLOR_SELECTED", 2);
            COLOR_SELECTED = imageType3;
            ImageType[] imageTypeArr = {imageType, imageType2, imageType3};
            $VALUES = imageTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(imageTypeArr);
        }

        public static ImageType valueOf(String str) {
            return (ImageType) Enum.valueOf(ImageType.class, str);
        }

        public ImageType(String str, int i) {
        }
    }

    public final void LIZJ() {
        Map<String, String> map;
        if (this.LIZIZ.LJIIJJI) {
            TabGuideMobHelper tabGuideMobHelper = TabGuideMobHelper.LIZ;
            IconInfo iconInfo = (IconInfo) this.LJIILIIL.getValue();
            String str = this.LIZ;
            tabGuideMobHelper.getClass();
            TabGuideMobHelper.LIZIZ(iconInfo, str, "hit_exit");
            return;
        }
        TabImageViewModel tabImageViewModelLIZIZ = C1180560giZ.LIZIZ();
        if (tabImageViewModelLIZIZ == null || (map = tabImageViewModelLIZIZ.c) == null) {
            return;
        }
        map.put(this.LIZIZ.LJIIIZ(), "hit_exit");
    }

    public final String LIZIZ(ImageType imageType) {
        if (imageType != null) {
            int i = C1180650gii.LIZ[imageType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return this.LIZIZ.LIZJ();
                    }
                    return null;
                }
                return this.LIZIZ.LIZIZ();
            }
            return this.LIZIZ.LJI();
        }
        return null;
    }

    public final void LJFF(C1180620gif c1180620gif) {
        try {
            this.LIZLLL.storeString(O.C("TAB_IMAGE_INFO_EXIT_DATA_", this.LIZIZ.LJIIIZ()), ((ISearchJson) this.LJIIL.getValue()).toJson(c1180620gif));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.tab6.ima98", "sto1imifoke", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJI(DmtTabLayout.Tab tab) {
        SearchTabWithTagView searchTabWithTagView;
        SearchTabWithTagView searchTabWithTagView2;
        if (tab == null) {
            WeakReference<SearchTabWithTagView> weakReference = this.LJI;
            if (weakReference != null && (searchTabWithTagView2 = weakReference.get()) != null) {
                LIZLLL(searchTabWithTagView2);
                return;
            }
            return;
        }
        View customView = tab.getCustomView();
        if (!(customView instanceof SearchTabWithTagView) || (searchTabWithTagView = (SearchTabWithTagView) customView) == null || searchTabWithTagView.LIZ().getVisibility() != 0) {
            return;
        }
        LIZLLL(searchTabWithTagView);
    }

    public final void LIZLLL(SearchTabWithTagView searchTabWithTagView) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        if (searchTabWithTagView == null || !Intrinsics.areEqual(searchTabWithTagView.LIZ().getTag(), Integer.valueOf(hashCode()))) {
            return;
        }
        searchTabWithTagView.LIZ().setVisibility(8);
        searchTabWithTagView.LIZIZ().setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchTabWithTagView, R.id.r_9_res_0x7f0a78f7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.addRule(17, android.R.id.text1);
            }
            searchTabWithTagView.requestLayout();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchTabWithTagView, R.id._0c__res_0x7f0aabe8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.addRule(17, android.R.id.text1);
            }
            searchTabWithTagView.requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final java.lang.String r6, kotlin.jvm.functions.Function1<? super android.graphics.Bitmap, kotlin.Unit> r7) {
        /*
            r5 = this;
            if (r6 == 0) goto L77
            android.net.Uri r3 = android.net.Uri.parse(r6)
            X.0hbk r1 = r5.LIZJ
            if (r1 == 0) goto L43
            android.graphics.Bitmap r2 = r1.LIZJ(r3)
            if (r2 != 0) goto L29
            boolean r0 = r1.LJIIIIZZ(r3)
            if (r0 == 0) goto L43
            java.io.File r0 = r1.LJII(r3)
            if (r0 == 0) goto L43
            java.lang.String r0 = r0.getPath()
            android.graphics.Bitmap r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0)
            if (r2 == 0) goto L43
            r1.LJ(r2, r3)
        L29:
            if (r7 == 0) goto L43
            android.graphics.Bitmap$Config r1 = r2.getConfig()
            boolean r0 = r2.isMutable()
            android.graphics.Bitmap r1 = r2.copy(r1, r0)
            java.lang.String r0 = "copy(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r7.invoke(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L77
        L43:
            kotlin.jvm.internal.ALambdaS905S0100000_21 r4 = new kotlin.jvm.internal.ALambdaS905S0100000_21
            r0 = 78
            r4.<init>(r7, r0)
            X.1IUN r0 = X.C1IUN.LIZJ
            java.lang.ref.WeakReference r0 = r0.Q()
            if (r0 == 0) goto L77
            java.lang.Object r3 = r0.get()
            android.content.Context r3 = (android.content.Context) r3
            if (r3 == 0) goto L77
            com.bytedance.lighten.core.converter.BaseImageUrlModel r2 = new com.bytedance.lighten.core.converter.BaseImageUrlModel
            r0 = 1
            java.lang.String[] r1 = new java.lang.String[r0]
            r0 = 0
            r1[r0] = r6
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r1)
            r2.<init>(r0)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r2)
            r1.LIZLLL = r3
            X.0gik r0 = new X.0gik
            r0.<init>()
            r1.loadBitmap(r0)
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.tabguide.ImageGuide.LIZ(java.lang.String, kotlin.jvm.functions.Function1):void");
    }

    public final void LJ(SearchTabWithTagView searchTabWithTagView, Bitmap bitmap) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        if (bitmap == null || searchTabWithTagView == null || bitmap.isRecycled()) {
            return;
        }
        float fLJII = this.LIZIZ.LJII();
        ImageView imageViewLIZ = searchTabWithTagView.LIZ();
        imageViewLIZ.setImageBitmap(bitmap);
        imageViewLIZ.setContentDescription(this.LIZIZ.LJIIJ());
        if (SearchTabAccessibilityOpt.LIZ()) {
            ViewCompat.setAccessibilityDelegate(imageViewLIZ, new C563940LxN());
        } else {
            C0Y0G.LIZ(imageViewLIZ);
        }
        if (fLJII <= 0.0f && bitmap.getHeight() > 0.0f) {
            fLJII = bitmap.getWidth() / bitmap.getHeight();
        }
        imageViewLIZ.getLayoutParams().width = (int) (imageViewLIZ.getLayoutParams().height * fLJII);
        imageViewLIZ.requestLayout();
        searchTabWithTagView.LIZ().setTag(Integer.valueOf(hashCode()));
        this.LJI = new WeakReference<>(searchTabWithTagView);
        searchTabWithTagView.LIZIZ().setVisibility(8);
        imageViewLIZ.setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchTabWithTagView, R.id.r_9_res_0x7f0a78f7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.addRule(17, android.R.id.icon1);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchTabWithTagView, R.id._0c__res_0x7f0aabe8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if ((layoutParams4 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.addRule(17, android.R.id.icon1);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.requestLayout();
        }
    }

    public ImageGuide(String str, C1180550giY tabImageInfo, InterfaceC1214770hbk interfaceC1214770hbk, Keva keva) {
        C1180620gif c1180620gif;
        Intrinsics.checkNotNullParameter(tabImageInfo, "tabImageInfo");
        Intrinsics.checkNotNullParameter(keva, "keva");
        this.LIZ = str;
        this.LIZIZ = tabImageInfo;
        this.LIZJ = interfaceC1214770hbk;
        this.LIZLLL = keva;
        this.LJ = "";
        this.LJFF = new NextLiveData<>();
        String tabType = tabImageInfo.LJIIIZ();
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TAB_IMAGE_INFO_EXIT_DATA_");
            sb.append(tabType);
            String string = keva.getString(StringBuilderCache.release(sb), "");
            if (Intrinsics.areEqual(string, "")) {
                c1180620gif = new C1180620gif(0, 0, null, null, 0, 0);
            } else {
                Object objFromJson = C1IUN.LIZJ.h().fromJson(string, C1180620gif.class);
                Intrinsics.checkNotNull(objFromJson);
                c1180620gif = (C1180620gif) objFromJson;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.tab6.ima57", "gimifoke", "java/lang/Exception", ProfileManager.VERSION);
            c1180620gif = new C1180620gif(0, 0, null, null, 0, 0);
        }
        this.LJIIJ = c1180620gif;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, BuildConfig.VERSION_CODE));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(220));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 120));
        Task.callInBackground(new ACallableS413S0100000_26(this, 6));
    }
}
