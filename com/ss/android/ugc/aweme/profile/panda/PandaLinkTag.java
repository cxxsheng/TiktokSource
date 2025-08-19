package com.ss.android.ugc.aweme.profile.panda;

import X.C10QB;
import X.C10TV;
import X.C895903Vi;
import Y.AObjectS175S0100000_38;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserProfileCooperationStruct;
import com.ss.android.ugc.aweme.profile.panda.core.ObserveUserType;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout;
import com.ss.android.ugc.aweme.profile.ui.LinkAreaLayout;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS115S0400000_38;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* loaded from: classes33.dex */
public final class PandaLinkTag extends C10TV implements Observer<PandaEventViewModel.PageVisibleChangedEvent> {
    public final String d = "PandaLinkTag";
    public View e;
    public DmtTextView f;
    public EnterpriseTransformLayout g;
    public LinkAreaLayout h;

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        EnterpriseTransformLayout enterpriseTransformLayout = this.g;
        if (enterpriseTransformLayout != null) {
            ((ArrayList) enterpriseTransformLayout.a).clear();
            ((ArrayList) enterpriseTransformLayout.b).clear();
            ((ArrayList) enterpriseTransformLayout.c).clear();
            enterpriseTransformLayout.d.clear();
            ((ArrayList) enterpriseTransformLayout.e).clear();
        }
        LJJLJLI(null);
        ViewUtils.LJIILJJIL(false, this.g);
        LinkAreaLayout linkAreaLayout = this.h;
        if (linkAreaLayout != null) {
            linkAreaLayout.LIZIZ(null);
        }
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        LJJLJLI(user);
        LJJLJ(user);
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        LinkAreaLayout linkAreaLayout;
        Intrinsics.checkNotNullParameter(user, "user");
        LJJLJLI(user);
        LJJLJ(user);
        if (!C10QB.LIZIZ.isEnterpriseVerified(user) && (linkAreaLayout = this.h) != null) {
            linkAreaLayout.LIZIZ(user);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public final void LJJLJLI(User user) {
        UserProfileCooperationStruct userProfileCooperationStruct;
        DmtTextView dmtTextView = this.f;
        if (dmtTextView == null) {
            return;
        }
        if (user != null && (userProfileCooperationStruct = user.getUserProfileCooperationStruct()) != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
                ViewExtensionsKt.LJIIIIZZ(dmtTextView);
                dmtTextView.setText(userProfileCooperationStruct.getText());
                ViewExtensionFunctionsKt.onDebounceClick(500L, dmtTextView, new ALambdaS115S0400000_38(this, user, dmtTextView, userProfileCooperationStruct, 11));
                return;
            }
        }
        ViewExtensionsKt.makeGone(dmtTextView);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroacastReceiver(C895903Vi broadCastEvent) {
        DmtTextView dmtTextView;
        int i;
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        try {
            String string = JSONObjectProtectorUtils.getString(broadCastEvent.LIZIZ, "eventName");
            if (Intrinsics.areEqual(string, "star_atlas_cooperation")) {
                if (broadCastEvent.LIZIZ.has("data") && (dmtTextView = this.f) != null) {
                    if (JSONObjectProtectorUtils.getBoolean(JSONObjectProtectorUtils.getJSONObject(broadCastEvent.LIZIZ, "data"), "is_open")) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    dmtTextView.setVisibility(i);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(string, "avatarDecorationUpdated") && LJJJLIIL()) {
                AccountProxyService.userService().queryUser("AbsCommonHeaderLayout_onJsBroacastReceiver");
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.pan35", "ojsbro3rec4", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, java.lang.Boolean.TRUE) != false) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJ(com.ss.android.ugc.aweme.profile.model.User r10) {
        /*
            r9 = this;
            X.10QB r0 = X.C10QB.LIZIZ
            r4 = r10
            boolean r0 = r0.isEnterpriseVerified(r4)
            r3 = 1
            r2 = 0
            if (r0 != 0) goto L5a
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r0 = r9.g
            if (r0 == 0) goto L1b
            if (r4 != 0) goto L25
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
        L13:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5a
        L1b:
            android.view.View[] r1 = new android.view.View[r3]
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r0 = r9.g
            r1[r2] = r0
            com.ss.android.ugc.aweme.base.utils.ViewUtils.LJIILJJIL(r2, r1)
            return
        L25:
            java.util.List r0 = r4.getOfflineInfoList()
            java.util.List r1 = com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout.LIZJ(r0)
            if (r1 == 0) goto L57
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r0 = r1.size()
            if (r0 <= 0) goto L57
            int r0 = r1.size()
            if (r0 != r3) goto L54
            java.lang.Object r0 = r1.get(r2)
            com.ss.android.ugc.aweme.commerce.OfflineInfo r0 = (com.ss.android.ugc.aweme.commerce.OfflineInfo) r0
            int r1 = r0.getOfflineInfoType()
            r0 = 9999(0x270f, float:1.4012E-41)
            if (r1 != r0) goto L54
            boolean r0 = r4.isNotShowBaseTag()
            if (r0 != 0) goto L54
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L13
        L54:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            goto L13
        L57:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L13
        L5a:
            r6 = 0
            if (r4 == 0) goto L71
            java.util.List r0 = r4.getIdentityTagList()
        L61:
            boolean r0 = X.C410370FwG.LIZ(r0)
            if (r0 != 0) goto L73
            android.view.View[] r1 = new android.view.View[r3]
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r0 = r9.g
            r1[r2] = r0
            com.ss.android.ugc.aweme.base.utils.ViewUtils.LJIILJJIL(r2, r1)
            return
        L71:
            r0 = r6
            goto L61
        L73:
            X.10g6 r0 = r9.LJJJJLL()
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r0.LIZIZ
        L7b:
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r0 = r9.g
            if (r0 == 0) goto L82
            r0.setVisibility(r2)
        L82:
            if (r4 == 0) goto Ld8
            com.ss.android.ugc.aweme.profile.panda.network.PandaLongConnectionApi r2 = com.ss.android.ugc.aweme.profile.panda.network.PandaLongConnectionApi.ClueCallEvaluation
            java.lang.Class<com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl> r0 = com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkRetrofitMaker.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "PandaNet长链接注册 source="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkRetrofitMaker.LIZ(r0)
            java.lang.Class<X.10Oc> r0 = X.C19279910Oc.class
            r2.setResultType(r0)
            kotlin.jvm.internal.ALambdaS922S0100000_38 r1 = new kotlin.jvm.internal.ALambdaS922S0100000_38
            r0 = 701(0x2bd, float:9.82E-43)
            r1.<init>(r2, r0)
            r2.setBlock(r1)
            X.C19283210Pj.LJ(r2)
            com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout r3 = r9.g
            if (r3 == 0) goto Ld8
            X.10g6 r5 = r9.LJJJJLL()
            boolean r0 = r9.LJJJLIIL()
            java.lang.String r7 = ""
            if (r0 == 0) goto Ld9
            com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment r0 = r9.LJJJIL()
            android.os.Bundle r1 = r0.getArguments()
            if (r1 == 0) goto Lcf
            java.lang.String r0 = "from"
            java.lang.String r0 = r1.getString(r0, r7)
            if (r0 != 0) goto Le4
        Lcf:
            X.10Sf r0 = r9.LJJIL()
            java.lang.String r8 = r0.LJIIIZ
            r3.LJIILL(r4, r5, r6, r7, r8)
        Ld8:
            return
        Ld9:
            X.10g6 r0 = r9.LJJJJLL()
            if (r0 == 0) goto Lcf
            java.lang.String r0 = r0.LJI
            if (r0 != 0) goto Le4
            goto Lcf
        Le4:
            r7 = r0
            goto Lcf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaLinkTag.LJJLJ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        User user;
        String str;
        EnterpriseTransformLayout enterpriseTransformLayout = this.g;
        if (enterpriseTransformLayout != null) {
            if (PandaEventViewModel.PageVisibleChangedEvent.show_by_swip.equals(obj) && !CollectionUtils.isEmpty(enterpriseTransformLayout.a) && (user = enterpriseTransformLayout.f) != null && !TextUtils.isEmpty(user.getUid())) {
                OfflineInfo offlineInfo = enterpriseTransformLayout.k;
                if (offlineInfo != null) {
                    enterpriseTransformLayout.LJIILJJIL("mp_show", offlineInfo.getAction());
                }
                if (enterpriseTransformLayout.LJIIJJI()) {
                    str = "personal_homepage";
                } else {
                    str = "others_homepage";
                }
                for (int i = 0; i < ((ArrayList) enterpriseTransformLayout.a).size(); i++) {
                    String str2 = (String) ((ArrayList) enterpriseTransformLayout.a).get(i);
                    String str3 = (String) ((ArrayList) enterpriseTransformLayout.b).get(i);
                    String str4 = (String) ((ArrayList) enterpriseTransformLayout.c).get(i);
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !enterpriseTransformLayout.d.get(i)) {
                        int i2 = 1;
                        enterpriseTransformLayout.d.put(i, true);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_link", enterpriseTransformLayout.LJI(str2, str3, str4, str).builder(), "com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout", "com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout", "logShow", "()V", "0");
                        if (TextUtils.equals(str2, "micro_app") || TextUtils.equals(str2, "micro_game")) {
                            String queryParameter = Uri.parse(str3).getQueryParameter(Constants.APP_ID);
                            IMiniAppService service = MiniAppServiceProxy.inst().getService();
                            if (!TextUtils.equals(str2, "micro_app")) {
                                i2 = 2;
                            }
                            service.preloadMiniApp(queryParameter, i2);
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("mp_id", queryParameter);
                            eventMapBuilderNewBuilder.appendParam("author_id", enterpriseTransformLayout.f.getUid());
                            eventMapBuilderNewBuilder.appendParam("enter_from", str);
                            eventMapBuilderNewBuilder.appendParam("position", "elite");
                            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, com.ss.android.ugc.aweme.miniapp_api.model.Scene.COMPANY_PAGE);
                            eventMapBuilderNewBuilder.appendParam("_param_for_special", str2);
                            eventMapBuilderNewBuilder.appendParam("entrance_form", "solid_entrance");
                            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
                            eventMapBuilderNewBuilder.appendParam("enter_position", "elite");
                            eventMapBuilderNewBuilder.appendParam("launch_from", str);
                            eventMapBuilderNewBuilder.appendParam("location", "elite");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout", "com.ss.android.ugc.aweme.profile.ui.EnterpriseTransformLayout", "logShow", "()V", "0");
                        }
                    }
                }
            }
            if (PandaEventViewModel.PageVisibleChangedEvent.hide_by_swip.equals(obj)) {
                enterpriseTransformLayout.d.clear();
            }
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        int iLJIILIIL;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null && (viewGroup instanceof LinearLayout)) {
            View viewLJII = PandaViewUtils.LJII(activity, R.layout.__res_0x7f0d2b8e, LJJJLIIL());
            this.e = viewLJII;
            viewGroup.addView(viewLJII);
            this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.yxr);
            this.g = (EnterpriseTransformLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._05e_res_0x7f0ab06a);
            this.h = (LinkAreaLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ou6);
            DmtTextView dmtTextView = this.f;
            if (dmtTextView != null) {
                LayoutParamExtensionsKt.setLayoutMarginLeft(dmtTextView, PandaViewUtils.LJIIL(16.0f));
            }
            DmtTextView dmtTextView2 = this.f;
            if (dmtTextView2 != null) {
                LayoutParamExtensionsKt.LJFF(dmtTextView2, PandaViewUtils.LJIIL(16.0f));
            }
            DmtTextView dmtTextView3 = this.f;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f0601f2));
            }
            DmtTextView dmtTextView4 = this.f;
            if (dmtTextView4 != null) {
                if (ProfileLargeFontRefineExp.LIZ()) {
                    iLJIILIIL = ProfileLargeFontModeUtil.LIZ.LIZIZ(14, 2, 3);
                } else {
                    ProfileLargeFontModeUtil.LIZ.getClass();
                    iLJIILIIL = ProfileLargeFontModeUtil.LJIILIIL(14);
                }
                dmtTextView4.setTextSize(0, iLJIILIIL);
            }
            DmtTextView dmtTextView5 = this.f;
            if (dmtTextView5 != null) {
                dmtTextView5.setVisibility(8);
            }
            EnterpriseTransformLayout enterpriseTransformLayout = this.g;
            if (enterpriseTransformLayout != null) {
                LayoutParamExtensionsKt.setLayoutMarginLeft(enterpriseTransformLayout, PandaViewUtils.LJIIL(16.0f));
            }
            EnterpriseTransformLayout enterpriseTransformLayout2 = this.g;
            if (enterpriseTransformLayout2 != null) {
                LayoutParamExtensionsKt.LJFF(enterpriseTransformLayout2, PandaViewUtils.LJIIL(16.0f));
            }
            View view = this.e;
            if (view != null) {
                LayoutParamExtensionsKt.setLayoutWidth(view, -1);
            }
            EnterpriseTransformLayout enterpriseTransformLayout3 = this.g;
            if (enterpriseTransformLayout3 != null) {
                LayoutParamExtensionsKt.setLayoutWidth(enterpriseTransformLayout3, -1);
            }
            LinkAreaLayout linkAreaLayout = this.h;
            if (linkAreaLayout != null) {
                LayoutParamExtensionsKt.setLayoutMarginLeft(linkAreaLayout, PandaViewUtils.LJIIL(16.0f));
            }
            LinkAreaLayout linkAreaLayout2 = this.h;
            if (linkAreaLayout2 != null) {
                LayoutParamExtensionsKt.LJFF(linkAreaLayout2, PandaViewUtils.LJIIL(16.0f));
            }
            LinkAreaLayout linkAreaLayout3 = this.h;
            if (linkAreaLayout3 != null) {
                linkAreaLayout3.setVisibility(8);
            }
            DmtTextView dmtTextView6 = this.f;
            if (dmtTextView6 != null) {
                LayoutParamExtensionsKt.LJII(PandaViewUtils.LJIIL(2.0f), dmtTextView6);
            }
            EnterpriseTransformLayout enterpriseTransformLayout4 = this.g;
            if (enterpriseTransformLayout4 != null) {
                LayoutParamExtensionsKt.LJII(PandaViewUtils.LJIIL(6.0f), enterpriseTransformLayout4);
            }
            LinkAreaLayout linkAreaLayout4 = this.h;
            if (linkAreaLayout4 != null) {
                LayoutParamExtensionsKt.LJII(PandaViewUtils.LJIIL(6.0f), linkAreaLayout4);
            }
            LJJLIIJ(this);
            LJJLIIIJLJLI(ObserveUserType.FULL_USER, new AObjectS175S0100000_38(this, 129));
            return this.e;
        }
        "rootView is Illegal".toString();
        throw new IllegalArgumentException("rootView is Illegal");
    }
}
