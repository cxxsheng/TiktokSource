package com.ss.android.ugc.aweme.im.format.rips.title;

import X.C1708070uRO;
import X.C1708080uRP;
import X.C1708630uSI;
import X.C1720940um9;
import X.InterfaceC1728110uxi;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.NothingNestedLogical;
import com.ss.android.ugc.aweme.im.format.abtest.EnableFormatFollowButtonAB;
import com.ss.android.ugc.aweme.im.format.rips.title.follow.FormatTitleFollowLogic;
import com.ss.android.ugc.aweme.im.format.rips.title.follow.FormatTitleFollowUI;
import com.ss.android.ugc.aweme.im.format.rips.title.modeswitch.FormatTitleModeSwitchLogic;
import com.ss.android.ugc.aweme.im.format.rips.title.modeswitch.FormatTitleModeSwitchUI;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.NestedRipsUI;
import com.ss.android.ugc.aweme.rips.NothingLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class FormatTitleUI extends NestedRipsUI<FormatTitleLogical, C1708080uRP> {
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1259;
    }

    @Override // com.ss.android.ugc.aweme.rips.NestedRipsUI, com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1708080uRP initialState() {
        return new C1708080uRP();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatTitleLogical provideLogic() {
        return new FormatTitleLogical(getInjectionAware());
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onCreate() {
        super.onCreate();
        if (PlatformAbility.LIZIZ.getAccount().LJI()) {
            FormatTitleBackUI formatTitleBackUI = new FormatTitleBackUI(getRipsContext());
            linkToParent(formatTitleBackUI);
            getRipsContext().LJFF(new C1720940um9(this, R.id.jhy), formatTitleBackUI, FormatTitleBackUI.class, NothingNestedLogical.class, C1708080uRP.class);
            FormatTitleAvatarUI formatTitleAvatarUI = new FormatTitleAvatarUI(getRipsContext());
            linkToParent(formatTitleAvatarUI);
            getRipsContext().LJFF(new C1720940um9(this, R.id.jhw), formatTitleAvatarUI, FormatTitleAvatarUI.class, NothingNestedLogical.class, C1708080uRP.class);
            FormatTitleContentUI formatTitleContentUI = new FormatTitleContentUI(getRipsContext());
            linkToParent(formatTitleContentUI);
            getRipsContext().LJFF(new C1720940um9(this, R.id.jh0), formatTitleContentUI, FormatTitleContentUI.class, NothingNestedLogical.class, C1708080uRP.class);
            return;
        }
        FormatTitleBackUI formatTitleBackUI2 = new FormatTitleBackUI(getRipsContext());
        linkToParent(formatTitleBackUI2);
        getRipsContext().LJFF(new C1720940um9(this, R.id.jhy), formatTitleBackUI2, FormatTitleBackUI.class, NothingNestedLogical.class, C1708080uRP.class);
        FormatTitleAvatarUI formatTitleAvatarUI2 = new FormatTitleAvatarUI(getRipsContext());
        linkToParent(formatTitleAvatarUI2);
        getRipsContext().LJFF(new C1720940um9(this, R.id.jhw), formatTitleAvatarUI2, FormatTitleAvatarUI.class, NothingNestedLogical.class, C1708080uRP.class);
        FormatTitleContentUI formatTitleContentUI2 = new FormatTitleContentUI(getRipsContext());
        linkToParent(formatTitleContentUI2);
        getRipsContext().LJFF(new C1720940um9(this, R.id.jh0), formatTitleContentUI2, FormatTitleContentUI.class, NothingNestedLogical.class, C1708080uRP.class);
        FormatTitleSettingUI formatTitleSettingUI = new FormatTitleSettingUI(getRipsContext());
        linkToParent(formatTitleSettingUI);
        getRipsContext().LJFF(new C1720940um9(this, R.id.jh6), formatTitleSettingUI, FormatTitleSettingUI.class, NothingNestedLogical.class, C1708080uRP.class);
        FormatTitleModeSwitchUI formatTitleModeSwitchUI = new FormatTitleModeSwitchUI(getRipsContext());
        linkToParent(formatTitleModeSwitchUI);
        getRipsContext().LJFF(new C1720940um9(this, R.id.jh4), formatTitleModeSwitchUI, FormatTitleModeSwitchUI.class, FormatTitleModeSwitchLogic.class, C1708070uRO.class);
        FormatChooseCancelUI formatChooseCancelUI = new FormatChooseCancelUI(getRipsContext());
        linkToParent(formatChooseCancelUI);
        getRipsContext().LJFF(new C1720940um9(this, R.id.rnp), formatChooseCancelUI, FormatChooseCancelUI.class, NothingLogic.class, C1708080uRP.class);
        Lazy lazy = EnableFormatFollowButtonAB.LIZ;
        if (!((Boolean) EnableFormatFollowButtonAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        FormatTitleFollowUI formatTitleFollowUI = new FormatTitleFollowUI(getRipsContext());
        linkToParent(formatTitleFollowUI);
        getRipsContext().LJFF(new C1720940um9(this, R.id.jh2), formatTitleFollowUI, FormatTitleFollowUI.class, FormatTitleFollowLogic.class, C1708630uSI.class);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FormatTitleUI(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        TaskPriority taskPriority = TaskPriority.High;
        super(ripsContext, false, false, taskPriority, taskPriority, DisplayTiming.WithFirstFrame);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        ViewGroup.LayoutParams layoutParams = myView.getLayoutParams();
        if (layoutParams != null) {
            Context context = myView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.height = ZoomUtils.LJI(context, 44);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(myView, layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    private final /* synthetic */ <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindWithId(T t2, int i) {
        linkToParent(t2);
        InterfaceC1728110uxi ripsContext = getRipsContext();
        C1720940um9 c1720940um9 = new C1720940um9(this, i);
        Intrinsics.reifiedOperationMarker(4, "T");
        Intrinsics.reifiedOperationMarker(4, "L");
        Intrinsics.reifiedOperationMarker(4, "S");
        ripsContext.LJFF(c1720940um9, t2, RipsUI.class, BasicRipsLogic.class, State.class);
    }
}
