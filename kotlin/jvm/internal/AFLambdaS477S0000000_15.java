package kotlin.jvm.internal;

import X.C040T;
import X.C1621630sBy;
import X.C270760AcZ;
import X.C270860Acj;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.SettingEntranceView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.tabs.TabLayout;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes8.dex */
public class AFLambdaS477S0000000_15 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(11);
    public final int $t;

    public static AFLambdaS477S0000000_15 get$arr$(int i) {
        AFLambdaS477S0000000_15 aFLambdaS477S0000000_15 = (AFLambdaS477S0000000_15) arr$.get(i);
        if (aFLambdaS477S0000000_15 != null) {
            return aFLambdaS477S0000000_15;
        }
        arr$.compareAndSet(i, null, new AFLambdaS477S0000000_15(i));
        return (AFLambdaS477S0000000_15) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS477S0000000_15(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS477S0000000_15 aFLambdaS477S0000000_15, Object obj, Object obj2, Object obj3) {
        String firstLevelTabFragmentName = (String) obj;
        Intrinsics.checkNotNullParameter(firstLevelTabFragmentName, "firstLevelTabFragmentName");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS477S0000000_15 aFLambdaS477S0000000_15, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        List firstLevelTabFragmentList = (List) obj2;
        Intrinsics.checkNotNullParameter(firstLevelTabFragmentList, "firstLevelTabFragmentList");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS477S0000000_15 aFLambdaS477S0000000_15, Object obj, Object obj2, Object obj3) {
        ((Number) obj).intValue();
        List firstLevelTabFragmentList = (List) obj3;
        Intrinsics.checkNotNullParameter(firstLevelTabFragmentList, "firstLevelTabFragmentList");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS477S0000000_15 aFLambdaS477S0000000_15, Object obj, Object obj2, Object obj3) {
        List musicList = (List) obj;
        List data = (List) obj2;
        C270860Acj secondLevelTabData = (C270860Acj) obj3;
        Intrinsics.checkNotNullParameter(musicList, "musicList");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        data.addAll(musicList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS477S0000000_15 aFLambdaS477S0000000_15, Object obj, Object obj2, Object obj3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnniX load fail, url=");
        sb.append((String) obj2);
        sb.append(", reason=");
        sb.append((String) obj3);
        ALogger.i("ReusableLynxRankEntrance", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS477S0000000_15 aFLambdaS477S0000000_15, Object obj, Object obj2, Object obj3) {
        boolean z;
        Boolean isStreamRending = (Boolean) obj;
        Boolean isRtcClientInitialized = (Boolean) obj2;
        Boolean isMultiAvatarMode = (Boolean) obj3;
        Intrinsics.checkNotNullParameter(isStreamRending, "isStreamRending");
        Intrinsics.checkNotNullParameter(isRtcClientInitialized, "isRtcClientInitialized");
        Intrinsics.checkNotNullParameter(isMultiAvatarMode, "isMultiAvatarMode");
        if (isStreamRending.booleanValue() && isRtcClientInitialized.booleanValue() && isMultiAvatarMode.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS477S0000000_15 aFLambdaS477S0000000_15, Object obj, Object obj2, Object obj3) {
        boolean z;
        Boolean isStreamRending = (Boolean) obj;
        Boolean isRtcClientInitialized = (Boolean) obj2;
        Boolean isSelfCPosition = (Boolean) obj3;
        Intrinsics.checkNotNullParameter(isStreamRending, "isStreamRending");
        Intrinsics.checkNotNullParameter(isRtcClientInitialized, "isRtcClientInitialized");
        Intrinsics.checkNotNullParameter(isSelfCPosition, "isSelfCPosition");
        if (isStreamRending.booleanValue() && isRtcClientInitialized.booleanValue() && isSelfCPosition.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS477S0000000_15 aFLambdaS477S0000000_15, Object obj, Object obj2, Object obj3) {
        boolean z;
        Boolean isSelfCPosition = (Boolean) obj;
        Boolean isRtcClientInitialized = (Boolean) obj2;
        Boolean isStreamRending = (Boolean) obj3;
        Intrinsics.checkNotNullParameter(isSelfCPosition, "isSelfCPosition");
        Intrinsics.checkNotNullParameter(isRtcClientInitialized, "isRtcClientInitialized");
        Intrinsics.checkNotNullParameter(isStreamRending, "isStreamRending");
        if (isSelfCPosition.booleanValue() && isRtcClientInitialized.booleanValue() && isStreamRending.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS477S0000000_15 aFLambdaS477S0000000_15, Object obj, Object obj2, Object obj3) {
        boolean z;
        Boolean isStreamRending = (Boolean) obj;
        Boolean isRtcClientInitialized = (Boolean) obj2;
        Boolean isMultiAvatarMode = (Boolean) obj3;
        Intrinsics.checkNotNullParameter(isStreamRending, "isStreamRending");
        Intrinsics.checkNotNullParameter(isRtcClientInitialized, "isRtcClientInitialized");
        Intrinsics.checkNotNullParameter(isMultiAvatarMode, "isMultiAvatarMode");
        if (isStreamRending.booleanValue() && isRtcClientInitialized.booleanValue() && isMultiAvatarMode.booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS477S0000000_15 aFLambdaS477S0000000_15, Object obj, Object obj2, Object obj3) {
        TabLayout.TabView tabView;
        TabLayout.TabView tabView2;
        TabLayout.TabView tabView3;
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        TabLayout tabLayout = (TabLayout) obj;
        FrameLayout frameLayout = (FrameLayout) obj2;
        FrameLayout frameLayout2 = (FrameLayout) obj3;
        if (C270760AcZ.LJIIIIZZ()) {
            if (tabLayout != null) {
                ViewGroup.LayoutParams layoutParams3 = tabLayout.getLayoutParams();
                layoutParams3.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabLayout, layoutParams3);
                UIUtils.updateLayoutMargin(tabLayout, C1621630sBy.LIZJ(5.0f), 0, 0, 0);
                int tabCount = tabLayout.getTabCount();
                if (tabCount >= 0) {
                    int i = 0;
                    while (true) {
                        TabLayout.Tab tabAt = tabLayout.getTabAt(i);
                        TabLayout.TabView tabView4 = null;
                        if (tabAt != null) {
                            tabView = tabAt.view;
                        } else {
                            tabView = null;
                        }
                        if ((tabView instanceof View) && tabView != null) {
                            tabView.setPadding(0, 0, 0, 0);
                        }
                        TabLayout.Tab tabAt2 = tabLayout.getTabAt(i);
                        if (tabAt2 != null) {
                            tabView2 = tabAt2.view;
                        } else {
                            tabView2 = null;
                        }
                        if (!(tabView2 instanceof View)) {
                            tabView2 = null;
                        }
                        UIUtils.updateLayoutMargin(tabView2, C1621630sBy.LIZJ(11.0f), 0, C1621630sBy.LIZJ(11.0f), 0);
                        TabLayout.Tab tabAt3 = tabLayout.getTabAt(i);
                        if (tabAt3 != null) {
                            tabView3 = tabAt3.view;
                        } else {
                            tabView3 = null;
                        }
                        if ((tabView3 instanceof LinearLayout) && tabView3 != null) {
                            layoutParams = tabView3.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
                            layoutParams2.width = -2;
                            layoutParams2.weight = 0.0f;
                        } else {
                            layoutParams2 = null;
                        }
                        TabLayout.Tab tabAt4 = tabLayout.getTabAt(i);
                        if (tabAt4 != null) {
                            tabView4 = tabAt4.view;
                        }
                        if ((tabView4 instanceof LinearLayout) && tabView4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabView4, layoutParams2);
                        }
                        if (i == tabCount) {
                            break;
                        }
                        i++;
                    }
                }
            }
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                Context context = frameLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C040T c040t = new C040T(context);
                SettingEntranceView settingEntranceView = c040t.a;
                if (settingEntranceView != null) {
                    settingEntranceView.b = frameLayout2;
                }
                frameLayout.addView(c040t);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS477S0000000_15 aFLambdaS477S0000000_15, Object obj, Object obj2, Object obj3) {
        TabLayout.TabView tabView;
        TabLayout.TabView tabView2;
        TabLayout.TabView tabView3;
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        TabLayout tabLayout = (TabLayout) obj;
        FrameLayout frameLayout = (FrameLayout) obj2;
        FrameLayout frameLayout2 = (FrameLayout) obj3;
        if (tabLayout != null) {
            ViewGroup.LayoutParams layoutParams3 = tabLayout.getLayoutParams();
            layoutParams3.width = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabLayout, layoutParams3);
            UIUtils.updateLayoutMargin(tabLayout, C1621630sBy.LIZJ(5.0f), 0, 0, 0);
            int tabCount = tabLayout.getTabCount();
            if (tabCount >= 0) {
                int i = 0;
                while (true) {
                    TabLayout.Tab tabAt = tabLayout.getTabAt(i);
                    TabLayout.TabView tabView4 = null;
                    if (tabAt != null) {
                        tabView = tabAt.view;
                    } else {
                        tabView = null;
                    }
                    if ((tabView instanceof View) && tabView != null) {
                        tabView.setPadding(0, 0, 0, 0);
                    }
                    TabLayout.Tab tabAt2 = tabLayout.getTabAt(i);
                    if (tabAt2 != null) {
                        tabView2 = tabAt2.view;
                    } else {
                        tabView2 = null;
                    }
                    if (!(tabView2 instanceof View)) {
                        tabView2 = null;
                    }
                    UIUtils.updateLayoutMargin(tabView2, C1621630sBy.LIZJ(11.0f), 0, C1621630sBy.LIZJ(11.0f), 0);
                    TabLayout.Tab tabAt3 = tabLayout.getTabAt(i);
                    if (tabAt3 != null) {
                        tabView3 = tabAt3.view;
                    } else {
                        tabView3 = null;
                    }
                    if ((tabView3 instanceof LinearLayout) && tabView3 != null) {
                        layoutParams = tabView3.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams) != null) {
                        layoutParams2.width = -2;
                        layoutParams2.weight = 0.0f;
                    } else {
                        layoutParams2 = null;
                    }
                    TabLayout.Tab tabAt4 = tabLayout.getTabAt(i);
                    if (tabAt4 != null) {
                        tabView4 = tabAt4.view;
                    }
                    if ((tabView4 instanceof LinearLayout) && tabView4 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tabView4, layoutParams2);
                    }
                    if (i == tabCount) {
                        break;
                    }
                    i++;
                }
            }
        }
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C040T c040t = new C040T(context);
            SettingEntranceView settingEntranceView = c040t.a;
            if (settingEntranceView != null) {
                settingEntranceView.b = frameLayout2;
            }
            frameLayout.addView(c040t);
        }
        return Unit.INSTANCE;
    }
}
