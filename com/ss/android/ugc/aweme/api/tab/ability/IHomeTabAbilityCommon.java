package com.ss.android.ugc.aweme.api.tab.ability;

import X.C1758680vl1;
import X.C1790480waJ;
import X.C1BKW;
import X.C1BXL;
import X.C2307681FEl;
import X.C2307701FEn;
import X.C853280XSp;
import X.InterfaceC2210711BXm;
import X.InterfaceC2210841BXz;
import X.InterfaceC2265571DfE;
import X.InterfaceC2308021FFt;
import android.view.View;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.api.tab.ITabSwitcher;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes42.dex */
public interface IHomeTabAbilityCommon extends ITabSwitcher {
    void addBadgeDowngradeListener(String str, C1BXL c1bxl);

    void changeAvatar(boolean z, String str, SimpleUser simpleUser, InterfaceC2308021FFt interfaceC2308021FFt, String str2, String str3, C853280XSp c853280XSp, boolean z2);

    String currentShowTab();

    int currentTabPosition();

    void degradeTabDot(String str, boolean z);

    Integer getBadgeBackgroundStyle(String str);

    int getBadgeCount(String str);

    int getBadgeCountForAppIcon(String str);

    C853280XSp getBadgeGuideComponentParams(String str);

    int getBadgeStyle(String str);

    String getBadgeText(String str);

    InterfaceC2265571DfE getBubbleManager();

    String getComponentId(String str);

    String getComponentId(String str, int i);

    Long getComponentShowTimestamp(String str, int i);

    View getContainerView();

    C2307701FEn getCurShowingLottieInfo(String str);

    SimpleUser getCurrentUser(String str);

    Map<String, String> getExtraMobParams(String str, MainPageMobEvent mainPageMobEvent, C1BKW c1bkw);

    Map<String, String> getExtraWhenTabStayTimeMob(String str, C1BKW c1bkw);

    int getTabCount();

    JsonElement getTabDataExtra(String str);

    String getTabId(int i);

    int getTabPosition(String str);

    int getTabType();

    View getTabView(String str);

    String getTitle(String str);

    void hideLottieTask(String str, int i);

    void hideRedPointOrBadge(String str, Integer num, boolean z);

    boolean isAnimShowing(String str);

    boolean isAvatarAnimShowing(String str);

    boolean isAvatarShowing(String str);

    boolean isCurrentTabLottieTipsShow(String str);

    void observeBadgeStateChange(String str, InterfaceC2210711BXm interfaceC2210711BXm);

    void removeAllBadgeStateListener(String str);

    void removeBadgeDowngradeListener(String str, C1BXL c1bxl);

    void removeBadgeStateListener(String str, InterfaceC2210711BXm interfaceC2210711BXm);

    @Deprecated(message = "")
    void showAnimation(C2307681FEl c2307681FEl, C853280XSp c853280XSp);

    @Deprecated(message = "")
    void showAnimation(C2307681FEl c2307681FEl, C853280XSp c853280XSp, InterfaceC2210841BXz interfaceC2210841BXz);

    void showAnimation(String str, String str2, C853280XSp c853280XSp);

    void showAnimation(String str, String str2, C853280XSp c853280XSp, InterfaceC2210841BXz interfaceC2210841BXz);

    void showBadgeText(String str, String str2, String str3, String str4, Function1<? super Integer, Unit> function1, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list);

    void showBadgeTextV1(String str, String str2, String str3, String str4, Function1<? super Integer, Unit> function1, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list);

    void showBadgeTextV2(String str, String str2, String str3, String str4, Function1<? super Integer, Unit> function1, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list);

    void showRedPoint(String str, Integer num, String str2, String str3, Function1<? super Integer, Unit> function1, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list);

    void showRedPointSync(String str, Integer num, String str2, String str3, Function1<? super Integer, Unit> function1, C853280XSp c853280XSp);

    void showRedPointV1(String str, Integer num, String str2, String str3, Function1<? super Integer, Unit> function1, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list);

    void showRedPointV2(String str, Integer num, String str2, String str3, Function1<? super Integer, Unit> function1, C853280XSp c853280XSp, C1758680vl1 c1758680vl1, List<C1790480waJ> list);

    void updateTitle(String str, String str2, Boolean bool, boolean z);
}
