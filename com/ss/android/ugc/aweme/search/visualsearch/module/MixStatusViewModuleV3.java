package com.ss.android.ugc.aweme.search.visualsearch.module;

import X.C0ZH2;
import X.C0ZHL;
import X.C1214150hak;
import X.C1230090i0S;
import X.C2259708mW;
import X.C850710XIs;
import X.C891240Yr1;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class MixStatusViewModuleV3 extends StatusViewModule implements C0ZH2 {
    public PageStatus n;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    public final void R0() {
        super.R0();
        this.n = PageStatus.STATUS_EMPTY;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    public final void S0() {
        super.S0();
        this.n = PageStatus.STATUS_ERROR;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule, X.InterfaceC894620YwT
    public final void reset() {
        super.reset();
        this.n = PageStatus.STATUS_NORMAL;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PageStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PageStatus[] $VALUES;
        public static final PageStatus STATUS_EMPTY;
        public static final PageStatus STATUS_ERROR;
        public static final PageStatus STATUS_NORMAL;

        public static EnumEntries<PageStatus> getEntries() {
            return $ENTRIES;
        }

        public static PageStatus[] values() {
            return (PageStatus[]) $VALUES.clone();
        }

        static {
            PageStatus pageStatus = new PageStatus("STATUS_ERROR", 0);
            STATUS_ERROR = pageStatus;
            PageStatus pageStatus2 = new PageStatus("STATUS_EMPTY", 1);
            STATUS_EMPTY = pageStatus2;
            PageStatus pageStatus3 = new PageStatus("STATUS_NORMAL", 2);
            STATUS_NORMAL = pageStatus3;
            PageStatus[] pageStatusArr = {pageStatus, pageStatus2, pageStatus3};
            $VALUES = pageStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pageStatusArr);
        }

        public static PageStatus valueOf(String str) {
            return (PageStatus) Enum.valueOf(PageStatus.class, str);
        }

        public PageStatus(String str, int i) {
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    public final View J0() {
        C0ZHL c0zhlB0 = B0();
        Intrinsics.checkNotNull(c0zhlB0);
        FragmentActivity fragmentActivity = c0zhlB0.LIZJ;
        String string = fragmentActivity.getString(R.string.__res_0x7f1179ff);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = fragmentActivity.getString(R.string.__res_0x7f1179fd);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        C0ZHL c0zhlB02 = B0();
        Intrinsics.checkNotNull(c0zhlB02);
        DuxVacantView duxVacantView = new DuxVacantView(c0zhlB02.LIZ, null, null, 14);
        duxVacantView.setTitle(string);
        duxVacantView.setDesc(string2);
        ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
        ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
        duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.SMALL);
        duxVacantView.setStatusImage(ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f0840be));
        duxVacantView.setAlignment(DuxVacantView.Alignment.TOP);
        C1214150hak.LJIIIIZZ(duxVacantView.getDescView(), (int) C850710XIs.LIZIZ(6));
        duxVacantView.getTitleView().setPadding(0, 0, 0, 0);
        return duxVacantView;
    }

    public MixStatusViewModuleV3(StatusViewConfig statusViewConfig) {
        super(statusViewConfig);
        this.n = PageStatus.STATUS_NORMAL;
    }

    @Override // X.C0ZH2
    public final void q(C891240Yr1 savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        C891240Yr1.LIZIZ(savedState, "page_status", this.n);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    public final void N0(C2259708mW statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        super.N0(statusView);
        ViewGroup.LayoutParams layoutParams = statusView.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) C850710XIs.LIZIZ(110);
        }
    }

    @Override // X.C0ZH2
    public final void LLLZIIL(C891240Yr1 savedState) {
        PageStatus pageStatus;
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        Object objLIZ = savedState.LIZ("page_status");
        if ((objLIZ instanceof PageStatus) && (pageStatus = (PageStatus) objLIZ) != null) {
            int i = C1230090i0S.LIZ[pageStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                } else {
                    R0();
                    return;
                }
            }
            S0();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.StatusViewModule
    public final C2259708mW I0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setEmptyView(J0());
        C0ZHL c0zhlB0 = B0();
        Intrinsics.checkNotNull(c0zhlB0);
        FragmentActivity fragmentActivity = c0zhlB0.LIZJ;
        String string = fragmentActivity.getString(R.string.__res_0x7f116154);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = fragmentActivity.getString(R.string.__res_0x7f117a00);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        C0ZHL c0zhlB02 = B0();
        Intrinsics.checkNotNull(c0zhlB02);
        DuxVacantView duxVacantView = new DuxVacantView(c0zhlB02.LIZ, null, null, 14);
        duxVacantView.setTitle(string);
        DuxButton btnView = duxVacantView.getBtnView();
        btnView.setText(string2);
        ViewGroup.LayoutParams layoutParams = btnView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = (int) C850710XIs.LIZIZ(40);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, marginLayoutParams);
            ViewExtensionsKt.makeGone(duxVacantView.getDescView());
            ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
            duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.SMALL);
            duxVacantView.setStatusImage(ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f0840bf));
            duxVacantView.setAlignment(DuxVacantView.Alignment.TOP);
            duxVacantView.setOnGuideBtnClickListener(new ACListenerS42S0100000_4(this, 515));
            builderCreateDefaultBuilder.setErrorView(duxVacantView);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.LJIIJ(new FrameLayout.LayoutParams(-1, CameraPositionSearchWaitTime.DEFAULT));
            C2259708mW c2259708mW = new C2259708mW(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2259708mW, new ViewGroup.MarginLayoutParams(-1, -1));
            c2259708mW.setBuilder(builderCreateDefaultBuilder);
            return c2259708mW;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}
