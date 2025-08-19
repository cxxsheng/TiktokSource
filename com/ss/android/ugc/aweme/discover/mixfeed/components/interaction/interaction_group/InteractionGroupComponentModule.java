package com.ss.android.ugc.aweme.discover.mixfeed.components.interaction.interaction_group;

import X.AbstractC870630Xys;
import X.C14HI;
import X.C166700di;
import X.C863080Xmh;
import X.C864250Xoa;
import X.C864310Xog;
import X.C864340Xoj;
import X.C864500Xoz;
import X.C864510Xp0;
import X.C864570Xp6;
import X.C864660XpF;
import X.InterfaceC864530Xp2;
import X.InterfaceC864540Xp3;
import X.InterfaceC864550Xp4;
import X.InterfaceC864560Xp5;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.mixfeed.components.interaction.collect.CollectComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.interaction.comment.CommentComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.interaction.digg.DiggComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.interaction.share.ShareComponentModule;
import com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public class InteractionGroupComponentModule extends BaseSearchComponentModule<SearchCardParams, C863080Xmh> {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "InteractionGroupComponentModule";
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final InterfaceC864550Xp4<SearchCardParams, C863080Xmh> LJJII() {
        final InterfaceC864540Xp3<S, T> interfaceC864540Xp3 = this.i;
        return new C864510Xp0<SearchCardParams, C863080Xmh>(interfaceC864540Xp3) { // from class: X.0XoL
            public Aweme LIZLLL;

            @Override // X.C864510Xp0
            public final boolean LIZJ(SearchCardParams searchCardParams, SearchCardParams searchCardParams2) {
                SearchCardParams newModel = searchCardParams2;
                Intrinsics.checkNotNullParameter(newModel, "newModel");
                return Intrinsics.areEqual(this.LIZLLL, newModel.f8617m);
            }

            @Override // X.C864510Xp0
            public final void LIZLLL(SearchCardParams searchCardParams, C863080Xmh c863080Xmh) {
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

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final InterfaceC864550Xp4<SearchCardParams, C863080Xmh> interfaceC864550Xp4LJJIII = LJJIII();
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AbstractC870630Xys<SearchCardParams, C863080Xmh>(interfaceC864550Xp4LJJIII) { // from class: X.0XoW
            public int d;

            @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
            }

            @Override // X.AbstractC870630Xys
            public final void T(C863080Xmh moduleModel) {
                Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC864550Xp4LJJIII);
                Intrinsics.checkNotNullParameter(interfaceC864550Xp4LJJIII, "modelProvider");
            }

            @Override // X.AbstractC870630Xys
            public final void U(int i) {
                if (this.d != i) {
                    this.d = i;
                    for (View view : DitoUIUtils.INSTANCE.getChildren(getView())) {
                        View view2 = getView();
                        if ((view2 instanceof ViewGroup) && view2 != null) {
                            Context context = getQContext().context();
                            int size = DitoUIUtils.INSTANCE.getChildren(getView()).size();
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(view, "view");
                            if (size >= 4) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(0, -1, 1.0f));
                            } else {
                                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 94, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                int iLIZIZ = C14HI.LIZIZ(context, null, null);
                                if (iRoundToInt * size > iLIZIZ) {
                                    iRoundToInt = iLIZIZ / size;
                                }
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                layoutParams.width = iRoundToInt;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                            }
                        }
                    }
                }
            }
        });
        qGroupPresenter2.add(new C864570Xp6(LJJIII(), (InterfaceC864530Xp2) this.k.getValue()));
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        int i = C166700di.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new DiggComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864660XpF>() { // from class: X.0Xov
                            @Override // X.InterfaceC864560Xp5
                            public final C864660XpF LIZ(SearchCardParams searchCardParams) {
                                String string;
                                long diggCount;
                                int userDigg;
                                Context context;
                                String aid;
                                AwemeStatistics statistics;
                                SearchCardParams sourceModel = searchCardParams;
                                Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                                Aweme aweme = sourceModel.f8617m;
                                if (aweme == null || (string = C877450YNo.LIZIZ(aweme)) == null) {
                                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112493);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                }
                                Aweme aweme2 = sourceModel.f8617m;
                                if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                                    diggCount = statistics.getDiggCount();
                                } else {
                                    diggCount = 0;
                                }
                                Aweme aweme3 = sourceModel.f8617m;
                                if (aweme3 != null) {
                                    userDigg = aweme3.getUserDigg();
                                } else {
                                    userDigg = 0;
                                }
                                C864680XpH c864680XpH = new C864680XpH(string, diggCount, userDigg);
                                InterfaceC872300Y3t interfaceC872300Y3tLJIJI = sourceModel.a.LJIJI();
                                if (interfaceC872300Y3tLJIJI != null) {
                                    context = interfaceC872300Y3tLJIJI.getContext();
                                } else {
                                    context = null;
                                }
                                String eventType = sourceModel.getEventType();
                                Aweme aweme4 = sourceModel.f8617m;
                                if (aweme4 == null || (aid = aweme4.getAid()) == null) {
                                    aid = "";
                                }
                                return new C864660XpF(c864680XpH, context, eventType, aid);
                            }
                        }, null)));
                        arrayList.add(new CommentComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864310Xog>() { // from class: X.0Xoe
                            @Override // X.InterfaceC864560Xp5
                            public final C864310Xog LIZ(SearchCardParams searchCardParams) {
                                String string;
                                SearchCardParams sourceModel = searchCardParams;
                                Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                                Aweme aweme = sourceModel.f8617m;
                                if (aweme == null || (string = C877450YNo.LIZ(aweme)) == null) {
                                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111617);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                }
                                return new C864310Xog(string, sourceModel.getEventType());
                            }
                        }, null)));
                        arrayList.add(new CollectComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864340Xoj>() { // from class: X.0Xoi
                            @Override // X.InterfaceC864560Xp5
                            public final C864340Xoj LIZ(SearchCardParams searchCardParams) {
                                boolean zIsCollected;
                                long collectCount;
                                AwemeStatistics statistics;
                                SearchCardParams sourceModel = searchCardParams;
                                Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                                Aweme aweme = sourceModel.f8617m;
                                if (aweme != null) {
                                    zIsCollected = aweme.isCollected();
                                } else {
                                    zIsCollected = false;
                                }
                                Aweme aweme2 = sourceModel.f8617m;
                                if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                                    collectCount = statistics.getCollectCount();
                                } else {
                                    collectCount = 0;
                                }
                                return new C864340Xoj(sourceModel.getEventType(), Long.valueOf(collectCount), zIsCollected);
                            }
                        }, null)));
                        arrayList.add(new ShareComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864250Xoa>() { // from class: X.0XoX
                            @Override // X.InterfaceC864560Xp5
                            public final C864250Xoa LIZ(SearchCardParams searchCardParams) {
                                SearchCardParams sourceModel = searchCardParams;
                                Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                                Aweme aweme = sourceModel.f8617m;
                                if (aweme == null) {
                                    return null;
                                }
                                return new C864250Xoa(C877450YNo.LJII(aweme), Integer.valueOf(C877450YNo.LIZLLL(aweme)), C877450YNo.LJ(aweme));
                            }
                        }, null)));
                        return arrayList;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new DiggComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864660XpF>() { // from class: X.0Xov
                        @Override // X.InterfaceC864560Xp5
                        public final C864660XpF LIZ(SearchCardParams searchCardParams) {
                            String string;
                            long diggCount;
                            int userDigg;
                            Context context;
                            String aid;
                            AwemeStatistics statistics;
                            SearchCardParams sourceModel = searchCardParams;
                            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                            Aweme aweme = sourceModel.f8617m;
                            if (aweme == null || (string = C877450YNo.LIZIZ(aweme)) == null) {
                                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112493);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                            Aweme aweme2 = sourceModel.f8617m;
                            if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                                diggCount = statistics.getDiggCount();
                            } else {
                                diggCount = 0;
                            }
                            Aweme aweme3 = sourceModel.f8617m;
                            if (aweme3 != null) {
                                userDigg = aweme3.getUserDigg();
                            } else {
                                userDigg = 0;
                            }
                            C864680XpH c864680XpH = new C864680XpH(string, diggCount, userDigg);
                            InterfaceC872300Y3t interfaceC872300Y3tLJIJI = sourceModel.a.LJIJI();
                            if (interfaceC872300Y3tLJIJI != null) {
                                context = interfaceC872300Y3tLJIJI.getContext();
                            } else {
                                context = null;
                            }
                            String eventType = sourceModel.getEventType();
                            Aweme aweme4 = sourceModel.f8617m;
                            if (aweme4 == null || (aid = aweme4.getAid()) == null) {
                                aid = "";
                            }
                            return new C864660XpF(c864680XpH, context, eventType, aid);
                        }
                    }, null)));
                    arrayList2.add(new CommentComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864310Xog>() { // from class: X.0Xoe
                        @Override // X.InterfaceC864560Xp5
                        public final C864310Xog LIZ(SearchCardParams searchCardParams) {
                            String string;
                            SearchCardParams sourceModel = searchCardParams;
                            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                            Aweme aweme = sourceModel.f8617m;
                            if (aweme == null || (string = C877450YNo.LIZ(aweme)) == null) {
                                string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111617);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            }
                            return new C864310Xog(string, sourceModel.getEventType());
                        }
                    }, null)));
                    arrayList2.add(new CollectComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864340Xoj>() { // from class: X.0Xoi
                        @Override // X.InterfaceC864560Xp5
                        public final C864340Xoj LIZ(SearchCardParams searchCardParams) {
                            boolean zIsCollected;
                            long collectCount;
                            AwemeStatistics statistics;
                            SearchCardParams sourceModel = searchCardParams;
                            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                            Aweme aweme = sourceModel.f8617m;
                            if (aweme != null) {
                                zIsCollected = aweme.isCollected();
                            } else {
                                zIsCollected = false;
                            }
                            Aweme aweme2 = sourceModel.f8617m;
                            if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                                collectCount = statistics.getCollectCount();
                            } else {
                                collectCount = 0;
                            }
                            return new C864340Xoj(sourceModel.getEventType(), Long.valueOf(collectCount), zIsCollected);
                        }
                    }, null)));
                    arrayList2.add(new ShareComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864250Xoa>() { // from class: X.0XoX
                        @Override // X.InterfaceC864560Xp5
                        public final C864250Xoa LIZ(SearchCardParams searchCardParams) {
                            SearchCardParams sourceModel = searchCardParams;
                            Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                            Aweme aweme = sourceModel.f8617m;
                            if (aweme == null) {
                                return null;
                            }
                            return new C864250Xoa(C877450YNo.LJII(aweme), Integer.valueOf(C877450YNo.LIZLLL(aweme)), C877450YNo.LJ(aweme));
                        }
                    }, null)));
                    return arrayList2;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(new DiggComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864660XpF>() { // from class: X.0Xov
                    @Override // X.InterfaceC864560Xp5
                    public final C864660XpF LIZ(SearchCardParams searchCardParams) {
                        String string;
                        long diggCount;
                        int userDigg;
                        Context context;
                        String aid;
                        AwemeStatistics statistics;
                        SearchCardParams sourceModel = searchCardParams;
                        Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                        Aweme aweme = sourceModel.f8617m;
                        if (aweme == null || (string = C877450YNo.LIZIZ(aweme)) == null) {
                            string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112493);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                        Aweme aweme2 = sourceModel.f8617m;
                        if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                            diggCount = statistics.getDiggCount();
                        } else {
                            diggCount = 0;
                        }
                        Aweme aweme3 = sourceModel.f8617m;
                        if (aweme3 != null) {
                            userDigg = aweme3.getUserDigg();
                        } else {
                            userDigg = 0;
                        }
                        C864680XpH c864680XpH = new C864680XpH(string, diggCount, userDigg);
                        InterfaceC872300Y3t interfaceC872300Y3tLJIJI = sourceModel.a.LJIJI();
                        if (interfaceC872300Y3tLJIJI != null) {
                            context = interfaceC872300Y3tLJIJI.getContext();
                        } else {
                            context = null;
                        }
                        String eventType = sourceModel.getEventType();
                        Aweme aweme4 = sourceModel.f8617m;
                        if (aweme4 == null || (aid = aweme4.getAid()) == null) {
                            aid = "";
                        }
                        return new C864660XpF(c864680XpH, context, eventType, aid);
                    }
                }, null)));
                arrayList3.add(new CommentComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864310Xog>() { // from class: X.0Xoe
                    @Override // X.InterfaceC864560Xp5
                    public final C864310Xog LIZ(SearchCardParams searchCardParams) {
                        String string;
                        SearchCardParams sourceModel = searchCardParams;
                        Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                        Aweme aweme = sourceModel.f8617m;
                        if (aweme == null || (string = C877450YNo.LIZ(aweme)) == null) {
                            string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111617);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                        return new C864310Xog(string, sourceModel.getEventType());
                    }
                }, null)));
                arrayList3.add(new CollectComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864340Xoj>() { // from class: X.0Xoi
                    @Override // X.InterfaceC864560Xp5
                    public final C864340Xoj LIZ(SearchCardParams searchCardParams) {
                        boolean zIsCollected;
                        long collectCount;
                        AwemeStatistics statistics;
                        SearchCardParams sourceModel = searchCardParams;
                        Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                        Aweme aweme = sourceModel.f8617m;
                        if (aweme != null) {
                            zIsCollected = aweme.isCollected();
                        } else {
                            zIsCollected = false;
                        }
                        Aweme aweme2 = sourceModel.f8617m;
                        if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                            collectCount = statistics.getCollectCount();
                        } else {
                            collectCount = 0;
                        }
                        return new C864340Xoj(sourceModel.getEventType(), Long.valueOf(collectCount), zIsCollected);
                    }
                }, null)));
                return arrayList3;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(new DiggComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864660XpF>() { // from class: X.0Xov
                @Override // X.InterfaceC864560Xp5
                public final C864660XpF LIZ(SearchCardParams searchCardParams) {
                    String string;
                    long diggCount;
                    int userDigg;
                    Context context;
                    String aid;
                    AwemeStatistics statistics;
                    SearchCardParams sourceModel = searchCardParams;
                    Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                    Aweme aweme = sourceModel.f8617m;
                    if (aweme == null || (string = C877450YNo.LIZIZ(aweme)) == null) {
                        string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112493);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    Aweme aweme2 = sourceModel.f8617m;
                    if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                        diggCount = statistics.getDiggCount();
                    } else {
                        diggCount = 0;
                    }
                    Aweme aweme3 = sourceModel.f8617m;
                    if (aweme3 != null) {
                        userDigg = aweme3.getUserDigg();
                    } else {
                        userDigg = 0;
                    }
                    C864680XpH c864680XpH = new C864680XpH(string, diggCount, userDigg);
                    InterfaceC872300Y3t interfaceC872300Y3tLJIJI = sourceModel.a.LJIJI();
                    if (interfaceC872300Y3tLJIJI != null) {
                        context = interfaceC872300Y3tLJIJI.getContext();
                    } else {
                        context = null;
                    }
                    String eventType = sourceModel.getEventType();
                    Aweme aweme4 = sourceModel.f8617m;
                    if (aweme4 == null || (aid = aweme4.getAid()) == null) {
                        aid = "";
                    }
                    return new C864660XpF(c864680XpH, context, eventType, aid);
                }
            }, null)));
            arrayList4.add(new CommentComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864310Xog>() { // from class: X.0Xoe
                @Override // X.InterfaceC864560Xp5
                public final C864310Xog LIZ(SearchCardParams searchCardParams) {
                    String string;
                    SearchCardParams sourceModel = searchCardParams;
                    Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                    Aweme aweme = sourceModel.f8617m;
                    if (aweme == null || (string = C877450YNo.LIZ(aweme)) == null) {
                        string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111617);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                    return new C864310Xog(string, sourceModel.getEventType());
                }
            }, null)));
            return arrayList4;
        }
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(new DiggComponentModule(new C864500Xoz(new InterfaceC864560Xp5<SearchCardParams, C864660XpF>() { // from class: X.0Xov
            @Override // X.InterfaceC864560Xp5
            public final C864660XpF LIZ(SearchCardParams searchCardParams) {
                String string;
                long diggCount;
                int userDigg;
                Context context;
                String aid;
                AwemeStatistics statistics;
                SearchCardParams sourceModel = searchCardParams;
                Intrinsics.checkNotNullParameter(sourceModel, "sourceModel");
                Aweme aweme = sourceModel.f8617m;
                if (aweme == null || (string = C877450YNo.LIZIZ(aweme)) == null) {
                    string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112493);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                Aweme aweme2 = sourceModel.f8617m;
                if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                    diggCount = statistics.getDiggCount();
                } else {
                    diggCount = 0;
                }
                Aweme aweme3 = sourceModel.f8617m;
                if (aweme3 != null) {
                    userDigg = aweme3.getUserDigg();
                } else {
                    userDigg = 0;
                }
                C864680XpH c864680XpH = new C864680XpH(string, diggCount, userDigg);
                InterfaceC872300Y3t interfaceC872300Y3tLJIJI = sourceModel.a.LJIJI();
                if (interfaceC872300Y3tLJIJI != null) {
                    context = interfaceC872300Y3tLJIJI.getContext();
                } else {
                    context = null;
                }
                String eventType = sourceModel.getEventType();
                Aweme aweme4 = sourceModel.f8617m;
                if (aweme4 == null || (aid = aweme4.getAid()) == null) {
                    aid = "";
                }
                return new C864660XpF(c864680XpH, context, eventType, aid);
            }
        }, null)));
        return arrayList5;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.components.quick.BaseSearchComponentModule
    public final int LJJIFFI(C863080Xmh c863080Xmh) {
        C863080Xmh c863080Xmh2 = c863080Xmh;
        if (c863080Xmh2 != null && c863080Xmh2.a) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        for (View view2 : DitoUIUtils.INSTANCE.getChildren(view)) {
            if (view instanceof ViewGroup) {
                Context context = this.d;
                if (context == null) {
                    context = view.getContext();
                }
                Intrinsics.checkNotNull(context);
                int size = DitoUIUtils.INSTANCE.getChildren(view).size();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(view2, "view");
                if (size >= 4) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new LinearLayout.LayoutParams(0, -1, 1.0f));
                } else {
                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 94, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    int iLIZIZ = C14HI.LIZIZ(context, null, null);
                    if (iRoundToInt * size > iLIZIZ) {
                        iRoundToInt = iLIZIZ / size;
                    }
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iRoundToInt, -1);
                    LinearLayout linearLayout = (LinearLayout) view2;
                    linearLayout.setGravity(8388627);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractionGroupComponentModule(C864500Xoz bizProcessor, View view) {
        super(bizProcessor, view, 0, null, 60);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d2f83);
        if (C166700di.LIZ <= 3) {
            ViewGroup.LayoutParams layoutParams = viewLJIIZILJ.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIZILJ, marginLayoutParams);
        }
        return viewLJIIZILJ;
    }
}
