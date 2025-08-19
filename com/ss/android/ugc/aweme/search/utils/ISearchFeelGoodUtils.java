package com.ss.android.ugc.aweme.search.utils;

import X.C1196380h85;
import X.InterfaceC970420bFd;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes20.dex */
public interface ISearchFeelGoodUtils {
    void LIZ(LifecycleOwner lifecycleOwner);

    void LIZIZ(LifecycleOwner lifecycleOwner);

    void LIZJ(int i, LifecycleOwner lifecycleOwner, InterfaceC970420bFd interfaceC970420bFd, C1196380h85 c1196380h85, String str, String str2, String str3);

    String LIZLLL(String str);

    void LJ(Fragment fragment, FrameLayout frameLayout, FeelGoodEntranceParams feelGoodEntranceParams);

    void LJFF(LifecycleOwner lifecycleOwner, boolean z);

    void hideFeelGoodTips(FrameLayout frameLayout, Integer num);

    void removeFeelGoodEntrance(FrameLayout frameLayout, Integer num);

    void showFeelGoodView(LifecycleOwner lifecycleOwner, FrameLayout frameLayout, FeelGoodEntranceParams feelGoodEntranceParams, ISearchFeelGoodEntranceViewCompanion iSearchFeelGoodEntranceViewCompanion, Integer num);

    public static final class DefaultImpls {
        public static /* synthetic */ void hideFeelGoodTips$default(ISearchFeelGoodUtils iSearchFeelGoodUtils, FrameLayout frameLayout, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    num = null;
                }
                iSearchFeelGoodUtils.hideFeelGoodTips(frameLayout, num);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideFeelGoodTips");
        }

        public static /* synthetic */ void removeFeelGoodEntrance$default(ISearchFeelGoodUtils iSearchFeelGoodUtils, FrameLayout frameLayout, Integer num, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    num = null;
                }
                iSearchFeelGoodUtils.removeFeelGoodEntrance(frameLayout, num);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: removeFeelGoodEntrance");
        }

        public static /* synthetic */ void showFeelGoodView$default(ISearchFeelGoodUtils iSearchFeelGoodUtils, LifecycleOwner lifecycleOwner, FrameLayout frameLayout, FeelGoodEntranceParams feelGoodEntranceParams, ISearchFeelGoodEntranceViewCompanion iSearchFeelGoodEntranceViewCompanion, Integer num, int i, Object obj) {
            ISearchFeelGoodEntranceViewCompanion iSearchFeelGoodEntranceViewCompanion2 = iSearchFeelGoodEntranceViewCompanion;
            if (obj == null) {
                Integer num2 = null;
                if ((i & 8) != 0) {
                    iSearchFeelGoodEntranceViewCompanion2 = null;
                }
                if ((i & 16) == 0) {
                    num2 = num;
                }
                iSearchFeelGoodUtils.showFeelGoodView(lifecycleOwner, frameLayout, feelGoodEntranceParams, iSearchFeelGoodEntranceViewCompanion2, num2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showFeelGoodView");
        }
    }
}
