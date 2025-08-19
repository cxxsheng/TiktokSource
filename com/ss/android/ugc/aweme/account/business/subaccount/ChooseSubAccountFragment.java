package com.ss.android.ugc.aweme.account.business.subaccount;

import X.AbstractC794300Uz3;
import X.C0V32;
import X.C0V34;
import X.C0V52;
import X.C0V53;
import X.C0V69;
import X.C0X1W;
import X.C1258404pP;
import X.C793650Uy0;
import X.C795630V2w;
import Y.ACallableS1S1100000_4;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.ui.dialog.DmtLoadingDialog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class ChooseSubAccountFragment extends BaseAccountFlowFragment {
    public DmtLoadingDialog M;
    public Map<Integer, View> L = new LinkedHashMap();
    public int N = -1;

    /* renamed from: O, reason: collision with root package name */
    public String f8440O = "";
    public final C0V69 P = new C0V69(new ALambdaS903S0100000_19(this, 301));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "ChooseSubAccountFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d037a;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/subaccount/ChooseSubAccountFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChooseSubAccountFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int WV() {
        return C1258404pP.LIZIZ("#F8F8F8", "#F8F8F8");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.CHOOSE_MULTI_ACCOUNT.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C0X1W.LIZ(this.M);
        EventBusWrapper.unregister(this);
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Subscribe
    public final void onTwoStepVerify(C0V53 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.LIZ == 0) {
            C0X1W.LIZ(this.M);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Task.call(new ACallableS1S1100000_4(this, message, 1), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.L == null) {
            this.L = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.L.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.L.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void YV(List<C0V52> list) {
        String[] stringArray;
        List listFilterNotNull;
        Bundle arguments = getArguments();
        if (arguments != null && (stringArray = arguments.getStringArray("business_active_list")) != null && (listFilterNotNull = ArraysKt___ArraysKt.filterNotNull(stringArray)) != null && !listFilterNotNull.isEmpty()) {
            for (C0V52 c0v52 : list) {
                if (c0v52.LJII()) {
                    Boolean boolLIZIZ = c0v52.LIZIZ();
                    Boolean bool = Boolean.FALSE;
                    if (Intrinsics.areEqual(boolLIZIZ, bool) && Intrinsics.areEqual(c0v52.LJ(), bool)) {
                        String strLJFF = c0v52.LJFF();
                        if (strLJFF == null) {
                            strLJFF = "";
                        }
                        if (listFilterNotNull.contains(strLJFF)) {
                            c0v52.LJIIJ(Boolean.TRUE);
                        }
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        String strOptString;
        int i;
        String string2;
        String strOptString2;
        BaseAccountFlowFragment baseAccountFlowFragment;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventBusWrapper.register(this);
        DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(requireActivity(), requireActivity().getString(R.string.__res_0x7f11854f));
        dmtLoadingDialog.setCancelable(false);
        this.M = dmtLoadingDialog;
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.spn);
        recyclerView.setAdapter(this.P);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("key_response", "")) == null) {
            string = "";
        }
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("data");
                if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("sub_account")) == null) {
                    strOptString = "";
                }
                List list = GsonUtil.toList(strOptString, C0V52[].class);
                Intrinsics.checkNotNullExpressionValue(list, "toList(...)");
                List<C0V52> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                if (jSONObjectOptJSONObject != null) {
                    i = JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "error_code");
                } else {
                    i = -1;
                }
                this.N = i;
                if (jSONObjectOptJSONObject == null || (string2 = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject, MiPushMessage.KEY_DESC)) == null) {
                    string2 = "";
                }
                this.f8440O = string2;
                Lazy lazy = RestRelatedRequestUseSaaSOpt.LIZ;
                C0V34 c0v34 = C0V32.LIZ;
                String str2 = null;
                if (c0v34 != null) {
                    str2 = c0v34.LIZ;
                }
                if (!RestRelatedRequestUseSaaSOpt.LIZ(str2)) {
                    Iterator<T> it = mutableList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((C0V52) next).LJI(), Boolean.TRUE)) {
                            if (next == null) {
                                break;
                            }
                        }
                    }
                    mutableList.add(new C0V52("", "", null, "注册个人账号", Boolean.FALSE, Boolean.FALSE, Boolean.TRUE, 0, Boolean.TRUE, ""));
                }
                YV(mutableList);
                if (jSONObjectOptJSONObject != null && (strOptString2 = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_DESC)) != null) {
                    str = strOptString2;
                }
                ((DmtTextView) _$_findCachedViewById(R.id.txt_desc)).setText(str);
                C0V69 c0v69 = this.P;
                List items = CollectionsKt___CollectionsKt.filterNotNull(mutableList);
                c0v69.getClass();
                Intrinsics.checkNotNullParameter(items, "items");
                ((ArrayList) c0v69.b).clear();
                ((ArrayList) c0v69.b).addAll(items);
                c0v69.notifyDataSetChanged();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.sub5.cho5", "ind", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        List<C0V52> list2 = this.P.b;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ((ArrayList) list2).iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            C0V52 c0v52 = (C0V52) next2;
            if (c0v52.LJ() == null || Intrinsics.areEqual(c0v52.LJ(), Boolean.FALSE)) {
                arrayList.add(next2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next3 = it3.next();
            if (Intrinsics.areEqual(((C0V52) next3).LJI(), Boolean.TRUE)) {
                arrayList2.add(next3);
            }
        }
        int size = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Object next4 = it4.next();
            if (((C0V52) next4).LJII()) {
                arrayList3.add(next4);
            }
        }
        int size2 = arrayList3.size();
        int size3 = (arrayList.size() - size) - size2;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LIZ(size, "main_cnt");
        c793650Uy0.LIZ(size3, "sub_cnt");
        c793650Uy0.LIZ(size2, "biz_cnt");
        AbstractC794300Uz3<?> abstractC794300Uz3 = C0V32.LIZJ;
        if (abstractC794300Uz3 != null && (baseAccountFlowFragment = abstractC794300Uz3.LIZ) != null) {
            Intrinsics.checkNotNull(c793650Uy0);
            baseAccountFlowFragment.appendCommonParams(c793650Uy0, MapsKt__MapsKt.hashMapOf(TuplesKt.to("login_suggest_method", baseAccountFlowFragment.getSuggestMethod())));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_alternative_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.subaccount.ChooseAccountManager", "com.ss.android.ugc.aweme.account.business.subaccount.ChooseAccountManager$MobHelper", "mobChooseAccountPageShow", "(III)V", "0");
        C795630V2w.LIZ(getEnterFrom(), getEnterMethod(), "multi_account", MapsKt__MapsKt.hashMapOf(TuplesKt.to("uc_verify_from_error_code", "1454")));
    }
}
