package com.bytedance.ies.ugc.aweme.classroom.course.video.loading.loading;

import X.C842470WuY;
import X.C843660WwT;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.TopBarModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class VideoLessonLoadingModule extends QUIModule {
    public static final /* synthetic */ int b = 0;
    public C842470WuY a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "VideoLessonLoadingModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C842470WuY c842470WuY = new C842470WuY();
        this.a = c842470WuY;
        return c842470WuY;
    }

    public VideoLessonLoadingModule() {
        super(-1);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.mutableListOf(new TopBarModule(0));
    }

    public VideoLessonLoadingModule(int i) {
        super(R.id.ht__res_0x7f0a3670);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof C843660WwT) {
            C843660WwT c843660WwT = (C843660WwT) qModel;
            if (c843660WwT.LIZLLL() && Intrinsics.areEqual(c843660WwT.d, Boolean.TRUE)) {
                return 8;
            }
            return 0;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        C842470WuY c842470WuY = this.a;
        DmtStatusView dmtStatusView = null;
        if (c842470WuY == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingPresenter");
            c842470WuY = null;
        }
        if (c842470WuY.isViewInitialized()) {
            if (i == 0) {
                DmtStatusView dmtStatusView2 = c842470WuY.f2407m;
                if (dmtStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView2 = null;
                }
                dmtStatusView2.reset();
                DmtStatusView dmtStatusView3 = c842470WuY.f2407m;
                if (dmtStatusView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                } else {
                    dmtStatusView = dmtStatusView3;
                }
                dmtStatusView.showLoading();
            } else {
                DmtStatusView dmtStatusView4 = c842470WuY.f2407m;
                if (dmtStatusView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                } else {
                    dmtStatusView = dmtStatusView4;
                }
                dmtStatusView.reset();
            }
        }
        return super.handleVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        return QUIAction.REPLACE;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d06cd, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
