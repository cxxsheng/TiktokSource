package com.ss.android.ugc.aweme.discover.mixfeed.components.interaction.digg;

import X.C0Y5K;
import X.C864500Xoz;
import X.C864510Xp0;
import X.C864640XpD;
import X.C864660XpF;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class DiggComponentModule extends BaseSearchComponentModule<SearchCardParams, C864660XpF> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DiggComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final InterfaceC864550Xp4<SearchCardParams, C864660XpF> LJJII() {
        final InterfaceC864540Xp3<S, T> interfaceC864540Xp3 = this.i;
        return new C864510Xp0<SearchCardParams, C864660XpF>(interfaceC864540Xp3) { // from class: X.0Xou
            public Aweme LIZLLL;
            public C864680XpH LJ;

            @Override // X.C864510Xp0
            public final boolean LIZJ(SearchCardParams searchCardParams, SearchCardParams searchCardParams2) {
                String string;
                long diggCount;
                int userDigg;
                C864680XpH c864680XpH;
                C864680XpH c864680XpH2;
                AwemeStatistics statistics;
                SearchCardParams newModel = searchCardParams2;
                Intrinsics.checkNotNullParameter(newModel, "newModel");
                Aweme aweme = newModel.f8617m;
                if (aweme == null || (string = C877450YNo.LIZIZ(aweme)) == null) {
                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112493);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                Aweme aweme2 = newModel.f8617m;
                if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                    diggCount = statistics.getDiggCount();
                } else {
                    diggCount = 0;
                }
                Aweme aweme3 = newModel.f8617m;
                if (aweme3 != null) {
                    userDigg = aweme3.getUserDigg();
                } else {
                    userDigg = 0;
                }
                C864680XpH c864680XpH3 = new C864680XpH(string, diggCount, userDigg);
                if (!Intrinsics.areEqual(this.LIZLLL, newModel.f8617m) || (c864680XpH = this.LJ) == null || c864680XpH.LIZIZ != c864680XpH3.LIZIZ || !Intrinsics.areEqual(c864680XpH.LIZ, c864680XpH3.LIZ) || (c864680XpH2 = this.LJ) == null || c864680XpH2.LIZJ != c864680XpH3.LIZJ) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0028 A[PHI: r4
              0x0028: PHI (r4v5 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String) binds: [B:12:0x0026, B:10:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0046 A[PHI: r4
              0x0046: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v5 java.lang.String), (r4v5 java.lang.String) binds: [B:12:0x0026, B:14:0x002a, B:16:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x004b A[PHI: r2 r4
              0x004b: PHI (r2v1 long) = (r2v0 long), (r2v3 long) binds: [B:24:0x0048, B:19:0x0038] A[DONT_GENERATE, DONT_INLINE]
              0x004b: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v4 java.lang.String) binds: [B:24:0x0048, B:19:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.C864510Xp0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL(com.ss.android.ugc.aweme.base.SearchCardParams r6, X.C864660XpF r7) {
                /*
                    r5 = this;
                    com.ss.android.ugc.aweme.base.SearchCardParams r6 = (com.ss.android.ugc.aweme.base.SearchCardParams) r6
                    if (r6 == 0) goto L4d
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.f8617m
                L6:
                    r5.LIZLLL = r0
                    if (r6 == 0) goto L14
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.f8617m
                    if (r0 == 0) goto L14
                    java.lang.String r4 = X.C877450YNo.LIZIZ(r0)
                    if (r4 != 0) goto L28
                L14:
                    com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                    android.content.Context r1 = r0.getApplicationContext()
                    r0 = 2131829907(0x7f112493, float:1.9292796E38)
                    java.lang.String r4 = r1.getString(r0)
                    java.lang.String r0 = "getString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
                    if (r6 == 0) goto L46
                L28:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.f8617m
                    if (r0 == 0) goto L46
                    com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r0.getStatistics()
                    if (r0 == 0) goto L46
                    long r2 = r0.getDiggCount()
                L36:
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.f8617m
                    if (r0 == 0) goto L4b
                    int r1 = r0.getUserDigg()
                L3e:
                    X.0XpH r0 = new X.0XpH
                    r0.<init>(r4, r2, r1)
                    r5.LJ = r0
                    return
                L46:
                    r2 = 0
                    if (r6 == 0) goto L4b
                    goto L36
                L4b:
                    r1 = 0
                    goto L3e
                L4d:
                    r0 = 0
                    goto L6
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C864450Xou.LIZLLL(java.lang.Object, java.lang.Object):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        InterfaceC864550Xp4<SearchCardParams, C864660XpF> interfaceC864550Xp4LJJIII = LJJIII();
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C864640XpD(interfaceC864550Xp4LJJIII));
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggComponentModule(C864500Xoz bizProcessor) {
        super(bizProcessor, null, 0, null, 60);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f7e);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIL(Aweme data, Map dirtyFields) {
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJIL(data, dirtyFields);
        Set set = (Set) dirtyFields.get(data);
        if (set != null && set.contains("user_digged")) {
            C0Y5K.LIZIZ(getUiManager(), this, this.b);
        }
    }
}
