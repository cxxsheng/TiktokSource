package com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.presenter;

import X.AbstractC870630Xys;
import X.C861500Xk9;
import X.C865660Xqr;
import X.InterfaceC864550Xp4;
import Y.ACallableS116S0200000_21;
import Y.AObjectS159S0100000_21;
import androidx.lifecycle.Observer;
import bolts.Task;
import com.ss.android.ugc.aweme.base.vm.SearchActivityListenViewChangeVm;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.scene.ParagraphTextScene;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIMust;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchWordMobEventPresenter<S> extends AbstractC870630Xys<S, C865660Xqr> implements QIMust {
    public final Lazy d;
    public boolean e;
    public final Lazy f;
    public final Lazy g;
    public String h;
    public final Lazy i;
    public boolean j;
    public final Lazy k;
    public final AObjectS159S0100000_21 l;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
    }

    public final SearchActivityListenViewChangeVm V() {
        return (SearchActivityListenViewChangeVm) this.k.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W() {
        List<TextExtraStruct> list;
        if (this.e) {
            return;
        }
        this.e = true;
        if (((Boolean) SearchMaskMobConfig.LIZLLL.getValue()).booleanValue()) {
            C865660Xqr c865660Xqr = (C865660Xqr) this.b;
            if (c865660Xqr != null) {
                Task.call(new ACallableS116S0200000_21(c865660Xqr, this, 5), MobClickHelper.getExecutorService());
                return;
            }
            return;
        }
        C865660Xqr c865660Xqr2 = (C865660Xqr) this.b;
        if (c865660Xqr2 == null || (list = c865660Xqr2.e) == null || !(true ^ list.isEmpty())) {
            return;
        }
        Task.call(new ACallableS116S0200000_21(list, this, 7), MobClickHelper.getExecutorService());
    }

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        if (!SearchMaskMobConfig.LIZLLL()) {
            this.e = false;
        }
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null) {
            if (!SearchMaskMobConfig.LIZIZ()) {
                c861500Xk9.i.removeObserver((Observer) this.f.getValue());
            }
            c861500Xk9.h.removeObserver(this.l);
        }
        if (SearchMaskMobConfig.LJ()) {
            ((QLiveData) V().a.getValue()).removeObserver((Observer) this.g.getValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchWordMobEventPresenter(InterfaceC864550Xp4<S, C865660Xqr> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 340));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 338));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 337));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 336));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 339));
        this.l = new AObjectS159S0100000_21(this, 167);
    }

    @Override // X.AbstractC870630Xys
    public final void T(C865660Xqr c865660Xqr) {
        C865660Xqr moduleModel = c865660Xqr;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        this.j = true;
        C861500Xk9 c861500Xk9 = (C861500Xk9) getQContext().vmOfManager(C861500Xk9.class);
        if (c861500Xk9 != null) {
            if (!SearchMaskMobConfig.LIZIZ()) {
                c861500Xk9.i.observe(getQContext().lifecycleOwner(), (Observer) this.f.getValue());
            }
            c861500Xk9.h.observe(getQContext().lifecycleOwner(), this.l);
        }
        if (SearchMaskMobConfig.LJ()) {
            if (((Boolean) SearchMaskMobConfig.LIZLLL.getValue()).booleanValue()) {
                List<TextExtraStruct> list = moduleModel.e;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (((TextExtraStruct) it.next()).getType() == 5) {
                            ((QLiveData) V().a.getValue()).observe(getQContext().activity(), (Observer) this.g.getValue());
                            break;
                        }
                    }
                }
            } else {
                ((QLiveData) V().a.getValue()).observe(getQContext().activity(), (Observer) this.g.getValue());
            }
        }
        if (SearchMaskMobConfig.LIZLLL()) {
            V().Yk1().observe(getQContext().activity(), (Observer) this.i.getValue(), true);
        }
        if (!SearchMaskMobConfig.LIZIZ() && moduleModel.o == ParagraphTextScene.COMMENT) {
            W();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        Map<String, String> map;
        ?? LIZ;
        if (SearchMaskMobConfig.LIZLLL()) {
            this.e = false;
            String str = null;
            if ((qModel instanceof Object) && qModel != null && (LIZ = this.a.LIZ(qModel)) != 0) {
                this.b = LIZ;
            }
            C865660Xqr c865660Xqr = (C865660Xqr) this.b;
            if (c865660Xqr != null && (map = c865660Xqr.p) != null) {
                str = map.get("search_result_id");
            }
            this.h = str;
        }
    }
}
