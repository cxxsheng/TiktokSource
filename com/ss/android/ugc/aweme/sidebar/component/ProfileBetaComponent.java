package com.ss.android.ugc.aweme.sidebar.component;

import X.C0XF7;
import X.C0XTN;
import X.C19512111Fk;
import X.C2397761Imx;
import X.C849860XFl;
import X.C852090XOa;
import X.C853780XUn;
import X.InterfaceC535510Ksc;
import X.InterfaceC828980WXd;
import X.InterfaceC854850XYq;
import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.setting.InAppUpdateServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ProfileBetaComponent extends C852090XOa {
    public final Lazy q;
    public final Lazy r;
    public InterfaceC535510Ksc s;

    /* renamed from: t, reason: collision with root package name */
    public C0XTN f12672t;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0XTN] */
    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIIZI() {
        super.LJJIIZI();
        this.f12672t = new InterfaceC854850XYq() { // from class: X.0XTN
            @Override // X.InterfaceC854850XYq
            public final boolean LJ() {
                return this.LIZ.LJJJLIIL();
            }

            @Override // X.InterfaceC854850XYq
            public final void LIZJ(C0XTT result) {
                Intrinsics.checkNotNullParameter(result, "result");
                int i = C0XTO.LIZ[result.LIZ.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.LIZ.LJJJLZIJ(true);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                this.LIZ.LJJJLZIJ(false);
            }
        };
        this.s = C19512111Fk.LIZIZ.getIProfileDotManager().LJJIJIIJIL("slide_setting_more_func_outer_test", ProfileDotBusiness.OUTER_TEST, this.f12672t);
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        C0XTN c0xtn = this.f12672t;
        profileDotManager.getClass();
        ProfileDotManager.LLIIIZ("slide_setting_more_func_outer_test", c0xtn);
        this.f12672t = null;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final boolean LJIJJ() {
        if (((String) this.q.getValue()).length() > 0 && ((Boolean) this.r.getValue()).booleanValue() && SettingsManager.getInstance().getBooleanValue("public_test_entry", false) && !AppContextManager.INSTANCE.isDouyinOS()) {
            return true;
        }
        return false;
    }

    @Override // X.C852090XOa, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJLIJ() {
        C853780XUn c853780XUn;
        super.LJJIJLIJ();
        if (!InAppUpdateServiceImpl.createIInAppUpdatesServicebyMonsterPlugin(false).needRemindNewVersionAvaliable() && !C2397761Imx.LIZIZ.showOrNot()) {
            c853780XUn = null;
        } else {
            c853780XUn = new C853780XUn("point", 0, null, null, null, 62);
        }
        InterfaceC535510Ksc interfaceC535510Ksc = this.s;
        if (interfaceC535510Ksc != null) {
            interfaceC535510Ksc.LIZLLL(c853780XUn, "", true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileBetaComponent(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.q = LazyKt__LazyJVMKt.lazy((ProfileBetaComponent$outerEntranceSchema$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.sidebar.component.ProfileBetaComponent$outerEntranceSchema$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return SettingsManager.getInstance().getStringValue("public_test_entry_schema", "aweme://outertest_web?web_url=https%3A%2F%2Fs3.bytecdn.cn%2Fies%2Fpreact_cdn%2Fpages%2Fpublic_test_task_center%2Findex.html%23%2Ftask_center&hide_nav_bar=1");
            }
        });
        this.r = LazyKt__LazyJVMKt.lazy((ProfileBetaComponent$outerEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.sidebar.component.ProfileBetaComponent$outerEnable$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                return Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_outer_test", true));
            }
        });
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        Context context = this.a.LIZ.getContext();
        if (context != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("event_tab", "click");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("sdk_outertest_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.component.ProfileBetaComponent", "com.ss.android.ugc.aweme.sidebar.component.ProfileBetaComponent", "onClick", "(Lcom/ss/android/ugc/aweme/sidebar/ui/ISideBarCellView;Lcom/ss/android/ugc/aweme/sidebar/tips/data/TipsCellData;)V", "0");
            InAppUpdateServiceImpl.createIInAppUpdatesServicebyMonsterPlugin(false).clearRemindVersion();
            C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
            c2397761Imx.setState(false);
            c2397761Imx.handleOuterTestScheme(context, Uri.parse((String) this.q.getValue()));
            InterfaceC535510Ksc interfaceC535510Ksc = this.s;
            if (interfaceC535510Ksc != null) {
                interfaceC535510Ksc.LIZLLL(null, "", true);
            }
        }
    }
}
