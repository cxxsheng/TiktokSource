package com.ss.android.ugc.aweme.shadow;

import X.C930303da;
import X.InterfaceC945900ac5;
import Y.AComparatorS72S0000000_19;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MainArchCommon;
import com.ss.android.ugc.aweme.shadow.config.HpVideoTopShadowConfig;
import com.ss.android.ugc.aweme.shadow.config.HpVideoTopShadowStrategy;
import com.ss.android.ugc.aweme.shadow.producer.BaseCachedShadowProcessor;
import com.ss.android.ugc.aweme.shadow.producer.ITopShadowProcessorPriority;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes16.dex */
public final class TopShadowManager implements ITopShadowManager {
    public static volatile TopShadowManager LIZIZ;
    public final List<InterfaceC945900ac5> LIZ;

    public static TopShadowManager LIZIZ() {
        if (LIZIZ == null) {
            synchronized (TopShadowManager.class) {
                if (LIZIZ == null) {
                    LIZIZ = new TopShadowManager();
                }
            }
        }
        return LIZIZ;
    }

    public TopShadowManager() {
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC945900ac5[]{new BaseCachedShadowProcessor() { // from class: X.1Hk6
            @Override // X.InterfaceC945900ac5
            public final boolean LIZIZ(C930303da c930303da) {
                return true;
            }

            @Override // X.InterfaceC945900ac5
            public final ITopShadowProcessorPriority priority() {
                return ITopShadowProcessorPriority.DEFAULT;
            }

            @Override // com.ss.android.ugc.aweme.shadow.producer.BaseCachedShadowProcessor
            public final boolean LJ() {
                if (HpVideoTopShadowConfig.LIZIZ() && ((C2370501Hk5) HpVideoTopShadowConfig.LIZLLL.getValue()).LIZJ() == HpVideoTopShadowStrategy.DEFAULT.getValue()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.shadow.producer.BaseCachedShadowProcessor
            public final Drawable LIZJ() {
                String strLIZJ;
                C2370541Hk9 c2370541Hk9LIZ = HpVideoTopShadowConfig.LIZ();
                if (c2370541Hk9LIZ != null) {
                    strLIZJ = c2370541Hk9LIZ.LIZJ();
                } else {
                    strLIZJ = null;
                }
                return new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{C962950b3a.LIZ(HpVideoTopShadowConfig.LIZIZ, strLIZJ), 0});
            }

            @Override // com.ss.android.ugc.aweme.shadow.producer.BaseCachedShadowProcessor
            public final int LIZLLL() {
                int iRoundToInt;
                if (HpVideoTopShadowConfig.LIZ() != null) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = HpVideoTopShadowConfig.LIZ;
                }
                return iRoundToInt + this.LIZIZ;
            }
        }, new BaseCachedShadowProcessor() { // from class: X.1Hk7
            @Override // X.InterfaceC945900ac5
            public final boolean LIZIZ(C930303da c930303da) {
                return true;
            }

            @Override // X.InterfaceC945900ac5
            public final ITopShadowProcessorPriority priority() {
                return ITopShadowProcessorPriority.STATUS_BAR_OPTIMIZE;
            }

            @Override // com.ss.android.ugc.aweme.shadow.producer.BaseCachedShadowProcessor
            public final Drawable LIZJ() throws Resources.NotFoundException {
                String strLIZJ;
                C2370541Hk9 c2370541Hk9LIZ = HpVideoTopShadowConfig.LIZ();
                if (c2370541Hk9LIZ != null) {
                    strLIZJ = c2370541Hk9LIZ.LIZJ();
                } else {
                    strLIZJ = null;
                }
                int iLIZ = C962950b3a.LIZ(HpVideoTopShadowConfig.LIZIZ, strLIZJ);
                int statusBarHeight = ScreenUtils.getStatusBarHeight();
                this.LIZIZ = statusBarHeight;
                return new C1097204At(iLIZ, iLIZ, statusBarHeight);
            }

            @Override // com.ss.android.ugc.aweme.shadow.producer.BaseCachedShadowProcessor
            public final int LIZLLL() {
                int iRoundToInt;
                if (HpVideoTopShadowConfig.LIZ() != null) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = HpVideoTopShadowConfig.LIZ;
                }
                return iRoundToInt + this.LIZIZ;
            }

            @Override // com.ss.android.ugc.aweme.shadow.producer.BaseCachedShadowProcessor
            public final boolean LJ() {
                if (HpVideoTopShadowConfig.LIZIZ()) {
                    Lazy lazy = HpVideoTopShadowConfig.LIZLLL;
                    if (((C2370501Hk5) lazy.getValue()).LIZJ() == HpVideoTopShadowStrategy.STATUS_BAR_OPTIMIZE.getValue() || ((C2370501Hk5) lazy.getValue()).LIZJ() == HpVideoTopShadowStrategy.STATUS_BAR_AND_BRIGHT_OPTIMIZE.getValue()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }, new BaseCachedShadowProcessor() { // from class: X.1Hk8
            @Override // X.InterfaceC945900ac5
            public final ITopShadowProcessorPriority priority() {
                return ITopShadowProcessorPriority.STATUS_BAR_AND_BRIGHT_OPTIMIZE;
            }

            @Override // com.ss.android.ugc.aweme.shadow.producer.BaseCachedShadowProcessor
            public final Drawable LIZJ() throws Resources.NotFoundException {
                String strLIZ;
                C2370541Hk9 c2370541Hk9LIZ = HpVideoTopShadowConfig.LIZ();
                if (c2370541Hk9LIZ != null) {
                    strLIZ = c2370541Hk9LIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                int iLIZ = C962950b3a.LIZ(HpVideoTopShadowConfig.LIZIZ, strLIZ);
                int statusBarHeight = ScreenUtils.getStatusBarHeight();
                this.LIZIZ = statusBarHeight;
                return new C1097204At(iLIZ, iLIZ, statusBarHeight);
            }

            @Override // com.ss.android.ugc.aweme.shadow.producer.BaseCachedShadowProcessor
            public final boolean LJ() {
                if (HpVideoTopShadowConfig.LIZIZ() && ((C2370501Hk5) HpVideoTopShadowConfig.LIZLLL.getValue()).LIZJ() == HpVideoTopShadowStrategy.STATUS_BAR_AND_BRIGHT_OPTIMIZE.getValue()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.shadow.producer.BaseCachedShadowProcessor
            public final int LIZLLL() {
                int iRoundToInt;
                if (HpVideoTopShadowConfig.LIZ() != null) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = HpVideoTopShadowConfig.LIZ;
                }
                return iRoundToInt + this.LIZIZ;
            }

            @Override // X.InterfaceC945900ac5
            public final boolean LIZIZ(C930303da c930303da) {
                MainArchCommon mainArchCommon;
                Aweme aweme = c930303da.LIZ;
                if (aweme != null && (mainArchCommon = aweme.mainArchCommon) != null && mainArchCommon.topLightInfo > 80.0f) {
                    return true;
                }
                return false;
            }
        }});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((InterfaceC945900ac5) obj).isEnable()) {
                arrayList.add(obj);
            }
        }
        List<InterfaceC945900ac5> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        this.LIZ = mutableList;
        if (mutableList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, new AComparatorS72S0000000_19(63));
        }
    }

    @Override // com.ss.android.ugc.aweme.shadow.ITopShadowManager
    public final void LIZ(View view, C930303da c930303da) {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && !topTabAbility.canShowShadowBackground()) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS853S0100000_22(view, 773));
            return;
        }
        for (InterfaceC945900ac5 interfaceC945900ac5 : this.LIZ) {
            if (interfaceC945900ac5.LIZIZ(c930303da)) {
                interfaceC945900ac5.LIZ(view, c930303da);
                return;
            }
        }
    }
}
