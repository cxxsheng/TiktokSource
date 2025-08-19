package com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common;

import X.C829080WXn;
import X.InterfaceC829090WXo;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class DDPAbsModule extends QUIModule {
    public Query a;
    public C829080WXn b;

    public void LJIJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.0WXm
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                this.a.getClass();
                super.onUnBind();
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                C829080WXn c829080WXn;
                DDPAbsModule dDPAbsModule = this.a;
                Query query = getQuery();
                dDPAbsModule.getClass();
                Intrinsics.checkNotNullParameter(query, "<set-?>");
                dDPAbsModule.a = query;
                DDPAbsModule dDPAbsModule2 = this.a;
                if (qModel instanceof C829080WXn) {
                    c829080WXn = (C829080WXn) qModel;
                } else {
                    c829080WXn = null;
                }
                dDPAbsModule2.b = c829080WXn;
                dDPAbsModule2.LJIJJLI();
            }
        };
    }

    public final Query LJIIZILJ() {
        Query query = this.a;
        if (query != null) {
            return query;
        }
        Intrinsics.throwUninitializedPropertyAccessException("query");
        return null;
    }

    public final void LJIJ() {
        C829080WXn c829080WXn = this.b;
        if (c829080WXn != null) {
            InterfaceC829090WXo interfaceC829090WXo = c829080WXn.d;
            if (interfaceC829090WXo != null) {
                interfaceC829090WXo.hidePanel();
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("panelHandle");
            }
        }
    }

    public DDPAbsModule(int i, ViewGroup.LayoutParams layoutParams) {
        super(i, layoutParams);
    }

    public DDPAbsModule(int i, int i2) {
        super((i2 & 1) != 0 ? -1 : i, null);
    }
}
