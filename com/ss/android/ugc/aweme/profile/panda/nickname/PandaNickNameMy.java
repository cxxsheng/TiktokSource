package com.ss.android.ugc.aweme.profile.panda.nickname;

import X.C0BJT;
import X.C0HHR;
import X.C0T9N;
import X.C10IO;
import X.C10M9;
import X.C2191008bR;
import X.C539690KzM;
import X.C853780XUn;
import X.C854730XYe;
import X.C854770XYi;
import X.C854790XYk;
import X.InterfaceC854850XYq;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS158S0100000_20;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.HtsAccountSwitchEntranceScene;
import com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher.IHtsAccountSwitchService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.experiment.EnableShowSwitchAccountEntranceMinCount;
import com.ss.android.ugc.aweme.profile.experiment.ProfileDotFixSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeKeva;
import com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeViewModel;
import com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditActivity;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.util.EasySwitchAccountHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class PandaNickNameMy extends C10IO {
    public DuxImageView A;
    public View B;
    public C854790XYk F;
    public boolean G;
    public C854730XYe H;
    public ImageView n;
    public View o;
    public View p;
    public View q;
    public ImageView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f11831t;
    public DuxBadgeView u;
    public DuxBadgeView v;
    public TextView w;
    public boolean x;
    public View z;

    /* renamed from: m, reason: collision with root package name */
    public final String f11830m = "PandaNickNameMy";
    public final Lazy y = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 599));
    public final int C = R.color.__res_0x7f060096;
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 598));
    public final C854770XYi E = new IAccountUserService.IAccountUserChangeListener() { // from class: X.0XYi
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "PandaNickNameMy";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
            Intrinsics.checkNotNullParameter(user, "user");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User oldUser, User newUser) {
            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
            Intrinsics.checkNotNullParameter(newUser, "newUser");
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User newUser) {
            Intrinsics.checkNotNullParameter(newUser, "newUser");
            PandaNickNameMy pandaNickNameMy = this.a;
            pandaNickNameMy.f = newUser;
            pandaNickNameMy.LJJZ(newUser);
        }
    };
    public final Lazy I = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(537));

    @Override // X.C10IO
    public final int LJJZZIII() {
        return R.layout.__res_0x7f0d2b8f;
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.f11830m;
    }

    public final boolean LJLJI() {
        IHtsAccountSwitchService iHtsAccountSwitchService = (IHtsAccountSwitchService) this.I.getValue();
        if (iHtsAccountSwitchService != null && iHtsAccountSwitchService.canShowAccountSwitchEntrance(HtsAccountSwitchEntranceScene.ICON)) {
            return true;
        }
        return false;
    }

    public final void LJLJJLL() {
        DuxBadgeView duxBadgeView = this.u;
        if (duxBadgeView != null) {
            duxBadgeView.setVisibility(8);
        }
        DuxBadgeView duxBadgeView2 = this.v;
        if (duxBadgeView2 != null) {
            duxBadgeView2.hide();
        }
    }

    public final boolean LJLJL() {
        DuxBadgeView duxBadgeView = this.u;
        if (duxBadgeView != null && duxBadgeView.getVisibility() == 0) {
            return true;
        }
        DuxBadgeView duxBadgeView2 = this.v;
        if (duxBadgeView2 != null && duxBadgeView2.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean LJLIL() {
        if (AccountProxyService.userService().allUidList().size() >= EnableShowSwitchAccountEntranceMinCount.LIZ()) {
            AccountProxyService.loginService().LJIILIIL();
            return true;
        }
        LJLJJLL();
        ImageView imageView = this.n;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View view = this.o;
        if (view != null) {
            view.setVisibility(8);
        }
        this.x = false;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJLLILLLL() {
        /*
            r6 = this;
            int r0 = com.ss.android.ugc.aweme.profile.experiment.EasySwitchAccountExperiment.LIZ()
            r5 = 1
            r3 = 0
            if (r0 == r5) goto Lf
            int r1 = com.ss.android.ugc.aweme.profile.experiment.EasySwitchAccountExperiment.LIZ()
            r0 = 2
            if (r1 != r0) goto L6c
        Lf:
            com.ss.android.ugc.aweme.account.service.ILoginService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.loginService()
            r0.LJIILIIL()
            boolean r0 = com.ss.android.ugc.aweme.profile.experiment.EasySwitchAccountExperiment.LIZIZ()
            if (r0 == 0) goto L6c
            r4 = 1
        L1d:
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L3c
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            boolean r0 = X.C0VVM.LIZ()
            if (r0 == 0) goto L6a
            r6.x = r5
        L37:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.value = r0
            r4 = r5
        L3c:
            r2.getCallResult()
            com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment r0 = r6.LJJJIL()
            android.os.Bundle r2 = r0.getArguments()
            if (r2 == 0) goto L68
            java.lang.String r0 = "from"
            java.lang.String r1 = r2.getString(r0)
            java.lang.String r0 = "from_main"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 != 0) goto L6e
            java.lang.String r0 = "show_quick_switch_account"
            java.lang.String r1 = r2.getString(r0)
        L5d:
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6e
            r6.x = r3
            return r3
        L68:
            r1 = 0
            goto L5d
        L6a:
            r5 = r4
            goto L37
        L6c:
            r4 = 0
            goto L1d
        L6e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy.LJLLILLLL():boolean");
    }

    public final void LJLIIL(int i) {
        View view;
        View view2 = this.q;
        if ((view2 != null && view2.getVisibility() == i) || (view = this.q) == null) {
            return;
        }
        view.setVisibility(i);
    }

    public final void LJLLJ(Integer num) {
        int iIntValue;
        C854790XYk c854790XYk;
        MultiAccountNoticeViewModel multiAccountNoticeViewModel;
        if (!LJLJI() && MultiAccountNoticeKeva.LIZ().getBoolean("should_show_notice", true)) {
            if (num == null || !LJLJL()) {
                this.G = true;
            }
            if ((num != null || ((multiAccountNoticeViewModel = (MultiAccountNoticeViewModel) this.D.getValue()) != null && (num = Integer.valueOf(multiAccountNoticeViewModel.Yk1())) != null)) && (iIntValue = num.intValue()) > 0 && (c854790XYk = this.F) != null) {
                c854790XYk.LIZLLL(new C853780XUn("number", iIntValue, null, null, null, 60), "", false);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [T, kotlin.Unit] */
    @Override // X.C10IO
    public final boolean LJJLJ(User user) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        final boolean z;
        DuxBadgeView duxBadgeView;
        DuxBadgeView duxBadgeView2;
        String strLIZIZ;
        int iLJIILIIL;
        DuxBadgeView duxBadgeView3;
        DuxBadgeView duxBadgeView4;
        Intrinsics.checkNotNullParameter(user, "user");
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI == null) {
            return false;
        }
        boolean zLJJLJ = super.LJJLJ(user);
        RelationLog.i(this.f11830m, "appendIconAfterNickname");
        C2191008bR c2191008bR = null;
        if (!LJLLILLLL()) {
            ImageView imageView = this.n;
            if (imageView != null && imageView.getVisibility() == 0) {
                ImageView imageView2 = this.n;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                View view = this.o;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
            DuxBadgeView duxBadgeView5 = this.u;
            if (duxBadgeView5 != null && duxBadgeView5.getVisibility() == 0 && (duxBadgeView4 = this.u) != null) {
                duxBadgeView4.setVisibility(8);
            }
            DuxBadgeView duxBadgeView6 = this.v;
            if (duxBadgeView6 != null && duxBadgeView6.getVisibility() == 0 && (duxBadgeView3 = this.v) != null) {
                duxBadgeView3.setVisibility(8);
            }
            LJLIIL(8);
            RelationLog.i(this.f11830m, "displayAccountSwitch -> false");
            z = false;
        } else {
            View view2 = this.d;
            if (view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nnb);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            ImageView imageView3 = this.n;
            if (imageView3 != null) {
                imageView3.setBackgroundResource(0);
            }
            View view3 = (View) this.y.getValue();
            if (view3 != null) {
                view3.setVisibility(0);
            }
            ImageView imageView4 = this.n;
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.__res_0x7f085097);
            }
            if (LJLJI()) {
                ImageView imageView5 = this.n;
                if (imageView5 != null) {
                    imageView5.setVisibility(8);
                }
                LJLIIL(0);
                View view4 = this.q;
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS43S0100000_6(this, 554));
                }
            } else {
                ImageView imageView6 = this.n;
                if (imageView6 != null) {
                    DuxBadgeView duxBadgeView7 = this.u;
                    if (duxBadgeView7 != null && duxBadgeView7.getVisibility() == 0) {
                        i = 8;
                    } else {
                        i = 0;
                    }
                    imageView6.setVisibility(i);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView6, new ACListenerS43S0100000_6(this, 555));
                }
                LJLIIL(8);
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            if (!LJLJL()) {
                View view5 = this.d;
                if (view5 != null) {
                    duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.rnc);
                } else {
                    duxBadgeView = null;
                }
                this.u = duxBadgeView;
                View view6 = this.d;
                if (view6 != null) {
                    duxBadgeView2 = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.sb6);
                } else {
                    duxBadgeView2 = null;
                }
                this.v = duxBadgeView2;
                DuxBadgeView duxBadgeView8 = this.u;
                if (duxBadgeView8 != null) {
                    duxBadgeView8.setMode(2);
                }
                DuxBadgeView duxBadgeView9 = this.u;
                if (duxBadgeView9 != null) {
                    duxBadgeView9.LJJ(12.0f, 20);
                }
                DuxBadgeView duxBadgeView10 = this.u;
                if (duxBadgeView10 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxBadgeView10, new ACListenerS43S0100000_6(this, 556));
                }
                if (LJLIL()) {
                    LJLLJ(null);
                }
            }
            RelationLog.i(this.f11830m, "displayAccountSwitch -> true");
            z = true;
        }
        FragmentActivity fragmentActivityLJJIJIIJI2 = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI2 != null && !zLJJLJ && user.nicknameUpdateReminder() && !C10M9.LIZ(fragmentActivityLJJIJIIJI2, user, false)) {
            RelationLog.i(this.f11830m, "show default name edit guide");
            Keva keva = C539690KzM.LIZ;
            if (RelationService.INSTANCE.isShowProfileNameGuide()) {
                strLIZIZ = ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.DEFAULT_NICKNAME);
                DmtTextView dmtTextView = this.e;
                if (dmtTextView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZIZ);
                    sb.append(fragmentActivityLJJIJIIJI2.getString(R.string.__res_0x7f116d4a));
                    dmtTextView.setContentDescription(StringBuilderCache.release(sb));
                }
            } else {
                strLIZIZ = UserNameUtils.LIZIZ(user, "");
                String strLIZ = ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.DEFAULT_NICKNAME);
                DmtTextView dmtTextView2 = this.e;
                if (dmtTextView2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLIZIZ);
                    sb2.append(',');
                    sb2.append(strLIZ);
                    sb2.append(fragmentActivityLJJIJIIJI2.getString(R.string.__res_0x7f116d4a));
                    dmtTextView2.setContentDescription(StringBuilderCache.release(sb2));
                }
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strLIZIZ);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI2, R.color.__res_0x7f060096);
            if (ProfileLargeFontRefineExp.LIZ()) {
                iLJIILIIL = ProfileLargeFontModeUtil.LIZ.LIZIZ(24, 4, 7);
            } else {
                ProfileLargeFontModeUtil.LIZ.getClass();
                iLJIILIIL = ProfileLargeFontModeUtil.LJIILIIL(24);
            }
            Drawable drawableLIZLLL = PandaViewUtils.LIZLLL(fragmentActivityLJJIJIIJI2, R.drawable.__res_0x7f085068, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, iLJIILIIL, iLJIILIIL);
            spannableStringBuilder.append((CharSequence) " _");
            if (drawableLIZLLL != null) {
                c2191008bR = new C2191008bR(drawableLIZLLL, 0);
                c2191008bR.a = -4;
            }
            spannableStringBuilder.setSpan(c2191008bR, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            DmtTextView dmtTextView3 = this.e;
            if (dmtTextView3 != null) {
                dmtTextView3.setText(spannableStringBuilder);
            }
            DmtTextView dmtTextView4 = this.e;
            if (dmtTextView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS43S0100000_6(this, 553));
            }
            DmtTextView dmtTextView5 = this.e;
            if (dmtTextView5 != null) {
                dmtTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI2, this.C));
            }
            return true;
        }
        DmtTextView dmtTextView6 = this.e;
        if (dmtTextView6 != null) {
            dmtTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, this.j));
        }
        DmtTextView dmtTextView7 = this.e;
        if (dmtTextView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView7, new View.OnClickListener() { // from class: X.0L5T
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    ViewEventTracker.onViewClick(view7);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view7);
                    } else {
                        OperateMonitor.onClick(view7, C0L5T.class.getName());
                        LIZ(this, view7);
                    }
                }

                public static void LIZ(C0L5T c0l5t, View view7) {
                    String str;
                    Float fValueOf;
                    PandaNickNameMy pandaNickNameMy = c0l5t.a;
                    boolean z2 = z;
                    pandaNickNameMy.getClass();
                    String simpleName = null;
                    if (!NoDoubleClickUtils.isDoubleClick(view7)) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                        if (z2) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        eventMapBuilderNewBuilder.appendParam("if_multi_account", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_nickname", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy", "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy", "onNicknameClick", "(Landroid/view/View;Z)V", "0");
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("enter_method", "click_nickname");
                        eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
                        User user2 = pandaNickNameMy.f;
                        if (user2 != null) {
                            fValueOf = Float.valueOf(user2.getProfileCompletion());
                        } else {
                            fValueOf = null;
                        }
                        eventMapBuilderNewBuilder2.appendParam("profile_infor_value", fValueOf);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_profile", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy", "com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy", "onNicknameClick", "(Landroid/view/View;Z)V", "0");
                        FragmentActivity fragmentActivityLJJIJIIJI3 = pandaNickNameMy.LJJIJIIJI();
                        C0VSS c0vss = new C0VSS();
                        c0vss.LIZ.putString("enter_from", "personal_homepage");
                        c0vss.LIZ.putString("enter_method", "click_button");
                        c0vss.LIZ.putString("profile_edit_enter_method", "profile_edit_button");
                        c0vss.LIZ.putString("show_edit_flow", ProfileManager.VERSION);
                        c0vss.LIZ.putBoolean("need_right_to_left_enter_anim", true);
                        ProfileEditActivity.X3(fragmentActivityLJJIJIIJI3, c0vss.LIZ);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ2 = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(c0l5t.toString());
                            sb3.append(',');
                            if (view7 != null) {
                                simpleName = view7.getClass().getSimpleName();
                            }
                            sb3.append(simpleName);
                            sb3.append(',');
                            sb3.append(strLIZ2);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.nic.PandaNickNameMy$appendIconAfterNickname$1", "com_ss_android_ugc_aweme_profile_panda_nickname_PandaNickNameMy$appendIconAfterNickname$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        DmtTextView dmtTextView8 = this.e;
        if (dmtTextView8 != null) {
            dmtTextView8.setClickable(true);
        }
        View view7 = this.d;
        if (view7 != null) {
            view7.requestLayout();
        }
        View view8 = this.d;
        if (view8 != null) {
            view8.invalidate();
        }
        return zLJJLJ;
    }

    @Override // X.C10IO
    public final void LJLIIIL(User user, String name) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(name, "name");
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            dmtTextView.setContentDescription(name);
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public final void LJLL(View view, String str) {
        Map<String, Triple<Long, Boolean, Integer>> mapEmptyMap;
        if (LJLJL()) {
            MultiAccountNoticeKeva.LIZ().storeBoolean("should_show_notice", false);
        }
        C854790XYk c854790XYk = this.F;
        if (c854790XYk != null) {
            c854790XYk.LIZLLL(null, "", true);
        }
        if (LJLJI()) {
            LJLIIL(0);
            ImageView imageView = this.n;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
        } else {
            ImageView imageView2 = this.n;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            LJLIIL(8);
        }
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
            MultiAccountNoticeViewModel multiAccountNoticeViewModel = (MultiAccountNoticeViewModel) this.D.getValue();
            if (multiAccountNoticeViewModel == null || (mapEmptyMap = multiAccountNoticeViewModel.a) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            EasySwitchAccountHelper.LIZIZ(fragmentActivityLJJIJIIJI, "click_icon", mapEmptyMap, LJLJL(), str);
        }
        LJLJJLL();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0XYe, X.0XYq] */
    @Override // X.C10IO, X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        ImageView imageView;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ImageView imageView3;
        DuxBadgeView duxBadgeView;
        DuxBadgeView duxBadgeView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        DuxImageView duxImageView;
        MultiAccountNoticeViewModel multiAccountNoticeViewModel;
        MutableLiveData<Integer> mutableLiveData;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewLJJJJZI = super.LJJJJZI(viewGroup, activity);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
        if (viewLJJJJZI != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJZI, R.id._39f_res_0x7f0ac3f2);
        } else {
            imageView = null;
        }
        this.r = imageView;
        if (viewLJJJJZI != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJZI, R.id.r_9_res_0x7f0a787d);
        } else {
            textView = null;
        }
        this.w = textView;
        ImageView imageView4 = this.r;
        if (imageView4 != null) {
            LayoutParamExtensionsKt.LIZLLL(imageView4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        ImageView imageView5 = this.r;
        if (imageView5 != null) {
            LayoutParamExtensionsKt.setLayoutWidth(imageView5, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        ImageView imageView6 = this.r;
        if (imageView6 != null) {
            LayoutParamExtensionsKt.setLayoutMarginLeft(imageView6, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        if (viewLJJJJZI != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJJJJZI, R.id._39e_res_0x7f0ac3f1);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.d;
        if (view != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nm__res_0x7f0a5b92);
        } else {
            imageView2 = null;
        }
        this.n = imageView2;
        ImageView imageView7 = this.r;
        if (imageView7 != null) {
            imageView7.setVisibility(8);
        }
        View view2 = this.s;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        int iRoundToInt = 0;
        if (fragmentActivityLJJIJIIJI != null) {
            View view3 = this.d;
            if (view3 != null) {
                viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.rx5);
            } else {
                viewGroup2 = null;
            }
            this.f11831t = viewGroup2;
            if (viewGroup2 != null) {
                LayoutParamExtensionsKt.LJII(0, viewGroup2);
            }
            DmtTextView dmtTextView = this.e;
            if (dmtTextView != null) {
                LayoutParamExtensionsKt.LJII(0, dmtTextView);
            }
            DmtTextView dmtTextView2 = this.e;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, this.j));
            }
            DmtTextView dmtTextView3 = this.e;
            if (dmtTextView3 != null) {
                dmtTextView3.setEllipsize(TextUtils.TruncateAt.END);
            }
            DmtTextView dmtTextView4 = this.e;
            if (dmtTextView4 != null) {
                dmtTextView4.setTypeface(null, 1);
            }
            ViewGroup viewGroup3 = this.f11831t;
            if (viewGroup3 != null) {
                viewGroup3.setPadding(0, 0, 0, 0);
            }
        }
        LJJLIIIJILLIZJL(new ByteXGenericLifecycleObserver() { // from class: X.0XYj
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_CREATE) {
                    onCreate();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            public final void onCreate() {
                AccountProxyService.userService().addUserChangeListener(this.a.E);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                AccountProxyService.userService().removeUserChangeListener(this.a.E);
                if (ProfileDotFixSetting.LIZIZ) {
                    ProfileDotManager.a.LJJII("multi_account", ProfileDotBusiness.PROFILE_MULTI_ACCOUNT, this.a.H);
                    this.a.H = null;
                }
            }
        });
        LJJLIIJ(new AObjectS158S0100000_20(this, 77));
        if (LJJJIL() != null && (multiAccountNoticeViewModel = (MultiAccountNoticeViewModel) this.D.getValue()) != null && (mutableLiveData = multiAccountNoticeViewModel.b) != null) {
            BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
            Intrinsics.checkNotNull(basePandaFragmentLJJJIL);
            mutableLiveData.observe(basePandaFragmentLJJJIL, new C0BJT(new ALambdaS904S0100000_20(this, 274)));
        }
        View view4 = this.d;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.zmy);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view5 = this.d;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.kv7);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View view6 = this.d;
        if (view6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.nnb);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
        }
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View view7 = this.d;
        if (view7 != null) {
            imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.nm__res_0x7f0a5b92);
        } else {
            imageView3 = null;
        }
        this.n = imageView3;
        View view8 = this.d;
        if (view8 != null) {
            duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id.rnc);
        } else {
            duxBadgeView = null;
        }
        this.u = duxBadgeView;
        if (duxBadgeView != null) {
            duxBadgeView.setUseDefaultDraw(false);
        }
        DuxBadgeView duxBadgeView3 = this.u;
        if (duxBadgeView3 != null) {
            duxBadgeView3.setMode(2);
        }
        DuxBadgeView duxBadgeView4 = this.u;
        if (duxBadgeView4 != null) {
            duxBadgeView4.LJJ(12.0f, 20);
        }
        View view9 = this.d;
        if (view9 != null) {
            duxBadgeView2 = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.sb6);
        } else {
            duxBadgeView2 = null;
        }
        this.v = duxBadgeView2;
        DuxBadgeView duxBadgeView5 = this.u;
        if (duxBadgeView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxBadgeView5, new ACListenerS43S0100000_6(this, 557));
        }
        DuxBadgeView duxBadgeView6 = this.u;
        if (duxBadgeView6 != null) {
            duxBadgeView6.setImportantForAccessibility(1);
        }
        ?? r9 = new InterfaceC854850XYq() { // from class: X.0XYe
            @Override // X.InterfaceC854850XYq
            public final boolean LJ() {
                return this.LIZ.LJLJL();
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
            /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC854850XYq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C0XTT r15) {
                /*
                    r14 = this;
                    java.lang.String r0 = "result"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                    com.ss.android.ugc.aweme.profile.dot.DotAction r0 = r15.LIZ
                    int[] r1 = X.C853580XTt.LIZ
                    int r0 = r0.ordinal()
                    r1 = r1[r0]
                    r5 = 1
                    if (r1 == r5) goto Lab
                    r0 = 2
                    if (r1 != r0) goto La5
                    com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy r1 = r14.LIZ
                    X.0XUn r0 = r15.LIZIZ
                    r2 = 0
                    if (r0 == 0) goto L93
                    r1.getClass()
                    int r6 = r0.LIZIZ
                    java.lang.String r4 = r0.LIZ
                L23:
                    java.lang.String r0 = "point"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
                    r3 = 8
                    if (r0 == 0) goto L75
                    com.bytedance.dux.badge.DuxBadgeView r0 = r1.u
                    if (r0 == 0) goto L34
                    r0.setVisibility(r3)
                L34:
                    android.widget.ImageView r0 = r1.n
                    if (r0 == 0) goto L3b
                    r0.setVisibility(r2)
                L3b:
                    com.bytedance.dux.badge.DuxBadgeView r0 = r1.v
                    if (r0 == 0) goto L42
                    r0.setVisibility(r2)
                L42:
                    r5 = 0
                L43:
                    boolean r0 = r1.G
                    if (r0 == 0) goto L71
                    if (r5 == 0) goto L72
                    java.lang.String r4 = "normal_dot"
                L4b:
                    java.lang.String r7 = "account_message_notice_show"
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                    java.lang.String r0 = "dot_type"
                    r3.appendParam(r0, r4)
                    if (r5 == 0) goto L59
                    r6 = 0
                L59:
                    java.lang.String r0 = "show_cnt"
                    r3.appendParam(r0, r6)
                    java.util.Map r8 = r3.builder()
                    java.lang.String r9 = "com.ss.android.ugc.aweme.profile.util.EasySwitchAccountMob"
                    java.lang.String r10 = "com.ss.android.ugc.aweme.profile.util.EasySwitchAccountMob"
                    java.lang.String r11 = "accountMessageNoticeShow"
                    java.lang.String r12 = "(IZ)V"
                    java.lang.String r13 = "1"
                    com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
                    r1.G = r2
                L71:
                    return
                L72:
                    java.lang.String r4 = "number_dot"
                    goto L4b
                L75:
                    java.lang.String r0 = "number"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
                    if (r0 == 0) goto L42
                    com.bytedance.dux.badge.DuxBadgeView r0 = r1.u
                    if (r0 == 0) goto L84
                    r0.LJJIFFI(r6)
                L84:
                    android.widget.ImageView r0 = r1.n
                    if (r0 == 0) goto L8b
                    r0.setVisibility(r3)
                L8b:
                    com.bytedance.dux.badge.DuxBadgeView r0 = r1.v
                    if (r0 == 0) goto L43
                    r0.hide()
                    goto L43
                L93:
                    kotlin.Lazy r0 = r1.D
                    java.lang.Object r0 = r0.getValue()
                    com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeViewModel r0 = (com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeViewModel) r0
                    if (r0 == 0) goto La3
                    int r6 = r0.Yk1()
                La1:
                    r4 = 0
                    goto L23
                La3:
                    r6 = 0
                    goto La1
                La5:
                    kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
                    r0.<init>()
                    throw r0
                Lab:
                    com.ss.android.ugc.aweme.profile.panda.nickname.PandaNickNameMy r0 = r14.LIZ
                    r0.LJLJJLL()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C854730XYe.LIZJ(X.0XTT):void");
            }
        };
        this.H = r9;
        this.F = ProfileDotManager.a.LJJIJIIJIL("multi_account", ProfileDotBusiness.PROFILE_MULTI_ACCOUNT, r9);
        final FragmentActivity fragmentActivityLJJIJIIJI2 = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI2 != null) {
            C0T9N c0t9n = new C0T9N() { // from class: X.0XYf
                @Override // X.C0T9N
                public final void LIZ(View view10, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                    if (this.LIZ.LJLJL()) {
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.setContentDescription("切换账号，用户名有未读消息");
                        }
                        DuxBadgeView duxBadgeView7 = this.LIZ.u;
                        if (duxBadgeView7 != null && duxBadgeView7.getVisibility() == 0 && accessibilityNodeInfoCompat != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("切换账号，用户名有");
                            DuxBadgeView duxBadgeView8 = this.LIZ.u;
                            Intrinsics.checkNotNull(duxBadgeView8);
                            sb.append((Object) duxBadgeView8.getText());
                            sb.append("条未读消息");
                            accessibilityNodeInfoCompat.setContentDescription(StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    if (accessibilityNodeInfoCompat != null) {
                        accessibilityNodeInfoCompat.setContentDescription(fragmentActivityLJJIJIIJI2.getString(R.string.__res_0x7f1170af));
                    }
                }
            };
            C0HHR.LJ(this.n, c0t9n);
            C0HHR.LJ(this.u, c0t9n);
        }
        RelationService relationService = RelationService.INSTANCE;
        if (relationService.qrService().LIZLLL()) {
            View view10 = this.d;
            if (view10 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.u_l);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
            }
            this.z = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View view11 = this.d;
            if (view11 != null) {
                duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view11, R.id.neg);
            } else {
                duxImageView = null;
            }
            this.A = duxImageView;
            View view12 = this.d;
            if (view12 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view12, R.id._398_res_0x7f0ac40f);
            }
            this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            View view13 = this.z;
            if (view13 != null) {
                view13.setVisibility(0);
                ViewExtensionFunctionsKt.onDebounceClick(500L, view13, new ALambdaS922S0100000_38(this, 713));
            }
            DuxImageView duxImageView2 = this.A;
            if (duxImageView2 != null) {
                duxImageView2.setImageDrawable(relationService.qrService().LJII(LJJIJIIJI()));
            }
            View view14 = this.B;
            if (view14 != null) {
                view14.setVisibility(0);
            }
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            DmtTextView dmtTextView5 = this.e;
            if (dmtTextView5 != null) {
                dmtTextView5.setTextSize(0, ProfileLargeFontModeUtil.LIZ.LIZIZ(22, 2, 3));
            }
            TextView textView2 = this.w;
            if (textView2 != null) {
                textView2.setTextSize(0, ProfileLargeFontModeUtil.LIZ.LIZIZ(22, 2, 3));
            }
            ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
            profileLargeFontModeUtil.LJI(32, 3, 6, this.n);
            int iLIZIZ = profileLargeFontModeUtil.LIZIZ(32, 3, 6);
            View view15 = this.p;
            if (view15 != null) {
                LayoutParamExtensionsKt.LIZLLL(view15, iLIZIZ);
                LayoutParamExtensionsKt.setLayoutWidth(view15, iLIZIZ);
            }
            View view16 = this.o;
            if (view16 != null) {
                LayoutParamExtensionsKt.LIZLLL(view16, iLIZIZ);
                if (!relationService.qrService().LIZLLL()) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                LayoutParamExtensionsKt.setLayoutWidth(view16, iRoundToInt + iLIZIZ);
            }
            ImageView imageView8 = this.r;
            if (imageView8 != null) {
                LayoutParamExtensionsKt.LIZLLL(imageView8, iLIZIZ);
                LayoutParamExtensionsKt.setLayoutWidth(imageView8, iLIZIZ);
            }
            View view17 = this.s;
            if (view17 != null) {
                LayoutParamExtensionsKt.LIZLLL(view17, iLIZIZ);
                LayoutParamExtensionsKt.setLayoutWidth(view17, iLIZIZ + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        } else {
            DmtTextView dmtTextView6 = this.e;
            if (dmtTextView6 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                dmtTextView6.setTextSize(0, ProfileLargeFontModeUtil.LJIILIIL(22));
            }
            TextView textView3 = this.w;
            if (textView3 != null) {
                ProfileLargeFontModeUtil.LIZ.getClass();
                textView3.setTextSize(0, ProfileLargeFontModeUtil.LJIILIIL(22));
            }
            ProfileLargeFontModeUtil.LIZ.LIZLLL(32, this.n);
            View view18 = this.p;
            if (view18 != null) {
                LayoutParamExtensionsKt.LIZLLL(view18, ProfileLargeFontModeUtil.LJIILIIL(32));
                LayoutParamExtensionsKt.setLayoutWidth(view18, ProfileLargeFontModeUtil.LJIILIIL(32));
            }
            View view19 = this.o;
            if (view19 != null) {
                LayoutParamExtensionsKt.LIZLLL(view19, ProfileLargeFontModeUtil.LJIILIIL(32));
                int iLJIILIIL = ProfileLargeFontModeUtil.LJIILIIL(32);
                if (!relationService.qrService().LIZLLL()) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                LayoutParamExtensionsKt.setLayoutWidth(view19, iLJIILIIL + iRoundToInt);
            }
            ImageView imageView9 = this.r;
            if (imageView9 != null) {
                LayoutParamExtensionsKt.LIZLLL(imageView9, ProfileLargeFontModeUtil.LJIILIIL(32));
                LayoutParamExtensionsKt.setLayoutWidth(imageView9, ProfileLargeFontModeUtil.LJIILIIL(32));
            }
            View view20 = this.s;
            if (view20 != null) {
                LayoutParamExtensionsKt.LIZLLL(view20, ProfileLargeFontModeUtil.LJIILIIL(32));
                LayoutParamExtensionsKt.setLayoutWidth(view20, ProfileLargeFontModeUtil.LJIILIIL(32) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        DuxImageView duxImageView3 = this.A;
        if (duxImageView3 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            LayoutParamExtensionsKt.LIZLLL(duxImageView3, ProfileLargeFontModeUtil.LJIILIIL(36));
            LayoutParamExtensionsKt.setLayoutWidth(duxImageView3, ProfileLargeFontModeUtil.LJIILIIL(36));
        }
        View view21 = this.B;
        if (view21 != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            LayoutParamExtensionsKt.LIZLLL(view21, ProfileLargeFontModeUtil.LJIILIIL(36));
            LayoutParamExtensionsKt.setLayoutWidth(view21, ProfileLargeFontModeUtil.LJIILIIL(36) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return viewLJJJJZI;
    }
}
