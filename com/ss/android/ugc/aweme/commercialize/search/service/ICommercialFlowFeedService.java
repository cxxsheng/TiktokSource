package com.ss.android.ugc.aweme.commercialize.search.service;

import X.C0Y6X;
import X.C0YG6;
import X.C0YG9;
import X.C0YGB;
import X.C0YGC;
import X.C0YN0;
import X.C0YRS;
import X.C869480Xx1;
import X.C869520Xx5;
import X.C873240Y7j;
import X.C876060YIf;
import X.C877270YMw;
import X.C877280YMx;
import X.C890720YqB;
import X.InterfaceC1565800qjv;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.ss.android.ugc.aweme.commercialize.search.CommercialFlowFeedDelegateV2;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdLiveDelegate;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdLiveLynxDelegate;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdStaggerButtonDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;

/* loaded from: classes15.dex */
public interface ICommercialFlowFeedService {
    C890720YqB LJIIJJI();

    C0YRS LJIIL(Context context, View view);

    C0YN0 LJIILIIL(View view);

    C0YG6 LJIILJJIL();

    C869520Xx5 LJIILL(C869480Xx1 c869480Xx1);

    SearchAdStaggerButtonDelegate LJIILLIIL();

    Uri.Builder LJIIZILJ(Aweme aweme, String str);

    SearchAdLiveLynxDelegate LJIJ(View view);

    C877270YMw LJIJI(Context context, View view);

    CommercialFlowFeedDelegateV2 LJIJJ(Context context, View view, View view2, ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback);

    C877280YMx LJIJJLI(Context context, View view);

    SearchAdLiveDelegate LJIL();

    C876060YIf LJJ();

    C873240Y7j LJJI(C0Y6X c0y6x);

    C0YG9 LJJIFFI(Context context);

    C0YGB LJJII();

    C0YGC LJJIII();

    void LJJIIJ(AwemeRawAd awemeRawAd, Boolean bool, Boolean bool2, InterfaceC1565800qjv interfaceC1565800qjv);
}
