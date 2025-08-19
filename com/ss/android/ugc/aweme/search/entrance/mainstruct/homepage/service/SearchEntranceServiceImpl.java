package com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.service;

import X.AbstractC1038750d1q;
import X.C0LMM;
import X.C1048410dHQ;
import X.C1057370dVs;
import X.C1B9S;
import X.C788130Up6;
import X.InterfaceC1056920dV9;
import X.InterfaceC1057950dWo;
import X.InterfaceC374110Ees;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.c2feed.data.SearchC2Variable;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.c2feed.experiment.SearchDoubleColumnSar;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.detailpage.SearchBarViewHolder;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance;
import com.ss.android.ugc.aweme.search.entrance.siyuzhanghao.comment.monitor.CommentSearchPluginPreloadMonitor;
import com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPPSearchPictureModule;
import com.ss.android.ugc.aweme.search.entrance.visual.lpp.LPPSearchVideoSnapshotModule;
import com.ss.android.ugc.aweme.search.entrance.visual.pause_tag.FeedSearchTagModule;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class SearchEntranceServiceImpl implements ISearchEntranceService {
    public static volatile SearchEntranceServiceImpl LIZ;

    public static SearchEntranceServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (SearchEntranceServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SearchEntranceServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public final Class<?> getSearchEntranceClazz() {
        return SearchEntrance.class;
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public final AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>> getCommentPageSearchComponent() {
        return new AbstractC1038750d1q<C1048410dHQ, C1057370dVs>() { // from class: X.0dVx
            @Override // X.AbstractC1038750d1q
            public final StateViewModel LJ() {
                return new C1057370dVs(new C1048410dHQ(null));
            }

            @Override // X.AbstractC1038750d1q
            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                C1057370dVs viewModel = (C1057370dVs) stateViewModel;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new C1057930dWm(viewModel);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public final InterfaceC1056920dV9 getCommentSearchPluginPreloadMonitor() {
        return new CommentSearchPluginPreloadMonitor();
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public final QUIModule getLPPSearchPictureModule() {
        return new LPPSearchPictureModule();
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public final QUIModule getLPPSearchVideoModule() {
        return new LPPSearchVideoSnapshotModule();
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public final C1B9S getSearchC2VariableCollector() {
        return new C1B9S() { // from class: X.0htl
            @Override // X.C1B9S
            public final boolean isEnable() {
                return SearchDoubleColumnSar.LIZ();
            }

            @Override // X.C1B9S
            public final boolean LJII(JSONObject videoInfoExtra) {
                Intrinsics.checkNotNullParameter(videoInfoExtra, "videoInfoExtra");
                return C1225930htk.LIZJ(videoInfoExtra);
            }

            @Override // X.C1B9S
            public final String LJIIIIZZ(String eventType) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                return C1225930htk.LIZIZ(eventType);
            }

            @Override // X.C1B9S
            public final void LJI(String eventType) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                if (SearchDoubleColumnSar.LIZ()) {
                    SearchC2Variable searchC2VariableLIZ = C1225930htk.LIZ(eventType);
                    ((C1225960htn) searchC2VariableLIZ.LIZIZ.getValue()).LIZ.evictAll();
                    ((C1225960htn) searchC2VariableLIZ.LIZLLL.getValue()).LIZ.evictAll();
                    ((ConcurrentHashMap) searchC2VariableLIZ.LIZJ.getValue()).clear();
                    ((ConcurrentHashMap) searchC2VariableLIZ.LJ.getValue()).clear();
                }
            }

            @Override // X.C1B9S
            public final void LIZJ(String eventType) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                if (SearchDoubleColumnSar.LIZ()) {
                    SearchC2Variable searchC2VariableLIZ = C1225930htk.LIZ(eventType);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hasCardClick = ");
                    sb.append(searchC2VariableLIZ.LIZ);
                    StringBuilderCache.release(sb);
                    if (searchC2VariableLIZ.LIZ) {
                        searchC2VariableLIZ.LIZ = false;
                    } else {
                        if (!SearchDoubleColumnSar.LIZ()) {
                            return;
                        }
                        SearchC2Variable searchC2VariableLIZ2 = C1225930htk.LIZ(eventType);
                        ((C1225960htn) searchC2VariableLIZ2.LIZLLL.getValue()).LIZ.evictAll();
                        ((ConcurrentHashMap) searchC2VariableLIZ2.LJ.getValue()).clear();
                    }
                }
            }

            @Override // X.C1B9S
            public final boolean LIZLLL(String eventType, JSONObject json) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(json, "json");
                return C1225930htk.LIZLLL(eventType, json);
            }

            @Override // X.C1B9S
            public final String LIZ(String eventType, String aid) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(aid, "aid");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(eventType);
                sb.append('_');
                sb.append(aid);
                return StringBuilderCache.release(sb);
            }

            @Override // X.C1B9S
            public final void LIZIZ(String eventType, String aid) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(aid, "aid");
                if (SearchDoubleColumnSar.LIZ()) {
                    SearchC2Variable searchC2VariableLIZ = C1225930htk.LIZ(eventType);
                    ((C1225960htn) searchC2VariableLIZ.LIZIZ.getValue()).LIZ(aid);
                    ((ConcurrentHashMap) searchC2VariableLIZ.LIZJ.getValue()).put(aid, Long.valueOf(System.currentTimeMillis()));
                }
            }

            @Override // X.C1B9S
            public final void LJ(String eventType, String aid, boolean z) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(aid, "aid");
                if (SearchDoubleColumnSar.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aid = ");
                    sb.append(aid);
                    sb.append(", isCardClick = ");
                    sb.append(z);
                    StringBuilderCache.release(sb);
                    SearchC2Variable searchC2VariableLIZ = C1225930htk.LIZ(eventType);
                    ((C1225960htn) searchC2VariableLIZ.LIZLLL.getValue()).LIZ(aid);
                    ((ConcurrentHashMap) searchC2VariableLIZ.LJ.getValue()).put(aid, Long.valueOf(System.currentTimeMillis()));
                    if (z) {
                        searchC2VariableLIZ.LIZ = true;
                    }
                }
            }

            @Override // X.C1B9S
            public final void LJFF(SmartRoute smartRoute, JSONObject jSONObject, String eventType) {
                Intrinsics.checkNotNullParameter(smartRoute, "smartRoute");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                if (SearchDoubleColumnSar.LIZ()) {
                    if (jSONObject == null) {
                        jSONObject = new JSONObject();
                    }
                    if (SearchDoubleColumnSar.LIZ()) {
                        LIZLLL(eventType, jSONObject);
                    }
                    smartRoute.withParam("video_info_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    smartRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
                    if (C1225930htk.LIZJ(jSONObject)) {
                        String strLIZIZ = C1225930htk.LIZIZ(eventType);
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        smartRoute.withParam("group_id", strLIZIZ);
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public final InterfaceC1057950dWo getSearchEntranceAbility() {
        ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
        if (mainActivity != null && (mainActivity instanceof LifecycleOwner)) {
            C788130Up6.LIZ.getClass();
            return (InterfaceC1057950dWo) C788130Up6.LJFF(InterfaceC1057950dWo.class, (LifecycleOwner) mainActivity);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public final QUIModule getVideoFeedSearchTag(int i) {
        return new FeedSearchTagModule(i);
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public final C0LMM getSearchBarViewHolder(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new SearchBarViewHolder(activity);
    }

    @Override // com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService
    public final InterfaceC1057950dWo getSearchEntranceAbility(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C788130Up6.LIZ.getClass();
        return (InterfaceC1057950dWo) C788130Up6.LJFF(InterfaceC1057950dWo.class, lifecycleOwner);
    }
}
