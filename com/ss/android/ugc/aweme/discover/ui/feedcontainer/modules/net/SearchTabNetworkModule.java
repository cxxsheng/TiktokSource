package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net;

import X.C0YSH;
import X.C0Z14;
import X.C0ZDV;
import X.C0ZDW;
import X.C0ZHJ;
import X.C0ZJ2;
import X.C0ZJ3;
import X.C0ZJ4;
import X.C0ZJ9;
import X.C0ZJA;
import X.C0ZJD;
import X.C1170860gSv;
import X.C1171120gTL;
import X.C1176270gbe;
import X.C1181680gkN;
import X.C1182980gmT;
import X.C1183850gns;
import X.C318870CVe;
import X.C877210YMq;
import X.C898510Z6o;
import X.C898990Z8k;
import X.C899580ZAr;
import X.C901330ZHk;
import X.C901420ZHt;
import Y.AContinuationS187S0300000_21;
import Y.AObjectS159S0100000_21;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.framework.tabfeed.TabFeedManager;
import com.ss.android.ugc.aweme.keyword.SearchKeywordViewModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTabNetworkSearchMobFixExp;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class SearchTabNetworkModule<REQUEST extends C1181680gkN<RESPONSE>, RESPONSE extends C898510Z6o> extends C0ZJ3<REQUEST, RESPONSE> implements C0ZHJ {

    /* renamed from: m, reason: collision with root package name */
    public boolean f9511m;
    public String n;
    public C0Z14 o;
    public C0ZJ9 p;
    public SearchKeywordViewModel q;
    public C0ZDW r;
    public C0ZJA s;

    /* renamed from: t, reason: collision with root package name */
    public String f9512t = "";

    @Override // X.C0ZHJ
    public final void LJ(boolean z) {
    }

    public String LJJ() {
        return "switch_tab";
    }

    public abstract String LJJI();

    public boolean LJJIFFI() {
        return false;
    }

    public abstract void LJJII(String str);

    @Override // X.C0ZHJ
    public final void onCreate(Bundle bundle) {
    }

    @Override // X.C0ZHJ
    public final void onDestroy() {
    }

    @Override // X.C0ZHJ
    public final void onDestroyView() {
    }

    @Override // X.C0ZHJ
    public final void onPause() {
    }

    @Override // X.C0ZHJ
    public final void onResume() {
    }

    @Override // X.C0ZHJ
    public final void onStart() {
    }

    @Override // X.C0ZHJ
    public final void onStop() {
    }

    public static final class Companion {

        public static final class RealSearchResultParam extends SearchResultParam {
            public Object clone() {
                return super.clone();
            }
        }
    }

    public String LJIJJ() {
        return LJIJJLI();
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public final void LJFF() {
        this.c = false;
        C0ZJD c0zjd = this.g;
        if (c0zjd != null) {
            c0zjd.a = true;
        }
        this.g = null;
        this.g = null;
        this.h = false;
        this.i = false;
    }

    public final String LJIJJLI() {
        SearchResultParam searchResultParam;
        String searchEnterFromPage;
        C0Z14 c0z14 = this.o;
        if (c0z14 == null || (searchResultParam = c0z14.a) == null || (searchEnterFromPage = searchResultParam.getSearchEnterFromPage()) == null) {
            return "";
        }
        return searchEnterFromPage;
    }

    @Override // X.C901390ZHq, X.C0ZHN
    public void LJIIJJI(C901330ZHk moduleContext) {
        TabFeedManager tabFeedManagerLJJJI;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        this.o = C0YSH.LIZ(moduleContext.LIZIZ);
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        C0ZJA c0zjaLJFF = null;
        if (iSearchBusinessServiceLIZIZ != null) {
            tabFeedManagerLJJJI = iSearchBusinessServiceLIZIZ.LJJJI(moduleContext.LIZJ);
        } else {
            tabFeedManagerLJJJI = null;
        }
        this.p = tabFeedManagerLJJJI;
        this.q = (SearchKeywordViewModel) ViewModelProviders.of(moduleContext.LIZJ).get(SearchKeywordViewModel.class);
        this.r = (C0ZDW) ViewModelProviders.of(moduleContext.LIZJ).get(C0ZDW.class);
        if (C898990Z8k.LIZ) {
            ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ2 != null) {
                c0zjaLJFF = iSearchBusinessServiceLIZIZ2.LJFF(moduleContext.LIZJ);
            }
            this.s = c0zjaLJFF;
        }
        this.e.LIZ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 243));
    }

    @Override // X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        C899580ZAr value;
        String str;
        int iZ80;
        if (z && (value = ((SearchKeywordViewModel) ViewModelProviders.of(LJIILLIIL().LIZJ).get(SearchKeywordViewModel.class)).Yk1().getValue()) != null && (str = value.LIZ) != null) {
            if (!Intrinsics.areEqual(str, this.n)) {
                LJJII(str);
                return;
            }
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIZ = C1182980gmT.LJIIIZ(LJIJ());
            if (searchResultShowEventLJIIIZ.LJJJLL == 6 && !searchResultShowEventLJIIIZ.LJIL()) {
                C1182980gmT.LJII(LJIJ());
            }
            C0ZJ9 c0zj9 = this.p;
            if (c0zj9 != null) {
                iZ80 = c0zj9.z80(LJJI());
            } else {
                iZ80 = -1;
            }
            C1176270gbe.LJIIIZ = iZ80;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIL(X.C901420ZHt r5) {
        /*
            r4 = this;
            java.lang.String r0 = "requestAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule$RequestType r1 = r5.LIZ
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule$RequestType r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule.RequestType.LOAD_MORE
            if (r1 != r0) goto Le
            java.lang.String r0 = r4.f9512t
            return r0
        Le:
            X.0ZHk r0 = r4.LJIILLIIL()
            androidx.fragment.app.Fragment r3 = r0.LIZIZ
            boolean r0 = r3 instanceof X.C901250ZHc
            r1 = 0
            if (r0 == 0) goto L69
            com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment r3 = (com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment) r3
        L1b:
            X.0Z14 r0 = X.C0YSH.LIZ(r3)
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.search.model.SearchResultParam r2 = r0.a
        L23:
            if (r3 == 0) goto L89
            boolean r0 = X.C1176270gbe.LIZJ
            if (r0 == 0) goto L6b
            if (r2 == 0) goto L9f
            boolean r0 = r2.isDirectJump()
            if (r0 != 0) goto L8b
            kotlin.jvm.internal.ALambdaS852S0100000_21 r2 = new kotlin.jvm.internal.ALambdaS852S0100000_21
            r0 = 625(0x271, float:8.76E-43)
            r2.<init>(r4, r0)
            kotlin.Lazy r2 = kotlin.LazyKt__LazyJVMKt.lazy(r2)
            java.lang.Object r0 = r2.getValue()
            X.0geh r0 = (X.C1178160geh) r0
            kotlin.Pair<java.lang.String, java.lang.String> r0 = r0.j
            if (r0 == 0) goto L4a
            java.lang.Object r1 = r0.getFirst()
        L4a:
            java.lang.String r0 = X.C1176270gbe.LJIILL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L64
            java.lang.Object r0 = r2.getValue()
            X.0geh r0 = (X.C1178160geh) r0
            kotlin.Pair<java.lang.String, java.lang.String> r0 = r0.j
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L66
        L64:
            java.lang.String r0 = "click_more_general_list"
        L66:
            return r0
        L67:
            r2 = r1
            goto L23
        L69:
            r3 = r1
            goto L1b
        L6b:
            boolean r0 = X.C1176270gbe.LJIIJ
            if (r0 == 0) goto L89
            int r1 = X.C1176270gbe.LJIIL
            int r0 = r3.l
            if (r1 == r0) goto L89
            if (r2 == 0) goto L82
            boolean r0 = r2.isDirectJump()
            if (r0 != 0) goto L82
        L7d:
            java.lang.String r0 = r4.LJJ()
            return r0
        L82:
            boolean r0 = r4.LJJIFFI()
            if (r0 == 0) goto L89
            goto L7d
        L89:
            if (r2 == 0) goto L9f
        L8b:
            java.lang.String r0 = r2.getEnterMethod()
            if (r0 == 0) goto La2
            int r0 = r0.length()
            if (r0 == 0) goto La2
            if (r2 == 0) goto L9f
            java.lang.String r0 = r2.getEnterMethod()
            if (r0 != 0) goto La1
        L9f:
            java.lang.String r0 = ""
        La1:
            return r0
        La2:
            if (r2 == 0) goto L9f
            java.lang.String r0 = r2.getSearchFrom()
            if (r0 != 0) goto La1
            goto L9f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule.LJIL(X.0ZHt):java.lang.String");
    }

    public void LJJIII(C0ZDV searchEventParam) {
        String str;
        String searchFrom;
        int iIntValue;
        int iZ80;
        String saleType;
        String saleStyle;
        String saleTextContent;
        Integer numLIZ;
        Map<String, Object> ecomBtmMap;
        SearchEnterParam searchEnterParamLJJJZ;
        SearchResultParam searchResultParam;
        SearchResultParam searchResultParam2;
        C0ZJ4 c0zj4LJJJJJL;
        SearchResultParam searchResultParam3;
        SearchResultParam searchResultParam4;
        SearchResultParam searchResultParam5;
        String value;
        String value2;
        LiveData<String> liveDataD9;
        LiveData<String> liveDataKc;
        TabFeedModel tabFeedModelW40;
        Integer num;
        SearchResultParam searchResultParam6;
        NextLiveData<C899580ZAr> nextLiveDataYk1;
        C899580ZAr value3;
        TabFeedModel tabFeedModelW402;
        Integer num2;
        Intrinsics.checkNotNullParameter(searchEventParam, "searchEventParam");
        C0ZJ9 c0zj9 = this.p;
        if (c0zj9 != null && (tabFeedModelW402 = c0zj9.w40(LJJI())) != null && (num2 = tabFeedModelW402.feedType) != null) {
            int iIntValue2 = num2.intValue();
            boolean z = C1170860gSv.LIZ;
            C1170860gSv.LIZ(iIntValue2);
        }
        SearchKeywordViewModel searchKeywordViewModel = this.q;
        if (searchKeywordViewModel != null && (nextLiveDataYk1 = searchKeywordViewModel.Yk1()) != null && (value3 = nextLiveDataYk1.getValue()) != null) {
            str = value3.LIZ;
        } else {
            str = null;
        }
        searchEventParam.LIZJ = str;
        C0Z14 c0z14 = this.o;
        if (c0z14 == null || (searchResultParam6 = c0z14.a) == null || (searchFrom = searchResultParam6.getSearchFrom()) == null) {
            searchFrom = "";
        }
        searchEventParam.LIZLLL = searchFrom;
        boolean z2 = C1170860gSv.LIZ;
        C0ZJ9 c0zj92 = this.p;
        int iZ802 = -1;
        if (c0zj92 != null && (tabFeedModelW40 = c0zj92.w40(LJJI())) != null && (num = tabFeedModelW40.feedType) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        searchEventParam.LJIL = C1170860gSv.LIZIZ(iIntValue);
        searchEventParam.LJIIJ = C1176270gbe.LJIIIZ;
        C0ZJ9 c0zj93 = this.p;
        if (c0zj93 != null) {
            iZ80 = c0zj93.z80(LJJI());
        } else {
            iZ80 = -1;
        }
        searchEventParam.LJIIIZ = iZ80;
        if (C898990Z8k.LIZ) {
            C0ZJA c0zja = this.s;
            if (c0zja != null && (liveDataKc = c0zja.Kc()) != null) {
                value = liveDataKc.getValue();
            } else {
                value = null;
            }
            searchEventParam.LJJJLZIJ = value;
            C0ZJA c0zja2 = this.s;
            if (c0zja2 != null && (liveDataD9 = c0zja2.D9()) != null) {
                value2 = liveDataD9.getValue();
            } else {
                value2 = null;
            }
            searchEventParam.LJJJZ = value2;
        }
        C0Z14 c0z142 = this.o;
        if (c0z142 != null && (searchResultParam5 = c0z142.a) != null) {
            saleType = searchResultParam5.getSaleType();
        } else {
            saleType = null;
        }
        searchEventParam.LJJL = saleType;
        C0Z14 c0z143 = this.o;
        if (c0z143 != null && (searchResultParam4 = c0z143.a) != null) {
            saleStyle = searchResultParam4.getSaleStyle();
        } else {
            saleStyle = null;
        }
        searchEventParam.LJJLI = saleStyle;
        C0Z14 c0z144 = this.o;
        if (c0z144 != null && (searchResultParam3 = c0z144.a) != null) {
            saleTextContent = searchResultParam3.getSaleTextContent();
        } else {
            saleTextContent = null;
        }
        searchEventParam.LJJLIIIIJ = saleTextContent;
        C877210YMq c877210YMq = ISearchBusinessService.LIZ;
        c877210YMq.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (c0zj4LJJJJJL = iSearchBusinessServiceLIZIZ.LJJJJJL()) != null) {
            numLIZ = c0zj4LJJJJJL.LIZ(LJIILLIIL().LIZ);
        } else {
            numLIZ = null;
        }
        searchEventParam.LJJLIIIJJIZ = numLIZ;
        C0Z14 c0z145 = this.o;
        if (c0z145 != null && (searchResultParam2 = c0z145.a) != null) {
            ecomBtmMap = searchResultParam2.getEcomBtmMap();
        } else {
            ecomBtmMap = null;
        }
        searchEventParam.LJJLIL = ecomBtmMap;
        if (searchEventParam.LJJI == null && ((Boolean) SearchTabNetworkSearchMobFixExp.LIZ.getValue()).booleanValue()) {
            C0Z14 c0z146 = this.o;
            if (c0z146 != null) {
                searchResultParam = c0z146.a;
            } else {
                searchResultParam = null;
            }
            searchEventParam.LJJI = searchResultParam;
        }
        C0ZJ9 c0zj94 = this.p;
        if (c0zj94 != null) {
            iZ802 = c0zj94.z80(LJJI());
        }
        C1176270gbe.LJIIIZ = iZ802;
        c877210YMq.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ2 != null) {
            searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ2.LJJJZ(LJIILLIIL().LIZ);
        } else {
            searchEnterParamLJJJZ = null;
        }
        C1171120gTL.LJ(searchEventParam, searchEnterParamLJJJZ, null, null, LJIILLIIL().LIZIZ);
        ISearchBusinessService iSearchBusinessServiceLIZIZ3 = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ3 != null) {
            iSearchBusinessServiceLIZIZ3.LJJIZ(LJIILLIIL().LIZJ, searchEventParam);
        }
        ISearchBusinessService iSearchBusinessServiceLIZIZ4 = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ4 != null) {
            iSearchBusinessServiceLIZIZ4.LJJJJLI(LJIILLIIL().LIZJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013f  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.NiceNetworkModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIJI(X.C0ZJ6<RESPONSE> r11) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule.LJIJI(X.0ZJ6):void");
    }

    @Override // X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.NiceNetworkModule, X.InterfaceC901430ZHu
    public void Rv(C901420ZHt requestAction, C1183850gns<?> request) {
        String str;
        String str2;
        C1181680gkN c1181680gkN;
        Task taskLJIILIIL;
        Task taskContinueWithTask;
        NextLiveData<C899580ZAr> nextLiveDataYk1;
        C899580ZAr value;
        TabFeedModel tabFeedModelW40;
        Integer num;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(requestAction, "requestAction");
        Intrinsics.checkNotNullParameter(request, "request");
        INetworkModule.RequestType requestType = requestAction.LIZ;
        INetworkModule.RequestType requestType2 = INetworkModule.RequestType.REFRESH;
        if (requestType == requestType2) {
            this.f9512t = LJIL(requestAction);
            C901330ZHk c901330ZHkLJIILLIIL = LJIILLIIL();
            String str6 = this.f9512t;
            c901330ZHkLJIILLIIL.getClass();
            Intrinsics.checkNotNullParameter(str6, "<set-?>");
            C0ZDW c0zdw = this.r;
            if (c0zdw != null) {
                str3 = c0zdw.g;
            } else {
                str3 = null;
            }
            request.LJJIII(str3);
            if (Intrinsics.areEqual(this.f9512t, "switch_tab")) {
                C0ZDW c0zdw2 = this.r;
                if (c0zdw2 != null) {
                    str4 = c0zdw2.c;
                } else {
                    str4 = null;
                }
                request.LJJIIJ(str4);
                C0ZDW c0zdw3 = this.r;
                if (c0zdw3 != null) {
                    str5 = c0zdw3.a;
                } else {
                    str5 = null;
                }
                request.LJJIJIIJIL(str5);
            }
        } else {
            Object obj = LJIILLIIL().LJIILL.get(C318870CVe.class);
            if (!(obj instanceof C318870CVe)) {
                obj = null;
            }
            C318870CVe c318870CVe = (C318870CVe) obj;
            if (c318870CVe != null) {
                str = c318870CVe.LIZ;
            } else {
                str = null;
            }
            request.LJJIIZI(str);
        }
        C0ZDW c0zdw4 = this.r;
        if (c0zdw4 != null) {
            if (!TextUtils.isEmpty(c0zdw4.e)) {
                request.LJJ(c0zdw4.d);
                request.LJIL(c0zdw4.e);
            }
            request.LJIJJLI(c0zdw4.f);
        }
        request.LJJIJIIJI(this.f9512t);
        request.LJIJ(LJIJJ());
        C0ZJ9 c0zj9 = this.p;
        if (c0zj9 != null && (tabFeedModelW40 = c0zj9.w40(LJJI())) != null && (num = tabFeedModelW40.feedType) != null) {
            C1170860gSv.LIZJ(num.intValue());
        }
        SearchKeywordViewModel searchKeywordViewModel = this.q;
        if (searchKeywordViewModel != null && (nextLiveDataYk1 = searchKeywordViewModel.Yk1()) != null && (value = nextLiveDataYk1.getValue()) != null) {
            str2 = value.LIZ;
        } else {
            str2 = null;
        }
        this.n = str2;
        if ((request instanceof C1181680gkN) && (c1181680gkN = (C1181680gkN) request) != null) {
            INetworkModule.RequestType requestType3 = requestAction.LIZ;
            if (requestType3 == requestType2) {
                this.l = null;
            }
            if (requestType3 == requestType2) {
                if (requestAction.LIZIZ == INetworkModule.RequestSource.CORRECT) {
                    c1181680gkN.LJJJ(0);
                } else {
                    c1181680gkN.LJJJ(1);
                }
            }
            this.e.LJIIIIZZ(new C0ZJ2(requestAction, INetworkModule.LoadState.START));
            if (!NetworkUtils.isNetworkAvailable(LJIILLIIL().LIZJ)) {
                C0ZJD c0zjd = this.g;
                if (c0zjd != null) {
                    c0zjd.a = true;
                }
                this.g = null;
                this.h = false;
                this.i = false;
                this.e.LJIIIIZZ(new C0ZJ2(requestAction, INetworkModule.LoadState.ERROR));
                this.e.LJIIIIZZ(new C0ZJ2(requestAction, INetworkModule.LoadState.FINISH));
                INetworkModule.RequestType requestType4 = requestAction.LIZ;
                if (requestType4 == requestType2) {
                    this.e.LJIIIIZZ(new C0ZJ2(requestAction, INetworkModule.LoadState.REFRESH_FINISH));
                    return;
                } else {
                    if (requestType4 != INetworkModule.RequestType.LOAD_MORE) {
                        return;
                    }
                    this.e.LJIIIIZZ(new C0ZJ2(requestAction, INetworkModule.LoadState.LOADMORE_FINISH));
                    return;
                }
            }
            C0ZJD c0zjd2 = this.g;
            if (c0zjd2 != null) {
                c0zjd2.a = true;
            }
            C0ZJD c0zjd3 = new C0ZJD();
            this.g = c0zjd3;
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ == null || (taskLJIILIIL = iSearchBusinessServiceLIZIZ.LJIILIIL(this.k, request)) == null || (taskContinueWithTask = taskLJIILIIL.continueWithTask(c0zjd3)) == null) {
                return;
            }
            taskContinueWithTask.continueWith(new AContinuationS187S0300000_21(this, requestAction, request, 1));
        }
    }

    @Override // X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
