package com.ss.android.ugc.aweme.discover.ui.feedcontainer.poi;

import X.AbstractC878530YRs;
import X.C0BFW;
import X.C0YSH;
import X.C0Z14;
import X.C1178820gfl;
import X.C1187770guC;
import X.C1187840guJ;
import X.C1188190gus;
import X.C1188400gvD;
import X.C1188410gvE;
import X.C1192580h1x;
import X.C938603ev;
import X.InterfaceC1186810gse;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.RemoteCityFilterCardStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchRemoteFilterFactoryDataType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.poi.SearchRemoteCityFilterFactory;
import com.ss.android.ugc.aweme.search.components.filter.FilterContainerView;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchRemoteCityFilterFactory extends AbstractC878530YRs<SearchRemoteFilterFactoryDataType> {
    public static int LIZJ;
    public static int LIZLLL;
    public static final C1188410gvE LJ = new C0BFW() { // from class: X.0gvE
        @Override // X.C0BFW
        public final void onScrollChanged(int i, int i2, int i3, int i4) {
            SearchRemoteCityFilterFactory.LIZJ = i;
            SearchRemoteCityFilterFactory.LIZLLL = i2;
        }
    };
    public static volatile SearchRemoteCityFilterFactory LJFF;
    public final String LIZIZ = "427136";

    public static SearchRemoteCityFilterFactory LIZ() {
        if (LJFF == null) {
            synchronized (SearchRemoteCityFilterFactory.class) {
                if (LJFF == null) {
                    LJFF = new SearchRemoteCityFilterFactory();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    public static final class RemoteCityFilterCard extends AbstractCachalotCard<RemoteCityFilterCardStruct> {
        public final CachalotContext e;
        public final ViewGroup f;
        public final Lazy g;
        public final Fragment h;
        public final InterfaceC1186810gse i;
        public final ArrayList<C1188190gus> j;
        public final C1188400gvD k;
        public final FilterViewModel l;

        /* renamed from: m, reason: collision with root package name */
        public final Lazy f9540m;

        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        public final View getView() {
            return (View) this.g.getValue();
        }

        public static C1187840guJ LJJLIIIJJIZ(RemoteCityFilterCardStruct remoteCityFilterCardStruct) {
            Object objPut;
            C1187840guJ c1187840guJ = new C1187840guJ(null, null, null, null, null, 63);
            c1187840guJ.LIZ = remoteCityFilterCardStruct.getCityCode();
            c1187840guJ.LIZIZ = remoteCityFilterCardStruct.getCityName();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("city_name", remoteCityFilterCardStruct.getCityName());
                objPut = jSONObject.put("city_code", remoteCityFilterCardStruct.getCityCode());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.p.sea150", "buselit", "java/lang/Exception", ProfileManager.VERSION);
                objPut = Unit.INSTANCE;
            }
            SelectItemStatus selectItemStatus = new SelectItemStatus();
            selectItemStatus.setConditionField(remoteCityFilterCardStruct.getConditionField());
            selectItemStatus.setConditionValue(remoteCityFilterCardStruct.getConditionValue());
            selectItemStatus.setText(remoteCityFilterCardStruct.getCityName());
            selectItemStatus.setType(remoteCityFilterCardStruct.getType());
            selectItemStatus.setRawData(objPut.toString());
            c1187840guJ.LJFF = selectItemStatus;
            return c1187840guJ;
        }

        public final void LJJLIIIJLLLLLLLZ(SelectItemStatus selectItemStatus) {
            SearchResultParam searchResultParam;
            C1178820gfl c1178820gfl = (C1178820gfl) this.f9540m.getValue();
            String keyword = null;
            if (c1178820gfl != null) {
                c1178820gfl.a = null;
            }
            C0Z14 c0z14LIZ = C0YSH.LIZ(this.h);
            if (c0z14LIZ != null) {
                searchResultParam = c0z14LIZ.a;
            } else {
                searchResultParam = null;
            }
            JSONObject jSONObject = new JSONObject();
            if (selectItemStatus != null) {
                try {
                    jSONObject.put("city_select_status", C1192580h1x.LIZIZ.anyToJsonObject(selectItemStatus, GsonUtil.getGson()));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.p.sea150", "gesorp", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            SearchResultParam searchResultParam2 = new SearchResultParam();
            if (searchResultParam != null) {
                keyword = searchResultParam.getKeyword();
            }
            searchResultParam2.setKeyword(keyword);
            searchResultParam2.setOffsite(true);
            InterfaceC1186810gse interfaceC1186810gse = this.i;
            if (interfaceC1186810gse != null) {
                Intrinsics.checkNotNull(searchResultParam2);
                interfaceC1186810gse.searchWithCustomizeSortParam(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, searchResultParam2);
            }
        }

        public static FilterContainerView LJJLIIJ(Context context, boolean z) {
            FilterContainerView filterContainerView = new FilterContainerView(context, null);
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(filterContainerView, new ViewGroup.LayoutParams(-1, (int) C938603ev.LIZ(45)));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(filterContainerView, new ViewGroup.LayoutParams(-1, -2));
            }
            filterContainerView.setOverScrollMode(2);
            filterContainerView.setHorizontalScrollBarEnabled(false);
            filterContainerView.setVerticalScrollBarEnabled(false);
            filterContainerView.setClipChildren(false);
            filterContainerView.setClipToPadding(false);
            return filterContainerView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RemoteCityFilterCard(CachalotContext cachalotContext, ViewGroup parent) {
            super(cachalotContext);
            Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.e = cachalotContext;
            this.f = parent;
            this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 193));
            Object objLIZLLL = cachalotContext.LIZLLL(Fragment.class);
            Intrinsics.checkNotNull(objLIZLLL, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            Fragment fragment = (Fragment) objLIZLLL;
            this.h = fragment;
            Object objLJFF = cachalotContext.LJFF("IFilterAbility");
            Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.components.filter.IFilterAbility");
            this.i = (InterfaceC1186810gse) objLJFF;
            this.j = new ArrayList<>();
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.k = (C1188400gvD) ViewModelProviders.of(fragment).get(C1188400gvD.class);
            this.l = C1187770guC.LIZIZ(fragment);
            this.f9540m = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 192));
        }

        /* JADX WARN: Removed duplicated region for block: B:105:0x028c  */
        /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x010f  */
        @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onBindData(java.lang.Object r16, org.json.JSONObject r17) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 756
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.poi.SearchRemoteCityFilterFactory.RemoteCityFilterCard.onBindData(java.lang.Object, org.json.JSONObject):void");
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new RemoteCityFilterCard(cachalotContext, parent);
    }
}
