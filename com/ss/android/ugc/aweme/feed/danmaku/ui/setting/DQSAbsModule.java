package com.ss.android.ugc.aweme.feed.danmaku.ui.setting;

import X.C0WR7;
import android.content.res.ColorStateList;
import android.graphics.drawable.RippleDrawable;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DQSAbsModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class DQSAbsModule extends QUIModule {
    public Query a;
    public QContext b;
    public C0WR7 c;

    public abstract void LJJ();

    public void LJJIFFI() {
    }

    public int LJJII(C0WR7 c0wr7) {
        return 0;
    }

    public DQSAbsModule() {
        super(-1, null);
    }

    public final C0WR7 LJIIZILJ() {
        C0WR7 c0wr7 = this.c;
        if (c0wr7 != null) {
            return c0wr7;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    public final QContext LJIJ() {
        QContext qContext = this.b;
        if (qContext != null) {
            return qContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("qContext");
        return null;
    }

    public final Query LJIJJLI() {
        Query query = this.a;
        if (query != null) {
            return query;
        }
        Intrinsics.throwUninitializedPropertyAccessException("query");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new QFragmentPresenter(fragment) { // from class: X.0WaM
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onUnBind() {
                super.onUnBind();
                this.a.LJJIFFI();
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
            public final void onBind(QModel qModel) {
                ViewGroup viewGroup;
                Boolean bool;
                ViewParent parent = getView().getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    Object tag = viewGroup.getTag(R.id.if__res_0x7f0a3a84);
                    if ((tag instanceof Boolean) && (bool = (Boolean) tag) != null && bool.booleanValue() && !Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, viewGroup.getChildCount() - 1), getView())) {
                        getQuery().find(R.id.divider).visible();
                    }
                    DQSAbsModule dQSAbsModule = this.a;
                    Query query = getQuery();
                    dQSAbsModule.getClass();
                    Intrinsics.checkNotNullParameter(query, "<set-?>");
                    dQSAbsModule.a = query;
                    DQSAbsModule dQSAbsModule2 = this.a;
                    QContext qContext = getQContext();
                    dQSAbsModule2.getClass();
                    Intrinsics.checkNotNullParameter(qContext, "<set-?>");
                    dQSAbsModule2.b = qContext;
                    DQSAbsModule dQSAbsModule3 = this.a;
                    Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DanmakuSettingPanelParams");
                    C0WR7 c0wr7 = (C0WR7) qModel;
                    dQSAbsModule3.getClass();
                    Intrinsics.checkNotNullParameter(c0wr7, "<set-?>");
                    dQSAbsModule3.c = c0wr7;
                    getQuery().setQContext(getQContext());
                    AhaUtil.Companion.getClass();
                    getView().setForeground(new RippleDrawable(ColorStateList.valueOf(C829940WaL.LIZ(getQContext().context(), R.color.LineReverse2)), getView().getBackground(), null));
                    this.a.LJJ();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C0WR7 c0wr7;
        if (qModel instanceof C0WR7) {
            c0wr7 = (C0WR7) qModel;
        } else {
            c0wr7 = null;
        }
        return LJJII(c0wr7);
    }

    public final void LJIL(boolean z) {
        DanmakuSettingPanelVM danmakuSettingPanelVM = (DanmakuSettingPanelVM) LJIJ().vmOfFragment(DanmakuSettingPanelVM.class);
        danmakuSettingPanelVM.f = z;
        danmakuSettingPanelVM.g.postValue(Unit.INSTANCE);
    }
}
