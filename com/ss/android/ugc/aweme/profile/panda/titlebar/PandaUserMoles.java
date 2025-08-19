package com.ss.android.ugc.aweme.profile.panda.titlebar;

import X.C0XZ1;
import X.C0XZ3;
import X.C0XZ8;
import X.C0XZM;
import X.C10W6;
import X.C1328290kYq;
import X.C194759111m;
import X.C564520LyJ;
import X.C817760Vvn;
import X.InterfaceC817150Vuo;
import Y.ACListenerS57S0100000_20;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserSpecialStateStruct;
import com.ss.android.ugc.aweme.profile.panda.PandaAdBottomContainer;
import com.ss.android.ugc.aweme.profile.panda.titlebar.PandaUserMoles;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleBackBtn;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleCloseBtn;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleEnterProfileBtn;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreBtn;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleSearchBtn;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes14.dex */
public final class PandaUserMoles extends PandaMoles {
    public final List<Class<? extends C0XZ1>> B;
    public final Lazy C;
    public boolean D;

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles, X.C10TV
    public final String LJJIJIL() {
        return "PandaUserMoles";
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles
    public final List<Class<? extends C0XZ1>> LJJZ() {
        return this.B;
    }

    public final LinearLayout LJZL() {
        return (LinearLayout) this.C.getValue();
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles
    public final void LJLLL() {
        if (LJJJLZIJ()) {
            C0XZ3.LIZIZ(LJJIJIIJI(), false);
        }
        LJZI();
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles
    public final void onResume() {
        super.onResume();
        if (LJJJLZIJ()) {
            C0XZ3.LIZIZ(LJJIJIIJI(), false);
        }
        LJZI();
    }

    public PandaUserMoles() {
        List<Class<? extends C0XZ1>> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(MoleBackBtn.class, C0XZM.class, MoleQuickTop.class, C0XZ8.class, MoleSearchBtn.class, MoleMoreBtn.class);
        if (IPadMultiScreenDelegate.INSTANCE.LIZ()) {
            listMutableListOf.add(MoleEnterProfileBtn.class);
            listMutableListOf.add(MoleCloseBtn.class);
        }
        this.B = listMutableListOf;
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 616));
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles, X.C10TV
    public final void LJJIIZI() {
        View viewLJLIIL;
        super.LJJIIZI();
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI != null) {
            if (this.D) {
                View viewLJLIIL2 = LJLIIL();
                if (viewLJLIIL2 != null) {
                    viewLJLIIL2.setAlpha(0.0f);
                }
                ImmersionBar.with(fragmentActivityLJJIJIIJI).statusBarAlpha(0.0f);
            }
            this.D = false;
        }
        FragmentActivity fragmentActivityLJJIJIIJI2 = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI2 != null && !TiktokSkinHelper.isNightMode() && (viewLJLIIL = LJLIIL()) != null) {
            viewLJLIIL.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI2, R.color.BGPrimary));
        }
        View viewLJLIIL3 = LJLIIL();
        if (viewLJLIIL3 != null) {
            viewLJLIIL3.setAlpha(0.0f);
        }
    }

    public final void LJZI() {
        LinearLayout linearLayoutLJZL;
        View viewLJLIIL;
        Float fValueOf;
        if (LJJJLZIJ() && (viewLJLIIL = LJLIIL()) != null && viewLJLIIL.getVisibility() == 0) {
            View viewLJLIIL2 = LJLIIL();
            if (viewLJLIIL2 != null) {
                fValueOf = Float.valueOf(viewLJLIIL2.getAlpha());
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, 1.0f)) {
                C0XZ3.LIZ(LJJIJIIJI(), this.x, true);
            }
        }
        if (LJJJLZIJ() && LJZL() != null && (linearLayoutLJZL = LJZL()) != null && linearLayoutLJZL.getVisibility() == 0) {
            C0XZ3.LIZIZ(LJJIJIIJI(), true);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles
    public final void LJLIL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextTitleBar textTitleBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LinearLayout linearLayoutLJZL = LJZL();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (linearLayoutLJZL != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayoutLJZL, R.id.lvd);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextTitleBar) {
            textTitleBar = (TextTitleBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            textTitleBar = null;
        }
        if (textTitleBar != null) {
            textTitleBar.setUseBackIcon(true);
        }
        if (textTitleBar != null) {
            textTitleBar.showLine(false);
            textTitleBar.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0XZA
                @Override // X.InterfaceC817150Vuo
                public final void onEndBtnClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // X.InterfaceC817150Vuo
                public final void onBackClick(View view) {
                    C0XZC c0xzcNh;
                    FragmentActivity fragmentActivityLJJIJIIJI;
                    Intrinsics.checkNotNullParameter(view, "view");
                    PandaUserMoles pandaUserMoles = this.a;
                    pandaUserMoles.getClass();
                    IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                    if (iPadMultiScreenDelegate.LIZ() && iPadMultiScreenDelegate.LJI(pandaUserMoles.LJJJIL()) && (fragmentActivityLJJIJIIJI = pandaUserMoles.LJJIJIIJI()) != null) {
                        pandaUserMoles.LJJJIL().f11910m = true;
                        PandaAdBottomContainer pandaAdBottomContainer = (PandaAdBottomContainer) pandaUserMoles.LJJIJ(PandaAdBottomContainer.class);
                        if (pandaAdBottomContainer != null) {
                            pandaAdBottomContainer.x = true;
                        }
                        EventBusWrapper.postSticky(new C0XZB(false));
                        iPadMultiScreenDelegate.LIZJ(fragmentActivityLJJIJIIJI, true, "click_return", null);
                        return;
                    }
                    C19348710g6 c19348710g6LJJJJLL = pandaUserMoles.LJJJJLL();
                    String str = null;
                    if (c19348710g6LJJJJLL != null) {
                        str = c19348710g6LJJJJLL.LIZ;
                    }
                    if (TextUtils.equals(str, "feed_detail")) {
                        C10TZ c10tzLJJIZ = pandaUserMoles.LJJIZ();
                        if (c10tzLJJIZ != null && (c0xzcNh = c10tzLJJIZ.c.Nh()) != null) {
                            pandaUserMoles.LJJJIL().f11910m = true;
                            PandaAdBottomContainer pandaAdBottomContainer2 = (PandaAdBottomContainer) pandaUserMoles.LJJIJ(PandaAdBottomContainer.class);
                            if (pandaAdBottomContainer2 != null) {
                                pandaAdBottomContainer2.x = true;
                            }
                            EventBusWrapper.postSticky(new C0XZB(false));
                            c0xzcNh.onBack();
                            return;
                        }
                        FragmentActivity fragmentActivityLJJIJIIJI2 = pandaUserMoles.LJJIJIIJI();
                        if (fragmentActivityLJJIJIIJI2 == null) {
                            return;
                        }
                        fragmentActivityLJJIJIIJI2.finish();
                        return;
                    }
                    FragmentActivity fragmentActivityLJJIJIIJI3 = pandaUserMoles.LJJIJIIJI();
                    if (fragmentActivityLJJIJIIJI3 == null) {
                        return;
                    }
                    fragmentActivityLJJIJIIJI3.finish();
                }
            });
            textTitleBar.setClickable(true);
        }
        View viewLJLIIL = LJLIIL();
        if (viewLJLIIL != null) {
            viewLJLIIL.setImportantForAccessibility(1);
        }
        View viewLJLIIL2 = LJLIIL();
        if (viewLJLIIL2 != null) {
            viewLJLIIL2.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f110be1));
        }
        C564520LyJ.LIZ(LJLIIL());
        View viewLJLIIL3 = LJLIIL();
        if (viewLJLIIL3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJLIIL3, new ACListenerS57S0100000_20(this, 145));
        }
        Lazy lazy = ProfileDarkBgExp.LIZ;
        View[] viewArr = new View[5];
        viewArr[0] = LJLIIL();
        viewArr[1] = LJJZZIII();
        viewArr[2] = LJZL();
        LinearLayout linearLayoutLJZL2 = LJZL();
        if (linearLayoutLJZL2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayoutLJZL2, R.id.lvd);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        viewArr[3] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LinearLayout linearLayoutLJZL3 = LJZL();
        if (linearLayoutLJZL3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayoutLJZL3, R.id.ltw);
        }
        viewArr[4] = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ProfileDarkBgExp.LIZIZ(CollectionsKt__CollectionsKt.listOf((Object[]) viewArr));
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onUrgeEvent(C194759111m c194759111m) {
        C0XZ8 c0xz8 = (C0XZ8) LJJLJLI(C0XZ8.class);
        if (c0xz8 != null) {
            c0xz8.onUrgeEvent(c194759111m);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVisitorEvent(C1328290kYq event) {
        Object next;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 5) {
            Iterator it = ((ArrayList) this.q).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getClass(), C0XZM.class)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0XZ1 c0xz1 = (C0XZ1) next;
            if (c0xz1 != null) {
                LJLJL(c0xz1);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles, X.C10TV
    public final void LJJJZ(User user) {
        FragmentActivity fragmentActivityLJJIJIIJI;
        UserSpecialStateStruct userSpecialStateStruct;
        Intrinsics.checkNotNullParameter(user, "user");
        super.LJJJZ(user);
        this.D = C10W6.LJJI(user);
        if (LJZL() != null && (fragmentActivityLJJIJIIJI = LJJIJIIJI()) != null) {
            if ((user.userDeleted || user.showEmptyProfile) && (userSpecialStateStruct = user.specialStateInfo) != null) {
                Intrinsics.checkNotNull(userSpecialStateStruct);
                if (userSpecialStateStruct.specialState == 1) {
                    int statusBarHeight = StatusBarUtils.getStatusBarHeight(fragmentActivityLJJIJIIJI);
                    LinearLayout linearLayoutLJZL = LJZL();
                    Intrinsics.checkNotNull(linearLayoutLJZL);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayoutLJZL, R.id.ltw).getLayoutParams().height = statusBarHeight;
                    StatusBarUtil.setStatusBarColor(fragmentActivityLJJIJIIJI, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragmentActivityLJJIJIIJI.getResources(), R.color.transparent));
                    C0XZ3.LIZIZ(fragmentActivityLJJIJIIJI, true);
                    LinearLayout linearLayoutLJZL2 = LJZL();
                    Intrinsics.checkNotNull(linearLayoutLJZL2);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayoutLJZL2, R.id.ltm);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    DmtStatusView dmtStatusView = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    dmtStatusView.reset();
                    DmtStatusView.Builder builder = new DmtStatusView.Builder(fragmentActivityLJJIJIIJI);
                    DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(fragmentActivityLJJIJIIJI);
                    UserSpecialStateStruct userSpecialStateStruct2 = user.specialStateInfo;
                    Intrinsics.checkNotNull(userSpecialStateStruct2);
                    builder2.LJFF(userSpecialStateStruct2.title);
                    UserSpecialStateStruct userSpecialStateStruct3 = user.specialStateInfo;
                    Intrinsics.checkNotNull(userSpecialStateStruct3);
                    builder2.LIZJ(userSpecialStateStruct3.content);
                    builder2.LIZLLL(R.drawable.__res_0x7f0840bf);
                    builder.setEmptyViewStatus(builder2.build());
                    dmtStatusView.setBuilder(builder);
                    LinearLayout linearLayoutLJZL3 = LJZL();
                    Intrinsics.checkNotNull(linearLayoutLJZL3);
                    linearLayoutLJZL3.setVisibility(0);
                    dmtStatusView.setVisibility(0);
                    dmtStatusView.showEmpty();
                    return;
                }
            }
            LinearLayout linearLayoutLJZL4 = LJZL();
            Intrinsics.checkNotNull(linearLayoutLJZL4);
            linearLayoutLJZL4.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.panda.titlebar.PandaMoles
    public final void LJLLI(float f, int i, int i2) {
        boolean z;
        super.LJLLI(f, i, i2);
        if (i >= 0) {
            View viewLJLIIL = LJLIIL();
            if (viewLJLIIL != null) {
                viewLJLIIL.setAlpha(f);
            }
            View viewLJLIIL2 = LJLIIL();
            if (f == 1.0f) {
                z = true;
            } else {
                z = false;
            }
            if (viewLJLIIL2 != null) {
                viewLJLIIL2.setClickable(z);
                viewLJLIIL2.setEnabled(z);
            }
            if (LJL() != null) {
                View viewLJL = LJL();
                Intrinsics.checkNotNull(viewLJL);
                viewLJL.setAlpha(Math.min(Math.max(0.0f, 1 - f), 1.0f));
            }
            View viewLJJZZIII = LJJZZIII();
            if (viewLJJZZIII != null) {
                viewLJJZZIII.setAlpha(f);
            }
        }
    }
}
