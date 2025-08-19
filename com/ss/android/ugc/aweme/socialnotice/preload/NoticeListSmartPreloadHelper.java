package com.ss.android.ugc.aweme.socialnotice.preload;

import X.C1BN0;
import X.C20277214Fr;
import X.C205160159n;
import X.C3238017h;
import X.C434801fr;
import X.InterfaceC1234520i7b;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeListPreloadKevaOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeSmartPreloadExp;
import com.ss.android.ugc.aweme.socialnotice.preload.NoticeListSmartPreloadHelper;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes36.dex */
public final class NoticeListSmartPreloadHelper {
    public static final Map<String, Object> LIZ = new LinkedHashMap();
    public static final Map<String, Boolean> LIZIZ = new LinkedHashMap();
    public static String LIZJ = "enter_message_1";
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(855));
    public static final boolean LJ = C205160159n.LIZLLL();
    public static final float LJFF;
    public static int LJI;
    public static final HashMap<Integer, Integer> LJII;
    public static long LJIIIIZZ;

    public static Keva LIZ() {
        return C434801fr.LIZ("notice_smart_preload", true);
    }

    public static void LIZIZ() {
        Iterator it = NoticeConstantsHelper.LIZLLL().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            Lazy lazy = NoticeManager.LIZ;
            LJII.put(Integer.valueOf(iIntValue), Integer.valueOf(NoticeManager.LJI(new int[]{iIntValue})));
        }
    }

    static {
        C1BN0 mPFTabChangeAbility;
        C3238017h.LIZ.getClass();
        LJFF = RangesKt___RangesKt.coerceIn(C3238017h.LIZIZ, 0.0f, 10.0f) * 60 * 1000;
        LJII = new HashMap<>();
        C20277214Fr.LJ("NoticeListSmartPreloadHelper init");
        if (!NoticeListPreloadKevaOptExperiment.LIZ()) {
            C20277214Fr.LJ("未命中预加载keva优化实验");
        } else {
            AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.14Fo
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final String getListenerTag() {
                    return "NoticeListSmartPreloadHelper";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final void onAccountResult(int i, boolean z, int i2, User user) {
                    if (!z) {
                        return;
                    }
                    if (i != 1 && i != 2) {
                        return;
                    }
                    C20277214Fr.LJ("命中预加载keva优化实验，账号信息变更，清理map");
                    ((LinkedHashMap) NoticeListSmartPreloadHelper.LIZ).clear();
                }
            });
        }
        InterfaceC1234520i7b interfaceC1234520i7b = new InterfaceC1234520i7b() { // from class: X.13q8
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                if (Intrinsics.areEqual(otherTabChangeInfo.LIZJ, "homepage_notification") && !Intrinsics.areEqual(tabId, otherTabChangeInfo.LIZJ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("退出消息页，切换到了");
                    sb.append(tabId);
                    C20277214Fr.LJ(StringBuilderCache.release(sb));
                    Map<String, Boolean> map = NoticeListSmartPreloadHelper.LIZIZ;
                    if (!map.isEmpty()) {
                        SmartServiceManager smartServiceManagerInstance = SmartServiceManager.Companion.instance();
                        C19948512ue c19948512ue = new C19948512ue();
                        Map concurrentHashMap = c19948512ue.LIZ;
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                            c19948512ue.LIZ = concurrentHashMap;
                        }
                        concurrentHashMap.putAll(map);
                        smartServiceManagerInstance.onNotifyCommonEvent("exit_from_homepage_notification", c19948512ue);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("上报真值：truthValueMap=");
                        sb2.append(map);
                        C20277214Fr.LJ(StringBuilderCache.release(sb2));
                    }
                    ((LinkedHashMap) map).clear();
                    NoticeListSmartPreloadHelper.LJI = 0;
                    NoticeListSmartPreloadHelper.LIZJ = "enter_message_1";
                }
            }
        };
        if (NoticeSmartPreloadExp.LIZ() && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
            mPFTabChangeAbility.yV(interfaceC1234520i7b, "root");
        }
        LIZIZ();
    }
}
