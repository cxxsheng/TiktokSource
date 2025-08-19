package com.ss.android.ugc.aweme.profile.dot;

import X.C018Q;
import X.C039G;
import X.C0O4K;
import X.C162200cz;
import X.C19282710Pe;
import X.C5699023y;
import X.C853780XUn;
import X.C853800XUp;
import X.C854790XYk;
import X.C854800XYl;
import X.C854810XYm;
import X.C854830XYo;
import X.InterfaceC535510Ksc;
import X.InterfaceC853830XUs;
import X.InterfaceC853880XUx;
import X.InterfaceC854850XYq;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectDotDataCenter;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class ProfileDotManager extends BaseComponent<ViewModel> implements InterfaceC853830XUs {
    public static final ProfileDotManager a;
    public static final Map<String, C854800XYl> b;
    public static final Map<String, C854790XYk> c;
    public static final List<C854790XYk> d;
    public static final Map<DotEvent, List<InterfaceC853880XUx>> e;
    public static boolean f;
    public static final C854810XYm g;
    public static final /* synthetic */ Collection h;

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "ProfileDotManager";
    }

    @Override // X.InterfaceC853830XUs
    public final void LJJJJZI() {
        LLIIII();
        LLIIIL(DotEvent.MF_ON_RESUME_DELAYED);
    }

    public final void LLI() {
        LLIIIL(DotEvent.NODE_DESTROY);
        ((LinkedHashMap) c).clear();
        ((LinkedHashMap) b).clear();
        ((LinkedHashMap) e).clear();
        ((ArrayList) d).clear();
        EventBusWrapper.unregister(this);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        C854810XYm c854810XYm = g;
        iAccountUserServiceUserService.removeUserChangeListener(c854810XYm);
        ActivityStack.removeAppBackGroundListener(c854810XYm);
        SettingsManager.getInstance().unregisterConfigurationCallbacks(c854810XYm);
        f = false;
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        h = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        a = new ProfileDotManager();
        b = new LinkedHashMap();
        c = new LinkedHashMap();
        d = new ArrayList();
        e = new LinkedHashMap();
        g = new C854810XYm();
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [T, kotlin.Unit] */
    public final void LLIIII() {
        if (!f) {
            for (String str : CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"my_tab", "slideSetting", "slide_setting_more_func"})) {
                b.put(str, new C854800XYl(str));
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(ProfileDotBusiness.DOU_LAB);
            arrayList.add(ProfileDotBusiness.PROFILE_ADD_FRIEND);
            arrayList.add(ProfileDotBusiness.PROFILE_LOGIN_GUIDE);
            arrayList.add(ProfileDotBusiness.OUTER_TEST);
            arrayList.add(ProfileDotBusiness.PROFILE_MULTI_ACCOUNT);
            arrayList.add(ProfileDotBusiness.PROFILE_ACCOUNT_CREDENTIAL_GUIDE_POP);
            arrayList.add(ProfileDotBusiness.CINEMA);
            arrayList.add(ProfileDotBusiness.COLLECT_TAB);
            arrayList.add(ProfileDotBusiness.COLLECT_POI_TAB);
            arrayList.add(ProfileDotBusiness.COLLECT_GROUPON_TAB);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ProfileDotBusiness profileDotBusiness = (ProfileDotBusiness) it.next();
                List<C854790XYk> list = d;
                ProfileDotManager profileDotManager = a;
                String componentId = profileDotBusiness.getComponentId();
                C854830XYo c854830XYoInvoke = profileDotBusiness.getBuilder().invoke();
                profileDotManager.getClass();
                ((ArrayList) list).add(LLFZ(profileDotBusiness, componentId, c854830XYoInvoke));
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                ProfileDotManager profileDotManager2 = a;
                profileDotManager2.getClass();
                final ProfileDotTabCallback profileDotTabCallback = new ProfileDotTabCallback();
                profileDotManager2.LJJIJIIJIL("my_tab", ProfileDotBusiness.DOU_LAB, profileDotTabCallback);
                profileDotManager2.LJJIJIIJIL("my_tab", ProfileDotBusiness.COLLECT_TAB, profileDotTabCallback);
                if (C162200cz.LIZ != 0) {
                    InterfaceC854850XYq interfaceC854850XYq = new InterfaceC854850XYq(profileDotTabCallback) { // from class: X.10Om
                        public final /* synthetic */ InterfaceC854850XYq LIZ;
                        public C853780XUn LIZIZ;
                        public final /* synthetic */ InterfaceC854850XYq LIZJ;

                        @Override // X.InterfaceC854850XYq
                        public final boolean LJ() {
                            return this.LIZ.LJ();
                        }

                        {
                            this.LIZJ = profileDotTabCallback;
                            this.LIZ = profileDotTabCallback;
                        }

                        @Override // X.InterfaceC854850XYq
                        public final void LIZJ(C0XTT result) {
                            Object obj;
                            int i;
                            C19282610Pd c19282610Pd;
                            String strOptString;
                            String strOptString2;
                            C19282510Pc c19282510Pc;
                            Intrinsics.checkNotNullParameter(result, "result");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ProfileDotManager onDotUpdate isNew ");
                            boolean z = true;
                            sb.append(!Intrinsics.areEqual(this.LIZIZ, result.LIZIZ));
                            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                            if (!Intrinsics.areEqual(this.LIZIZ, result.LIZIZ)) {
                                if (C853630XTy.LIZ[result.LIZ.ordinal()] == 1) {
                                    Lazy lazy = CollectDotDataCenter.LIZ;
                                    C853780XUn c853780XUn = result.LIZIZ;
                                    Object objOpt = null;
                                    if (c853780XUn != null) {
                                        obj = c853780XUn.LJFF;
                                    } else {
                                        obj = null;
                                    }
                                    if ((obj instanceof C19282510Pc) && (c19282510Pc = (C19282510Pc) obj) != null) {
                                        i = c19282510Pc.LIZ;
                                    } else {
                                        i = -1;
                                    }
                                    JSONObject jSONObject = (JSONObject) CollectDotDataCenter.LIZ(i);
                                    if (jSONObject != null && (strOptString2 = jSONObject.optString("old_bubble_id")) != null && strOptString2.length() != 0) {
                                        z = false;
                                    }
                                    String str2 = "";
                                    if (!z) {
                                        ImpressionData.Type type = ImpressionData.Type.AUTO_DISAPPEAR;
                                        if (jSONObject == null || (strOptString = jSONObject.optString("object_svr_data")) == null) {
                                            strOptString = "";
                                        }
                                        C2401111IsM.LIZIZ.LLLLII(C984150bbm.LIZ(new ImpressionData(type, "nearby#bubble#profile", "", strOptString), 7));
                                        C1005390cA2.LIZ();
                                    }
                                    if (jSONObject != null) {
                                        objOpt = jSONObject.opt("bubble");
                                    }
                                    if ((objOpt instanceof C19282610Pd) && (c19282610Pd = (C19282610Pd) objOpt) != null && StringExtKt.isNotNullOrEmpty(c19282610Pd.LJI()) && !C1005390cA2.LIZ) {
                                        Long lLJFF = c19282610Pd.LJFF();
                                        String strLJI = c19282610Pd.LJI();
                                        if (strLJI != null) {
                                            str2 = strLJI;
                                        }
                                        C1005390cA2.LIZIZ(lLJFF, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("item_list", str2)));
                                    }
                                }
                            }
                            this.LIZJ.LIZJ(result);
                            this.LIZIZ = result.LIZIZ;
                        }
                    };
                    profileDotManager2.LJJIJIIJIL("my_tab", ProfileDotBusiness.COLLECT_GROUPON_TAB, interfaceC854850XYq);
                    profileDotManager2.LJJIJIIJIL("my_tab", ProfileDotBusiness.COLLECT_POI_TAB, interfaceC854850XYq);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            C19282710Pe c19282710Pe = C19282710Pe.LIZ;
            DotEvent dotEvent = DotEvent.NODE_INIT;
            LJJJLIIL(c19282710Pe, dotEvent, DotEvent.NODE_DESTROY);
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
            C854810XYm c854810XYm = g;
            iAccountUserServiceUserService.addUserChangeListener(c854810XYm);
            ActivityStack.addAppBackGroundListener(c854810XYm);
            SettingsManager.getInstance().registerConfigurationCallbacks(c854810XYm);
            LLIIIL(dotEvent);
            f = true;
            EventBusWrapper.register(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMyProfileYellowPointEvent(C5699023y c5699023y) {
        LLIIIL(DotEvent.ON_MY_PROFILE_PAGE_YELLOW_POINT);
    }

    public static void LLIIIL(DotEvent dotEvent) {
        List<InterfaceC853880XUx> list = (List) ((LinkedHashMap) e).get(dotEvent);
        if (list != null) {
            for (InterfaceC853880XUx interfaceC853880XUx : list) {
                if (interfaceC853880XUx != null) {
                    interfaceC853880XUx.onDotEvent(dotEvent);
                }
            }
        }
    }

    @Override // X.InterfaceC853830XUs
    public final void LJJJZ(InterfaceC853880XUx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator it = ((LinkedHashMap) e).entrySet().iterator();
        while (it.hasNext()) {
            ((List) ((Map.Entry) it.next()).getValue()).remove(listener);
        }
    }

    public static InterfaceC535510Ksc LLII(ProfileDotBusiness business, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(business, "business");
        Map<String, C854790XYk> map = c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(business.getBusiness());
        return (InterfaceC535510Ksc) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
    }

    public static void LLIIIZ(String tag, InterfaceC854850XYq interfaceC854850XYq) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C854800XYl c854800XYl = (C854800XYl) ((LinkedHashMap) b).get(tag);
        if (c854800XYl != null) {
            Iterator it = ((LinkedHashMap) c854800XYl.LIZ).entrySet().iterator();
            while (it.hasNext()) {
                C854790XYk c854790XYk = (C854790XYk) ((Map.Entry) it.next()).getValue();
                if (c854790XYk != null) {
                    ((ArrayList) c854790XYk.LJFF).remove(interfaceC854850XYq);
                }
            }
        }
    }

    @Override // X.InterfaceC853830XUs
    public final void LJJJLIIL(InterfaceC853880XUx listener, DotEvent... events) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(events, "events");
        for (DotEvent dotEvent : events) {
            Map<DotEvent, List<InterfaceC853880XUx>> map = e;
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            if (linkedHashMap.get(dotEvent) == null) {
                map.put(dotEvent, new ArrayList());
            }
            List list = (List) linkedHashMap.get(dotEvent);
            if (list != null) {
                list.add(listener);
            }
        }
    }

    @Override // X.InterfaceC853830XUs
    public final void LJZL(String tag, InterfaceC854850XYq interfaceC854850XYq) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C854800XYl c854800XYl = (C854800XYl) ((LinkedHashMap) b).get(tag);
        if (c854800XYl != null) {
            Iterator it = ((LinkedHashMap) c854800XYl.LIZ).entrySet().iterator();
            while (it.hasNext()) {
                C854790XYk c854790XYk = (C854790XYk) ((Map.Entry) it.next()).getValue();
                if (c854790XYk != null) {
                    ((ArrayList) c854790XYk.LJFF).add(interfaceC854850XYq);
                    C853780XUn c853780XUn = c854790XYk.LJ;
                    if (c853780XUn != null) {
                        c854790XYk.LJ(c853780XUn, c854790XYk.LIZ, false);
                    }
                }
            }
        }
    }

    public static C854790XYk LLFZ(ProfileDotBusiness profileDotBusiness, String str, C854830XYo c854830XYo) {
        ArrayList arrayList = new ArrayList();
        List<C854830XYo> list = c854830XYo.LIZIZ;
        if (list != null) {
            for (C854830XYo c854830XYo2 : list) {
                a.getClass();
                arrayList.add(LLFZ(profileDotBusiness, str, c854830XYo2));
            }
        }
        return new C854790XYk(c854830XYo.LIZ, profileDotBusiness, str, arrayList);
    }

    @Override // X.InterfaceC853830XUs
    public final void LJJII(String tag, ProfileDotBusiness business, InterfaceC854850XYq interfaceC854850XYq) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(business, "business");
        Map<String, C854790XYk> map = c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(business.getBusiness());
        C854790XYk c854790XYk = (C854790XYk) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        if (c854790XYk != null) {
            ((ArrayList) c854790XYk.LJFF).remove(interfaceC854850XYq);
        }
    }

    @Override // X.InterfaceC853830XUs
    public final C854790XYk LJJIJIIJIL(String tag, ProfileDotBusiness business, InterfaceC854850XYq interfaceC854850XYq) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(business, "business");
        Map<String, C854790XYk> map = c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(business.getBusiness());
        C854790XYk c854790XYk = (C854790XYk) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        if (c854790XYk != null) {
            ((ArrayList) c854790XYk.LJFF).add(interfaceC854850XYq);
            C853780XUn c853780XUn = c854790XYk.LJ;
            if (c853780XUn != null) {
                c854790XYk.LJ(c853780XUn, c854790XYk.LIZ, false);
            }
            return c854790XYk;
        }
        return null;
    }

    @Override // X.InterfaceC853830XUs
    public final void LIZLLL(C853780XUn c853780XUn, String tag, boolean z) {
        Object next;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Iterator it = ((LinkedHashMap) c).values().iterator();
        while (true) {
            String str = null;
            if (it.hasNext()) {
                next = it.next();
                C854790XYk c854790XYk = (C854790XYk) next;
                if (c854790XYk != null) {
                    str = c854790XYk.LIZ;
                }
                if (Intrinsics.areEqual(str, tag)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC535510Ksc interfaceC535510Ksc = (InterfaceC535510Ksc) next;
        if (interfaceC535510Ksc == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag);
            sb.append(" dot handler don't exist, please check tag.");
            String msg = StringBuilderCache.release(sb);
            String tag2 = FunctoolsKt.LIZIZ(this);
            Intrinsics.checkNotNullParameter(tag2, "tag");
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (C018Q.LIZ) {
                ALog.w(C853800XUp.LIZ(tag2), msg);
                return;
            }
            return;
        }
        interfaceC535510Ksc.LIZLLL(c853780XUn, "", z);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            LLIIIL(DotEvent.MF_ON_RESUME);
        } else if (i == 102) {
            LLIIIL(DotEvent.MF_ON_DESTROY_VIEW);
            LLI();
        }
    }
}
