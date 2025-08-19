package com.ss.android.ugc.aweme.profile.panda;

import X.C08CP;
import X.C0IJF;
import X.C0LNW;
import X.C0VSS;
import X.C10W6;
import X.C10WL;
import X.C10XR;
import X.C10ZF;
import X.C10ZK;
import X.C10ZO;
import X.C112J;
import X.C112K;
import X.C1279540jID;
import X.C1289380jY5;
import X.C15DJ;
import X.C16EO;
import X.C19302610Wv;
import X.C19308310Za;
import X.C19308710Ze;
import X.C19309610Zn;
import X.C19348710g6;
import X.C19358210hd;
import X.C19391710n2;
import X.C19471010zp;
import X.C2178201A6l;
import X.C556160Lkp;
import X.C564520LyJ;
import X.C815850Vsi;
import X.C817760Vvn;
import X.C819590Vyk;
import X.InterfaceC19302810Wx;
import X.InterfaceC19319110bK;
import X.InterfaceC19359610hr;
import Y.ACListenerS110S0300000_38;
import Y.ACListenerS238S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS51S0110000_38;
import Y.ACListenerS560S0100000_38;
import Y.AObjectS175S0100000_38;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeGoldFamiliarFollowServiceImpl;
import com.ss.android.ugc.aweme.feed.utils.BlockInteractionPopupInfo;
import com.ss.android.ugc.aweme.feed.utils.Source;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldFamiliarFollowService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.experiment.ProfileFunctionAreaRefactorFixAppTrackExperiment;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.GeneralPermission;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.popview.OtherProfileFollowPopViewTrigger;
import com.ss.android.ugc.aweme.profile.ui.CancelFollowPrivateAccountDialog;
import com.ss.android.ugc.aweme.profile.ui.ProfileCancelFollowDialogFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileMoreFragmentV3;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVCameraService;
import com.ss.android.ugc.aweme.social.experiment.MateAndFollowCoexistExp;
import com.ss.android.ugc.aweme.social.experiment.ProfileMenuContentStrategyExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class PandaHeaderFunctionFollowOther extends C10ZK implements InterfaceC19359610hr {
    public ViewGroup i;
    public TextView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC19319110bK f11807m;
    public int n;
    public int o;
    public boolean q;
    public ProfileCancelFollowDialogFragment r;
    public C10XR s;

    /* renamed from: t, reason: collision with root package name */
    public ProfileMoreItemViewModel f11808t;
    public List<C19309610Zn> w;
    public final IGoldFamiliarFollowService x;
    public final IPushApi y;
    public final String h = "PandaHeaderFunctionFollowOther";
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 549));
    public final IAVCameraService u = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().cameraService();
    public final C19308310Za v = new C19308310Za();

    @Override // X.C10TV
    public final String LJJIJIL() {
        return "PandaHeaderFunctionFollowOther";
    }

    @Override // X.C10ZK
    public final boolean canShow() {
        return true;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.i;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        PushService.createIPushApibyMonsterPlugin(false).unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_USER_FOLLOW);
    }

    @Override // X.C10ZK
    public final List<TextView> LJJLJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new TextView[]{this.j, this.k, this.l});
    }

    public PandaHeaderFunctionFollowOther() {
        IGoldFamiliarFollowService iGoldFamiliarFollowServiceLJIJ = DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
        Intrinsics.checkNotNullExpressionValue(iGoldFamiliarFollowServiceLJIJ, "getService(...)");
        this.x = iGoldFamiliarFollowServiceLJIJ;
        IPushApi iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iPushApiCreateIPushApibyMonsterPlugin, "getService(...)");
        this.y = iPushApiCreateIPushApibyMonsterPlugin;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0309  */
    @Override // X.C10ZK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIIL() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionFollowOther.LJLIIIL():void");
    }

    @Override // X.C10ZK
    public final void LJLI(float f) {
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            IMExtKt.LJIILLIIL(f, viewGroup);
        }
    }

    @Override // X.C10ZK, X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        super.LJJLI(user);
        ProfileMoreItemViewModel profileMoreItemViewModel = this.f11808t;
        if (profileMoreItemViewModel != null) {
            profileMoreItemViewModel.setUser(user);
        }
    }

    @Override // X.C10ZK
    public final void LJLIIL(boolean z) {
        ViewGroup viewGroup;
        if (z) {
            ViewGroup viewGroup2 = this.i;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(0);
            }
            LJLLI(this.e);
        } else {
            if (MateAndFollowCoexistExp.LIZ() && (viewGroup = this.i) != null) {
                viewGroup.setVisibility(8);
            }
            TextView textView = this.j;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.k;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            TextView textView3 = this.l;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
        }
        this.g = z;
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowSuccess(final FollowStatus followStatus) {
        this.q = false;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PandaHeaderFunctionFollowOther_onFollowSuccess");
        transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.profile.panda.PandaHeaderFunctionFollowOther.onFollowSuccess.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LifecycleOwner lifecycleOwnerLJIJJLI = PandaHeaderFunctionFollowOther.this.LJJIZ().LJIJJLI();
                if (PandaHeaderFunctionFollowOther.this.LJJIZ() != null && PandaHeaderFunctionFollowOther.this.isViewValid() && lifecycleOwnerLJIJJLI != null && PandaHeaderFunctionFollowOther.this.LJJIZ().i) {
                    OtherProfileFollowPopViewTrigger otherProfileFollowPopViewTrigger = OtherProfileFollowPopViewTrigger.LIZ;
                    otherProfileFollowPopViewTrigger.getClass();
                    PopViewManager.LJIIIIZZ(lifecycleOwnerLJIJJLI, new String[]{C0LNW.LIZ(otherProfileFollowPopViewTrigger)}, new ALambdaS869S0100000_38(followStatus, 550));
                    PopViewManager.LJIIIIZZ(lifecycleOwnerLJIJJLI, new String[]{"key_familiar_scene_popview_trigger_params"}, new ALambdaS563S0200000_38(PandaHeaderFunctionFollowOther.this, followStatus, 76));
                    PopViewManager.LJIIIIZZ(lifecycleOwnerLJIJJLI, new String[]{"EditRemarkNameGuideRegistry"}, new ALambdaS563S0200000_38(PandaHeaderFunctionFollowOther.this, followStatus, 77));
                    C112K c112k = C112J.LIZJ;
                    FragmentActivity fragmentActivityLJFF = PandaHeaderFunctionFollowOther.this.LJJIZ().LJFF();
                    Intrinsics.checkNotNull(fragmentActivityLJFF);
                    PopViewManager.LJIIJJI(C112K.LIZ(c112k, fragmentActivityLJFF, lifecycleOwnerLJIJJLI), otherProfileFollowPopViewTrigger);
                }
            }
        });
        if (this.e != null) {
            IGoldFamiliarFollowService iGoldFamiliarFollowServiceLJIJ = DowngradeGoldFamiliarFollowServiceImpl.LJIJ();
            followStatus.getFollowStatus();
            String userId = followStatus.getUserId();
            Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
            User user = this.e;
            Intrinsics.checkNotNull(user);
            user.getUid();
            iGoldFamiliarFollowServiceLJIJ.LJIILJJIL(userId);
        }
    }

    public final void LJLLI(User user) {
        if (user == null) {
            return;
        }
        TextView textView = this.j;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.l;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        int followStatus = user.getFollowStatus();
        if (followStatus != 0) {
            if (followStatus != 1 && followStatus != 2) {
                if (followStatus != 4) {
                    TextView textView4 = this.j;
                    if (textView4 != null) {
                        textView4.setVisibility(0);
                        return;
                    }
                    return;
                }
                TextView textView5 = this.l;
                if (textView5 == null) {
                    return;
                }
                textView5.setVisibility(0);
                return;
            }
            TextView textView6 = this.k;
            if (textView6 == null) {
                return;
            }
            textView6.setVisibility(0);
            return;
        }
        TextView textView7 = this.j;
        if (textView7 == null) {
            return;
        }
        textView7.setVisibility(0);
    }

    public final void LJLJI(boolean z) {
        User user;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(fragmentActivityLJJIJIIJI)) {
            DmtToast.makeNegativeToast(fragmentActivityLJJIJIIJI, R.string.network_unavailable).show();
            return;
        }
        if (z) {
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL);
            if (c19348710g6LJJJJLL.LJJIIJ == 2 && this.e != null) {
                InterfaceC19302810Wx interfaceC19302810WxLJIILIIL = C19391710n2.LIZIZ.LJIILIIL();
                User user2 = this.e;
                Intrinsics.checkNotNull(user2);
                C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
                Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
                String str = c19348710g6LJJJJLL2.LJI;
                User user3 = this.e;
                Intrinsics.checkNotNull(user3);
                interfaceC19302810WxLJIILIIL.wrapWithAlterDialog(fragmentActivityLJJIJIIJI, user2, new C19302610Wv("others_homepage", str, user3.getUid()), new ALambdaS869S0100000_38(this, 548));
                return;
            }
            C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
            if (c19348710g6LJJJJLL3.LJJIIJ == 1 && (user = this.e) != null) {
                Intrinsics.checkNotNull(user);
                if (user.isSecret()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CancelFollowPrivateAccountDialog(fragmentActivityLJJIJIIJI, new ALambdaS922S0100000_38(this, 696)));
                    return;
                }
            }
        }
        this.x.LJII();
        this.x.setEnterFrom("others_homepage");
        this.x.setScene("others_homepage");
        if (Intrinsics.areEqual(Boolean.FALSE, ((C10WL) this.p.getValue()).LIZ(this.e))) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116d89).show();
        }
    }

    public final void LJLJL(final boolean z) {
        FragmentActivity fragmentActivityLJJIJIIJI;
        String str;
        if (this.e == null || LJJJJLL() == null || LJJIJIIJI() == null || (fragmentActivityLJJIJIIJI = LJJIJIIJI()) == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(fragmentActivityLJJIJIIJI)) {
            DmtToast.makeNegativeToast(fragmentActivityLJJIJIIJI, R.string.network_unavailable).show();
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f113151);
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL);
            String str2 = c19348710g6LJJJJLL.LIZJ;
            C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
            if (c19348710g6LJJJJLL2 == null || (str = c19348710g6LJJJJLL2.LJFF) == null) {
                str = "";
            }
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", strLJFF);
            c0vss.LIZ.putString("group_id", str2);
            C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
            c0vss.LIZ.putString("previous_page", c19348710g6LJJJJLL3.LJI);
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(str2));
            AccountProxyService.showLogin(fragmentActivityLJJIJIIJI, str, "click_follow", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.10Zk
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    this.a.LJLJL(z);
                }
            });
            return;
        }
        FragmentActivity fragmentActivityLJJIJIIJI2 = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI2 != null) {
            C19348710g6 c19348710g6LJJJJLL4 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL4);
            if (c19348710g6LJJJJLL4.LJJIIJ == 0) {
                User user = this.e;
                Intrinsics.checkNotNull(user);
                if (user.getGeneralPermission() != null) {
                    User user2 = this.e;
                    Intrinsics.checkNotNull(user2);
                    GeneralPermission generalPermission = user2.getGeneralPermission();
                    Intrinsics.checkNotNull(generalPermission);
                    int followToast = generalPermission.getFollowToast();
                    if (followToast == 1) {
                        DmtToast.makeNeutralToast(fragmentActivityLJJIJIIJI2, R.string.__res_0x7f1166c5).show();
                        return;
                    } else if (followToast == 2) {
                        DmtDialog.Builder builder = new DmtDialog.Builder(fragmentActivityLJJIJIIJI2);
                        builder.setTitle(R.string.__res_0x7f1166b0);
                        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
                        builder.setPositiveButton(R.string.__res_0x7f111e60, new ACListenerS51S0110000_38(this, z, 0));
                        builder.create().showDmtDialog();
                        return;
                    }
                }
            }
            LJLJI(z);
        }
    }

    public final void LJLL(View view) {
        AlertDialogHelper alertDialogHelper;
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return;
        }
        C19308310Za c19308310Za = this.v;
        User user = this.e;
        c19308310Za.getClass();
        C19308310Za.LIZ(user, "follow_entrance_click", false);
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL);
        if (TextUtils.isEmpty(c19348710g6LJJJJLL.LJIJJLI)) {
            alertDialogHelper = new AlertDialogHelper(fragmentActivityLJJIJIIJI);
            alertDialogHelper.setItems(new String[]{fragmentActivityLJJIJIIJI.getResources().getString(R.string.__res_0x7f110fb3), fragmentActivityLJJIJIIJI.getResources().getString(R.string.__res_0x7f110cca)}, new ACListenerS238S0200000_2(this, view, 4));
        } else {
            alertDialogHelper = new AlertDialogHelper(fragmentActivityLJJIJIIJI);
            ArrayList arrayList = new ArrayList();
            C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
            c19348710g6LJJJJLL2.LJIJJLI = C817760Vvn.LJFF(R.string.__res_0x7f11b4df);
            C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
            arrayList.add(c19348710g6LJJJJLL3.LJIJJLI);
            arrayList.add(C817760Vvn.LJFF(R.string.__res_0x7f110cca));
            String[] strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
            alertDialogHelper.setItems(strArr, new ACListenerS110S0300000_38(view, this, strArr, 1));
        }
        try {
            alertDialogHelper.show();
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.PandaHeaderFunctionFollowOther", "oclreq11", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC19359610hr
    public final void onFollowFail(Exception exc) {
        String userId;
        User user = this.e;
        if (user != null) {
            Intrinsics.checkNotNull(user);
            String uid = user.getUid();
            InterfaceC19319110bK interfaceC19319110bK = this.f11807m;
            Intrinsics.checkNotNull(interfaceC19319110bK);
            String userId2 = interfaceC19319110bK.getUserId();
            if (userId2 != null && TextUtils.equals(uid, userId2)) {
                String uid2 = null;
                C1289380jY5.LIZIZ(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), "profile", "follow", null);
                FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
                if (!C1279540jID.LIZ(fragmentActivityLJJIJIIJI, fragmentActivityLJJIJIIJI, new BlockInteractionPopupInfo(Source.FOLLOW, exc))) {
                    C819590Vyk.LJFF(LJJIJIIJI(), exc, R.string.__res_0x7f11316d);
                }
                InterfaceC19319110bK interfaceC19319110bK2 = this.f11807m;
                if (interfaceC19319110bK2 != null) {
                    userId = interfaceC19319110bK2.getUserId();
                } else {
                    userId = null;
                }
                User user2 = this.e;
                if (user2 != null) {
                    uid2 = user2.getUid();
                }
                if (Intrinsics.areEqual(uid2, userId)) {
                    User user3 = this.e;
                    if (user3 != null) {
                        user3.setFollowStatus(this.n);
                    }
                    User user4 = this.e;
                    if (user4 != null) {
                        user4.setFollowerStatus(this.o);
                    }
                    C10ZO c10zo = (C10ZO) LJJIJ(C10ZO.class);
                    if (c10zo != null) {
                        c10zo.LJJLJLI(this.e, false, false, 300L);
                    }
                }
                this.q = false;
            }
        }
    }

    public final void LJLJJLL(View v) {
        FragmentActivity fragmentActivityLJJIJIIJI;
        int userNotShow;
        FragmentActivity fragmentActivityLJJIJIIJI2;
        Intrinsics.checkNotNullParameter(v, "v");
        C10ZO c10zo = (C10ZO) LJJIJ(C10ZO.class);
        boolean z = false;
        if ((c10zo != null && c10zo.q) || (fragmentActivityLJJIJIIJI = LJJIJIIJI()) == null) {
            return;
        }
        if (LJJJJLL() != null) {
            C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
            Intrinsics.checkNotNull(c19348710g6LJJJJLL);
            c19348710g6LJJJJLL.LJJIJLIJ = "follow_button";
        }
        C19308310Za c19308310Za = this.v;
        User user = this.e;
        c19308310Za.getClass();
        C19308310Za.LIZ(user, "follow_entrance_click", false);
        if (Intrinsics.areEqual(this.j, v)) {
            User user2 = this.e;
            if (user2 != null) {
                Intrinsics.checkNotNull(user2);
                if (user2.isBlock) {
                    C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
                    Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
                    if (c19348710g6LJJJJLL2.LJJIIJ == 0 && (fragmentActivityLJJIJIIJI2 = LJJIJIIJI()) != null) {
                        DmtDialog.Builder builder = new DmtDialog.Builder(fragmentActivityLJJIJIIJI2);
                        builder.setTitle(R.string.__res_0x7f11b4d0);
                        builder.setMessage(R.string.__res_0x7f11b4cf);
                        builder.setPositiveButton(R.string.__res_0x7f11314f, new ACListenerS560S0100000_38(this, 4));
                        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
                        builder.create().showDefaultDialog();
                        return;
                    }
                }
            }
            LJLJL(true);
            FragmentActivity fragmentActivityLJJIJIIJI3 = LJJIJIIJI();
            if (fragmentActivityLJJIJIIJI3 != null) {
                C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
                Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
                if (c19348710g6LJJJJLL3.LJIJI == 1 && this.u.canAddCameraWidgetPop(fragmentActivityLJJIJIIJI3, "others_homepage", "effect", "follow")) {
                    this.u.openAddCameraWidgetPop(fragmentActivityLJJIJIIJI3, "others_homepage", "effect", "follow");
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(this.k, v)) {
            User user3 = this.e;
            int userNotSee = -1;
            if (user3 != null) {
                Intrinsics.checkNotNull(user3);
                userNotShow = user3.getUserNotShow();
            } else {
                userNotShow = -1;
            }
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            privacyPermissionService.LJJIIJ(userNotShow, "个人页已关注", "点击按钮:已关注");
            User user4 = this.e;
            if (user4 != null) {
                Intrinsics.checkNotNull(user4);
                userNotSee = user4.getUserNotSee();
            }
            privacyPermissionService.LJIJ(userNotSee, "个人页已关注", "点击按钮:已关注");
            if (ProfileMenuContentStrategyExp.LIZ() == 1) {
                z = true;
            }
            LJLLILLLL("click_status_button", z);
            return;
        }
        final List<C19309610Zn> arrayList = this.w;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(new C19309610Zn());
        C10ZF xPlanService = IMProxy.get().getXPlanService();
        C19348710g6 c19348710g6LJJJJLL4 = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL4);
        if (c19348710g6LJJJJLL4.LJJIIJ == 2) {
            z = true;
        }
        xPlanService.LIZLLL(fragmentActivityLJJIJIIJI, z, new Runnable() { // from class: X.10Zg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!arrayList.isEmpty()) {
                    this.LJLJI(!arrayList.remove(0).LIZ);
                }
            }
        }, arrayList.get(arrayList.size() - 1));
        this.w = arrayList;
    }

    @Override // X.C10ZK
    public final void LJLIL(User user, boolean z) {
        this.e = user;
        this.d = z;
        if (user == null) {
            return;
        }
        ProfileMoreItemViewModel profileMoreItemViewModel = this.f11808t;
        if (profileMoreItemViewModel != null) {
            profileMoreItemViewModel.setUser(user);
        }
        int followStatus = user.getFollowStatus();
        int followerStatus = user.getFollowerStatus();
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL);
        c19348710g6LJJJJLL.LJJIIJ = followStatus;
        C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
        c19348710g6LJJJJLL2.LJJIIZ = followerStatus;
        C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
        c19348710g6LJJJJLL3.LJJIIJZLJL = followStatus;
    }

    public final void LJLLILLLL(String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(fragmentActivityLJJIJIIJI)) {
            DmtToast.makeNegativeToast(fragmentActivityLJJIJIIJI, R.string.network_unavailable).show();
            return;
        }
        ProfileMoreItemViewModel profileMoreItemViewModel = this.f11808t;
        Intrinsics.checkNotNull(profileMoreItemViewModel);
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL);
        profileMoreItemViewModel.setPreviousPage(c19348710g6LJJJJLL.LJI);
        ProfileMoreItemViewModel profileMoreItemViewModel2 = this.f11808t;
        Intrinsics.checkNotNull(profileMoreItemViewModel2);
        profileMoreItemViewModel2.Rl1(LJJIJLIJ());
        ProfileMoreItemViewModel profileMoreItemViewModel3 = this.f11808t;
        Intrinsics.checkNotNull(profileMoreItemViewModel3);
        profileMoreItemViewModel3.setEnterFrom("others_homepage");
        ProfileMoreItemViewModel profileMoreItemViewModel4 = this.f11808t;
        Intrinsics.checkNotNull(profileMoreItemViewModel4);
        C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
        profileMoreItemViewModel4.Cl1(c19348710g6LJJJJLL2.LIZJ);
        ProfileMoreItemViewModel profileMoreItemViewModel5 = this.f11808t;
        Intrinsics.checkNotNull(profileMoreItemViewModel5);
        profileMoreItemViewModel5.Vl1("follow_button_more");
        ProfileMoreItemViewModel profileMoreItemViewModel6 = this.f11808t;
        Intrinsics.checkNotNull(profileMoreItemViewModel6);
        profileMoreItemViewModel6.Nl1(false);
        ProfileMoreItemViewModel profileMoreItemViewModel7 = this.f11808t;
        Intrinsics.checkNotNull(profileMoreItemViewModel7);
        profileMoreItemViewModel7.Kl1(Integer.valueOf(C19358210hd.LIZ(LJJJJLL())));
        ProfileMoreItemViewModel profileMoreItemViewModel8 = this.f11808t;
        Intrinsics.checkNotNull(profileMoreItemViewModel8);
        C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
        profileMoreItemViewModel8.Hl1(c19348710g6LJJJJLL3.LJJIJIL);
        if (this.r == null) {
            this.r = new ProfileCancelFollowDialogFragment();
        }
        ProfileMoreItemViewModel profileMoreItemViewModel9 = this.f11808t;
        Intrinsics.checkNotNull(profileMoreItemViewModel9);
        profileMoreItemViewModel9.setUser(this.e);
        ProfileMoreItemViewModel profileMoreItemViewModel10 = this.f11808t;
        Intrinsics.checkNotNull(profileMoreItemViewModel10);
        profileMoreItemViewModel10.setEnterMethod(enterMethod);
        try {
            if (z) {
                new ProfileMoreFragmentV3().show(LJJJIL().getChildFragmentManager(), this.h);
                return;
            }
            ProfileCancelFollowDialogFragment profileCancelFollowDialogFragment = this.r;
            if (profileCancelFollowDialogFragment != null) {
                profileCancelFollowDialogFragment.show(LJJJIL().getChildFragmentManager(), "ProfileCancelFollowDialogFragment", this.e);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.PandaHeaderFunctionFollowOther", "snecan1foldi", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v38, types: [T, kotlin.Unit] */
    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        ViewGroup viewGroup2;
        TextView textView;
        TextView textView2;
        TextView textView3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.jbs);
        } else {
            viewGroup2 = null;
        }
        this.i = viewGroup2;
        if (viewGroup != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uvv);
        } else {
            textView = null;
        }
        this.j = textView;
        C564520LyJ.LIZ(textView);
        if (viewGroup != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uvw);
        } else {
            textView2 = null;
        }
        this.k = textView2;
        C564520LyJ.LIZ(textView2);
        if (viewGroup != null) {
            textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uvx);
        } else {
            textView3 = null;
        }
        this.l = textView3;
        if (this.f) {
            TextView textView4 = this.k;
            Intrinsics.checkNotNull(textView4);
            Context context = C19308710Ze.LIZ;
            textView4.setBackgroundResource(R.drawable.__res_0x7f084edc);
            TextView textView5 = this.l;
            Intrinsics.checkNotNull(textView5);
            textView5.setBackgroundResource(R.drawable.__res_0x7f084edc);
        } else {
            TextView textView6 = this.k;
            Intrinsics.checkNotNull(textView6);
            textView6.setBackgroundResource(C19308710Ze.LIZLLL());
            TextView textView7 = this.l;
            Intrinsics.checkNotNull(textView7);
            textView7.setBackgroundResource(C19308710Ze.LIZLLL());
        }
        TextView textView8 = this.j;
        Intrinsics.checkNotNull(textView8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView8, new ACListenerS40S0100000_2(this, 3506));
        TextView textView9 = this.k;
        Intrinsics.checkNotNull(textView9);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, new ACListenerS40S0100000_2(this, 3509));
        TextView textView10 = this.l;
        Intrinsics.checkNotNull(textView10);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView10, new ACListenerS40S0100000_2(this, 3511));
        ProfileMoreItemViewModel.Companion companion = ProfileMoreItemViewModel.Companion;
        BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
        companion.getClass();
        this.f11808t = ProfileMoreItemViewModel.Companion.LIZ(basePandaFragmentLJJJIL);
        InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
        this.f11807m = interfaceC19319110bKLIZJ;
        if (interfaceC19319110bKLIZJ != null) {
            interfaceC19319110bKLIZJ.LJIIIZ(this);
        }
        C556160Lkp.LIZ.LJJJI(C08CP.LIZ(new ALambdaS904S0100000_20(this, 269)), new AObjectS175S0100000_38(this, 152));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            this.y.registerPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_USER_FOLLOW, new C15DJ(LJJJIL()));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (((Boolean) ProfileFunctionAreaRefactorFixAppTrackExperiment.LIZ.getValue()).booleanValue()) {
            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
            if (C0IJF.LJIIL().LIZIZ(fragmentActivityLJJIJIIJI, "follow_in_profile", true) && fragmentActivityLJJIJIIJI != null) {
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(fragmentActivityLJJIJIIJI, "applog_stats", 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                String string = sharedPreferences.getString("app_track", "");
                Intrinsics.checkNotNull(string);
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "need_follow", false, 2, (Object) null)) {
                    LJLJI(true);
                    C0IJF.LJIIL().LJII(fragmentActivityLJJIJIIJI, "follow_in_profile", false);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("key", "follow_by_app_track");
                    eventMapBuilderNewBuilder.appendParam("value", ProfileManager.VERSION);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_common_debug_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileCommonEventMobUtil", "com.ss.android.ugc.aweme.profile.util.ProfileCommonEventMobUtil", "mobCommonEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                }
            }
        }
        return this.i;
    }

    @Override // X.C10ZK
    public final void LJJZZIII(User user, FollowStatus followStatus, boolean z) throws JSONException {
        int followStatus2 = user.getFollowStatus();
        int followerStatus = user.getFollowerStatus();
        C19348710g6 c19348710g6LJJJJLL = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL);
        c19348710g6LJJJJLL.LJJIIJ = followStatus2;
        C19348710g6 c19348710g6LJJJJLL2 = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL2);
        c19348710g6LJJJJLL2.LJJIIZ = followerStatus;
        C19348710g6 c19348710g6LJJJJLL3 = LJJJJLL();
        Intrinsics.checkNotNull(c19348710g6LJJJJLL3);
        c19348710g6LJJJJLL3.LJJIIJZLJL = followStatus2;
        int followStatus3 = user.getFollowStatus();
        if (this.e != null && !C10W6.LJIILJJIL(followStatus3)) {
            User user2 = this.e;
            Intrinsics.checkNotNull(user2);
            user2.newFriendType = 0;
        }
        if (z && followStatus != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", 1);
                User user3 = this.e;
                Intrinsics.checkNotNull(user3);
                jSONObject.put("user_id", user3.getUid());
                jSONObject.put("follow_status", followStatus.getFollowStatus());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.PandaHeaderFunctionFollowOther", "sendH5Event", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            EventBusWrapper.post(new C815850Vsi("userFollowStatusChange", jSONObject));
        }
    }
}
