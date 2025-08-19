package com.ss.android.ugc.aweme.account.business.twiceaccount;

import X.C0VA1;
import X.C0VA2;
import X.C0X1W;
import X.C0XNL;
import X.C793650Uy0;
import X.C797470V9y;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.business.ui.LeftAreaType;
import com.ss.android.ugc.aweme.account.business.ui.RightAreaType;
import com.ss.android.ugc.aweme.account.utils.DuxDialogUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class TwiceAccountConfirmFragment extends BaseAccountFlowFragment {
    public int P;
    public Map<Integer, View> L = new LinkedHashMap();
    public String M = "";
    public final Set<String> N = new LinkedHashSet();

    /* renamed from: O, reason: collision with root package name */
    public final Map<String, String> f8444O = new LinkedHashMap();
    public final C0VA2 Q = new C0VA2(new ALambdaS956S0100000_19(this, 21));

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "TwiceAccountConfirmFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d03f5;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/twiceaccount/TwiceAccountConfirmFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TwiceAccountConfirmFragment";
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
    public final Pair<LeftAreaType, RightAreaType> SV() {
        return new Pair<>(LeftAreaType.BACK, RightAreaType.NONE);
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.TWICE_ACCOUNT_CONFIRM.getValue());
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

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        String strOptString;
        DmtTextView dmtTextView;
        String strOptString2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.spn);
        recyclerView.setAdapter(this.Q);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("key_response", "")) == null) {
            string = "";
        }
        if (string.length() != 0) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(string).optJSONObject("data");
                if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("sms_code_key")) == null) {
                    strOptString = "";
                }
                this.M = strOptString;
                if (jSONObjectOptJSONObject != null && (strOptString2 = jSONObjectOptJSONObject.optString("account")) != null) {
                    str = strOptString2;
                }
                DmtTextView dmtTextView2 = (DmtTextView) _$_findCachedViewById(R.id.zcp);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("该手机号绑定以下抖音账号，请选择");
                sb.append("非你本人的账号");
                sb.append("，我们将解除该手机号与账号的绑定关系，点击查看 ");
                sb.append("为什么会出现非我本人的账号？");
                SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.0BgO
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Context context = this.a.getContext();
                        String str2 = C240700pe.LIZ;
                        SmartRouter.buildRoute(context, C240700pe.LIZ).open();
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        Context context = this.a.getContext();
                        if (context != null) {
                            ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601f4));
                        }
                        ds.setUnderlineText(false);
                    }
                };
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("该手机号绑定以下抖音账号，请选择");
                sb2.append("非你本人的账号");
                sb2.append("，我们将解除该手机号与账号的绑定关系，点击查看 ");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan, StringBuilderCache.release(sb2).length(), spannableString.length(), 33);
                Context context = getContext();
                if (context != null) {
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("该手机号绑定以下抖音账号，请选择");
                    sb3.append("非你本人的账号");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 16, StringBuilderCache.release(sb3).length(), 33);
                }
                dmtTextView2.setText(spannableString);
                Context context2 = getContext();
                if (context2 != null && (dmtTextView = (DmtTextView) _$_findCachedViewById(R.id.zcp)) != null) {
                    dmtTextView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.Transparent));
                }
                ((DmtTextView) _$_findCachedViewById(R.id.zcp)).setMovementMethod(LinkMovementMethod.getInstance());
                List list = GsonUtil.toList(str, C0VA1[].class);
                this.P = list.size();
                C0VA2 c0va2 = this.Q;
                Intrinsics.checkNotNull(list);
                List items = CollectionsKt___CollectionsKt.filterNotNull(list);
                c0va2.getClass();
                Intrinsics.checkNotNullParameter(items, "items");
                ((ArrayList) c0va2.b).clear();
                ((ArrayList) c0va2.b).addAll(items);
                c0va2.notifyDataSetChanged();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.twi.twi5", "ind", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        AccountHeaderView accountHeaderView = this.A;
        if (accountHeaderView != null) {
            accountHeaderView.setInterceptLeftClick(new ALambdaS837S0100000_6(this, 274));
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.r_k_res_0x7f0a7863);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setEnabled(false);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.r_k_res_0x7f0a7863);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountConfirmFragment.onViewCreated.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass3.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, View view2) {
                    String simpleName;
                    Context context3 = TwiceAccountConfirmFragment.this.getContext();
                    if (context3 != null) {
                        final TwiceAccountConfirmFragment twiceAccountConfirmFragment = TwiceAccountConfirmFragment.this;
                        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context3);
                        duxAlertDialogBuilder.title("以下账号将被解绑");
                        duxAlertDialogBuilder.body(new StyleController() { // from class: X.0VA0
                            @Override // com.bytedance.dux.dialog.alert.StyleController
                            public final void attachToDialog(DuxAlertDialog dialog) {
                                Intrinsics.checkNotNullParameter(dialog, "dialog");
                            }

                            @Override // com.bytedance.dux.dialog.alert.StyleController
                            public final void attachToParent(Context context4, FrameLayout parent) {
                                Intrinsics.checkNotNullParameter(context4, "context");
                                Intrinsics.checkNotNullParameter(parent, "parent");
                                String strRelease = "";
                                for (Map.Entry entry : ((LinkedHashMap) twiceAccountConfirmFragment.f8444O).entrySet()) {
                                    entry.getKey();
                                    String str2 = (String) entry.getValue();
                                    if (strRelease.length() == 0) {
                                        strRelease = str2;
                                    } else {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append(strRelease);
                                        sb4.append((char) 12289);
                                        sb4.append(str2);
                                        strRelease = StringBuilderCache.release(sb4);
                                    }
                                }
                                DuxDialogUtils.LIZ(context4, strRelease, parent);
                            }
                        });
                        duxAlertDialogBuilder.negativeButton("取消", new ALambdaS956S0100000_19(twiceAccountConfirmFragment, 22));
                        duxAlertDialogBuilder.positiveButton("确定", new ALambdaS956S0100000_19(twiceAccountConfirmFragment, 23));
                        duxAlertDialogBuilder.cancelable(true);
                        C0X1W.LIZJ(duxAlertDialogBuilder.build());
                        C797470V9y.LIZLLL(Integer.valueOf(twiceAccountConfirmFragment.P));
                    }
                    C797470V9y.LIZ(Integer.valueOf(TwiceAccountConfirmFragment.this.P), "unbind");
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(System.currentTimeMillis());
                            sb4.append(",2,");
                            sb4.append(anonymousClass3.toString());
                            sb4.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb4.append(simpleName);
                            sb4.append(',');
                            sb4.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb4.toString());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.twi.TwiceAccountConfirmFragment$onViewCreated$3", "com_ss_android_ugc_aweme_account_business_twiceaccount_TwiceAccountConfirmFragment$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.j3o);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS43S0100000_6(this, 406));
        }
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("check_process_type", "multi_account");
        c793650Uy0.LIZ(this.P, "account_cnt");
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mobile_check_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountConfirmFragment", "com.ss.android.ugc.aweme.account.business.twiceaccount.TwiceAccountConfirmFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && errorMsg.length() > 0) {
            DuxToast.showText(activity2, errorMsg);
        }
        if (i != 6 && i != 999 && (activity = getActivity()) != null) {
            activity.finish();
        }
        return true;
    }
}
