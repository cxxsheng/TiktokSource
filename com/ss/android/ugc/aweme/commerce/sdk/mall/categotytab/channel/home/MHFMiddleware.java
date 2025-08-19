package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home;

import X.AbstractC21647719h2;
import X.C01ZB;
import X.C0N6B;
import X.C0N6Q;
import X.C0N81;
import X.C0NGB;
import X.C2002107m4;
import X.C565630M0g;
import X.C582920Mmt;
import X.C585360Mqp;
import X.C593580N9t;
import X.C615020NxZ;
import X.InterfaceC582360Mlz;
import X.InterfaceC582750Mmc;
import Y.ASListenerS7S0100000_14;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabId;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.MallCategoryTabFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.entrance.helper.MallRecommendInfoHelper;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.livewindow.MallLiveWindowComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallPopupPageStraightOutHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interfaces.IBootInfo;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MHFMiddleware extends C582920Mmt {
    public final Fragment LIZ;
    public C0N6B LIZIZ;
    public MallLiveWindowComponent LIZJ;
    public MallBackViewComponent LIZLLL;
    public final ASListenerS7S0100000_14 LJ;
    public final MutableLiveData<String> LJFF;
    public C0N6Q LJI;
    public final MutableLiveData<MallCategoryTab> LJII;
    public MCTFMiddleware LJIIIIZZ;
    public Fragment LJIIIZ;
    public IECNativeDataEngine LJIIJ;
    public InterfaceC582750Mmc LJIIJJI;
    public Long LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public Map<String, Object> LJIILL;
    public Map<String, String> LJIILLIIL;
    public MallPopupPageStraightOutHandler LJIIZILJ;
    public final Lazy LJIJ;

    public final String LIZIZ() {
        MCTFMiddleware mCTFMiddleware;
        MallCategoryTabFragment mallCategoryTabFragment;
        String str;
        if (!LJI() || (mCTFMiddleware = this.LJIIIIZZ) == null || (mallCategoryTabFragment = mCTFMiddleware.LIZ) == null || (str = mallCategoryTabFragment.f9090m) == null) {
            return "";
        }
        return str;
    }

    public final boolean LJI() {
        String tabId;
        MallCategoryTab value = this.LJII.getValue();
        if (value != null) {
            tabId = value.getTabId();
        } else {
            tabId = null;
        }
        return Intrinsics.areEqual(tabId, CategoryTabId.HOME.getId());
    }

    public final boolean LJIIIIZZ() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (!AppMonitor.INSTANCE.isAppBackground() && topActivity == this.LIZ.getActivity() && LJII()) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        String tabId;
        String tabId2;
        MallCategoryTab mallCategoryTabJe;
        MallCategoryTab value = this.LJII.getValue();
        if (value == null || (tabId = value.getTabId()) == null || tabId.length() <= 0) {
            return false;
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = C585360Mqp.LJ();
        }
        C0N6B c0n6b = this.LIZIZ;
        if (c0n6b != null && (mallCategoryTabJe = c0n6b.je()) != null) {
            tabId2 = mallCategoryTabJe.getTabId();
        } else {
            tabId2 = null;
        }
        if (!Intrinsics.areEqual(tabId2, tabId)) {
            return false;
        }
        return true;
    }

    public final boolean LJII() {
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity == null) {
            return false;
        }
        AbstractC21647719h2.w.getClass();
        if (!Intrinsics.areEqual(C565630M0g.LIZ(activity).j, "MALL") || !LIZ()) {
            return false;
        }
        return true;
    }

    public final Map<String, Object> LIZJ() {
        String str;
        Aweme awemeAl1;
        String aid;
        MallCategoryTabFragment mallCategoryTabFragment;
        String str2;
        MallCategoryTabFragment mallCategoryTabFragment2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("isVisible", Boolean.valueOf(LJIIIIZZ()));
        MCTFMiddleware mCTFMiddleware = this.LJIIIIZZ;
        Long lValueOf = null;
        if (mCTFMiddleware != null && (mallCategoryTabFragment2 = mCTFMiddleware.LIZ) != null) {
            str = mallCategoryTabFragment2.r;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("lastScene", str);
        MCTFMiddleware mCTFMiddleware2 = this.LJIIIIZZ;
        if (mCTFMiddleware2 != null && (mallCategoryTabFragment = mCTFMiddleware2.LIZ) != null && (str2 = mallCategoryTabFragment.v) != null) {
            str3 = str2;
        }
        linkedHashMap.put("enterMethod", str3);
        if (LJI()) {
            linkedHashMap.put("recommendInfo", LJ(false));
        }
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity != null && (awemeAl1 = C2002107m4.al1(activity)) != null) {
            if (awemeAl1.isLive()) {
                IRoom liveRoom = awemeAl1.getLiveRoom();
                if (liveRoom != null) {
                    lValueOf = Long.valueOf(liveRoom.getId());
                }
                aid = String.valueOf(lValueOf);
            } else {
                aid = awemeAl1.getAid();
            }
            linkedHashMap.put("groupId", aid);
        }
        return linkedHashMap;
    }

    public final Map<String, Object> LIZLLL() {
        MallCategoryTabFragment mallCategoryTabFragment;
        String str;
        Long lValueOf;
        Map<String, Object> map = this.LJIILL;
        FragmentActivity activity = this.LIZ.getActivity();
        String str2 = "";
        if (activity != null) {
            Aweme awemeAl1 = C2002107m4.al1(activity);
            if (awemeAl1 != null) {
                if (awemeAl1.isLive()) {
                    IRoom liveRoom = awemeAl1.getLiveRoom();
                    if (liveRoom != null) {
                        lValueOf = Long.valueOf(liveRoom.getId());
                    } else {
                        lValueOf = null;
                    }
                    map.put("group_id", String.valueOf(lValueOf));
                } else {
                    String aid = awemeAl1.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    map.put("group_id", aid);
                }
            } else if (map.get("group_id") == null) {
                map.put("group_id", "");
            }
            MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler = this.LJIIZILJ;
            if (mallPopupPageStraightOutHandler == null) {
                Lazy<IBootInfo> lazy = MallPopupPageStraightOutHandler.LJJI;
                map.putAll(C0NGB.LIZJ());
            } else {
                mallPopupPageStraightOutHandler.LJIIL(map);
            }
        }
        MCTFMiddleware mCTFMiddleware = this.LJIIIIZZ;
        if (mCTFMiddleware != null && (mallCategoryTabFragment = mCTFMiddleware.LIZ) != null && (str = mallCategoryTabFragment.r) != null) {
            str2 = str;
        }
        map.put("last_scene", str2);
        Map<String, String> mapLJ = LJ(true);
        if (!C01ZB.LIZ && mapLJ != null && (!mapLJ.isEmpty())) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            linkedHashMap.putAll(mapLJ);
            return linkedHashMap;
        }
        return map;
    }

    public final void LJFF() {
        Map<String, String> value;
        String tabId;
        Boolean boolValueOf;
        InterfaceC582360Mlz interfaceC582360Mlz;
        String strTD;
        MallCategoryTabFragment mallCategoryTabFragment;
        Map<String, Object> map;
        MCTFMiddleware mCTFMiddleware;
        MallCategoryTabFragment mallCategoryTabFragment2;
        MutableLiveData<Map<String, String>> mutableLiveData;
        MallCategoryTab value2 = this.LJII.getValue();
        this.LJIILL = new LinkedHashMap();
        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
        if (iECNativeHomeServiceLJIILJJIL != null) {
            iECNativeHomeServiceLJIILJJIL.LJIIIZ();
            C593580N9t.LIZ.LIZ("a1.b250658.c0.d0");
        }
        C0N6Q c0n6q = this.LJI;
        if (c0n6q != null && (mutableLiveData = c0n6q.LJ) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (LJI() && value != null && !value.isEmpty()) {
            this.LJIILL.putAll(value);
        }
        if (LJI() && (mCTFMiddleware = this.LJIIIIZZ) != null && (mallCategoryTabFragment2 = mCTFMiddleware.LIZ) != null) {
            mallCategoryTabFragment2.TV();
        }
        MCTFMiddleware mCTFMiddleware2 = this.LJIIIIZZ;
        if (mCTFMiddleware2 != null && (mallCategoryTabFragment = mCTFMiddleware2.LIZ) != null && (map = mallCategoryTabFragment.l) != null) {
            this.LJIILL.putAll(map);
        }
        if (value2 != null) {
            tabId = value2.getTabId();
        } else {
            tabId = null;
        }
        this.LJIILL.put("is_category_tab", 1);
        if (tabId != null) {
            this.LJIILL.put("tab_id", tabId);
        }
        C0N6Q c0n6q2 = this.LJI;
        if (c0n6q2 != null) {
            boolValueOf = Boolean.valueOf(c0n6q2.LIZ);
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            this.LJIILL.put("is_entry_tab", bool);
            this.LJIILL.put("mall_category_tab_config", C0N81.LIZLLL(null).LIZ);
            this.LJIILL.put("mall_category_tab_animation_showed", C0N81.LIZIZ());
            this.LJIILL.put("mall_category_tab_bubble_showed", C0N81.LIZJ());
            this.LJIILL.put("mall_category_tab_mask_guide", C0N81.LJ());
            return;
        }
        Fragment fragment = C585360Mqp.LIZ;
        if (fragment == null || (interfaceC582360Mlz = (InterfaceC582360Mlz) C615020NxZ.LIZIZ(InterfaceC582360Mlz.class, fragment)) == null || (strTD = interfaceC582360Mlz.TD()) == null) {
            return;
        }
        this.LJIILL.put("ecom_scene_id", strTD);
    }

    public final Map<String, String> LJ(boolean z) {
        MCTFMiddleware mCTFMiddleware;
        if (LJI() && (mCTFMiddleware = this.LJIIIIZZ) != null) {
            MallRecommendInfoHelper mallRecommendInfoHelper = (MallRecommendInfoHelper) mCTFMiddleware.LJJIFFI.getValue();
            MallCategoryTabFragment mallCategoryTabFragment = mCTFMiddleware.LIZ;
            return mallRecommendInfoHelper.LIZ(mallCategoryTabFragment.r, mallCategoryTabFragment.v, z);
        }
        return null;
    }

    public MHFMiddleware(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LJ = new ASListenerS7S0100000_14(this, 29);
        this.LJFF = new MutableLiveData<>();
        this.LJII = new MutableLiveData<>();
        this.LJIILL = new LinkedHashMap();
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 871));
    }
}
