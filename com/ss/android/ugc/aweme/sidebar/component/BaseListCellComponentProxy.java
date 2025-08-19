package com.ss.android.ugc.aweme.sidebar.component;

import X.AbstractC829770Wa4;
import X.C023B;
import X.C0WZY;
import X.C0XF7;
import X.C0XF8;
import X.C0XFA;
import X.C0XFF;
import X.C0XFH;
import X.C0XFM;
import X.C827060WPt;
import X.C829780Wa5;
import X.C829790Wa6;
import X.C829800Wa7;
import X.C829810Wa8;
import X.C838810Woe;
import X.C849860XFl;
import X.InterfaceC828980WXd;
import X.InterfaceC829820Wa9;
import X.InterfaceC852100XOb;
import Y.ACListenerS22S0200000_9;
import Y.ACListenerS46S0100000_9;
import Y.AConsumerS107S0100000_20;
import Y.AOSubscribeS769S0100000_20;
import Y.AObjectS76S0200000_20;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BaseListCellComponentProxy implements InterfaceC852100XOb {
    public final LifecycleOwner LIZ;
    public final C849860XFl LIZIZ;
    public final C0XFF LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public int LJFF;
    public boolean LJI;
    public InterfaceC828980WXd<C0XF7> LJII;
    public C023B LJIIIIZZ;
    public C0XF7 LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public String LJIIL;
    public boolean LJIILIIL;
    public final RenamedArrayMap<String, Boolean> LJIILJJIL;
    public int LJIILL;
    public List<C827060WPt<C0XF7>> LJIILLIIL;
    public boolean LJIIZILJ;
    public HomeSideBarDataViewModel LJIJ;
    public C0XFM LJIJI;
    public boolean LJIJJ;
    public final Lazy LJIJJLI;
    public boolean LJIL;

    @Override // X.InterfaceC852100XOb
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC852100XOb
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC852100XOb
    public final void onComponentHide() {
        this.LIZLLL = false;
    }

    @Override // X.InterfaceC852100XOb
    public final HomeSideBarDataViewModel LIZJ() {
        return this.LJIJ;
    }

    @Override // X.InterfaceC852100XOb
    public final String LJI() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC852100XOb
    public final InterfaceC828980WXd<C0XF7> LJII() {
        return this.LJII;
    }

    @Override // X.InterfaceC852100XOb
    public final void onDestroyView() {
        this.LJII = null;
        this.LJIILLIIL = null;
    }

    @Override // X.InterfaceC852100XOb
    public final boolean LJIIJJI() {
        if (this.LJIIJJI <= 0 && !this.LJIIJ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC852100XOb
    public final void onSideBarClose() {
        this.LJ = "";
        this.LJFF = 0;
        this.LJI = false;
    }

    @Override // X.InterfaceC852100XOb
    public final void onSideBarOpen() {
        this.LJ = "";
        this.LJFF = 0;
        this.LJI = false;
    }

    @Override // X.InterfaceC852100XOb
    public final String LIZLLL() {
        String strCurrentShowTab;
        if (this.LIZIZ.LJFF) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
                return "homepage_home";
            }
            return strCurrentShowTab;
        }
        return "homepage_profile";
    }

    @Override // X.InterfaceC852100XOb
    public final AbstractC829770Wa4 LJIILJJIL() {
        String str = this.LJIIL;
        if (str != null && str.length() != 0) {
            return C829810Wa8.LIZ;
        }
        if (this.LJIIJJI > 0) {
            return C829790Wa6.LIZ;
        }
        if (this.LJIIJ) {
            return C829800Wa7.LIZ;
        }
        return C829780Wa5.LIZ;
    }

    public final String LJIJI() {
        String str;
        Object obj = this.LIZIZ.LJ.get(MiPushMessage.KEY_TITLE);
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC852100XOb
    public final void onCreate() {
        InterfaceC829820Wa9 interfaceC829820Wa9LJIIJ = this.LIZJ.LJIIJ();
        if (interfaceC829820Wa9LJIIJ != null) {
            interfaceC829820Wa9LJIIJ.LJJJLZIJ(this.LIZIZ.LIZJ, "show_dot_tip", this.LIZ, (Observer) this.LJIJJLI.getValue());
        }
    }

    @Override // X.InterfaceC852100XOb
    public final String LJ() {
        String strLIZLLL = LIZLLL();
        if (Intrinsics.areEqual(strLIZLLL, "homepage_profile")) {
            if (this.LIZIZ.LJFF) {
                return "navigation_personal";
            }
            return "navigation_personal_old";
        }
        if (Intrinsics.areEqual(strLIZLLL, "homepage_notification")) {
            return "navigation_notification";
        }
        return "navigation_home";
    }

    @Override // X.InterfaceC852100XOb
    public final void LJIIJ() {
        if (this.LIZIZ.LJFF) {
            Iterator<String> it = this.LJIILJJIL.keySet().iterator();
            while (it.hasNext()) {
                this.LJIILJJIL.put(it.next(), Boolean.FALSE);
            }
        }
        updateDotTip(false);
        LJJII();
    }

    @Override // X.InterfaceC852100XOb
    public final void LJIIZILJ() {
        C827060WPt<C0XF7> c827060WPt;
        List<C827060WPt<C0XF7>> list = this.LJIILLIIL;
        int size = 0;
        if (list != null && !list.isEmpty()) {
            List<C827060WPt<C0XF7>> list2 = this.LJIILLIIL;
            if (list2 != null) {
                size = ((ArrayList) list2).size();
            }
            int i = this.LJIILL;
            if (size > i) {
                while (i < size) {
                    List<C827060WPt<C0XF7>> list3 = this.LJIILLIIL;
                    if (list3 != null && (c827060WPt = (C827060WPt) ((ArrayList) list3).get(i)) != null) {
                        this.LIZJ.LJFF(c827060WPt);
                    }
                    i++;
                }
                this.LJIILL = size;
            }
        }
    }

    public final void LJJII() {
        boolean zLJIIJJI = LJIIJJI();
        if (this.LJIIZILJ) {
            List<C827060WPt<C0XF7>> list = this.LJIILLIIL;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    InterfaceC828980WXd<T> interfaceC828980WXd = ((C827060WPt) it.next()).LJ;
                    if (interfaceC828980WXd != 0) {
                        interfaceC828980WXd.LLI(0, null);
                    }
                }
            }
        } else {
            InterfaceC828980WXd<C0XF7> interfaceC828980WXd2 = this.LJII;
            if (interfaceC828980WXd2 != null) {
                interfaceC828980WXd2.LLI(0, null);
            }
        }
        this.LJIIJJI = 0;
        boolean z = this.LIZIZ.LJFF;
        boolean zLJIIJJI2 = LJIIJJI();
        if (zLJIIJJI2 != zLJIIJJI) {
            LJIJJLI(zLJIIJJI2);
        }
    }

    @Override // X.InterfaceC852100XOb
    public final boolean LJIJ() {
        long jLongValue;
        long jLongValue2;
        C849860XFl c849860XFl = this.LIZIZ;
        if (!c849860XFl.LJFF) {
            return true;
        }
        if (c849860XFl.LJ.isEmpty()) {
            return false;
        }
        try {
            Long lLJ = FormatExtensionKtKt.LJ("start_time", this.LIZIZ.LJ);
            if (lLJ != null) {
                jLongValue = lLJ.longValue();
            } else {
                jLongValue = 0;
            }
            Long lLJ2 = FormatExtensionKtKt.LJ("end_time", this.LIZIZ.LJ);
            if (lLJ2 != null) {
                jLongValue2 = lLJ2.longValue();
            } else {
                jLongValue2 = 0;
            }
            long serverTime = HomeSideBarServiceProxy.INSTANCE.getServerTime();
            if (jLongValue > 0) {
                if (jLongValue2 > 0 && jLongValue <= serverTime && serverTime < jLongValue2) {
                    return true;
                }
                return false;
            }
            if (jLongValue == 0) {
                if (jLongValue2 > 0) {
                    if (serverTime < jLongValue2) {
                        return true;
                    }
                    return false;
                }
                if (jLongValue2 == 0) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.BaseListCellComponentProxy", "canlobenv1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("canLoadByEnvironment():");
            sb.append(e);
            ALog.e("BaseListCellComponent", StringBuilderCache.release(sb));
            return false;
        }
    }

    @Override // X.InterfaceC852100XOb
    public final void onComponentShow() {
        int i;
        if (this.LJIJJ) {
            this.LJIJJ = false;
            HomeSideBarDataViewModel homeSideBarDataViewModel = this.LJIJ;
            if (homeSideBarDataViewModel != null) {
                homeSideBarDataViewModel.Yk1(CollectionsKt__CollectionsJVMKt.listOf(this.LIZIZ.LIZJ), true);
            }
        }
        this.LIZLLL = true;
        if (this.LIZIZ.LJFF) {
            String str = this.LJIIL;
            if (str != null && str.length() != 0 && !Intrinsics.areEqual(this.LJ, str)) {
                String strLJIJI = LJIJI();
                SideBarMobHelper.LJ(this.LIZIZ.LIZJ, str, strLJIJI);
                SideBarMobHelper.LJIILIIL(LIZLLL(), strLJIJI, this.LIZIZ.LIZJ, "badge_text");
                this.LJ = str;
                return;
            }
            String str2 = this.LJIIL;
            if ((str2 == null || str2.length() == 0) && (i = this.LJIIJJI) > 0 && this.LJFF != i) {
                SideBarMobHelper.LJIILIIL(LIZLLL(), LJIJI(), this.LIZIZ.LIZJ, "badge_number");
                this.LJFF = this.LJIIJJI;
                return;
            }
            String str3 = this.LJIIL;
            if ((str3 != null && str3.length() != 0) || this.LJIIJJI > 0 || !this.LJIIJ || this.LJI) {
                return;
            }
            SideBarMobHelper.LJIILIIL(LIZLLL(), LJIJI(), this.LIZIZ.LIZJ, "badge_dot_default");
            this.LJI = true;
        }
    }

    @Override // X.InterfaceC852100XOb
    public final void onViewCreated() {
        InterfaceC829820Wa9 interfaceC829820Wa9LJIIJ;
        if (this.LJIIZILJ) {
            List<C827060WPt<C0XF7>> list = this.LJIILLIIL;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    C827060WPt<C0XF7> c827060WPt = (C827060WPt) it.next();
                    LJJ(c827060WPt);
                    InterfaceC828980WXd<C0XF7> interfaceC828980WXd = c827060WPt.LJ;
                    if (interfaceC828980WXd != null) {
                        interfaceC828980WXd.setClickListener(new ACListenerS22S0200000_9(this, c827060WPt, 24));
                    }
                    LJJIFFI(c827060WPt.LJ);
                }
            }
        } else {
            LJJ(null);
            InterfaceC828980WXd<C0XF7> interfaceC828980WXd2 = this.LJII;
            if (interfaceC828980WXd2 != null) {
                interfaceC828980WXd2.setClickListener(new ACListenerS46S0100000_9(this, 38));
            }
            LJJIFFI(this.LJII);
        }
        C849860XFl c849860XFl = this.LIZIZ;
        if (c849860XFl.LJFF) {
            FragmentActivity activity = c849860XFl.LIZ.getActivity();
            int size = 0;
            if (activity != null) {
                HomeSideBarDataViewModel homeSideBarDataViewModel = (HomeSideBarDataViewModel) ViewModelProviders.of(activity).get(HomeSideBarDataViewModel.class);
                this.LJIJ = homeSideBarDataViewModel;
                if (homeSideBarDataViewModel != null && (interfaceC829820Wa9LJIIJ = this.LIZJ.LJIIJ()) != null && interfaceC829820Wa9LJIIJ.LJJIJL(this.LIZIZ.LIZJ) && !this.LIZJ.LJI()) {
                    homeSideBarDataViewModel.bl1(this.LIZIZ.LIZJ, this.LIZ, new AObjectS76S0200000_20(this, homeSideBarDataViewModel, 8));
                }
            }
            List<C827060WPt<C0XF7>> list2 = this.LJIILLIIL;
            if (list2 != null) {
                size = ((ArrayList) list2).size();
            }
            this.LJIILL = size;
        }
    }

    @Override // X.InterfaceC852100XOb
    public final void LJIILIIL(C0WZY c0wzy) {
        this.LJII = c0wzy;
    }

    @Override // X.InterfaceC852100XOb
    public final void LJFF(C827060WPt<C0XF7> diffViewInfo) {
        Intrinsics.checkNotNullParameter(diffViewInfo, "diffViewInfo");
        LJJ(diffViewInfo);
        InterfaceC828980WXd<C0XF7> interfaceC828980WXd = diffViewInfo.LJ;
        if (interfaceC828980WXd != null) {
            interfaceC828980WXd.setClickListener(new ACListenerS22S0200000_9(this, diffViewInfo, 23));
        }
        LJJIFFI(diffViewInfo.LJ);
    }

    public final void LJJI(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LJIILJJIL.put(from, Boolean.TRUE);
        updateDotTip(true);
    }

    @Override // X.InterfaceC852100XOb
    public final C827060WPt<C0XF7> LJIIIZ(String moduleUiType) {
        Intrinsics.checkNotNullParameter(moduleUiType, "moduleUiType");
        List<C827060WPt<C0XF7>> list = this.LJIILLIIL;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C827060WPt) next).LIZIZ, moduleUiType)) {
                obj = next;
                break;
            }
        }
        return (C827060WPt) obj;
    }

    public final void LJIJJLI(boolean z) {
        if (this.LIZIZ.LJFF && this.LIZJ.LIZIZ()) {
            if (this.LJIJI == null) {
                this.LJIJI = HomeSideBarServiceProxy.INSTANCE.getSideBarInnerDotHandler(this.LIZIZ.LIZ.getActivity());
            }
            C0XFM c0xfm = this.LJIJI;
            if (c0xfm != null) {
                c0xfm.Ss(this.LIZIZ.LIZJ, z);
            }
        }
    }

    public final void LJJ(C827060WPt<C0XF7> c827060WPt) {
        Map<String, Object> map;
        if (c827060WPt == null) {
            map = this.LIZIZ.LJ;
        } else {
            map = c827060WPt.LIZLLL;
        }
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS769S0100000_20(map, 9)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS493S0200000_20((C827060WPt) c827060WPt, (C827060WPt<C0XF7>) this, (BaseListCellComponentProxy) 86), 60));
        C0XFF c0xff = this.LIZJ;
        Intrinsics.checkNotNull(disposableSubscribe);
        c0xff.LIZJ(disposableSubscribe);
    }

    public final void LJJIFFI(InterfaceC828980WXd<C0XF7> interfaceC828980WXd) {
        if (interfaceC828980WXd != null) {
            interfaceC828980WXd.updateSubTitle(this.LJIIL);
            int i = this.LJIIJJI;
            if (i > 0) {
                interfaceC828980WXd.LLI(i, null);
            } else if (this.LJIIJ) {
                interfaceC828980WXd.updateDotTip(true);
            } else {
                interfaceC828980WXd.LLI(0, null);
                interfaceC828980WXd.updateDotTip(false);
            }
        }
    }

    @Override // X.InterfaceC852100XOb
    public final String LJIIIIZZ(String schema) {
        Map<String, String> mapLJII;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (schema.length() != 0 && (mapLJII = this.LIZJ.LJII()) != null && !mapLJII.isEmpty()) {
            Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
            for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return schema;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC852100XOb
    public final View LJIILL(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LJIIZILJ = false;
        Object obj = this.LJII;
        if (obj != null) {
            if (!(obj instanceof View)) {
                return null;
            }
            return (View) obj;
        }
        String string = bundle.getString("module_ui_type", "");
        C849860XFl c849860XFl = this.LIZIZ;
        if (!c849860XFl.LJFF && (Intrinsics.areEqual(c849860XFl.LIZLLL, "personal_info_collection_component") || Intrinsics.areEqual(this.LIZIZ.LIZLLL, "profile_partner_list_component"))) {
            this.LIZIZ.LJ.put("adjust_title_size", Boolean.TRUE);
        }
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        Intrinsics.checkNotNull(string);
        InterfaceC828980WXd<C0XF7> interfaceC828980WXdCreateTemplateCellView = homeSideBarServiceProxy.createTemplateCellView(string, this.LIZIZ);
        this.LJII = interfaceC828980WXdCreateTemplateCellView;
        if (!(interfaceC828980WXdCreateTemplateCellView instanceof View)) {
            return null;
        }
        return (View) interfaceC828980WXdCreateTemplateCellView;
    }

    public final void LJIJJ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LJIILJJIL.put(from, Boolean.FALSE);
        for (Map.Entry<String, Boolean> entry : this.LJIILJJIL.entrySet()) {
            if (entry.getValue().booleanValue()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hideCellDot, but ");
                sb.append(entry.getKey());
                sb.append(" is still showing");
                ALog.i("BaseListCellComponent", StringBuilderCache.release(sb));
                return;
            }
        }
        updateDotTip(false);
    }

    @Override // X.InterfaceC852100XOb
    public final void updateDotTip(boolean z) {
        boolean z2;
        boolean zLJIIJJI = LJIIJJI();
        boolean z3 = this.LJIIJ;
        if (this.LJIIZILJ) {
            List<C827060WPt<C0XF7>> list = this.LJIILLIIL;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    InterfaceC828980WXd<T> interfaceC828980WXd = ((C827060WPt) it.next()).LJ;
                    if (interfaceC828980WXd != 0) {
                        interfaceC828980WXd.updateDotTip(z);
                    }
                }
            }
        } else {
            InterfaceC828980WXd<C0XF7> interfaceC828980WXd2 = this.LJII;
            if (interfaceC828980WXd2 != null) {
                interfaceC828980WXd2.updateDotTip(z);
            }
        }
        if (this.LJIIJJI > 0) {
            z2 = false;
        } else {
            z2 = z;
        }
        this.LJIIJ = z2;
        if (this.LJIILIIL && !z) {
            this.LJIILIIL = false;
        }
        if (this.LIZIZ.LJFF && this.LIZLLL && !z3 && z2) {
            SideBarMobHelper.LJIILIIL(LIZLLL(), LJIJI(), this.LIZIZ.LIZJ, "badge_dot_default");
            this.LJI = true;
        }
        boolean zLJIIJJI2 = LJIIJJI();
        if (zLJIIJJI2 != zLJIIJJI) {
            LJIJJLI(zLJIIJJI2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    @Override // X.InterfaceC852100XOb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateSubTitle(java.lang.String r7) {
        /*
            r6 = this;
            boolean r0 = r6.LJIIZILJ
            if (r0 == 0) goto L22
            java.util.List<X.0WPt<X.0XF7>> r0 = r6.LJIILLIIL
            if (r0 == 0) goto L29
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        Le:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r1.next()
            X.0WPt r0 = (X.C827060WPt) r0
            X.0WXd<T> r0 = r0.LJ
            if (r0 == 0) goto Le
            r0.updateSubTitle(r7)
            goto Le
        L22:
            X.0WXd<X.0XF7> r0 = r6.LJII
            if (r0 == 0) goto L29
            r0.updateSubTitle(r7)
        L29:
            boolean r0 = r6.LJIIZILJ
            r3 = 0
            if (r0 == 0) goto L86
            java.util.List<X.0WPt<X.0XF7>> r1 = r6.LJIILLIIL
            if (r1 == 0) goto L84
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L84
            java.lang.Object r0 = r1.get(r3)
            X.0WPt r0 = (X.C827060WPt) r0
            X.0WXd<T> r1 = r0.LJ
        L42:
            r5 = 1
            if (r7 == 0) goto L82
            int r0 = r7.length()
            if (r0 == 0) goto L82
            if (r1 == 0) goto L82
            boolean r0 = r1.LL(r7)
            if (r0 != r5) goto L82
            r0 = 1
        L54:
            java.lang.String r4 = r6.LJIJI()
            if (r0 == 0) goto L89
            java.lang.String r0 = ""
            r6.LJIIL = r0
            r6.LJIILIIL = r5
            boolean r0 = r6.LJIIJ
            if (r0 != 0) goto L7f
            int r0 = r6.LJIIJJI
            if (r0 > 0) goto L7f
            X.0XFl r0 = r6.LIZIZ
            boolean r0 = r0.LJFF
            if (r0 == 0) goto L7f
            boolean r0 = r6.LIZLLL
            if (r0 == 0) goto L7f
            java.lang.String r2 = r6.LIZLLL()
            X.0XFl r0 = r6.LIZIZ
            java.lang.String r1 = r0.LIZJ
            java.lang.String r0 = "badge_dot_default"
            com.ss.android.ugc.aweme.sidebar.SideBarMobHelper.LJIILIIL(r2, r4, r1, r0)
        L7f:
            r6.LJIIJ = r5
            return
        L82:
            r0 = 0
            goto L54
        L84:
            r1 = 0
            goto L42
        L86:
            X.0WXd<X.0XF7> r1 = r6.LJII
            goto L42
        L89:
            boolean r0 = r6.LIZLLL
            if (r0 == 0) goto Lb9
            X.0XFl r0 = r6.LIZIZ
            boolean r0 = r0.LJFF
            if (r0 == 0) goto Lb9
            if (r7 == 0) goto Lb9
            int r0 = r7.length()
            if (r0 == 0) goto Lb9
            java.lang.String r0 = r6.LJIIL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 != 0) goto Lb9
            X.0XFl r0 = r6.LIZIZ
            java.lang.String r0 = r0.LIZJ
            com.ss.android.ugc.aweme.sidebar.SideBarMobHelper.LJ(r0, r7, r4)
            java.lang.String r2 = r6.LIZLLL()
            X.0XFl r0 = r6.LIZIZ
            java.lang.String r1 = r0.LIZJ
            java.lang.String r0 = "badge_text"
            com.ss.android.ugc.aweme.sidebar.SideBarMobHelper.LJIILIIL(r2, r4, r1, r0)
            r6.LJ = r7
        Lb9:
            r6.LJIIL = r7
            if (r7 == 0) goto Lc3
            int r0 = r7.length()
            if (r0 != 0) goto Lc9
        Lc3:
            boolean r0 = r6.LJIILIIL
            if (r0 == 0) goto Lc9
            r6.LJIIJ = r3
        Lc9:
            r6.LJIILIIL = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.component.BaseListCellComponentProxy.updateSubTitle(java.lang.String):void");
    }

    public final void LJIL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        this.LIZJ.LJIIIZ(interfaceC828980WXd, c0xf7);
        if (this.LIZJ.LIZ()) {
            LJIIJ();
        }
        if (this.LIZIZ.LJFF) {
            updateSubTitle("");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC852100XOb
    public final View LJIIL(Bundle bundle, Map map) {
        View view;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LJIIZILJ = true;
        String string = bundle.getString("module_ui_type", "");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("module_support_tabs");
        C0XFF c0xff = this.LIZJ;
        Intrinsics.checkNotNull(string);
        C827060WPt<C0XF7> c827060WPtLJIIIIZZ = c0xff.LJIIIIZZ(string);
        if (c827060WPtLJIIIIZZ != null) {
            if (stringArrayList != null) {
                Iterator<String> it = stringArrayList.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!c827060WPtLJIIIIZZ.LIZ.contains(next)) {
                        List<String> list = c827060WPtLJIIIIZZ.LIZ;
                        Intrinsics.checkNotNull(next);
                        list.add(next);
                    }
                }
            }
            return c827060WPtLJIIIIZZ.LIZJ;
        }
        InterfaceC828980WXd interfaceC828980WXdCreateTemplateCellView = HomeSideBarServiceProxy.INSTANCE.createTemplateCellView(string, this.LIZIZ);
        if (this.LJIILLIIL == null) {
            this.LJIILLIIL = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        if (stringArrayList != null) {
            arrayList.addAll(stringArrayList);
        }
        List<C827060WPt<C0XF7>> list2 = this.LJIILLIIL;
        if (list2 != null) {
            if (interfaceC828980WXdCreateTemplateCellView instanceof View) {
                view = (View) interfaceC828980WXdCreateTemplateCellView;
            } else {
                view = null;
            }
            ((ArrayList) list2).add(new C827060WPt(arrayList, string, view, map, interfaceC828980WXdCreateTemplateCellView));
        }
        if (!(interfaceC828980WXdCreateTemplateCellView instanceof View)) {
            return null;
        }
        return (View) interfaceC828980WXdCreateTemplateCellView;
    }

    @Override // X.InterfaceC852100XOb
    public final void LIZ(final InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        String strLIZIZ;
        C023B c023b;
        String strLIZIZ2;
        HomeSideBarDataViewModel homeSideBarDataViewModel;
        Keva kevaAl1;
        String strLIZ;
        C023B c023b2 = this.LJIIIIZZ;
        if (c023b2 != null) {
            strLIZIZ = c023b2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        String str = "";
        if (!TextUtils.isEmpty(strLIZIZ) ? (c023b = this.LJIIIIZZ) == null || (strLIZIZ2 = c023b.LIZIZ()) == null : c0xf7 == null || (strLIZIZ2 = c0xf7.LIZJ()) == null) {
            strLIZIZ2 = "";
        }
        final String strLJ = this.LIZJ.LJ(strLIZIZ2);
        if (this.LIZIZ.LJFF) {
            if (c0xf7 != null && c0xf7.LIZIZ() && !AccountProxyService.userService().isLogin()) {
                AccountProxyService.showLogin(this.LIZIZ.LIZ.getContext(), (String) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(AFLambdaS318S0000000_20.get$arr$(604), AFLambdaS318S0000000_20.get$arr$(605)), "click", null, new AccountProxyService.OnLoginCallback() { // from class: X.0XFK
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultCancelled(Bundle bundle) {
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        InterfaceC828980WXd<C0XF7> interfaceC828980WXd2 = interfaceC828980WXd;
                        if (interfaceC828980WXd2 != null) {
                            interfaceC828980WXd2.LJJLIIIJJIZ(this.LIZJ.LIZLLL(), strLJ);
                        }
                    }
                });
            } else if (interfaceC828980WXd != null) {
                interfaceC828980WXd.LJJLIIIJJIZ(this.LIZJ.LIZLLL(), strLJ);
            }
            if (c0xf7 != null) {
                C0XFA c0xfaLJ = c0xf7.LJ();
                if (c0xfaLJ != null) {
                    Keva keva = C838810Woe.LIZ;
                    String businessId = this.LIZIZ.LIZJ;
                    long jLIZLLL = c0xfaLJ.LIZLLL();
                    Intrinsics.checkNotNullParameter(businessId, "businessId");
                    Keva keva2 = C838810Woe.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dot_tip_has_shown_");
                    sb.append(businessId);
                    keva2.storeLong(StringBuilderCache.release(sb), jLIZLLL);
                    InterfaceC829820Wa9 interfaceC829820Wa9LJIIJ = this.LIZJ.LJIIJ();
                    if (interfaceC829820Wa9LJIIJ != null) {
                        interfaceC829820Wa9LJIIJ.LJJJJI(new C0XF8(c0xfaLJ.LIZLLL(), false), this.LIZIZ.LIZJ, "show_outer_dot");
                    }
                }
                C0XFH c0xfhLJFF = c0xf7.LJFF();
                if (c0xfhLJFF != null) {
                    Keva keva3 = C838810Woe.LIZ;
                    String businessId2 = this.LIZIZ.LIZJ;
                    long jLIZLLL2 = c0xfhLJFF.LIZLLL();
                    Intrinsics.checkNotNullParameter(businessId2, "businessId");
                    Keva keva4 = C838810Woe.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sub_title_has_shown_");
                    sb2.append(businessId2);
                    keva4.storeLong(StringBuilderCache.release(sb2), jLIZLLL2);
                }
            }
            C023B c023b3 = this.LJIIIIZZ;
            if (c023b3 != null) {
                this.LJIJJ = true;
                if (!TextUtils.isEmpty(c023b3.LIZ()) && (homeSideBarDataViewModel = this.LJIJ) != null && (kevaAl1 = homeSideBarDataViewModel.al1()) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("inner_dot_");
                    sb3.append(this.LIZIZ.LIZJ);
                    String strRelease = StringBuilderCache.release(sb3);
                    C023B c023b4 = this.LJIIIIZZ;
                    if (c023b4 != null && (strLIZ = c023b4.LIZ()) != null) {
                        str = strLIZ;
                    }
                    kevaAl1.storeString(strRelease, str);
                    return;
                }
                return;
            }
            return;
        }
        if (interfaceC828980WXd == null) {
            return;
        }
        interfaceC828980WXd.LJJLIIIJJIZ(this.LIZJ.LIZLLL(), strLJ);
    }

    public BaseListCellComponentProxy(LifecycleOwner lifeCycleOwner, C849860XFl sContext, C0XFF bridge) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.LIZ = lifeCycleOwner;
        this.LIZIZ = sContext;
        this.LIZJ = bridge;
        this.LJ = "";
        this.LJIIL = "";
        this.LJIILJJIL = new RenamedArrayMap<>();
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 733));
        this.LJIL = true;
    }
}
