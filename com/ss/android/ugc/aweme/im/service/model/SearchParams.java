package com.ss.android.ugc.aweme.im.service.model;

import X.C1839470xrK;
import X.C1840050xsG;
import X.InterfaceC383400Etr;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SearchParams {
    public C1840050xsG LIZ;
    public InterfaceC383400Etr<IMContact> LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;
    public Boolean LJ;
    public boolean LJFF;
    public String LJI;
    public SearchAnimateType LJII;
    public SearchHeightType LJIIIIZZ;
    public boolean LJIIIZ;
    public C1839470xrK LJIIJ;
    public boolean LJIIJJI;
    public Integer LJIIL;
    public boolean LJIILIIL;

    public /* synthetic */ SearchParams(int i) {
        this();
    }

    public SearchParams() {
        this.LJFF = true;
        this.LJII = SearchAnimateType.PANEL;
        this.LJIIIIZZ = SearchHeightType.HIGH;
        this.LJIIIZ = true;
    }

    public static final class Builder {
        public C1840050xsG LIZ;
        public InterfaceC383400Etr<IMContact> LIZIZ;
        public Integer LIZJ;
        public Integer LIZLLL;
        public String LJ;
        public Boolean LJI;
        public Integer LJIIJ;
        public boolean LJIIJJI;
        public C1839470xrK LJIIL;
        public boolean LJIILIIL;
        public SearchAnimateType LJFF = SearchAnimateType.PANEL;
        public boolean LJII = true;
        public SearchHeightType LJIIIIZZ = SearchHeightType.HIGH;
        public boolean LJIIIZ = true;

        public final SearchParams build() {
            SearchParams searchParams = new SearchParams(0);
            searchParams.LIZ = this.LIZ;
            searchParams.LJI = this.LJ;
            searchParams.LJII = this.LJFF;
            searchParams.LJ = this.LJI;
            searchParams.LJFF = this.LJII;
            searchParams.LIZJ = this.LIZJ;
            searchParams.LJIIIIZZ = this.LJIIIIZZ;
            searchParams.LIZIZ = this.LIZIZ;
            searchParams.LJIIIZ = this.LJIIIZ;
            searchParams.LIZLLL = this.LIZLLL;
            searchParams.LJIIJ = this.LJIIL;
            searchParams.LJIIJJI = this.LJIILIIL;
            searchParams.LJIIL = this.LJIIJ;
            searchParams.LJIILIIL = this.LJIIJJI;
            return searchParams;
        }

        public final Builder searchHeightType(SearchHeightType searchHeightType) {
            Intrinsics.checkNotNullParameter(searchHeightType, "searchHeightType");
            this.LJIIIIZZ = searchHeightType;
            return this;
        }
    }
}
