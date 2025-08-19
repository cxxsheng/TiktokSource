package com.ss.android.ugc.aweme.discover.mixfeed.components.header.header_group;

import X.AbstractC870630Xys;
import X.C863050Xme;
import X.C863060Xmf;
import X.C863150Xmo;
import X.C863950Xo6;
import X.C864390Xoo;
import X.C864500Xoz;
import X.C864510Xp0;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import X.InterfaceC864560Xp5;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.AvatarComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.content.HeaderContentComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.header.feedback.FeedbackComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class HeaderGroupComponentModule extends BaseSearchComponentModule<SearchCardParams, C863060Xmf> {
    public List<QIPresenter> LJJIIJZLJL(InterfaceC864550Xp4<SearchCardParams, C863060Xmf> modelProvider) {
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public InterfaceC864550Xp4<SearchCardParams, C863060Xmf> LJJII() {
        final InterfaceC864540Xp3<S, T> interfaceC864540Xp3 = this.i;
        return new C864510Xp0<SearchCardParams, C863060Xmf>(interfaceC864540Xp3) { // from class: X.0XoK
            public Aweme LIZLLL;

            @Override // X.C864510Xp0
            public final boolean LIZJ(SearchCardParams searchCardParams, SearchCardParams searchCardParams2) {
                SearchCardParams newModel = searchCardParams2;
                Intrinsics.checkNotNullParameter(newModel, "newModel");
                return Intrinsics.areEqual(this.LIZLLL, newModel.f8617m);
            }

            @Override // X.C864510Xp0
            public final void LIZLLL(SearchCardParams searchCardParams, C863060Xmf c863060Xmf) {
                Aweme aweme;
                SearchCardParams searchCardParams2 = searchCardParams;
                if (searchCardParams2 != null) {
                    aweme = searchCardParams2.f8617m;
                } else {
                    aweme = null;
                }
                this.LIZLLL = aweme;
            }
        };
    }

    public InterfaceC864560Xp5<SearchCardParams, C863150Xmo> LJJIIJ() {
        return new C863950Xo6();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        InterfaceC864550Xp4<SearchCardParams, C863060Xmf> interfaceC864550Xp4LJJIII = LJJIII();
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AbstractC870630Xys<SearchCardParams, C863060Xmf>(interfaceC864550Xp4LJJIII) { // from class: X.0Xmk
            public final AObjectS159S0100000_21 d;
            public final AObjectS159S0100000_21 e;
            public final AObjectS159S0100000_21 f;

            @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                C863140Xmn c863140Xmn = (C863140Xmn) getQContext().vmOfManager(C863140Xmn.class);
                if (c863140Xmn != null) {
                    c863140Xmn.a.removeObserver(this.e);
                    c863140Xmn.b.removeObserver(this.f);
                }
                C863070Xmg c863070Xmg = (C863070Xmg) getQContext().vmOfManager(C863070Xmg.class);
                if (c863070Xmg != null) {
                    c863070Xmg.a.removeObserver(this.d);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC864550Xp4LJJIII);
                Intrinsics.checkNotNullParameter(interfaceC864550Xp4LJJIII, "modelProvider");
                this.d = new AObjectS159S0100000_21(this, 394);
                this.e = new AObjectS159S0100000_21(this, 392);
                this.f = new AObjectS159S0100000_21(this, 393);
            }

            @Override // X.AbstractC870630Xys
            public final void T(C863060Xmf moduleModel) {
                Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
                C863140Xmn c863140Xmn = (C863140Xmn) getQContext().vmOfManager(C863140Xmn.class);
                if (c863140Xmn != null) {
                    c863140Xmn.a.observe(getQContext().lifecycleOwner(), this.e);
                    c863140Xmn.b.observe(getQContext().lifecycleOwner(), this.f);
                }
                C863070Xmg c863070Xmg = (C863070Xmg) getQContext().vmOfManager(C863070Xmg.class);
                if (c863070Xmg != null) {
                    c863070Xmg.a.observe(getQContext().lifecycleOwner(), this.d);
                }
            }
        });
        qGroupPresenter2.addAll(LJJIIJZLJL(interfaceC864550Xp4LJJIII));
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AvatarComponentModule(new C864500Xoz(LJJIIJ(), null)));
        arrayList.add(new HeaderContentComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C863050Xme>() { // from class: X.0Xkq
            /* JADX WARN: Removed duplicated region for block: B:24:0x006c  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x00f1  */
            @Override // X.InterfaceC864560Xp5
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C863050Xme LIZ(com.ss.android.ugc.aweme.base.SearchCardParams r13) {
                /*
                    Method dump skipped, instructions count: 265
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C861930Xkq.LIZ(java.lang.Object):java.lang.Object");
            }
        }, null)));
        arrayList.add(new FeedbackComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864390Xoo>() { // from class: X.0Xom
            @Override // X.InterfaceC864560Xp5
            public final C864390Xoo LIZ(SearchCardParams searchCardParams) {
                String str;
                boolean z;
                String str2;
                String str3;
                Map mapMapOf;
                SearchCardParams sourceModel = searchCardParams;
                Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                C864380Xon c864380Xon = sourceModel.S;
                SearchTouchDelegate searchTouchDelegate = null;
                if (c864380Xon != null) {
                    str = c864380Xon.LIZ;
                } else {
                    str = null;
                }
                if (c864380Xon != null) {
                    z = c864380Xon.LIZIZ;
                } else {
                    z = false;
                }
                ItemMobParam itemMobParamLIZJ = sourceModel.LIZJ();
                if (itemMobParamLIZJ == null) {
                    mapMapOf = null;
                } else {
                    C864380Xon c864380Xon2 = sourceModel.S;
                    String str4 = itemMobParamLIZJ.LJJLI;
                    if (str4 == null) {
                        str4 = "0";
                    }
                    Pair[] pairArr = new Pair[9];
                    pairArr[0] = TuplesKt.to("log_pb", itemMobParamLIZJ.LJIILLIIL);
                    pairArr[1] = TuplesKt.to("enter_from", itemMobParamLIZJ.LJII);
                    pairArr[2] = TuplesKt.to("impr_id", itemMobParamLIZJ.LJIILJJIL);
                    pairArr[3] = TuplesKt.to("search_id", itemMobParamLIZJ.LJIIL);
                    if (c864380Xon2 != null) {
                        str2 = c864380Xon2.LIZLLL;
                    } else {
                        str2 = null;
                    }
                    pairArr[4] = TuplesKt.to("search_result_id", str2);
                    pairArr[5] = TuplesKt.to("search_keyword", itemMobParamLIZJ.LJFF);
                    if (c864380Xon2 != null) {
                        str3 = c864380Xon2.LIZJ;
                    } else {
                        str3 = null;
                    }
                    pairArr[6] = TuplesKt.to("token_type", str3);
                    pairArr[7] = TuplesKt.to("is_aladdin", str4);
                    pairArr[8] = TuplesKt.to("search_content_type", "single_content");
                    mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                }
                C864380Xon c864380Xon3 = sourceModel.S;
                if (c864380Xon3 != null) {
                    searchTouchDelegate = c864380Xon3.LJ;
                }
                return new C864390Xoo(str, z, mapMapOf, searchTouchDelegate, 18);
            }
        }, null)));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final int LJJIFFI(C863060Xmf c863060Xmf) {
        C863060Xmf c863060Xmf2 = c863060Xmf;
        if (c863060Xmf2 != null && c863060Xmf2.a) {
            return 0;
        }
        return 8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderGroupComponentModule(C864500Xoz bizProcessor, View view) {
        super(bizProcessor, view, 0, null, 60);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f80);
        if (SearchLargeFontModelAB.LIZ() && (viewLJIIZILJ instanceof LinearLayout)) {
            ((LinearLayout) viewLJIIZILJ).setGravity(16);
        }
        return viewLJIIZILJ;
    }
}
