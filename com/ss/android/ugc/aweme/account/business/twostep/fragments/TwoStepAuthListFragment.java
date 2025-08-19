package com.ss.android.ugc.aweme.account.business.twostep.fragments;

import X.AbstractC800750VMo;
import X.C0V3T;
import X.C0V7K;
import X.C793650Uy0;
import X.C800820VMv;
import X.C800830VMw;
import X.C800850VMy;
import X.InterfaceC800920VNf;
import Y.ACListenerS32S0200000_19;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.NormalTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity;
import com.ss.android.ugc.aweme.account.business.twostep.bean.TwoStepAuthWayType;
import com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthViewHolder;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.cert_api.CertService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class TwoStepAuthListFragment extends BaseAccountFlowFragment implements C0V3T {
    public InterfaceC800920VNf N;
    public Map<Integer, View> L = new LinkedHashMap();
    public List<? extends AbstractC800750VMo> M = CollectionsKt__CollectionsKt.emptyList();

    /* renamed from: O, reason: collision with root package name */
    public String f8447O = "";
    public final Lazy P = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 356));
    public final Lazy Q = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 179));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "TwoStepAuthListFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03f8;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/twostep/fragments/TwoStepAuthListFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TwoStepAuthListFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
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

    @Override // X.C0V3T
    public final void NG(AbstractC800750VMo authWay) {
        String str;
        Intrinsics.checkNotNullParameter(authWay, "authWay");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((C800850VMy) ViewModelProviders.of(activity).get(C800850VMy.class)).a.setValue(authWay);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auth way onClick(");
        sb.append(authWay.LIZ);
        sb.append(')');
        AccountLog.LIZJ("TwoStepAuthListFragment", StringBuilderCache.release(sb));
        boolean z = authWay instanceof C0V7K;
        String str2 = ProfileManager.VERSION;
        if (z) {
            FragmentActivity activity2 = getActivity();
            if (activity2 == null) {
                return;
            }
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("verify_method", authWay.LIZ.getValue());
            c793650Uy0.LJFF(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.f8447O);
            c793650Uy0.LJFF("params_for_special", "uc_login");
            c793650Uy0.LJFF("platform", (String) this.Q.getValue());
            if (!((Boolean) this.P.getValue()).booleanValue()) {
                str2 = "0";
            }
            c793650Uy0.LJFF("is_optional_verify", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("verify_account_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthListFragment", "com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthListFragment", "onClick", "(Lcom/ss/android/ugc/aweme/account/business/twostep/bean/TwoStepAuthWayData;)V", "0");
            C0V7K c0v7k = (C0V7K) authWay;
            OnTwoStepFaceLiveAuthResult onTwoStepFaceLiveAuthResult = new OnTwoStepFaceLiveAuthResult(this, c0v7k, this.N, c0v7k.LIZLLL);
            TwoStepAuthWayType twoStepAuthWayType = c0v7k.LIZ;
            if (twoStepAuthWayType == TwoStepAuthWayType.FACELIVENESS_VERIFY) {
                CertService.Companion.get().LJ(activity2, "", "", c0v7k.LIZLLL, true, onTwoStepFaceLiveAuthResult);
                return;
            } else {
                if (twoStepAuthWayType == TwoStepAuthWayType.FACE_THREE_ELEMENT_MOBILE_VERIFY) {
                    CertService.Companion.get().startBytedCertFlow(activity2, c0v7k.LIZLLL, onTwoStepFaceLiveAuthResult);
                    return;
                }
                return;
            }
        }
        if (authWay instanceof C800830VMw) {
            if (authWay.LIZ == TwoStepAuthWayType.WX_OAUTH_VERIFY && !ThirdApkUtils.LIZ(getActivity(), "com.tencent.mm")) {
                AccountLog.LIZJ("TwoStepAuthListFragment", "微信没安装");
                DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f11070a).show();
                return;
            }
            C793650Uy0 c793650Uy02 = new C793650Uy0();
            c793650Uy02.LJFF("verify_method", authWay.LIZ.getValue());
            c793650Uy02.LJFF(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.f8447O);
            c793650Uy02.LJFF("params_for_special", "uc_login");
            c793650Uy02.LJFF("platform", (String) this.Q.getValue());
            if (!((Boolean) this.P.getValue()).booleanValue()) {
                str2 = "0";
            }
            c793650Uy02.LJFF("is_optional_verify", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("verify_account_click", c793650Uy02.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthListFragment", "com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthListFragment", "onClick", "(Lcom/ss/android/ugc/aweme/account/business/twostep/bean/TwoStepAuthWayData;)V", "0");
            Intent intent = new Intent(getActivity(), (Class<?>) AuthorizeActivity.class);
            int i = C800820VMv.LIZ[authWay.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            str = "";
                        } else {
                            str = "sina_weibo";
                        }
                    } else {
                        str = "toutiao_v2";
                    }
                } else {
                    str = "qzone_sns";
                }
            } else {
                str = "weixin";
            }
            intent.putExtra("platform", str);
            intent.putExtra("IS_AUTHORIZE_ONLY", true);
            intent.putExtra("is_login", false);
            startActivityForResult(intent, 123);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("auth_way_type", authWay.LIZ.getValue());
        bundle.putString("auth_way_raw_response", authWay.LIZIZ());
        notifyResult(bundle, 1);
    }

    public final void YV(Integer num, String str) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_url", this.f8447O);
        c793650Uy0.LJFF("verify_way", "third_party_verify");
        c793650Uy0.LIZ(0, "verify_pass");
        if (num != null) {
            num.intValue();
            c793650Uy0.LIZ(num.intValue(), "error_code");
        }
        AccountLog.LIZJ("TwoStepAuthListFragment", "第三方验证失败 errorCode(" + num + ") errorDesc(" + str + ')');
        TrackerAttributionWrapper.mobClickHelperOnEventV3("double_verify_pass", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthListFragment", "com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthListFragment", "onThirdPartyAuthFailed", "(Ljava/lang/Integer;Ljava/lang/String;)V", "0");
        if (str != null && str.length() != 0) {
            DmtToast.makeNegativeToast(getActivity(), str).show();
        } else {
            DmtToast.makeNegativeToast(getActivity(), R.string.__res_0x7f110709).show();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        String string;
        TextView textView;
        String string2;
        ImageView startBtn;
        ImageView startBtn2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        NormalTitleBar normalTitleBar = (NormalTitleBar) _$_findCachedViewById(R.id._3m4_res_0x7f0ac06b);
        if (normalTitleBar != null && (startBtn2 = normalTitleBar.getStartBtn()) != null) {
            startBtn2.setImageResource(R.drawable.__res_0x7f080795);
        }
        NormalTitleBar normalTitleBar2 = (NormalTitleBar) _$_findCachedViewById(R.id._3m4_res_0x7f0ac06b);
        if (normalTitleBar2 != null && (startBtn = normalTitleBar2.getStartBtn()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(startBtn, new ACListenerS40S0100000_2(this, 1329));
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("instruction_text")) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z && (textView = (TextView) _$_findCachedViewById(R.id._3m1_res_0x7f0ac068)) != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                string2 = arguments2.getString("instruction_text", "");
            } else {
                string2 = null;
            }
            textView.setText(string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.containsKey("source_url_path")) {
            Bundle arguments4 = getArguments();
            if (arguments4 != null && (string = arguments4.getString("source_url_path")) != null) {
                str = string;
            }
            this.f8447O = str;
        }
        ((RecyclerView) _$_findCachedViewById(R.id._3m0_res_0x7f0ac067)).setLayoutManager(new LinearLayoutManager(getContext()));
        final FragmentActivity activity = getActivity();
        if (activity != null) {
            RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id._3m0_res_0x7f0ac067);
            final List<? extends AbstractC800750VMo> list = this.M;
            recyclerView.setAdapter(new RecyclerView.Adapter<TwoStepAuthViewHolder>(activity, list, this) { // from class: X.0V3U
                public final Activity a;
                public final List<AbstractC800750VMo> b;
                public final C0V3T c;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.b.size();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d03f9, p0, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new TwoStepAuthViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.a);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    TwoStepAuthViewHolder p0 = (TwoStepAuthViewHolder) viewHolder;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    AbstractC800750VMo wayData = this.b.get(i);
                    p0.getClass();
                    Intrinsics.checkNotNullParameter(wayData, "wayData");
                    p0.g = wayData;
                    ImageView imageView = (ImageView) p0.e.getValue();
                    int i2 = 0;
                    if (!(wayData instanceof C0V7K) || wayData.LIZ != TwoStepAuthWayType.FACELIVENESS_VERIFY) {
                        i2 = 8;
                    }
                    imageView.setVisibility(i2);
                    TextView textView2 = (TextView) p0.d.getValue();
                    Context context = p0.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView2.setText(wayData.LIZLLL(context));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) p0.d.getValue(), new ACListenerS32S0200000_19(p0, wayData, 9));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) p0.e.getValue(), new ACListenerS32S0200000_19(p0, wayData, 10));
                    TextView textView3 = (TextView) p0.f.getValue();
                    Context context2 = p0.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    textView3.setText(wayData.LIZJ(context2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) p0.c.getValue(), p0);
                }

                {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(list, "authWays");
                    Intrinsics.checkNotNullParameter(this, "clickListener");
                    this.a = activity;
                    this.b = list;
                    this.c = this;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068 A[PHI: r7
      0x0068: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:13:0x0031, B:11:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r14, int r15, android.content.Intent r16) {
        /*
            r13 = this;
            java.lang.String r1 = "onActivityResult"
            java.lang.String r0 = "fragment"
            boolean r4 = com.bytedance.timon.scenecontext.SceneContextTracker.push(r13, r1, r0)
            r2 = r16
            super.onActivityResult(r14, r15, r2)
            r0 = 123(0x7b, float:1.72E-43)
            if (r14 != r0) goto L5a
            java.lang.String r1 = "TwoStepAuthListFragment"
            java.lang.String r0 = "第三方验证返回结果"
            com.ss.android.ugc.aweme.account.log.AccountLog.LIZJ(r1, r0)
            r3 = -1
            r12 = 0
            if (r15 != r3) goto L89
            if (r2 == 0) goto L87
            java.lang.String r0 = "ori_platform"
            java.lang.String r6 = r2.getStringExtra(r0)
        L24:
            java.lang.String r5 = ""
            if (r2 == 0) goto L30
            java.lang.String r0 = "ori_platform_app_id"
            java.lang.String r7 = r2.getStringExtra(r0)
            if (r7 != 0) goto L68
        L30:
            r7 = r5
            if (r2 != 0) goto L68
            r9 = r12
            r8 = r12
            r10 = r12
            r11 = r12
        L37:
            com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthApi$Api r0 = com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthApi.LIZ
            android.os.Bundle r1 = r13.getArguments()
            if (r1 == 0) goto L48
            java.lang.String r0 = "verify_ticket"
            java.lang.String r0 = r1.getString(r0, r5)
            if (r0 == 0) goto L48
            r5 = r0
        L48:
            bolts.Task r2 = com.ss.android.ugc.aweme.account.business.twostep.TwoStepAuthApi.LIZIZ(r5, r6, r7, r8, r9, r10, r11, r12)
            if (r2 == 0) goto L5e
            Y.AContinuationS668S0100000_19 r1 = new Y.AContinuationS668S0100000_19
            r0 = 16
            r1.<init>(r13, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            r2.continueWith(r1, r0)
        L5a:
            com.bytedance.timon.scenecontext.SceneContextTracker.pop(r4)
            return
        L5e:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            java.lang.String r0 = "TwoStepAuthApi.verifyThirdParty bolts Task null"
            r13.YV(r1, r0)
            goto L5a
        L68:
            java.lang.String r0 = "AUTHORIZE_OK_STATE"
            java.lang.String r9 = r2.getStringExtra(r0)
            java.lang.String r0 = "AUTHORIZE_OK_CODE"
            java.lang.String r8 = r2.getStringExtra(r0)
            java.lang.String r0 = "AUTHORIZE_OK_OPEN_ID"
            java.lang.String r10 = r2.getStringExtra(r0)
            java.lang.String r0 = "AUTHORIZE_OK_ACCESS_TOKEN"
            java.lang.String r11 = r2.getStringExtra(r0)
            java.lang.String r0 = "AUTHORIZE_OK_EXPIRE_IN"
            java.lang.String r12 = r2.getStringExtra(r0)
            goto L37
        L87:
            r6 = r12
            goto L24
        L89:
            if (r2 == 0) goto La0
            java.lang.String r1 = "error_code"
            r0 = 0
            int r0 = r2.getIntExtra(r1, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "description"
            java.lang.String r12 = r2.getStringExtra(r0)
        L9c:
            r13.YV(r1, r12)
            goto L5a
        La0:
            r1 = r12
            goto L9c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.twostep.fragments.TwoStepAuthListFragment.onActivityResult(int, int, android.content.Intent):void");
    }
}
