package com.bytedance.ies.ui_for_d.api;

import X.C0DWW;
import X.C11I7;
import X.C2186041AaF;
import X.C2187341AcL;
import X.C2187421AcT;
import X.C2317381Fgb;
import Y.AConsumerS133S0100000_46;
import Y.AFunctionS445S0100000_12;
import Y.AOSubscribeS782S0100000_46;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel;
import com.bytedance.ies.ui_for_d.jedi.arch.BaseJediViewModel;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.jedi.arch.State;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.AFLambdaS460S0000000_46;
import kotlin.jvm.internal.ALambdaS12S0120000_46;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.ALambdaS49S0010000_46;
import kotlin.jvm.internal.ALambdaS50S0200100_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.ALambdaS96S1000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class ProfileNaviMultipleRolesViewModel extends BaseJediViewModel<ProfileNaviMultipleRolesState> {
    public Disposable a;
    public Disposable b;
    public Set<UserStruct> c = SetsKt__SetsKt.emptySet();

    public final void ll1() {
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(58));
        jl1();
    }

    public final void resetData() {
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(57));
    }

    public final void el1() {
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(50));
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(51));
    }

    public final Disposable il1() {
        Observable observableObserveOn = Observable.fromIterable(kl1()).flatMap(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(105), 3)).toList().toObservable().observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return execute(observableObserveOn, AFLambdaS460S0000000_46.get$arr$(1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void init() {
        final ProfileNaviMultipleRolesState profileNaviMultipleRolesState = (ProfileNaviMultipleRolesState) getState();
        if (!(!profileNaviMultipleRolesState.getAllActions().isEmpty())) {
            C2187421AcT c2187421AcT = C2187341AcL.LIZIZ;
            C2187341AcL.LIZIZ(C2317381Fgb.LIZIZ, "group_photo", new IFetchCategoryEffectListener() { // from class: X.1Abb
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                public final void onFail(ExceptionResult exceptionResult) {
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(CategoryPageModel categoryPageModel) {
                    String name;
                    CategoryEffectModel categoryEffects;
                    List<Effect> effects;
                    List<String> listEmptyList;
                    List listSplit$default;
                    CategoryPageModel categoryPageModel2 = categoryPageModel;
                    ArrayList arrayList = new ArrayList();
                    if (categoryPageModel2 != null && (categoryEffects = categoryPageModel2.getCategoryEffects()) != null && (effects = categoryEffects.getEffects()) != null) {
                        ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel = this;
                        for (Effect effect : effects) {
                            if (!C2186721AbL.LIZJ(effect)) {
                                ProfileNaviMultipleRolesState profileNaviMultipleRolesState2 = (ProfileNaviMultipleRolesState) profileNaviMultipleRolesViewModel.getState();
                                if (!Intrinsics.areEqual(effect.getName(), profileNaviMultipleRolesState2.getActionPoseKey())) {
                                    try {
                                        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(JSONObjectProtectorUtils.getJSONObject(new JSONObject(effect.getSdk_extra()), "clonex"), "activity_group");
                                        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                                        listEmptyList = C2186721AbL.LIZLLL(jSONArray);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ie.ui_.ut.EffectUtilsKt", "getActivityGroups", "java/lang/Exception", ProfileManager.VERSION);
                                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    for (Object obj : listEmptyList) {
                                        String exclusiveGroups = profileNaviMultipleRolesState2.getExclusiveGroups();
                                        if (exclusiveGroups == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) exclusiveGroups, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null || !listSplit$default.contains(obj)) {
                                        }
                                    }
                                }
                                arrayList.add(new C2186041AaF(effect, 6));
                            }
                        }
                    }
                    String actionPoseKey = profileNaviMultipleRolesState.getActionPoseKey();
                    if (actionPoseKey != null) {
                        ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel2 = this;
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                C2186041AaF c2186041AaF = (C2186041AaF) it.next();
                                Effect effect2 = c2186041AaF.LIZ;
                                if (effect2 != null) {
                                    name = effect2.getName();
                                } else {
                                    name = null;
                                }
                                if (Intrinsics.areEqual(name, actionPoseKey)) {
                                    profileNaviMultipleRolesViewModel2.cl1(c2186041AaF);
                                    break;
                                }
                            } else if (!arrayList.isEmpty()) {
                                profileNaviMultipleRolesViewModel2.cl1((C2186041AaF) arrayList.get(0));
                            }
                        }
                    } else {
                        ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel3 = this;
                        if (true ^ arrayList.isEmpty()) {
                            profileNaviMultipleRolesViewModel3.cl1((C2186041AaF) arrayList.get(0));
                        }
                    }
                    this.setStateImmediate(new ALambdaS930S0100000_46(arrayList, (List<C2186041AaF>) 51));
                }
            });
        }
        withState(new ALambdaS930S0100000_46(this, 54));
        withState(new ALambdaS930S0100000_46(this, 53));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void jl1() {
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(53));
        this.c = ((ProfileNaviMultipleRolesState) getState()).getSelectedRoles();
        if (((ProfileNaviMultipleRolesState) getState()).getRolesChangeFinished()) {
            setStateImmediate(AFLambdaS405S0000000_46.get$arr$(54));
        }
        setStateImmediate(AFLambdaS405S0000000_46.get$arr$(55));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        Effect effect = null;
        int i = 7;
        return new ProfileNaviMultipleRolesState(false, CollectionsKt__CollectionsKt.emptyList(), new C2186041AaF(effect, i), new C2186041AaF(effect, i), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), SetsKt__SetsKt.emptySet(), CollectionsKt__CollectionsKt.emptyList(), null, Boolean.FALSE, false, "", "", SetsKt__SetsKt.emptySet(), false, null, null, null, false, true, true, null, null, null, null, new C11I7(C0DWW.LIZ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> kl1() {
        /*
            r12 = this;
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            com.bytedance.jedi.arch.State r5 = r12.getState()
            com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState r5 = (com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState) r5
            java.lang.String r6 = r5.getMentions()
            if (r6 == 0) goto L41
            java.lang.String r0 = ","
            java.lang.String[] r7 = new java.lang.String[]{r0}
            r8 = 0
            r10 = 6
            r11 = 0
            r9 = r8
            java.util.List r0 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)
            if (r0 == 0) goto L41
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L2a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L45
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = X.C18S7.LIZ(r0)
            if (r0 == 0) goto L2a
            r3.add(r1)
            goto L2a
        L41:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L45:
            boolean r0 = r3.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L51
            r4.addAll(r3)
            return r4
        L51:
            X.1AaF r0 = r5.getSelectedAction()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.LIZ
            if (r0 == 0) goto Laa
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L78
            java.lang.String r0 = r0.getSdk_extra()     // Catch: java.lang.Exception -> L78
            r1.<init>(r0)     // Catch: java.lang.Exception -> L78
            java.lang.String r0 = "clonex"
            org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r0)     // Catch: java.lang.Exception -> L78
            java.lang.String r0 = "mentions"
            org.json.JSONArray r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONArray(r1, r0)     // Catch: java.lang.Exception -> L78
            java.lang.String r0 = "getJSONArray(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L78
            java.util.List r0 = X.C2186721AbL.LIZLLL(r1)     // Catch: java.lang.Exception -> L78
            goto L88
        L78:
            r5 = move-exception
            java.lang.String r3 = "c.b.ie.ui_.ut.EffectUtilsKt"
            java.lang.String r2 = "getMentions"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L88:
            if (r0 == 0) goto Laa
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L93:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lae
            java.lang.Object r1 = r2.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = X.C18S7.LIZ(r0)
            if (r0 == 0) goto L93
            r3.add(r1)
            goto L93
        Laa:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        Lae:
            r4.addAll(r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel.kl1():java.util.List");
    }

    public final void gl1(Effect bg) {
        Intrinsics.checkNotNullParameter(bg, "bg");
        withState(new ALambdaS518S0200000_46(bg, this, 14));
    }

    public final void ml1(boolean z) {
        setState(new ALambdaS49S0010000_46(z, 1));
    }

    public final void nl1(boolean z) {
        setState(new ALambdaS49S0010000_46(z, 2));
    }

    public final void ol1(String str) {
        setStateImmediate(new ALambdaS96S1000000_46(str, 0));
    }

    public final void pl1(String bgKey) {
        Intrinsics.checkNotNullParameter(bgKey, "bgKey");
        setStateImmediate(new ALambdaS96S1000000_46(bgKey, 1));
    }

    public final void ql1(String str) {
        setState(new ALambdaS96S1000000_46(str, 2));
    }

    public final void rl1(String str) {
        setState(new ALambdaS96S1000000_46(str, 3));
    }

    public final void sl1(String str) {
        setState(new ALambdaS96S1000000_46(str, 4));
    }

    public final void tl1(String str) {
        setState(new ALambdaS96S1000000_46(str, 5));
    }

    public final void ul1(List<C2186041AaF> allActions) {
        Intrinsics.checkNotNullParameter(allActions, "allActions");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(allActions);
        setStateImmediate(new ALambdaS930S0100000_46(arrayList, (List<C2186041AaF>) 57));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void cl1(C2186041AaF action) {
        String effect_id;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action.LIZ == null) {
            return;
        }
        ProfileNaviMultipleRolesState profileNaviMultipleRolesState = (ProfileNaviMultipleRolesState) getState();
        Effect effect = action.LIZ;
        String effect_id2 = null;
        if (effect != null) {
            effect_id = effect.getEffect_id();
        } else {
            effect_id = null;
        }
        Effect effect2 = profileNaviMultipleRolesState.getSelectedAction().LIZ;
        if (effect2 != null) {
            effect_id2 = effect2.getEffect_id();
        }
        if (Intrinsics.areEqual(effect_id, effect_id2)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS782S0100000_46(action, 1)).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(this, action, 15), 21)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS50S0200100_46(this, action, jCurrentTimeMillis, 2), 21), new AConsumerS133S0100000_46((Function1) new ALambdaS50S0200100_46(this, action, jCurrentTimeMillis, 3), 21));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        disposeOnClear(disposableSubscribe);
        this.a = disposableSubscribe;
    }

    public final void dl1(Effect bg) {
        Intrinsics.checkNotNullParameter(bg, "bg");
        setState(new ALambdaS930S0100000_46(bg, 49));
        long jCurrentTimeMillis = System.currentTimeMillis();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS782S0100000_46(bg, 0)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS50S0200100_46(bg, jCurrentTimeMillis, this, 0), 21), new AConsumerS133S0100000_46((Function1) new ALambdaS40S0100100_12(bg, jCurrentTimeMillis, 0), 21));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        disposeOnClear(disposableSubscribe);
        this.b = disposableSubscribe;
    }

    public final void fl1(boolean z, boolean z2, UserStruct role) {
        Intrinsics.checkNotNullParameter(role, "role");
        setState(new ALambdaS12S0120000_46(z, z2, role, 0));
    }

    public static void hl1(ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel, final String enterFrom, final String enterMethod, final boolean z, int i) {
        if ((i & 1) != 0) {
            enterFrom = "";
        }
        if ((i & 2) != 0) {
            enterMethod = "";
        }
        if ((i & 4) != 0) {
            z = false;
        }
        profileNaviMultipleRolesViewModel.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (enterFrom.length() > 0) {
            EventHelper.LJIIJJI("enter_from", enterFrom);
        }
        if (enterMethod.length() > 0) {
            EventHelper.LJIIJJI("enter_method", enterMethod);
        }
        profileNaviMultipleRolesViewModel.setStateImmediate(new Function1<ProfileNaviMultipleRolesState, ProfileNaviMultipleRolesState>() { // from class: com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel$enterMultiRoles$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ProfileNaviMultipleRolesState invoke(ProfileNaviMultipleRolesState profileNaviMultipleRolesState) {
                ProfileNaviMultipleRolesState setStateImmediate = profileNaviMultipleRolesState;
                Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
                return setStateImmediate.copy(true, setStateImmediate.allActions, setStateImmediate.selectedAction, setStateImmediate.lastAction, setStateImmediate.allRoles, setStateImmediate.searchedRoles, setStateImmediate.selectedRoles, setStateImmediate.backgrounds, setStateImmediate.selectedBg, setStateImmediate.resetBg, setStateImmediate.rolesChangeFinished, enterFrom, enterMethod, setStateImmediate.enterRoles, setStateImmediate.changeClothes, setStateImmediate.backgroundKey, setStateImmediate.actionPoseKey, setStateImmediate.landingFriendPageFlag, z, setStateImmediate.changeFriendsVisible, setStateImmediate.changeBackgroundVisible, setStateImmediate.switchDefaultActionToast, setStateImmediate.exclusiveGroups, setStateImmediate.mentions, setStateImmediate.hashtags, setStateImmediate.fetchExtraUsers);
            }
        });
        profileNaviMultipleRolesViewModel.setStateImmediate(AFLambdaS405S0000000_46.get$arr$(52));
        profileNaviMultipleRolesViewModel.setState(AFLambdaS405S0000000_46.get$arr$(59));
    }
}
