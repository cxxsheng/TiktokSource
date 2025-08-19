package com.ss.android.ugc.aweme.viewModel;

import X.C18ED;
import X.C1921640zzr;
import X.C20300714Os;
import X.C21687819nV;
import X.C2186131AaO;
import X.C2186281Aad;
import X.C2186471Aaw;
import X.C2186721AbL;
import X.C2186741AbN;
import X.C2186831AbW;
import X.C2187001Abn;
import X.C2187021Abp;
import X.C2187041Abr;
import X.C2187081Abv;
import X.C2187141Ac1;
import X.C2187151Ac2;
import X.C2187171Ac4;
import X.C2187201Ac7;
import X.C2187211Ac8;
import X.C2187221Ac9;
import X.C2187231AcA;
import X.C2187241AcB;
import X.C2187251AcC;
import X.C2187261AcD;
import X.C2317381Fgb;
import X.C502940JhB;
import X.C685560Qo3;
import X.InterfaceC2186101AaL;
import X.InterfaceC2186311Aag;
import X.InterfaceC2186531Ab2;
import X.InterfaceC2187131Ac0;
import X.InterfaceC2187281AcF;
import Y.AConsumerS133S0100000_46;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.logic.model.ProfileNaviCategoryType;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureDataModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureInfoModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureModel;
import com.bytedance.ies.logic.model.api.data.ProfileNaviUserConfigureModel;
import com.bytedance.ies.logic.model.api.request.ProfileNaviUserConfigUpdaterRequest;
import com.bytedance.ies.logic.model.api.response.ProfileNaviUserConfigUpdaterResponse;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ui_for_d.api.ProfileNaviService;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviOnboardingState;
import com.bytedance.jedi.arch.State;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.clonex.IGeckoLoader;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS111S0110000_46;
import kotlin.jvm.internal.ALambdaS163S0400000_46;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS20S1001000_46;
import kotlin.jvm.internal.ALambdaS24S1110000_46;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS49S0010000_46;
import kotlin.jvm.internal.ALambdaS57S0001000_46;
import kotlin.jvm.internal.ALambdaS636S0200000_16;
import kotlin.jvm.internal.ALambdaS68S0210000_46;
import kotlin.jvm.internal.ALambdaS78S0500000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS96S1000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class ProfileNaviEditorViewModel extends BaseJediViewModel<ProfileNaviEditorState> implements MessageCenter.Listener, InterfaceC2187281AcF {
    public static final /* synthetic */ int q = 0;
    public boolean a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(559));
    public String c = "AvatarCreation";
    public C20300714Os d;
    public C20300714Os e;
    public boolean f;
    public C2187141Ac1 g;
    public C2187141Ac1 h;
    public final boolean i;
    public Function2<? super Integer, ? super String, Unit> j;
    public final HashMap<String, List<InterfaceC2187131Ac0>> k;
    public C2187251AcC l;

    /* renamed from: m, reason: collision with root package name */
    public int f13676m;
    public String n;
    public int o;
    public int p;

    public final void Jl1() {
        setStateImmediate(new ALambdaS49S0010000_46(true, 31));
    }

    public final void Ml1() {
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(303));
    }

    public final void Nl1() {
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(304));
    }

    public final void ml1() {
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(278));
    }

    public final C2187021Abp ul1() {
        return (C2187021Abp) this.b.getValue();
    }

    public final void El1() {
        int i = this.p - 1;
        this.p = i;
        if (i <= 0) {
            setStateImmediate(AFLambdaS405S0000000_46.get$arr$(298));
        }
    }

    public ProfileNaviEditorViewModel() {
        boolean z = C2317381Fgb.LIZ;
        this.i = C2317381Fgb.LIZJ;
        this.k = new HashMap<>();
        this.o = 3;
    }

    public final void Yl1() {
        ConcurrentHashMap<String, C2187081Abv> concurrentHashMap;
        Collection<C2187081Abv> collectionValues;
        InterfaceC2187131Ac0 interfaceC2187131Ac0;
        C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
        if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZ) != null && (collectionValues = concurrentHashMap.values()) != null) {
            for (C2187081Abv c2187081Abv : collectionValues) {
                HashMap<String, InterfaceC2187131Ac0> map = C2186741AbN.LJ;
                if (map != null && (interfaceC2187131Ac0 = map.get(c2187081Abv.LIZ)) != null) {
                    Intrinsics.checkNotNull(c2187081Abv);
                    im1(interfaceC2187131Ac0, c2187081Abv);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void reset() {
        MessageCenter.removeAllListener();
        MessageCenter.destroy();
        ProfileNaviEditorState profileNaviEditorState = (ProfileNaviEditorState) getState();
        profileNaviEditorState.setCurrentMessage(null);
        profileNaviEditorState.setHeadStickerPath(null);
        this.a = false;
        profileNaviEditorState.setNaviDoneLoading(false);
        profileNaviEditorState.setEditCategory(null);
        profileNaviEditorState.setTabList(null);
        profileNaviEditorState.setParentCategoryList(null);
        profileNaviEditorState.setHeadEffectLoaded(false);
        C2186471Aaw.LIZ.clear();
        C2186471Aaw.LIZIZ = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String rl1() {
        ProfileNaviEditorState profileNaviEditorState = (ProfileNaviEditorState) getState();
        int curHighTabIndex = profileNaviEditorState.getCurHighTabIndex();
        List<InterfaceC2186531Ab2> highTabList = profileNaviEditorState.getHighTabList();
        if (highTabList != null && !highTabList.isEmpty()) {
            return highTabList.get(curHighTabIndex).getKey();
        }
        return null;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ProfileNaviEditorState(null, null, -1, 0, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, false, false, 0, false, false, 0, null, null, null, 0, null, false, false, null, null, false, false, null, null, null, null, 0, null, null, null, null, null, null, false, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bm1() {
        List<C18ED> prePluginPaths;
        Integer curBusinessScene;
        Integer curBusinessScene2;
        C2187251AcC c2187251AcCLIZ;
        C2187041Abr c2187041Abr;
        ProfileNaviEditorState profileNaviEditorState = (ProfileNaviEditorState) getState();
        if (profileNaviEditorState.getPluginPath() != null && (prePluginPaths = profileNaviEditorState.getPrePluginPaths()) != null && !prePluginPaths.isEmpty()) {
            Integer curBusinessScene3 = profileNaviEditorState.getCurBusinessScene();
            if ((curBusinessScene3 != null && curBusinessScene3.intValue() == 2) || (((curBusinessScene = profileNaviEditorState.getCurBusinessScene()) != null && curBusinessScene.intValue() == 7) || ((curBusinessScene2 = profileNaviEditorState.getCurBusinessScene()) != null && curBusinessScene2.intValue() == 6))) {
                String strRl1 = rl1();
                if (strRl1 == null || Intrinsics.areEqual(strRl1, "face")) {
                    c2187251AcCLIZ = C2187151Ac2.LIZ(0);
                } else if (Intrinsics.areEqual(strRl1, "emotion") && (c2187041Abr = C2186741AbN.LIZJ) != null && c2187041Abr.LIZJ() != null) {
                    c2187251AcCLIZ = C2187151Ac2.LIZ(2);
                } else {
                    c2187251AcCLIZ = C2187151Ac2.LIZ(1);
                }
                setStateImmediate(new ALambdaS930S0100000_46(c2187251AcCLIZ, 784));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void dl1() {
        Set<Map.Entry<String, String>> setEntrySet;
        ConcurrentHashMap<String, C2186131AaO> concurrentHashMap;
        Set<Map.Entry<String, String>> setEntrySet2;
        ConcurrentHashMap<String, C2187141Ac1> concurrentHashMap2;
        String key;
        InterfaceC2187131Ac0 category;
        List<String> listLIZLLL;
        ConcurrentHashMap<String, InterfaceC2186311Aag> concurrentHashMap3;
        ConcurrentHashMap<String, InterfaceC2186311Aag> concurrentHashMap4;
        InterfaceC2187131Ac0 category2;
        List<String> listLIZLLL2;
        ConcurrentHashMap<String, InterfaceC2186311Aag> concurrentHashMap5;
        ProfileNaviEditorState profileNaviEditorState = (ProfileNaviEditorState) getState();
        if (profileNaviEditorState.getFontEndItemMap() != null) {
            HashMap<String, String> fontEndItemMap = profileNaviEditorState.getFontEndItemMap();
            if (fontEndItemMap != null && (setEntrySet2 = fontEndItemMap.entrySet()) != null) {
                Iterator<T> it = setEntrySet2.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key2 = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default((String) key2, "\"", "", false, 4, (Object) null);
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    String strReplace$default2 = StringsKt__StringsJVMKt.replace$default((String) value, "\"", "", false, 4, (Object) null);
                    Map<String, ? extends InterfaceC2187131Ac0> map = C2186741AbN.LJFF;
                    if (map != null) {
                        Iterator<Map.Entry<String, ? extends InterfaceC2187131Ac0>> it2 = map.entrySet().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Map.Entry<String, ? extends InterfaceC2187131Ac0> next = it2.next();
                                if (Intrinsics.areEqual(next.getKey(), strReplace$default)) {
                                    InterfaceC2187131Ac0 value2 = next.getValue();
                                    String key3 = null;
                                    if (value2.getType() != ProfileNaviCategoryType.COLLECTION && !Intrinsics.areEqual(next.getKey(), "dress")) {
                                        Iterator<InterfaceC2186311Aag> it3 = value2.getEffects().iterator();
                                        while (it3.hasNext()) {
                                            InterfaceC2186311Aag next2 = it3.next();
                                            if (Intrinsics.areEqual(next2.getKey(), strReplace$default2)) {
                                                if (!Intrinsics.areEqual(profileNaviEditorState.getIgnoreHiddens(), ProfileManager.VERSION) || !C2186721AbL.LIZJ(next2.LIZ())) {
                                                    InterfaceC2187131Ac0 category3 = next2.getCategory();
                                                    if (category3 != null) {
                                                        key3 = category3.getKey();
                                                    }
                                                    if (Intrinsics.areEqual(key3, "dress") && (category2 = next2.getCategory()) != null && (listLIZLLL2 = category2.LIZLLL()) != null) {
                                                        for (Object obj : listLIZLLL2) {
                                                            C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
                                                            if (c2187041Abr != null && (concurrentHashMap5 = c2187041Abr.LIZIZ) != null) {
                                                                concurrentHashMap5.remove(obj);
                                                            }
                                                        }
                                                    }
                                                    C2187041Abr c2187041Abr2 = C2186741AbN.LIZJ;
                                                    if (c2187041Abr2 != null && (concurrentHashMap4 = c2187041Abr2.LIZIZ) != null) {
                                                        concurrentHashMap4.put(ol1(value2), next2);
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        Iterator<C2187141Ac1> it4 = value2.LJI().iterator();
                                        while (it4.hasNext()) {
                                            C2187141Ac1 next3 = it4.next();
                                            if (Intrinsics.areEqual(next3.LIZ, strReplace$default2)) {
                                                if (!Intrinsics.areEqual(profileNaviEditorState.getIgnoreHiddens(), ProfileManager.VERSION) || !C2186721AbL.LIZJ(next3.LIZLLL)) {
                                                    Iterator<InterfaceC2186311Aag> it5 = next3.LJFF.iterator();
                                                    while (it5.hasNext()) {
                                                        InterfaceC2186311Aag next4 = it5.next();
                                                        if (!Intrinsics.areEqual(profileNaviEditorState.getIgnoreHiddens(), ProfileManager.VERSION) || !C2186721AbL.LIZJ(next4.LIZ())) {
                                                            InterfaceC2187131Ac0 category4 = next4.getCategory();
                                                            if (category4 != null) {
                                                                key = category4.getKey();
                                                            } else {
                                                                key = null;
                                                            }
                                                            if (Intrinsics.areEqual(key, "dress") && (category = next4.getCategory()) != null && (listLIZLLL = category.LIZLLL()) != null) {
                                                                for (Object obj2 : listLIZLLL) {
                                                                    C2187041Abr c2187041Abr3 = C2186741AbN.LIZJ;
                                                                    if (c2187041Abr3 != null && (concurrentHashMap3 = c2187041Abr3.LIZIZ) != null) {
                                                                        concurrentHashMap3.remove(obj2);
                                                                    }
                                                                }
                                                            }
                                                            gm1(next4, false, true);
                                                        }
                                                    }
                                                    Iterator<C2186131AaO> it6 = next3.LJI.iterator();
                                                    while (it6.hasNext()) {
                                                        C2186131AaO next5 = it6.next();
                                                        hm1(next5);
                                                        cm1(next5.LIZJ.getKey());
                                                    }
                                                    Iterator<C2187081Abv> it7 = next3.LJII.iterator();
                                                    Intrinsics.checkNotNullExpressionValue(it7, "iterator(...)");
                                                    while (it7.hasNext()) {
                                                        C2187081Abv next6 = it7.next();
                                                        Intrinsics.checkNotNullExpressionValue(next6, "next(...)");
                                                        C2187081Abv c2187081Abv = next6;
                                                        em1(c2187081Abv);
                                                        il1(value2, c2187081Abv);
                                                    }
                                                    C2187041Abr c2187041Abr4 = C2186741AbN.LIZJ;
                                                    if (c2187041Abr4 != null && (concurrentHashMap2 = c2187041Abr4.LIZLLL) != null) {
                                                        concurrentHashMap2.put(next.getKey(), next3);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            setStateImmediate(AFLambdaS405S0000000_46.get$arr$(283));
        }
        ProfileNaviEditorState profileNaviEditorState2 = (ProfileNaviEditorState) getState();
        if (profileNaviEditorState2.getFontInspirationMap() != null) {
            HashMap<String, String> fontInspirationMap = profileNaviEditorState2.getFontInspirationMap();
            if (fontInspirationMap != null && (setEntrySet = fontInspirationMap.entrySet()) != null) {
                Iterator<T> it8 = setEntrySet.iterator();
                while (it8.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it8.next();
                    Object key4 = entry2.getKey();
                    Intrinsics.checkNotNullExpressionValue(key4, "<get-key>(...)");
                    String strReplace$default3 = StringsKt__StringsJVMKt.replace$default((String) key4, "\"", "", false, 4, (Object) null);
                    Object value3 = entry2.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "<get-value>(...)");
                    String strReplace$default4 = StringsKt__StringsJVMKt.replace$default((String) value3, "\"", "", false, 4, (Object) null);
                    Map<String, ? extends InterfaceC2187131Ac0> map2 = C2186741AbN.LJFF;
                    if (map2 != null) {
                        Iterator<Map.Entry<String, ? extends InterfaceC2187131Ac0>> it9 = map2.entrySet().iterator();
                        while (true) {
                            if (it9.hasNext()) {
                                Map.Entry<String, ? extends InterfaceC2187131Ac0> next7 = it9.next();
                                if (Intrinsics.areEqual(next7.getKey(), strReplace$default3)) {
                                    InterfaceC2187131Ac0 value4 = next7.getValue();
                                    Iterator<C2186131AaO> it10 = value4.LIZ().iterator();
                                    while (it10.hasNext()) {
                                        C2186131AaO next8 = it10.next();
                                        if (Intrinsics.areEqual(next8.LIZ, strReplace$default4)) {
                                            C2187041Abr c2187041Abr5 = C2186741AbN.LIZJ;
                                            if (c2187041Abr5 != null && (concurrentHashMap = c2187041Abr5.LIZJ) != null) {
                                                concurrentHashMap.put(ol1(value4), next8);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            setStateImmediate(AFLambdaS405S0000000_46.get$arr$(284));
        }
    }

    public final void Al1(boolean z) {
        setStateImmediate(new ALambdaS49S0010000_46(z, 30));
    }

    public final void Ol1(int i) {
        setStateImmediate(new ALambdaS57S0001000_46(i, 4));
    }

    public final void Ql1(int i) {
        setState(new ALambdaS57S0001000_46(i, 7));
    }

    public final void Rl1(int i) {
        setStateImmediate(new ALambdaS57S0001000_46(i, 8));
    }

    public final void Sl1(boolean z) {
        setState(new ALambdaS49S0010000_46(z, 33));
    }

    public final void Tl1(boolean z) {
        setState(new ALambdaS49S0010000_46(z, 34));
    }

    public final void Vl1(C2187001Abn c2187001Abn) {
        setStateImmediate(new ALambdaS930S0100000_46(c2187001Abn, 781));
    }

    public final void Wd0(boolean z) {
        setState(new ALambdaS49S0010000_46(true, 32));
    }

    public final void Wl1(boolean z) {
        setState(new ALambdaS49S0010000_46(z, 35));
    }

    public final void fl1(HashMap<String, String> itemMap) {
        Intrinsics.checkNotNullParameter(itemMap, "itemMap");
        setStateImmediate(new ALambdaS930S0100000_46(itemMap, (HashMap<String, String>) 766));
    }

    public final void gl1(HashMap<String, String> itemMap) {
        Intrinsics.checkNotNullParameter(itemMap, "itemMap");
        setStateImmediate(new ALambdaS930S0100000_46(itemMap, (HashMap<String, String>) 767));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Kl1(ProfileNaviEditorViewModel profileNaviEditorViewModel) {
        if (((ProfileNaviEditorState) profileNaviEditorViewModel.getState()).getCurSecondTabIndex() != 1) {
            profileNaviEditorViewModel.setState(new ALambdaS57S0001000_46(1, 6));
        }
    }

    public static String ol1(InterfaceC2187131Ac0 interfaceC2187131Ac0) {
        String groupId = interfaceC2187131Ac0.getGroupId();
        if (groupId != null && groupId.length() != 0) {
            String groupId2 = interfaceC2187131Ac0.getGroupId();
            Intrinsics.checkNotNull(groupId2);
            return groupId2;
        }
        return interfaceC2187131Ac0.getKey();
    }

    public static boolean zl1(Integer num) {
        if (num != null) {
            if (num.intValue() == 2 || num.intValue() == 6 || num.intValue() == 7) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Cl1(ProfileNaviUserConfigureModel navi) {
        Intrinsics.checkNotNullParameter(navi, "navi");
        C2186741AbN.LIZ.LIZJ(navi, new ALambdaS877S0100000_46(this, 1001));
    }

    public final void Ll1(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        setStateImmediate(new ALambdaS111S0110000_46(effect, true, 17));
    }

    public final void Xl1(boolean z) {
        if (z) {
            setStateImmediate(AFLambdaS405S0000000_46.get$arr$(305));
        } else {
            setStateImmediate(AFLambdaS405S0000000_46.get$arr$(306));
        }
    }

    public final void cm1(String str) {
        if (str == null) {
            return;
        }
        setStateImmediate(new ALambdaS96S1000000_46(str, 26));
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(307));
    }

    public final void hl1(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        ul1().LIZJ.put("action", effect);
        setStateImmediate(new ALambdaS68S0210000_46(this, effect, true, 13));
    }

    public static String wl1(Effect effect) {
        JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), effect.getSdkExtra()).getAsJsonObject();
        if (asJsonObject == null) {
            return "";
        }
        String asString = asJsonObject.getAsJsonObject("avatar").get("avatar_plugin_name").getAsString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(asString);
        sb.append(C2317381Fgb.LJ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Pl1(String curHighTab) {
        Intrinsics.checkNotNullParameter(curHighTab, "curHighTab");
        List<InterfaceC2186531Ab2> highTabList = ((ProfileNaviEditorState) getState()).getHighTabList();
        if (highTabList != null) {
            int size = highTabList.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(highTabList.get(i).getKey(), curHighTab)) {
                    setStateImmediate(new ALambdaS57S0001000_46(i, 5));
                }
            }
        }
    }

    public final void Zl1(int i) {
        C2187251AcC c2187251AcCLIZIZ;
        int i2;
        new ArrayList();
        this.o = i;
        C2186281Aad.LIZ("开始拍照");
        int i3 = -1;
        if (i == 5) {
            C20300714Os c20300714Os = this.d;
            if (c20300714Os != null) {
                i2 = c20300714Os.LIZ;
                i3 = c20300714Os.LIZIZ;
            } else {
                i2 = -1;
            }
            c2187251AcCLIZIZ = C2187151Ac2.LIZIZ(3, i2, i3);
        } else {
            c2187251AcCLIZIZ = C2187151Ac2.LIZIZ(1, -1, -1);
        }
        setStateImmediate(new ALambdaS930S0100000_46(c2187251AcCLIZIZ, 782));
    }

    public final void em1(C2187081Abv c2187081Abv) {
        InterfaceC2187131Ac0 interfaceC2187131Ac0;
        ConcurrentHashMap<String, C2187081Abv> concurrentHashMap;
        HashMap<String, InterfaceC2187131Ac0> map = C2186741AbN.LJ;
        if (map != null && (interfaceC2187131Ac0 = map.get(c2187081Abv.LIZ)) != null) {
            C2187081Abv c2187081AbvSl1 = sl1(interfaceC2187131Ac0);
            if (c2187081AbvSl1 != null) {
                c2187081AbvSl1.LIZIZ = c2187081Abv.LIZIZ;
                c2187081AbvSl1.LIZJ = c2187081Abv.LIZJ;
                c2187081AbvSl1.LIZLLL = c2187081Abv.LIZLLL;
                C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
                if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZ) != null) {
                    String groupId = interfaceC2187131Ac0.getGroupId();
                    if (groupId == null) {
                        groupId = interfaceC2187131Ac0.getKey();
                    }
                    concurrentHashMap.put(groupId, c2187081AbvSl1);
                }
            }
            cm1(c2187081Abv.LIZ);
        }
    }

    public final C2187221Ac9 nl1(String str) {
        List<InterfaceC2187131Ac0> list;
        Object next;
        if (str == null || (list = this.k.get(str)) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C2187221Ac9 c2187221Ac9LIZIZ = ((InterfaceC2187131Ac0) next).LIZIZ();
                if (c2187221Ac9LIZIZ != null && c2187221Ac9LIZIZ.LIZIZ != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC2187131Ac0 interfaceC2187131Ac0 = (InterfaceC2187131Ac0) next;
        if (interfaceC2187131Ac0 == null) {
            return null;
        }
        return interfaceC2187131Ac0.LIZIZ();
    }

    public final Effect ql1(EffectChannelResponse effectChannelResponse) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append(C2317381Fgb.LJ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" CATEGORY_XBUSINESS_KEY = ");
        sb2.append(strRelease);
        C2186281Aad.LIZ(StringBuilderCache.release(sb2));
        boolean z = C2317381Fgb.LIZ;
        return C2317381Fgb.LIZLLL(effectChannelResponse, "xbusiness", strRelease);
    }

    public final void pl1(final EffectChannelResponse effectChannelResponse) {
        final Effect effectQl1 = ql1(effectChannelResponse);
        if (effectQl1 == null) {
            return;
        }
        String strRelease = this.n;
        if (strRelease == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AvatarUIJson");
            sb.append(C2317381Fgb.LJ);
            strRelease = StringBuilderCache.release(sb);
        }
        boolean z = C2317381Fgb.LIZ;
        final Effect effectLIZLLL = C2317381Fgb.LIZLLL(effectChannelResponse, "xbusiness", strRelease);
        if (effectLIZLLL == null) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel$getCreationAndUIJson$downloadCreation$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Effect> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                boolean z2 = C2317381Fgb.LIZ;
                C2317381Fgb.LIZ(0, effectQl1, new ALambdaS636S0200000_16((ObservableEmitter) it, (ObservableEmitter<Effect>) this, (ProfileNaviEditorViewModel) 2));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel$getCreationAndUIJson$downloadUIJson$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Effect> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                boolean z2 = C2317381Fgb.LIZ;
                Effect effect = effectLIZLLL;
                final Ref.ObjectRef<Boolean> objectRef2 = objectRef;
                final ProfileNaviEditorViewModel profileNaviEditorViewModel = this;
                C2317381Fgb.LIZ(0, effect, new Function3<Boolean, Boolean, Effect, Unit>() { // from class: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel$getCreationAndUIJson$downloadUIJson$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2, Effect effect2) {
                        boolean zBooleanValue = bool.booleanValue();
                        boolean zBooleanValue2 = bool2.booleanValue();
                        Effect effect3 = effect2;
                        objectRef2.element = (T) Boolean.valueOf(zBooleanValue);
                        if (!zBooleanValue2 && effect3 != null) {
                            C2186281Aad.LIZ("完成下载AvatarUIJson from EP");
                            it.onNext(effect3);
                        } else {
                            C2186281Aad.LIZ("download AvatarUIJson from EP fail");
                            Function2<? super Integer, ? super String, Unit> function2 = profileNaviEditorViewModel.j;
                            if (function2 != null) {
                                function2.invoke(2, "download AvatarUIJson from EP fail");
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
        Disposable disposableSubscribe = Observable.zip(observableCreate, observableCreate2, new C2187261AcD(new Function2<Effect, Effect, Unit>() { // from class: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel$getCreationAndUIJson$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(1:4)(2:6|(1:11)(1:10))|5|(2:277|12)|(3:14|36|(1:38))(4:28|(3:30|(1:32)|33)|34|35)|39|(1:250)(12:43|270|44|275|45|(1:47)(1:48)|274|51|(4:54|(1:287)(3:284|58|288)|285|52)|268|59|(28:61|(4:64|(4:289|66|(4:69|(3:294|71|297)(1:296)|295|67)|293)(1:292)|291|62)|290|72|(6:75|(1:77)|78|(2:81|79)|299|73)|298|3b3|85|(4:88|(1:305)(3:301|90|(3:303|92|307)(3:302|93|306))|304|86)|300|94|(4:97|(4:309|99|(4:102|(3:313|104|(3:314|106|318)(1:317))(1:316)|315|100)|312)(1:311)|310|95)|308|107|(3:109|(12:112|(1:114)|264|115|(1:117)(1:118)|266|119|281|120|(3:122|(4:125|(3:323|127|(1:330)(5:325|131|(2:132|(2:134|(1:334)(1:335))(2:333|139))|136|(3:326|138|332)(1:331)))(1:328)|327|123)|321)(2:140|322)|147|110)|319)|148|(6:150|(4:153|(3:337|155|340)(1:339)|338|151)|336|156|(5:159|(4:162|(3:343|164|346)(1:345)|344|160)|342|165|157)|341)|166|(7:169|(4:172|(1:358)(3:353|180|359)|354|170)|349|181|(2:184|182)|348|167)|347|185|(1:187)(2:207|(1:209))|188|(3:192|(4:195|(4:361|197|(4:200|(1:371)(3:367|206|372)|368|198)|364)(1:363)|362|193)|360)|210|262|211|(7:213|(4:216|(3:374|218|377)(1:376)|375|214)|373|219|(1:221)(1:227)|(6:228|(2:231|229)|379|232|(4:234|(4:237|(1:386)(3:383|241|387)|384|235)|381|242)|380)(3:224|(1:226)|378)|251)(1:245)))|252|260|253|256|34|35) */
            /* JADX WARN: Code restructure failed: missing block: B:254:0x0860, code lost:
            
                r5 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:255:0x0861, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.s.a.u.aw.vie5.pro39", "pabgm", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
             */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.effectmanager.effect.model.Effect r25, com.ss.android.ugc.effectmanager.effect.model.Effect r26) {
                /*
                    Method dump skipped, instructions count: 2174
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel$getCreationAndUIJson$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        })).subscribe(new AConsumerS133S0100000_46((Function1) AFLambdaS405S0000000_46.get$arr$(280), 123), new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(590), 123));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        disposeOnClear(disposableSubscribe);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        if (r2 != null) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C2187081Abv sl1(X.InterfaceC2187131Ac0 r7) {
        /*
            r6 = this;
            java.lang.String r0 = "category"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r1 = r7.getGroupId()
            if (r1 != 0) goto Lf
            java.lang.String r1 = r7.getKey()
        Lf:
            X.1Abr r0 = X.C2186741AbN.LIZJ
            r4 = 0
            if (r0 == 0) goto L20
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.1Abv> r0 = r0.LIZ
            if (r0 == 0) goto L20
            java.lang.Object r5 = r0.get(r1)
            X.1Abv r5 = (X.C2187081Abv) r5
            if (r5 != 0) goto L79
        L20:
            X.1Ac9 r2 = r7.LIZIZ()
            r3 = 1
            if (r2 != 0) goto L5b
            java.lang.String r1 = r7.getGroupId()
            if (r1 == 0) goto L58
            java.util.HashMap<java.lang.String, java.util.List<X.1Ac0>> r0 = r6.k
            java.lang.Object r0 = r0.get(r1)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L58
            java.util.Iterator r2 = r0.iterator()
        L3b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L59
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.1Ac0 r0 = (X.InterfaceC2187131Ac0) r0
            X.1Ac9 r0 = r0.LIZIZ()
            if (r0 == 0) goto L3b
        L4e:
            X.1Ac0 r1 = (X.InterfaceC2187131Ac0) r1
            if (r1 == 0) goto L58
            X.1Ac9 r2 = r1.LIZIZ()
            if (r2 != 0) goto L5b
        L58:
            return r4
        L59:
            r1 = r4
            goto L4e
        L5b:
            X.1Abv r5 = new X.1Abv
            java.lang.String r1 = r7.getKey()
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.LIZIZ
            if (r0 != 0) goto L66
            r3 = 0
        L66:
            r0 = 14
            r5.<init>(r1, r4, r3, r0)
            java.util.ArrayList<X.1Ac7> r0 = r2.LIZ
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            X.1Ac7 r0 = (X.C2187201Ac7) r0
            X.1Ac6 r0 = r0.LIZ()
            r5.LIZIZ = r0
        L79:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel.sl1(X.1Ac0):X.1Abv");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.1Ac3, com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = "creationType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6.reset()
            r6.c = r7
            boolean r0 = X.C2317381Fgb.LIZ
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            X.C2317381Fgb.LJ(r0)
            com.bef.effectsdk.message.MessageCenter.removeAllListener()
            com.bef.effectsdk.message.MessageCenter.setListener(r6)
            com.bytedance.jedi.arch.State r1 = r6.getState()
            com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState r1 = (com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState) r1
            java.lang.String r0 = r1.getHeadStickerPath()
            if (r0 == 0) goto L39
            int r0 = r0.length()
            if (r0 == 0) goto L39
            java.util.List r0 = r1.getTabList()
            if (r0 == 0) goto L39
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L60
        L39:
            java.lang.String r0 = "开始拉取loki资源"
            X.C2186281Aad.LIZ(r0)
            long r0 = java.lang.System.currentTimeMillis()
            X.C2186701AbJ.LIZJ = r0
            X.1AcT r0 = X.C2187341AcL.LIZIZ
            java.lang.String r5 = X.C2317381Fgb.LIZIZ
            X.1Ac3 r4 = new X.1Ac3
            r4.<init>()
            java.lang.String r0 = "panne"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.jvm.internal.Ref$BooleanRef r3 = new kotlin.jvm.internal.Ref$BooleanRef
            r3.<init>()
            boolean r0 = X.C2187341AcL.LIZ(r5)
            if (r0 == 0) goto L63
            X.C2187341AcL.LJI(r5, r4)
        L60:
            X.C2186471Aaw.LIZIZ = r6
            return
        L63:
            android.util.LruCache<java.lang.String, java.lang.Object> r0 = X.C2187341AcL.LJFF
            java.lang.Object r0 = r0.get(r5)
            if (r0 == 0) goto L72
            r4.onSuccess(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L85
        L72:
            X.18SC r2 = new X.18SC
            java.lang.Class<com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse> r1 = com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse.class
            X.1Ac5 r0 = new X.1Ac5
            r0.<init>()
            r2.<init>(r5, r1, r0)
            java.util.concurrent.Executor r0 = X.C2187341AcL.LJI
            if (r0 == 0) goto L85
            r0.execute(r2)
        L85:
            boolean r0 = r3.element
            if (r0 != 0) goto L60
            r0 = 0
            X.C2187341AcL.LJI(r5, r0)
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel.init(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0021 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dm1(X.C2187141Ac1 r10) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel.dm1(X.1Ac1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hm1(C2186131AaO c2186131AaO) {
        InterfaceC2186311Aag interfaceC2186311AagLIZIZ;
        String key;
        ConcurrentHashMap<String, C2187141Ac1> concurrentHashMap;
        ConcurrentHashMap<String, C2187141Ac1> concurrentHashMap2;
        C2186131AaO c2186131AaOLJFF;
        InterfaceC2187131Ac0 interfaceC2187131Ac0 = c2186131AaO.LIZJ;
        String categoryKey = ol1(interfaceC2187131Ac0);
        C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
        if (c2187041Abr != null && (c2186131AaOLJFF = c2187041Abr.LJFF(categoryKey)) != null && Intrinsics.areEqual(c2186131AaOLJFF.LIZ, c2186131AaO.LIZ)) {
            if (c2186131AaO.LIZJ.LIZJ()) {
                C2187041Abr c2187041Abr2 = C2186741AbN.LIZJ;
                if (c2187041Abr2 != null) {
                    Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
                    if (c2187041Abr2.LIZJ.containsKey(categoryKey)) {
                        c2187041Abr2.LIZJ.remove(categoryKey);
                    }
                }
                setStateImmediate(new ALambdaS930S0100000_46(c2186131AaOLJFF, 789));
                return;
            }
            return;
        }
        String key2 = interfaceC2187131Ac0.getKey();
        String groupId = interfaceC2187131Ac0.getGroupId();
        ArrayList arrayList = new ArrayList();
        if (groupId == null) {
            groupId = key2;
        }
        C2187041Abr c2187041Abr3 = C2186741AbN.LIZJ;
        if (c2187041Abr3 != null && (concurrentHashMap2 = c2187041Abr3.LIZLLL) != null) {
            for (Map.Entry<String, C2187141Ac1> entry : concurrentHashMap2.entrySet()) {
                String key3 = entry.getKey();
                C2187141Ac1 value = entry.getValue();
                if (!value.LIZJ.LJFF().contains(key2)) {
                    Iterator it = CollectionsKt___CollectionsKt.plus((Collection) value.LJI, (Iterable) value.LJFF).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        InterfaceC2187131Ac0 category = ((InterfaceC2186101AaL) it.next()).getCategory();
                        if (category != null && (((ProfileNaviEditorState) getState()).getEnterFrom() == 1 || !value.LIZJ.LJII().contains(key2))) {
                            if (Intrinsics.areEqual(groupId, ol1(category))) {
                                arrayList.add(key3);
                                break;
                            }
                        }
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            C2187041Abr c2187041Abr4 = C2186741AbN.LIZJ;
            if (c2187041Abr4 != null && (concurrentHashMap = c2187041Abr4.LIZLLL) != null) {
                concurrentHashMap.remove(str);
            }
            cm1(str);
        }
        C2187041Abr c2187041Abr5 = C2186741AbN.LIZJ;
        if (c2187041Abr5 != null && (interfaceC2186311AagLIZIZ = c2187041Abr5.LIZIZ(categoryKey)) != null) {
            c2187041Abr5.LJI(categoryKey);
            setStateImmediate(new ALambdaS930S0100000_46(interfaceC2186311AagLIZIZ, 790));
            InterfaceC2187131Ac0 category2 = interfaceC2186311AagLIZIZ.getCategory();
            if (category2 != null) {
                key = category2.getKey();
            } else {
                key = null;
            }
            cm1(key);
        }
        C2187041Abr c2187041Abr6 = C2186741AbN.LIZJ;
        if (c2187041Abr6 != null) {
            Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
            c2187041Abr6.LIZJ.put(categoryKey, c2186131AaO);
        }
        setStateImmediate(new ALambdaS930S0100000_46(c2186131AaO, 791));
    }

    public static final void Hl1(Ref.IntRef intRef, Function0<Unit> function0) {
        int i = intRef.element - 1;
        intRef.element = i;
        if (i == 0 && function0 != null) {
            function0.invoke();
        }
    }

    public static Effect vl1(EffectChannelResponse effectChannelResponse, String str) {
        boolean z = C2317381Fgb.LIZ;
        return C2317381Fgb.LIZLLL(effectChannelResponse, "xplugin", str);
    }

    public final void ll1(int i, String str) {
        if (i != 4) {
            switch (i) {
                case 3002232:
                case 3002233:
                    break;
                default:
                    C685560Qo3.LIZ();
                    break;
            }
            return;
        }
        C685560Qo3.LIZIZ(str);
    }

    public final void Bl1(final int i, final String str) {
        String str2;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (StringsKt__StringsKt.contains$default((CharSequence) this.c, (CharSequence) "AvatarCoShooting", false, 2, (Object) null)) {
            str2 = "p_coshooting_lod";
        } else {
            str2 = "p_creative_lod";
        }
        final int iLIZ = C21687819nV.LIZ(0, applicationContext, str2);
        setStateImmediate(new Function1<ProfileNaviEditorState, ProfileNaviEditorState>() { // from class: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel$msgPrePlugin$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ProfileNaviEditorState invoke(ProfileNaviEditorState profileNaviEditorState) {
                ProfileNaviEditorState setStateImmediate = profileNaviEditorState;
                Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
                String path = str;
                int i2 = iLIZ;
                int i3 = i;
                Intrinsics.checkNotNullParameter(path, "path");
                C2187251AcC c2187251AcCLIZJ = C2187151Ac2.LIZJ(i3, i2, 66668, path);
                List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
                List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
                int i4 = setStateImmediate.curSecondTabIndex;
                int i5 = setStateImmediate.curHighTabIndex;
                List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
                String str3 = setStateImmediate.headStickerPath;
                String str4 = setStateImmediate.pluginPath;
                List<C18ED> list4 = setStateImmediate.prePluginPaths;
                String str5 = setStateImmediate.avatarPictureKey;
                String str6 = setStateImmediate.bodyPictureKey;
                setStateImmediate.getClass();
                return setStateImmediate.copy(list, list2, i4, i5, list3, c2187251AcCLIZJ, str3, str4, list4, str5, str6, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2187281AcF
    public final void S40(List<C2187251AcC> messages, boolean z) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Iterator it = ((ArrayList) messages).iterator();
        while (it.hasNext()) {
            setStateImmediate(new ALambdaS930S0100000_46((C2187251AcC) it.next(), 779));
            if (!((ProfileNaviEditorState) getState()).getNaviDoneLoading() && z) {
                setStateImmediate(AFLambdaS405S0000000_46.get$arr$(296));
            }
        }
    }

    public final void el1(Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (z) {
            ul1().LIZJ.remove("bg");
        } else {
            ul1().LIZJ.put("bg", effect);
        }
        setStateImmediate(new ALambdaS68S0210000_46(this, effect, z, 12));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean yl1(InterfaceC2187131Ac0 interfaceC2187131Ac0, String str) {
        List<String> listLJFF = interfaceC2187131Ac0.LJFF();
        List<String> listLJII = interfaceC2187131Ac0.LJII();
        if (listLJFF.contains(str)) {
            return true;
        }
        if (((ProfileNaviEditorState) getState()).getEnterFrom() != 1 && listLJII.contains(str)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.util.List] */
    public final void Dl1(Integer num, List configs) {
        Intrinsics.checkNotNullParameter(configs, "configs");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        List<ProfileNaviUserConfigureModel> list = ul1().LIZ;
        if ((!list.isEmpty()) && !Intrinsics.areEqual(list, configs)) {
            objectRef.element = ul1().LIZIZ();
            objectRef2.element = ul1().LIZJ();
        }
        C2187021Abp c2187021AbpUl1 = ul1();
        c2187021AbpUl1.getClass();
        c2187021AbpUl1.LIZ = configs;
        if (this.a) {
            Fl1(num, new ALambdaS163S0400000_46(objectRef, (Ref.ObjectRef<List<C1921640zzr>>) objectRef2, (Ref.ObjectRef<List<List<String>>>) this, (ProfileNaviEditorViewModel) num, (Integer) 22));
        }
    }

    public final void Gl1(Integer num, List<? extends List<String>> list) {
        if (num != null) {
            ArrayList arrayList = (ArrayList) list;
            if (num.intValue() < arrayList.size()) {
                Iterator it = ((Iterable) arrayList.get(num.intValue())).iterator();
                while (it.hasNext()) {
                    setStateImmediate(new ALambdaS170S1100000_46((String) it.next(), num, 31));
                }
                return;
            }
        }
        int i = 0;
        for (List<String> list2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                setStateImmediate(new ALambdaS20S1001000_46((String) it2.next(), i, 2));
            }
            i = i2;
        }
    }

    public final void Ul1(int i, InterfaceC2186311Aag effect) {
        InterfaceC2187281AcF interfaceC2187281AcF;
        if (C2186471Aaw.LIZIZ == null) {
            Intrinsics.checkNotNullParameter(this, "h");
            C2186471Aaw.LIZIZ = this;
        }
        Intrinsics.checkNotNullParameter(effect, "effect");
        LinkedList<C2187211Ac8> linkedList = C2186471Aaw.LIZ;
        linkedList.addFirst(new C2187211Ac8(i, effect));
        if ((!linkedList.isEmpty()) && (interfaceC2187281AcF = C2186471Aaw.LIZIZ) != null) {
            ArrayList arrayList = new ArrayList();
            C2187211Ac8 first = linkedList.getFirst();
            Intrinsics.checkNotNullExpressionValue(first, "getFirst(...)");
            C2187211Ac8 c2187211Ac8 = first;
            arrayList.add(C2187151Ac2.LIZLLL(c2187211Ac8.LIZIZ, c2187211Ac8.LIZ.LIZ(), true));
            interfaceC2187281AcF.S40(arrayList, true ^ linkedList.isEmpty());
        }
    }

    public final void im1(InterfaceC2187131Ac0 interfaceC2187131Ac0, C2187081Abv c2187081Abv) {
        InterfaceC2187131Ac0 interfaceC2187131Ac02;
        ConcurrentHashMap<String, C2187081Abv> concurrentHashMap;
        for (String str : interfaceC2187131Ac0.LJ()) {
            HashMap<String, InterfaceC2187131Ac0> map = C2186741AbN.LJ;
            if (map != null && (interfaceC2187131Ac02 = map.get(str)) != null) {
                String groupId = interfaceC2187131Ac02.getGroupId();
                if (groupId == null) {
                    groupId = interfaceC2187131Ac02.getKey();
                }
                C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
                if (c2187041Abr != null && (concurrentHashMap = c2187041Abr.LIZ) != null) {
                    String key = interfaceC2187131Ac02.getKey();
                    if (key == null) {
                        key = c2187081Abv.LIZ;
                    } else {
                        c2187081Abv.getClass();
                    }
                    concurrentHashMap.put(groupId, new C2187081Abv(key, c2187081Abv.LIZIZ, c2187081Abv.LIZJ, c2187081Abv.LIZLLL, c2187081Abv.LJ));
                }
            }
            cm1(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void xl1(int i, InterfaceC2186311Aag interfaceC2186311Aag) {
        ProfileNaviTab profileNaviTab;
        String key;
        ProfileNaviEditorState profileNaviEditorState = (ProfileNaviEditorState) getState();
        List<ProfileNaviTab> tabList = profileNaviEditorState.getTabList();
        if (tabList != null && (profileNaviTab = tabList.get(i)) != null && (key = profileNaviTab.getKey()) != null) {
            if (Intrinsics.areEqual(key, "emotion")) {
                setStateImmediate(AFLambdaS405S0000000_46.get$arr$(281));
                bm1();
                if (interfaceC2186311Aag != null) {
                    setStateImmediate(new ALambdaS930S0100000_46(interfaceC2186311Aag, 773));
                    return;
                }
                return;
            }
            if (profileNaviEditorState.isEmotionTab()) {
                setStateImmediate(AFLambdaS405S0000000_46.get$arr$(282));
                if (interfaceC2186311Aag != null) {
                    setStateImmediate(new ALambdaS930S0100000_46(interfaceC2186311Aag, 774));
                }
            }
            bm1();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c8, code lost:
    
        if (r4 < X.C2187341AcL.LIZ) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String tl1(int r12, long r13) {
        /*
            java.lang.String r0 = "clonex_kv_store"
            com.bytedance.keva.Keva r5 = com.bytedance.keva.Keva.getRepo(r0)
            r4 = 3
            r2 = 1
            java.lang.String r3 = ""
            if (r12 == 0) goto L5e
            if (r12 == r2) goto L49
            r0 = 2
            if (r12 == r0) goto L34
            if (r12 == r4) goto L1f
            r6 = r3
        L14:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            int r0 = r6.length()
            r8 = 0
            if (r0 != 0) goto L73
            return r3
        L1f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "place_holder_publish_with_emotion_"
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r6 = r5.getString(r0, r3)
            goto L14
        L34:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "place_holder_publish_"
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r6 = r5.getString(r0, r3)
            goto L14
        L49:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "place_holder_editor_with_emotion_"
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r6 = r5.getString(r0, r3)
            goto L14
        L5e:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "place_holder_editor_"
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r6 = r5.getString(r0, r3)
            goto L14
        L73:
            if (r12 == r2) goto L88
            if (r12 == r4) goto L88
        L77:
            java.io.File r1 = new java.io.File
            java.net.URI r0 = new java.net.URI
            r0.<init>(r6)
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 != 0) goto Lcb
            return r3
        L88:
            java.lang.String r0 = "/"
            java.lang.String[] r7 = new java.lang.String[]{r0}
            r10 = 6
            r11 = 0
            r9 = r8
            java.util.List r0 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)
            java.lang.Object r9 = kotlin.collections.CollectionsKt.last(r0)
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            java.lang.String r0 = "."
            java.lang.String[] r10 = new java.lang.String[]{r0}
            r13 = 6
            r14 = 0
            r11 = r8
            r12 = r8
            java.util.List r0 = kotlin.text.StringsKt.split$default(r9, r10, r11, r12, r13, r14)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r0)
            if (r0 == 0) goto Lcc
            long r0 = r0.longValue()
            long r4 = java.lang.System.currentTimeMillis()
            long r4 = r4 - r0
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lcc
            long r1 = X.C2187341AcL.LIZ
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto Lcc
            goto L77
        Lcb:
            return r6
        Lcc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel.tl1(int, long):java.lang.String");
    }

    public final boolean cl1(EffectChannelResponse effectChannelResponse, List<? extends Effect> userEffects) {
        Effect effectQl1;
        Intrinsics.checkNotNullParameter(userEffects, "userEffects");
        if (effectChannelResponse == null || (effectQl1 = ql1(effectChannelResponse)) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(effectQl1);
        Effect effectVl1 = vl1(effectChannelResponse, wl1(effectQl1));
        if (effectVl1 == null) {
            return false;
        }
        arrayList.add(effectVl1);
        if (this.i) {
            for (String str : C502940JhB.LIZ) {
                IGeckoLoader iGeckoLoader = ProfileNaviService.LJIIL;
                if (iGeckoLoader != null && !iGeckoLoader.checkChannel(str)) {
                    return false;
                }
            }
        } else {
            Effect effectVl12 = vl1(effectChannelResponse, "AvatarCharacter0");
            if (effectVl12 == null) {
                return false;
            }
            arrayList.add(effectVl12);
            Effect effectVl13 = vl1(effectChannelResponse, "AvatarDefaultDress0");
            if (effectVl13 == null) {
                return false;
            }
            arrayList.add(effectVl13);
        }
        arrayList.addAll(userEffects);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) it.next();
            boolean z = C2317381Fgb.LIZ;
            Context context = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(effect, "effect");
            if (!C2317381Fgb.LIZJ(context).isEffectDownloaded(effect)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void il1(InterfaceC2187131Ac0 category, C2187081Abv selectedColor) {
        ConcurrentHashMap<String, C2187141Ac1> concurrentHashMap;
        ConcurrentHashMap<String, C2187141Ac1> concurrentHashMap2;
        InterfaceC2187131Ac0 interfaceC2187131Ac0;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(selectedColor, "selectedColor");
        ArrayList arrayList = new ArrayList();
        arrayList.add(category.getKey());
        Iterator<T> it = category.LJ().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        ArrayList arrayList2 = new ArrayList();
        String key = category.getKey();
        C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
        if (c2187041Abr != null && (concurrentHashMap2 = c2187041Abr.LIZLLL) != null) {
            for (Map.Entry<String, C2187141Ac1> entry : concurrentHashMap2.entrySet()) {
                String key2 = entry.getKey();
                C2187141Ac1 value = entry.getValue();
                Iterator<C2187081Abv> it2 = value.LJII.iterator();
                while (it2.hasNext()) {
                    String str = it2.next().LIZ;
                    HashMap<String, InterfaceC2187131Ac0> map = C2186741AbN.LJ;
                    if (map != null && (interfaceC2187131Ac0 = map.get(str)) != null && !value.LIZJ.LJFF().contains(key) && (((ProfileNaviEditorState) getState()).getEnterFrom() == 1 || !value.LIZJ.LJII().contains(key) || !Intrinsics.areEqual(key, "skin_tone"))) {
                        if (arrayList.contains(interfaceC2187131Ac0.getKey())) {
                            arrayList2.add(key2);
                        }
                    }
                }
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            C2187041Abr c2187041Abr2 = C2186741AbN.LIZJ;
            if (c2187041Abr2 != null && (concurrentHashMap = c2187041Abr2.LIZLLL) != null) {
                concurrentHashMap.remove(str2);
            }
            cm1(str2);
        }
        im1(category, selectedColor);
        setStateImmediate(new ALambdaS930S0100000_46(selectedColor, CameraPositionConfigMaxFrameSize.DEFAULT));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Fl1(java.lang.Integer r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel.Fl1(java.lang.Integer, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void fm1(InterfaceC2186101AaL selectable, boolean z) {
        ConcurrentHashMap<String, C2187141Ac1> concurrentHashMap;
        InterfaceC2187131Ac0 interfaceC2187131Ac0;
        C2187221Ac9 c2187221Ac9LIZIZ;
        ArrayList<C2187201Ac7> arrayList;
        C2187201Ac7 c2187201Ac7;
        InterfaceC2187131Ac0 interfaceC2187131Ac02;
        C2186131AaO c2186131AaO;
        Intrinsics.checkNotNullParameter(selectable, "selectable");
        boolean z2 = false;
        if (selectable instanceof InterfaceC2186311Aag) {
            gm1((InterfaceC2186311Aag) selectable, z, false);
            return;
        }
        if (selectable instanceof C2186131AaO) {
            hm1((C2186131AaO) selectable);
            return;
        }
        if (!(selectable instanceof C2187141Ac1)) {
            return;
        }
        C2187141Ac1 c2187141Ac1 = (C2187141Ac1) selectable;
        String key = c2187141Ac1.LIZJ.getKey();
        C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
        if (c2187041Abr != null) {
            concurrentHashMap = c2187041Abr.LIZLLL;
        } else {
            concurrentHashMap = null;
        }
        if (z && !c2187141Ac1.LIZJ.LIZJ()) {
            return;
        }
        if (c2187141Ac1.LIZJ.getType() == ProfileNaviCategoryType.COLLECTION) {
            this.f = true;
            setStateImmediate(new ALambdaS930S0100000_46(selectable, 787));
        }
        this.p = c2187141Ac1.LJFF.size();
        Iterator<InterfaceC2186311Aag> it = c2187141Ac1.LJFF.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC2186311Aag next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            InterfaceC2186311Aag interfaceC2186311Aag = next;
            InterfaceC2187131Ac0 category = interfaceC2186311Aag.getCategory();
            if (category != null && !yl1(c2187141Ac1.LIZJ, category.getKey())) {
                gm1(interfaceC2186311Aag, z, !z);
            }
        }
        Iterator<C2186131AaO> it2 = c2187141Ac1.LJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            C2186131AaO next2 = it2.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            C2186131AaO c2186131AaO2 = next2;
            if (!yl1(c2187141Ac1.LIZJ, c2186131AaO2.LIZJ.getKey())) {
                if (z) {
                    c2186131AaO = (C2186131AaO) CollectionsKt___CollectionsKt.first((List) c2186131AaO2.LIZJ.LIZ());
                } else {
                    c2186131AaO = c2186131AaO2;
                }
                hm1(c2186131AaO);
                cm1(c2186131AaO2.LIZJ.getKey());
            }
        }
        Iterator<C2187081Abv> it3 = c2187141Ac1.LJII.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        while (it3.hasNext()) {
            C2187081Abv next3 = it3.next();
            Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
            C2187081Abv c2187081Abv = next3;
            String str = c2187081Abv.LIZ;
            if (str != null) {
                InterfaceC2187131Ac0 interfaceC2187131Ac03 = c2187141Ac1.LIZJ;
                List<String> listLJFF = interfaceC2187131Ac03.LJFF();
                List<String> listLJII = interfaceC2187131Ac03.LJII();
                if (!listLJFF.contains(str) && (((ProfileNaviEditorState) getState()).getEnterFrom() == 1 || !listLJII.contains(str) || !Intrinsics.areEqual(str, "skin_tone"))) {
                    if (z) {
                        HashMap<String, InterfaceC2187131Ac0> map = C2186741AbN.LJ;
                        if (map != null && (interfaceC2187131Ac0 = map.get(c2187081Abv.LIZ)) != null && (c2187221Ac9LIZIZ = interfaceC2187131Ac0.LIZIZ()) != null && (arrayList = c2187221Ac9LIZIZ.LIZ) != null && (c2187201Ac7 = (C2187201Ac7) CollectionsKt___CollectionsKt.first((List) arrayList)) != null) {
                            C2187081Abv c2187081Abv2 = new C2187081Abv(str, c2187201Ac7.LIZ(), z2, 28);
                            em1(c2187081Abv2);
                            il1(interfaceC2187131Ac0, c2187081Abv2);
                        }
                    } else {
                        em1(c2187081Abv);
                        HashMap<String, InterfaceC2187131Ac0> map2 = C2186741AbN.LJ;
                        if (map2 != null && (interfaceC2187131Ac02 = map2.get(c2187081Abv.LIZ)) != null) {
                            il1(interfaceC2187131Ac02, c2187081Abv);
                        }
                    }
                }
            }
        }
        if (z) {
            if (concurrentHashMap != null) {
                concurrentHashMap.remove(key);
            }
        } else if (concurrentHashMap != null) {
            concurrentHashMap.put(key, selectable);
        }
        if (!Intrinsics.areEqual(key, "dress")) {
            this.g = c2187141Ac1;
        } else {
            this.h = c2187141Ac1;
        }
    }

    public final void Il1(List list, final boolean z, Integer num) {
        if (num != null && num.intValue() < list.size()) {
            Iterator it = ((Iterable) list.get(num.intValue())).iterator();
            while (it.hasNext()) {
                setStateImmediate(new ALambdaS24S1110000_46((String) it.next(), z, num, 1));
            }
            return;
        }
        final int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            for (final String str : (List) obj) {
                setStateImmediate(new Function1<ProfileNaviEditorState, ProfileNaviEditorState>() { // from class: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel$renderUsersInspirations$2$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ ProfileNaviEditorState invoke(ProfileNaviEditorState profileNaviEditorState) {
                        ProfileNaviEditorState setStateImmediate = profileNaviEditorState;
                        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
                        C2187251AcC c2187251AcCLJFF = C2187151Ac2.LJFF(i, str, z);
                        List<? extends ProfileNaviTab> list2 = setStateImmediate.tabList;
                        List<? extends InterfaceC2186531Ab2> list3 = setStateImmediate.highTabList;
                        int i3 = setStateImmediate.curSecondTabIndex;
                        int i4 = setStateImmediate.curHighTabIndex;
                        List<? extends InterfaceC2187131Ac0> list4 = setStateImmediate.parentCategoryList;
                        String str2 = setStateImmediate.headStickerPath;
                        String str3 = setStateImmediate.pluginPath;
                        List<C18ED> list5 = setStateImmediate.prePluginPaths;
                        String str4 = setStateImmediate.avatarPictureKey;
                        String str5 = setStateImmediate.bodyPictureKey;
                        setStateImmediate.getClass();
                        return setStateImmediate.copy(list2, list3, i3, i4, list4, c2187251AcCLJFF, str2, str3, list5, str4, str5, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
                    }
                });
            }
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gm1(X.InterfaceC2186311Aag r9, boolean r10, boolean r11) {
        /*
            r8 = this;
            X.1Ac0 r7 = r9.getCategory()
            if (r7 != 0) goto L7
            return
        L7:
            java.lang.String r3 = ol1(r7)
            java.util.HashMap<java.lang.String, X.1Ac0> r1 = X.C2186741AbN.LJ
            r5 = 0
            r6 = 0
            if (r1 == 0) goto La6
            java.lang.String r0 = r7.getKey()
            java.lang.Object r2 = r1.get(r0)
            X.1Ac0 r2 = (X.InterfaceC2187131Ac0) r2
            if (r2 == 0) goto La6
            java.lang.String r0 = r2.getGroupId()
            if (r0 == 0) goto L99
            int r0 = r0.length()
            if (r0 == 0) goto L99
            X.1Abr r1 = X.C2186741AbN.LIZJ
            if (r1 == 0) goto La6
            java.lang.String r0 = r2.getGroupId()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.1Aag r2 = r1.LIZIZ(r0)
        L38:
            java.lang.String r4 = "emotion"
            if (r11 != 0) goto La8
            if (r2 == 0) goto L42
            java.lang.String r6 = r2.getKey()
        L42:
            java.lang.String r0 = r9.getKey()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto La8
            boolean r0 = r7.LIZJ()
            if (r0 == 0) goto L8c
            if (r10 == 0) goto L8c
            X.1Abr r0 = X.C2186741AbN.LIZJ
            if (r0 == 0) goto L5b
            r0.LJI(r3)
        L5b:
            kotlin.jvm.internal.ALambdaS930S0100000_46 r1 = new kotlin.jvm.internal.ALambdaS930S0100000_46
            r0 = 788(0x314, float:1.104E-42)
            r1.<init>(r2, r0)
            r8.setStateImmediate(r1)
            java.lang.String r2 = r9.getKey()
            java.lang.String r1 = r7.getKey()
            java.lang.String r0 = r7.getGroupId()
            r8.am1(r2, r1, r0, r10)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r0 == 0) goto L8d
            r0 = 311(0x137, float:4.36E-43)
            kotlin.jvm.internal.AFLambdaS405S0000000_46 r0 = kotlin.jvm.internal.AFLambdaS405S0000000_46.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS405S0000000_46 r0 = (kotlin.jvm.internal.AFLambdaS405S0000000_46) r0
            r8.setStateImmediate(r0)
        L85:
            java.lang.String r0 = r7.getKey()
            r8.cm1(r0)
        L8c:
            return
        L8d:
            r0 = 312(0x138, float:4.37E-43)
            kotlin.jvm.internal.AFLambdaS405S0000000_46 r0 = kotlin.jvm.internal.AFLambdaS405S0000000_46.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS405S0000000_46 r0 = (kotlin.jvm.internal.AFLambdaS405S0000000_46) r0
            r8.setStateImmediate(r0)
            goto L85
        L99:
            X.1Abr r1 = X.C2186741AbN.LIZJ
            if (r1 == 0) goto La6
            java.lang.String r0 = r2.getKey()
            X.1Aag r2 = r1.LIZIZ(r0)
            goto L38
        La6:
            r2 = r6
            goto L38
        La8:
            java.lang.String r2 = r9.getKey()
            java.lang.String r1 = r7.getKey()
            java.lang.String r0 = r7.getGroupId()
            r8.am1(r2, r1, r0, r5)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r0 == 0) goto Ldb
            r0 = 311(0x137, float:4.36E-43)
            kotlin.jvm.internal.AFLambdaS405S0000000_46 r0 = kotlin.jvm.internal.AFLambdaS405S0000000_46.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS405S0000000_46 r0 = (kotlin.jvm.internal.AFLambdaS405S0000000_46) r0
            r8.setStateImmediate(r0)
        Lc8:
            kotlin.jvm.internal.ALambdaS571S0200000_46 r3 = new kotlin.jvm.internal.ALambdaS571S0200000_46
            r0 = 103(0x67, float:1.44E-43)
            r3.<init>(r9, r8, r0)
            r2 = 0
            kotlin.jvm.internal.ALambdaS571S0200000_46 r1 = new kotlin.jvm.internal.ALambdaS571S0200000_46
            r0 = 104(0x68, float:1.46E-43)
            r1.<init>(r8, r9, r0)
            r8.jl1(r9, r3, r2, r1)
            return
        Ldb:
            r0 = 312(0x138, float:4.37E-43)
            kotlin.jvm.internal.AFLambdaS405S0000000_46 r0 = kotlin.jvm.internal.AFLambdaS405S0000000_46.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS405S0000000_46 r0 = (kotlin.jvm.internal.AFLambdaS405S0000000_46) r0
            r8.setStateImmediate(r0)
            goto Lc8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel.gm1(X.1Aag, boolean, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void jl1(InterfaceC2186311Aag interfaceC2186311Aag, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        ((ProfileNaviEditorState) getState()).setDownLoading(true);
        boolean z = C2317381Fgb.LIZ;
        C2317381Fgb.LIZ(0, interfaceC2186311Aag.LIZ(), new ALambdaS78S0500000_46(this, (ProfileNaviEditorViewModel) function02, (Function0<Unit>) interfaceC2186311Aag, (InterfaceC2186311Aag) function0, function03, (Function0<Unit>) 1));
    }

    @Override // com.bef.effectsdk.message.MessageCenter.Listener
    public final void onMessageReceived(final int i, final int i2, final int i3, final String str) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ProfileNaviEditorViewModel_onMessageReceived");
        transmitHandler.postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel.onMessageReceived.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Code restructure failed: missing block: B:401:0x0882, code lost:
            
                if (r2 != null) goto L511;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:149:0x037c  */
            /* JADX WARN: Removed duplicated region for block: B:360:0x07bc  */
            /* JADX WARN: Removed duplicated region for block: B:375:0x0807 A[PHI: r9
              0x0807: PHI (r9v2 X.1AaL) = (r9v5 X.1AaL), (r9v10 X.1AaL) binds: [B:374:0x0805, B:352:0x07a6] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:380:0x0819  */
            /* JADX WARN: Removed duplicated region for block: B:387:0x0833  */
            /* JADX WARN: Removed duplicated region for block: B:411:0x089d  */
            /* JADX WARN: Removed duplicated region for block: B:414:0x08a4  */
            /* JADX WARN: Removed duplicated region for block: B:503:0x0899 A[EDGE_INSN: B:503:0x0899->B:409:0x0899 BREAK  A[LOOP:15: B:385:0x082d->B:505:0x082d], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:529:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r5v1, types: [X.1Ac6] */
            /* JADX WARN: Type inference failed for: r5v19 */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r5v20 */
            /* JADX WARN: Type inference failed for: r5v21 */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 2245
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel.AnonymousClass1.run():void");
            }
        }, 0L);
    }

    public final void am1(String str, String str2, String str3, boolean z) {
        ConcurrentHashMap<String, C2187141Ac1> concurrentHashMap;
        ConcurrentHashMap<String, C2187141Ac1> concurrentHashMap2;
        ArrayList arrayList = new ArrayList();
        if (str3 == null) {
            str3 = str2;
        }
        C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
        if (c2187041Abr != null && (concurrentHashMap2 = c2187041Abr.LIZLLL) != null) {
            for (Map.Entry<String, C2187141Ac1> entry : concurrentHashMap2.entrySet()) {
                String key = entry.getKey();
                C2187141Ac1 value = entry.getValue();
                if (!value.LIZJ.LJFF().contains(str2)) {
                    Iterator it = CollectionsKt___CollectionsKt.plus((Collection) value.LJI, (Iterable) value.LJFF).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        InterfaceC2186101AaL interfaceC2186101AaL = (InterfaceC2186101AaL) it.next();
                        InterfaceC2187131Ac0 category = interfaceC2186101AaL.getCategory();
                        if (category != null) {
                            String strOl1 = ol1(category);
                            if (Intrinsics.areEqual(strOl1, "dress") && category.LIZLLL().contains(str2)) {
                                arrayList.add(key);
                                break;
                            } else if (Intrinsics.areEqual(str3, strOl1) && (!Intrinsics.areEqual(str, interfaceC2186101AaL.getKey()) || z)) {
                                break;
                            }
                        }
                    }
                    arrayList.add(key);
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str4 = (String) it2.next();
            C2187041Abr c2187041Abr2 = C2186741AbN.LIZJ;
            if (c2187041Abr2 != null && (concurrentHashMap = c2187041Abr2.LIZLLL) != null) {
                concurrentHashMap.remove(str4);
            }
            cm1(str4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onSaveAvatarEvent(String str, List<ProfileNaviFeatureDataModel> list, ProfileNaviOnboardingState onBoardingState, boolean z) {
        String effectId;
        Object obj;
        Object obj2;
        ConcurrentHashMap<String, C2187141Ac1> concurrentHashMap;
        boolean z2;
        String str2;
        Object obj3;
        C2187141Ac1 c2187141Ac1;
        boolean z3;
        String str3;
        Object obj4;
        C2187141Ac1 c2187141Ac12;
        C2187141Ac1 c2187141Ac13;
        String inspirationKey;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(onBoardingState, "onBoardingState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("emotion", str);
        }
        Iterator<ProfileNaviFeatureDataModel> it = list.iterator();
        while (true) {
            effectId = null;
            if (!it.hasNext()) {
                break;
            }
            ProfileNaviFeatureDataModel next = it.next();
            ProfileNaviFeatureInfoModel info = next.getInfo();
            if (info != null) {
                inspirationKey = info.getInspirationKey();
            } else {
                inspirationKey = null;
            }
            ProfileNaviFeatureInfoModel info2 = next.getInfo();
            if (info2 != null) {
                effectId = info2.getEffectId();
            }
            if (inspirationKey != null) {
                linkedHashMap.put(String.valueOf(next.getCategoryKey()), inspirationKey);
            } else if (effectId != null) {
                linkedHashMap.put(String.valueOf(next.getCategoryKey()), effectId);
            }
        }
        if (onBoardingState.getSelectedPosition() != -1) {
            linkedHashMap.put("initial_avatar_index", String.valueOf(onBoardingState.getSelectedPosition() + 1));
            C2187001Abn starterAvatarSelected = onBoardingState.getStarterAvatarSelected();
            if (starterAvatarSelected != null) {
                linkedHashMap.put("initial_avatar_id", starterAvatarSelected.LIZ);
            }
        }
        ProfileNaviEditorState profileNaviEditorState = (ProfileNaviEditorState) getState();
        String str4 = ProfileManager.VERSION;
        if (z) {
            linkedHashMap.put("change_avatar", GeckoXAdapter.INVALID_BUCKET_ID);
            linkedHashMap.put("change_emotion", GeckoXAdapter.INVALID_BUCKET_ID);
        } else {
            if (!profileNaviEditorState.getHasEdited()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("change_avatar", obj);
            if (!profileNaviEditorState.getHasEditedEmotion()) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("change_emotion", obj2);
        }
        C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
        if (c2187041Abr != null) {
            concurrentHashMap = c2187041Abr.LIZLLL;
        } else {
            concurrentHashMap = null;
        }
        String lastSelectedCollectionKey = profileNaviEditorState.getLastSelectedCollectionKey();
        boolean z4 = false;
        if (lastSelectedCollectionKey != null && lastSelectedCollectionKey.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            linkedHashMap.put("collection_status", "0");
        } else {
            String lastSelectedCollectionKey2 = profileNaviEditorState.getLastSelectedCollectionKey();
            Intrinsics.checkNotNull(lastSelectedCollectionKey2);
            linkedHashMap.put("collection", lastSelectedCollectionKey2);
            if (concurrentHashMap != null && (c2187141Ac1 = concurrentHashMap.get("collection")) != null) {
                str2 = c2187141Ac1.LIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str2, profileNaviEditorState.getLastSelectedCollectionKey())) {
                obj3 = "2";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            linkedHashMap.put("collection_status", obj3);
        }
        String lastSelectedHeadKey = profileNaviEditorState.getLastSelectedHeadKey();
        if (lastSelectedHeadKey != null && lastSelectedHeadKey.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            linkedHashMap.put("heads_status", "0");
        } else {
            String lastSelectedHeadKey2 = profileNaviEditorState.getLastSelectedHeadKey();
            Intrinsics.checkNotNull(lastSelectedHeadKey2);
            linkedHashMap.put("heads", lastSelectedHeadKey2);
            if (concurrentHashMap != null && (c2187141Ac12 = concurrentHashMap.get("heads")) != null) {
                str3 = c2187141Ac12.LIZ;
            } else {
                str3 = null;
            }
            if (!Intrinsics.areEqual(str3, profileNaviEditorState.getLastSelectedHeadKey())) {
                obj4 = "2";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            linkedHashMap.put("heads_status", obj4);
        }
        String lastSelectedMakeupKey = profileNaviEditorState.getLastSelectedMakeupKey();
        if (lastSelectedMakeupKey == null || lastSelectedMakeupKey.length() == 0) {
            z4 = true;
        }
        if (z4) {
            linkedHashMap.put("makeups_status", "0");
        } else {
            String lastSelectedMakeupKey2 = profileNaviEditorState.getLastSelectedMakeupKey();
            Intrinsics.checkNotNull(lastSelectedMakeupKey2);
            linkedHashMap.put("makeups", lastSelectedMakeupKey2);
            if (concurrentHashMap != null && (c2187141Ac13 = concurrentHashMap.get("makeups")) != null) {
                effectId = c2187141Ac13.LIZ;
            }
            if (!Intrinsics.areEqual(effectId, profileNaviEditorState.getLastSelectedMakeupKey())) {
                str4 = "2";
            }
            linkedHashMap.put("makeups_status", str4);
        }
        EventHelper.LJIIJ("save_avatar", linkedHashMap);
    }

    public final void jm1(final boolean z, final ProfileNaviUserConfigureModel profileNaviUserConfigureModel, Boolean bool, final ArrayList<ProfileNaviFeatureDataModel> effectList, final ProfileNaviOnboardingState onBoardingState, final Function1<? super Boolean, Unit> updateCallback) {
        String avatarId;
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(onBoardingState, "onBoardingState");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        if (profileNaviUserConfigureModel != null) {
            avatarId = profileNaviUserConfigureModel.getAvatarId();
        } else {
            avatarId = null;
        }
        final C2187041Abr c2187041Abr = C2186741AbN.LIZJ;
        if (c2187041Abr == null) {
            return;
        }
        C2187241AcB c2187241AcB = new C2187241AcB();
        String json = GsonProtectorUtils.toJson(new Gson(), new ProfileNaviFeatureModel(effectList));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        c2187241AcB.LIZ = json;
        if (avatarId != null) {
            c2187241AcB.LIZJ = avatarId;
        }
        String strLIZ = EventHelper.LIZ("enter_scene");
        if (strLIZ == null) {
            strLIZ = "";
        }
        c2187241AcB.LJFF = strLIZ;
        InterfaceC2186311Aag interfaceC2186311AagLIZJ = c2187041Abr.LIZJ();
        if (interfaceC2186311AagLIZJ != null) {
            String id = interfaceC2186311AagLIZJ.LIZ().getName();
            Intrinsics.checkNotNullParameter(id, "id");
            c2187241AcB.LIZIZ = id;
            String id2 = interfaceC2186311AagLIZJ.LIZ().getResourceId();
            Intrinsics.checkNotNullParameter(id2, "id");
            c2187241AcB.LIZLLL = id2;
        }
        if (bool != null) {
            c2187241AcB.LJ = Integer.valueOf(bool.booleanValue() ? 1 : 0);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("channel", C2317381Fgb.LJ);
        String str = C2317381Fgb.LIZIZ;
        int iHashCode = str.hashCode();
        if (iHashCode != 1556309257) {
            if (iHashCode != 1556312012) {
                if (iHashCode == 2113945037 && str.equals("clonextest")) {
                    jSONObject.put("panel", "x-test");
                }
            } else if (str.equals("xtest512")) {
                jSONObject.put("panel", "512");
            }
        } else if (str.equals("xtest256")) {
            jSONObject.put("panel", "256");
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        c2187241AcB.LJI = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (C2186831AbW.LIZ()) {
            updateCallback.invoke(Boolean.TRUE);
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ProfileNaviUserConfigUpdaterRequest.Api api = ProfileNaviUserConfigUpdaterRequest.LIZ;
        C2187231AcA c2187231AcA = new C2187231AcA();
        c2187231AcA.LIZ = c2187241AcB.LIZ;
        c2187231AcA.LIZIZ = c2187241AcB.LIZIZ;
        c2187231AcA.LIZJ = c2187241AcB.LIZJ;
        c2187231AcA.LIZLLL = c2187241AcB.LIZLLL;
        c2187231AcA.LJ = c2187241AcB.LJ;
        String str2 = c2187241AcB.LJFF;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c2187231AcA.LJFF = str2;
        c2187231AcA.LJI = c2187241AcB.LJI;
        C2187171Ac4.LIZ(c2187231AcA).subscribeOn(Schedulers.single()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<ProfileNaviUserConfigUpdaterResponse>() { // from class: X.1Aba
            @Override // io.reactivex.functions.Consumer
            public final void accept(ProfileNaviUserConfigUpdaterResponse profileNaviUserConfigUpdaterResponse) {
                Long uid;
                String name;
                Long uid2;
                Effect effectLIZ;
                ProfileNaviUserConfigUpdaterResponse profileNaviUserConfigUpdaterResponse2 = profileNaviUserConfigUpdaterResponse;
                this.a.setStateImmediate(AFLambdaS405S0000000_46.get$arr$(313));
                if (profileNaviUserConfigUpdaterResponse2 != null) {
                    String string = null;
                    if (profileNaviUserConfigUpdaterResponse2.error_code == 0) {
                        EventHelper.LJ(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), null, null, 6);
                        ProfileNaviEditorViewModel profileNaviEditorViewModel = this.a;
                        InterfaceC2186311Aag interfaceC2186311AagLIZJ2 = c2187041Abr.LIZJ();
                        if (interfaceC2186311AagLIZJ2 != null && (effectLIZ = interfaceC2186311AagLIZJ2.LIZ()) != null) {
                            name = effectLIZ.getName();
                        } else {
                            name = null;
                        }
                        profileNaviEditorViewModel.onSaveAvatarEvent(name, effectList, onBoardingState, z);
                        this.a.setStateImmediate(new ALambdaS930S0100000_46(profileNaviUserConfigUpdaterResponse2, 792));
                        C2187421AcT c2187421AcT = C2187341AcL.LIZIZ;
                        ProfileNaviUserConfigureModel profileNaviUserConfigureModel2 = profileNaviUserConfigureModel;
                        if (profileNaviUserConfigureModel2 != null && (uid2 = profileNaviUserConfigureModel2.getUid()) != null) {
                            string = uid2.toString();
                        }
                        C2187341AcL.LJFF(string);
                        updateCallback.invoke(Boolean.TRUE);
                        return;
                    }
                    String string2 = profileNaviUserConfigUpdaterResponse2.status_msg;
                    if (string2 == null) {
                        string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116fc2);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    }
                    this.a.ll1(profileNaviUserConfigUpdaterResponse2.error_code, string2);
                    updateCallback.invoke(Boolean.FALSE);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("network error ");
                    sb.append(profileNaviUserConfigUpdaterResponse2.status_msg);
                    String strRelease = StringBuilderCache.release(sb);
                    ProfileNaviUserConfigureModel profileNaviUserConfigureModel3 = profileNaviUserConfigureModel;
                    if (profileNaviUserConfigureModel3 != null) {
                        uid = profileNaviUserConfigureModel3.getUid();
                    } else {
                        uid = null;
                    }
                    EventHelper.LJ(null, strRelease, uid, 1);
                }
            }
        }, new AConsumerS133S0100000_46((Function1) new ALambdaS268S0300000_46(this, (ProfileNaviEditorViewModel) updateCallback, (Function1<? super Boolean, Unit>) profileNaviUserConfigureModel, (ProfileNaviUserConfigureModel) 37), 123));
    }
}
