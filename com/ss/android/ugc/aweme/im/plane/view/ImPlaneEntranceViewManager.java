package com.ss.android.ugc.aweme.im.plane.view;

import X.C14ED;
import X.C1723450uqC;
import X.C1750190vXK;
import X.C1754620veT;
import X.C555440Ljf;
import X.C779990Uby;
import X.InterfaceC1234520i7b;
import X.InterfaceC2306861FBh;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.label.UnReadCountInfo;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceView;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceViewManager;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.ALambdaS55S0001000_42;
import kotlin.jvm.internal.ALambdaS93S1000000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes38.dex */
public final class ImPlaneEntranceViewManager {
    public static UrlModel LIZIZ;
    public static String LIZJ;
    public static boolean LIZLLL;
    public static boolean LJFF;
    public static int LJI;
    public static boolean LJII;
    public static final Set<ImPlaneEntranceView> LIZ = new LinkedHashSet();
    public static TopKAvatarShowMode LJ = TopKAvatarShowMode.UnShow;
    public static final HashSet<String> LJIIIIZZ = new HashSet<>();
    public static final ImPlaneEntranceViewManager$topTabChangedListener$1 LJIIIZ = new InterfaceC1234520i7b() { // from class: com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceViewManager$topTabChangedListener$1
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(final String tabId, final C14ED otherTabChangeInfo) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onChange tabId:");
            sb.append(tabId);
            sb.append(" otherTabChangeInfo:");
            sb.append(otherTabChangeInfo);
            sb.append(" currentDarkMode=");
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                boolValueOf = Boolean.valueOf(topTabAbility.isCurrentDarkMode(true));
            } else {
                boolValueOf = null;
            }
            sb.append(boolValueOf);
            StringBuilderCache.release(sb);
            if (ImPlaneEntranceViewManager.LIZIZ(tabId)) {
                ImPlaneEntranceViewManager.LJIIIIZZ();
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ImPlaneEntranceViewManager$topTabChangedListener$1_onChange");
            transmitHandler.post(new Runnable() { // from class: X.15iF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Set<ImPlaneEntranceView> set = ImPlaneEntranceViewManager.LIZ;
                    String strCurrentShowTab = null;
                    if (ImPlaneEntranceViewManager.LIZIZ(tabId) || Intrinsics.areEqual(otherTabChangeInfo.LIZLLL, "homepage_home")) {
                        ((C20640315iw) IMProxy.get().getMobService()).LJIL(null);
                    }
                    if (ImPlaneEntranceViewManager.LIZIZ(tabId)) {
                        HashSet<String> hashSet = ImPlaneEntranceViewManager.LJIIIIZZ;
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility != null) {
                            strCurrentShowTab = bottomTabAbility.currentShowTab();
                        }
                        if (CollectionsKt___CollectionsKt.contains(hashSet, strCurrentShowTab)) {
                            ImPlaneEntranceViewManager.LIZLLL();
                            hashSet.clear();
                        }
                    }
                }
            });
            if (Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_profile")) {
                ImPlaneEntranceViewManager.LJIIIZ(AFLambdaS401S0000000_42.get$arr$(50));
            }
        }
    };

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class TopKAvatarShowMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TopKAvatarShowMode[] $VALUES;
        public static final TopKAvatarShowMode AlreadyShow;
        public static final TopKAvatarShowMode Showing;
        public static final TopKAvatarShowMode UnShow;

        public static EnumEntries<TopKAvatarShowMode> getEntries() {
            return $ENTRIES;
        }

        public static TopKAvatarShowMode[] values() {
            return (TopKAvatarShowMode[]) $VALUES.clone();
        }

        static {
            TopKAvatarShowMode topKAvatarShowMode = new TopKAvatarShowMode("UnShow", 0);
            UnShow = topKAvatarShowMode;
            TopKAvatarShowMode topKAvatarShowMode2 = new TopKAvatarShowMode("Showing", 1);
            Showing = topKAvatarShowMode2;
            TopKAvatarShowMode topKAvatarShowMode3 = new TopKAvatarShowMode("AlreadyShow", 2);
            AlreadyShow = topKAvatarShowMode3;
            TopKAvatarShowMode[] topKAvatarShowModeArr = {topKAvatarShowMode, topKAvatarShowMode2, topKAvatarShowMode3};
            $VALUES = topKAvatarShowModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(topKAvatarShowModeArr);
        }

        public static TopKAvatarShowMode valueOf(String str) {
            return (TopKAvatarShowMode) Enum.valueOf(TopKAvatarShowMode.class, str);
        }

        public TopKAvatarShowMode(String str, int i) {
        }
    }

    public static void LIZLLL() {
        InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
        HomePageLeftEntranceList homePageLeftEntranceList = HomePageLeftEntranceList.HOMEPAGE_LEFT_AIRPLANE;
        HomepageGuideComponentMobHelper.LIZLLL(homePageLeftEntranceList.getId(), homePageLeftEntranceList.getId(), "deformation_avatar", "", null, null, null);
    }

    public static boolean LIZJ() {
        TextView iconTv;
        Set<ImPlaneEntranceView> set = LIZ;
        if (set != null) {
            for (ImPlaneEntranceView imPlaneEntranceView : set) {
                if (Intrinsics.areEqual(imPlaneEntranceView.getFirstTabId(), "homepage_profile") && (iconTv = imPlaneEntranceView.getIconTv()) != null && iconTv.getVisibility() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void LJIIIIZZ() {
        boolean z;
        Integer numValueOf;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMKevaConfig.Companion.getClass();
        if (jCurrentTimeMillis - C1750190vXK.LIZ().getImPlaneTopKAvatarShowTs() > ((Number) ImGlobalPlaneAvatarIntervalSetting.LIZ.getValue()).intValue() * 1000) {
            z = true;
        } else {
            z = false;
        }
        if (LJ == TopKAvatarShowMode.AlreadyShow && z) {
            LJ = TopKAvatarShowMode.UnShow;
        }
        if (LJ == TopKAvatarShowMode.UnShow && LIZIZ == null) {
            if (!C1723450uqC.LIZ().LJIJJ()) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ImPlaneEntranceViewManager_tryComputeTopKUserInUnread2");
                transmitHandler.postDelayed(new Runnable() { // from class: X.15in
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImPlaneEntranceViewManager.LJIIIIZZ();
                    }
                }, 500L);
                return;
            }
            Map<String, UnReadCountInfo> mapLJIJ = C1723450uqC.LIZ().LJIJ();
            if (mapLJIJ.isEmpty() || LIZLLL) {
                return;
            }
            LIZLLL = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryComputeTopKUserInUnread2 size=");
            Set setLIZIZ = TopKFriendsManager.LIZIZ();
            if (setLIZIZ != null) {
                numValueOf = Integer.valueOf(setLIZIZ.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            StringBuilderCache.release(sb);
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new ImPlaneEntranceViewManager$tryComputeTopKUserInUnread2$2(mapLJIJ, null), 2, null);
        }
    }

    public static boolean LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LJIIIZ(new ALambdaS167S1100000_42(tabId, booleanRef, 10));
        return booleanRef.element;
    }

    public static void LJIIIZ(Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator<ImPlaneEntranceView> it = LIZ.iterator();
        while (it.hasNext()) {
            action.invoke(it.next());
        }
    }

    public static void LIZ(String str) {
        if (LJ == TopKAvatarShowMode.Showing) {
            LJII(null);
            LJI(null);
            LJ = TopKAvatarShowMode.AlreadyShow;
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setImPlaneTopKAvatarShowTs(System.currentTimeMillis());
            LJIIIZ(new ALambdaS93S1000000_42(str, 4));
        }
    }

    public static void LJI(UrlModel urlModel) {
        LIZIZ = urlModel;
        if (urlModel == null) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setImPlaneTopKAvatarSp(null);
        } else {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setImPlaneTopKAvatarSp(GsonUtil.LJIIIZ(LIZIZ));
        }
    }

    public static void LJII(String str) {
        LIZJ = str;
        if (str == null) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setImPlaneTopKUid(null);
        } else {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setImPlaneTopKUid(LIZJ);
        }
    }

    public static void LJFF(int i) {
        String str;
        UnReadCountInfo unReadCountInfo;
        int i2 = LJI;
        LJI = i;
        LJII = true;
        if (i <= 0) {
            LJIIIZ(AFLambdaS401S0000000_42.get$arr$(49));
            LIZ("realShowCount <= 0");
        } else {
            LJIIIZ(new ALambdaS55S0001000_42(i, 0));
            if (LJ == TopKAvatarShowMode.Showing && (str = LIZJ) != null && ((unReadCountInfo = C1723450uqC.LIZ().LJIJ().get(C1754620veT.LIZJ(str))) == null || unReadCountInfo.LIZ <= 0)) {
                LIZ("tryDismissTopKUserAvatar");
            }
        }
        if (i > i2) {
            LJIIIZ(AFLambdaS401S0000000_42.get$arr$(48));
        }
    }

    public static void LJ(final ImPlaneEntranceView v, String from) {
        boolean z;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(from, "from");
        final String firstTabId = v.getFirstTabId();
        final ImageView iconIv = v.getIconIv();
        final RemoteImageView avatarIv = v.getAvatarIv();
        if (Intrinsics.areEqual(v.getFirstTabId(), "homepage_home")) {
            z = GlobalPlaneTopWindowManager.f;
        } else if (Intrinsics.areEqual(v.getFirstTabId(), "homepage_familiar")) {
            z = GlobalPlaneTopWindowManager.g;
        } else {
            z = false;
        }
        final UrlModel urlModel = LIZIZ;
        if (urlModel != null && ((LJ == TopKAvatarShowMode.UnShow || LJ == TopKAvatarShowMode.Showing) && !z)) {
            C555440Ljf c555440Ljf = new C555440Ljf(null);
            c555440Ljf.LIZ("cause_ImPlaneEntranceViewManager");
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJIJIL = true;
            frescoLoadParams.setUrlModel(urlModel);
            C779990Uby c779990Uby = new C779990Uby() { // from class: X.15eS
                @Override // X.C779990Uby, com.facebook.imagepipeline.producers.ProducerListener
                public final void onProducerFinishWithSuccess(String str, String str2, Map<String, String> map) {
                    String strCurrentShowTab;
                    C555440Ljf c555440Ljf2 = new C555440Ljf(avatarIv);
                    c555440Ljf2.LIZ("cause_ImPlaneEntranceViewManager1");
                    c555440Ljf2.LIZ.setUrlModel(urlModel);
                    c555440Ljf2.LIZ.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                    c555440Ljf2.LIZ.LJJI = true;
                    CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                    builderNewBuilder.roundAsCircle(true);
                    CircleOptions circleOptionsBuild = builderNewBuilder.build();
                    FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
                    frescoLoadParams2.LJJ = circleOptionsBuild;
                    ImFrescoHelper.loadFresco(frescoLoadParams2);
                    ImageView imageView = iconIv;
                    if (imageView != null && imageView.getVisibility() == 0) {
                        String str3 = firstTabId;
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility != null) {
                            strCurrentShowTab = bottomTabAbility.currentShowTab();
                        } else {
                            strCurrentShowTab = null;
                        }
                        if (Intrinsics.areEqual(str3, strCurrentShowTab)) {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "ImPlaneEntranceViewManager$refreshIcon2$1_onProducerFinishWithSuccess");
                            transmitHandler.postDelayed(new Runnable() { // from class: X.15eT
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ImPlaneEntranceViewManager.LIZLLL();
                                }
                            }, 1000L);
                        } else {
                            ImPlaneEntranceViewManager.LJIIIIZZ.add(firstTabId);
                        }
                    }
                    Set<ImPlaneEntranceView> set = ImPlaneEntranceViewManager.LIZ;
                    ImPlaneEntranceViewManager.LJ = ImPlaneEntranceViewManager.TopKAvatarShowMode.Showing;
                    RemoteImageView remoteImageView = avatarIv;
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                    }
                    ImageView imageView2 = iconIv;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    if (Intrinsics.areEqual(firstTabId, "homepage_profile")) {
                        v.D1(ImPlaneEntranceViewManager.LJI);
                    }
                }
            };
            FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
            frescoLoadParams2.LJIILIIL = c779990Uby;
            ImFrescoHelper.loadFresco(frescoLoadParams2);
            return;
        }
        if (avatarIv != null) {
            avatarIv.setVisibility(8);
        }
        if (iconIv != null) {
            iconIv.setVisibility(0);
        }
        LJIIIIZZ.remove(firstTabId);
        if (!Intrinsics.areEqual(firstTabId, "homepage_profile")) {
            return;
        }
        v.D1(LJI);
    }
}
