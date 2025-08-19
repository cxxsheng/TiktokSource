package com.ss.android.ugc.aweme.commercialize.service;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.model.InteractiveInformation;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdLoadMoreInfo;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdStackInfo;
import java.util.EmptyStackException;
import java.util.Stack;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchAdLoadMoreParamsService implements ISearchAdStackService {
    public static volatile SearchAdLoadMoreParamsService LIZIZ;
    public final Stack<SearchAdStackInfo> LIZ = new Stack<>();

    public static SearchAdLoadMoreParamsService LJFF() {
        if (LIZIZ == null) {
            synchronized (SearchAdLoadMoreParamsService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchAdLoadMoreParamsService();
                }
            }
        }
        return LIZIZ;
    }

    public static ISearchAdStackService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAdStackService.class, false);
        if (serviceFromMap != null) {
            return (ISearchAdStackService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ISearchAdStackService
    public final void LIZIZ() {
        try {
            this.LIZ.pop();
        } catch (EmptyStackException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.se.sea75", "pop1seaadsta4i", "java/util/EmptyStackException", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ISearchAdStackService
    public final SearchAdStackInfo LIZLLL() {
        try {
            return this.LIZ.peek();
        } catch (EmptyStackException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.se.sea75", "gcuseasta4i", "java/util/EmptyStackException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ISearchAdStackService
    public final void LIZ() {
        SearchAdLoadMoreInfo searchAdLoadMoreInfo;
        try {
            SearchAdStackInfo searchAdStackInfoPeek = this.LIZ.peek();
            if (searchAdStackInfoPeek != null && (searchAdLoadMoreInfo = searchAdStackInfoPeek.getSearchAdLoadMoreInfo()) != null) {
                searchAdLoadMoreInfo.setLoadMoreType(0);
                CopyOnWriteArrayList<InteractiveInformation> interactiveInformations = searchAdLoadMoreInfo.getInteractiveInformations();
                if (interactiveInformations != null) {
                    interactiveInformations.clear();
                }
            }
        } catch (EmptyStackException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.se.sea75", "clecusealomori", "java/util/EmptyStackException", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ISearchAdStackService
    public final void LIZJ(SearchAdStackInfo searchAdStackInfo) {
        Intrinsics.checkNotNullParameter(searchAdStackInfo, "searchAdStackInfo");
        this.LIZ.push(searchAdStackInfo);
    }
}
