package com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate;

import X.AbstractC1106470en4;
import X.C1691750u14;
import X.C1693080u3D;
import X.C1697090u9g;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.service.RecommendSeriesFlowVMService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes19.dex */
public class FeedPlayletEntranceButtonDelegate extends AbstractC1106470en4 {
    public static final /* synthetic */ int LJIIJ = 0;
    public ViewModel LJI;
    public C1691750u14 LJII;
    public FeedEntranceButtonState LJFF = FeedEntranceButtonState.NONE;
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 277));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 278));

    @Override // X.AbstractC1106470en4
    public void LIZLLL(FeedPlayProgressParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.AbstractC1106470en4
    public void LIZJ() {
        this.LJI = null;
        this.LJII = null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class FeedEntranceButtonState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FeedEntranceButtonState[] $VALUES;
        public static final FeedEntranceButtonState AFTER_AUTO_ENTER;
        public static final FeedEntranceButtonState AUTO_ENTER;
        public static final FeedEntranceButtonState CURRENT_LOCKED;
        public static final FeedEntranceButtonState CURRENT_UNLOCKED;
        public static final FeedEntranceButtonState MANUAL_ENTER;
        public static final FeedEntranceButtonState NONE;

        public static EnumEntries<FeedEntranceButtonState> getEntries() {
            return $ENTRIES;
        }

        public static FeedEntranceButtonState[] values() {
            return (FeedEntranceButtonState[]) $VALUES.clone();
        }

        static {
            FeedEntranceButtonState feedEntranceButtonState = new FeedEntranceButtonState("NONE", 0);
            NONE = feedEntranceButtonState;
            FeedEntranceButtonState feedEntranceButtonState2 = new FeedEntranceButtonState("CURRENT_LOCKED", 1);
            CURRENT_LOCKED = feedEntranceButtonState2;
            FeedEntranceButtonState feedEntranceButtonState3 = new FeedEntranceButtonState("CURRENT_UNLOCKED", 2);
            CURRENT_UNLOCKED = feedEntranceButtonState3;
            FeedEntranceButtonState feedEntranceButtonState4 = new FeedEntranceButtonState("AUTO_ENTER", 3);
            AUTO_ENTER = feedEntranceButtonState4;
            FeedEntranceButtonState feedEntranceButtonState5 = new FeedEntranceButtonState("MANUAL_ENTER", 4);
            MANUAL_ENTER = feedEntranceButtonState5;
            FeedEntranceButtonState feedEntranceButtonState6 = new FeedEntranceButtonState("AFTER_AUTO_ENTER", 5);
            AFTER_AUTO_ENTER = feedEntranceButtonState6;
            FeedEntranceButtonState[] feedEntranceButtonStateArr = {feedEntranceButtonState, feedEntranceButtonState2, feedEntranceButtonState3, feedEntranceButtonState4, feedEntranceButtonState5, feedEntranceButtonState6};
            $VALUES = feedEntranceButtonStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(feedEntranceButtonStateArr);
        }

        public static FeedEntranceButtonState valueOf(String str) {
            return (FeedEntranceButtonState) Enum.valueOf(FeedEntranceButtonState.class, str);
        }

        public FeedEntranceButtonState(String str, int i) {
        }
    }

    public final EntertainmentButtonInfo LJI() {
        return (EntertainmentButtonInfo) this.LJIIIZ.getValue();
    }

    public final void LJIIIIZZ() {
        String eventType;
        FeedParam feedParamLJJ;
        VideoItemParams videoItemParams = this.LIZLLL;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        C1697090u9g.LJIILJJIL(eventType, "playlet_capsule_btn_show", MapsKt__MapsKt.emptyMap(), this.LIZJ, null);
    }

    @Override // X.AbstractC1106470en4
    public final void LIZ() {
        QContext qContext;
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJFF == FeedEntranceButtonState.NONE && C1693080u3D.LIZJ(this.LIZJ) && C1693080u3D.LJIIIIZZ(this.LIZJ)) {
            this.LJFF = FeedEntranceButtonState.CURRENT_LOCKED;
            EntertainmentButtonInfo entertainmentButtonInfo = (EntertainmentButtonInfo) this.LJIIIIZZ.getValue();
            if (entertainmentButtonInfo == null || (qContext = this.LIZIZ) == null || (lifecycleOwner = qContext.lifecycleOwner()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new FeedPlayletEntranceButtonDelegate$tryMoveToCurrentLocked$1$1(this, entertainmentButtonInfo, null), 3, null);
            return;
        }
        LJIIIZ();
    }

    public void LJIIIZ() {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJFF != FeedEntranceButtonState.NONE) {
            return;
        }
        if (!C1693080u3D.LJII(this.LIZJ) && !C1693080u3D.LJI(this.LIZJ)) {
            return;
        }
        this.LJFF = FeedEntranceButtonState.CURRENT_UNLOCKED;
        EntertainmentButtonInfo entertainmentButtonInfoLJI = LJI();
        if (entertainmentButtonInfoLJI != null) {
            LJIIIIZZ();
            QContext qContext = this.LIZIZ;
            if (qContext == null || (lifecycleOwner = qContext.lifecycleOwner()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new FeedPlayletEntranceButtonDelegate$tryMoveToCurrentUnlocked$1$1(this, entertainmentButtonInfoLJI, null), 3, null);
        }
    }

    public final void LJII(String enterMethod, boolean z) {
        String eventType;
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        HashMap map = new HashMap();
        if (enterMethod.length() > 0) {
            map.put("enter_method", enterMethod);
        }
        if (z) {
            map.put("capsule_btn_click_type", "auto");
        } else {
            map.put("capsule_btn_click_type", "click");
        }
        VideoItemParams videoItemParams = this.LIZLLL;
        if (videoItemParams != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        C1697090u9g.LJIILJJIL(eventType, "playlet_capsule_btn_click", map, this.LIZJ, null);
    }

    @Override // X.AbstractC1106470en4
    public void LIZIZ(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        ViewModel viewModelLIZIZ;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LIZIZ(qContext, videoItemParams, aweme);
        IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ();
        if (iRecommondSeriesFlowVMServiceLJIIIIZZ != null) {
            viewModelLIZIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZIZ(videoItemParams.fragment);
        } else {
            viewModelLIZIZ = null;
        }
        this.LJI = viewModelLIZIZ;
        this.LJII = (C1691750u14) ViewModelProviders.of(qContext.activity()).get(C1691750u14.class);
        this.LJFF = FeedEntranceButtonState.NONE;
    }

    public final void LJ(int i, String str, boolean z) {
        String eventType;
        Context context;
        String eventType2;
        String eventType3;
        String groupId;
        String string;
        int i2;
        String eventType4;
        IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ;
        String seriesId;
        GrantByStrategyConfig grantByStrategyConfig;
        String str2;
        String seriesId2;
        String eventType5;
        String aid;
        SeriesPlayDetailInfo seriesPlayDetailInfo;
        if (str != null) {
            VideoItemParams videoItemParams = this.LIZLLL;
            String str3 = "";
            if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
                eventType = "";
            }
            String seriesId3 = null;
            String strLJIL = C1697090u9g.LJIL(this.LIZJ, str, eventType, "feed_freebtn", null, null);
            if (strLJIL != null) {
                IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
                QContext qContext = this.LIZIZ;
                String seriesId4 = null;
                if (qContext != null) {
                    context = qContext.context();
                } else {
                    context = null;
                }
                Uri.Builder builderBuildUpon = Uri.parse(strLJIL).buildUpon();
                VideoItemParams videoItemParams2 = this.LIZLLL;
                if (videoItemParams2 != null) {
                    eventType2 = videoItemParams2.getEventType();
                } else {
                    eventType2 = null;
                }
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("from", eventType2);
                VideoItemParams videoItemParams3 = this.LIZLLL;
                if (videoItemParams3 != null) {
                    eventType3 = videoItemParams3.getEventType();
                } else {
                    eventType3 = null;
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("previous_page", eventType3);
                Aweme aweme = this.LIZJ;
                if (aweme != null) {
                    groupId = aweme.getGroupId();
                } else {
                    groupId = null;
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("group_id", groupId).appendQueryParameter("hide_panel", ProfileManager.VERSION);
                Aweme aweme2 = this.LIZJ;
                if (aweme2 != null && (seriesPlayDetailInfo = aweme2.seriesPlayInfo) != null) {
                    string = Long.valueOf(seriesPlayDetailInfo.seriesAwemeIndex).toString();
                } else {
                    string = null;
                }
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("series_aweme_index", string).appendQueryParameter("enter_type", String.valueOf(i));
                if (!z) {
                    Aweme aweme3 = this.LIZJ;
                    if (aweme3 != null) {
                        aid = aweme3.getAid();
                    } else {
                        aid = null;
                    }
                    builderAppendQueryParameter4.appendQueryParameter("aid", aid);
                }
                VideoItemParams videoItemParams4 = this.LIZLLL;
                if (videoItemParams4 != null && (eventType5 = videoItemParams4.getEventType()) != null) {
                    str3 = eventType5;
                }
                Map<String, String> mapLJII = C1697090u9g.LJII(str3, null, null, this.LIZJ, null, Boolean.FALSE);
                if (mapLJII != null) {
                    for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                        builderAppendQueryParameter4.appendQueryParameter(entry.getKey(), entry.getValue());
                    }
                }
                long seriesCurrentEpisode = 0;
                if (z) {
                    Aweme aweme4 = this.LIZJ;
                    if (aweme4 != null) {
                        seriesCurrentEpisode = aweme4.getSeriesCurrentEpisode();
                    }
                    i2 = ((int) seriesCurrentEpisode) + 1;
                } else {
                    Aweme aweme5 = this.LIZJ;
                    if (aweme5 != null) {
                        seriesCurrentEpisode = aweme5.getSeriesCurrentEpisode();
                    }
                    i2 = (int) seriesCurrentEpisode;
                }
                builderAppendQueryParameter4.appendQueryParameter("from_order", String.valueOf(i2));
                HashMap map = new HashMap();
                IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ2 = RecommendSeriesFlowVMService.LJIIIIZZ();
                if (iRecommondSeriesFlowVMServiceLJIIIIZZ2 != null) {
                    ViewModel viewModel = this.LJI;
                    Aweme aweme6 = this.LIZJ;
                    if (aweme6 != null) {
                        seriesId2 = aweme6.getSeriesId();
                    } else {
                        seriesId2 = null;
                    }
                    String strLJFF = iRecommondSeriesFlowVMServiceLJIIIIZZ2.LJFF(seriesId2, viewModel);
                    if (strLJFF != null) {
                        map.put("pre_current_episode", strLJFF);
                    }
                }
                Aweme aweme7 = this.LIZJ;
                if (aweme7 != null && (grantByStrategyConfig = aweme7.grantByStrategyConfig) != null && (str2 = grantByStrategyConfig.grantStrategyType) != null) {
                    map.put("strategy_type", str2);
                }
                builderAppendQueryParameter4.appendQueryParameter("log_extra", FormatExtensionKtKt.toJSONString(map));
                IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ3 = RecommendSeriesFlowVMService.LJIIIIZZ();
                if (iRecommondSeriesFlowVMServiceLJIIIIZZ3 != null) {
                    ViewModel viewModel2 = this.LJI;
                    Aweme aweme8 = this.LIZJ;
                    if (aweme8 != null) {
                        seriesId = aweme8.getSeriesId();
                    } else {
                        seriesId = null;
                    }
                    String strLIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ3.LIZ(seriesId, viewModel2);
                    if (strLIZ != null) {
                        builderAppendQueryParameter4.appendQueryParameter("recommend_info", strLIZ);
                    }
                }
                VideoItemParams videoItemParams5 = this.LIZLLL;
                if (videoItemParams5 != null) {
                    eventType4 = videoItemParams5.getEventType();
                } else {
                    eventType4 = null;
                }
                if (Intrinsics.areEqual(eventType4, "homepage_hot") && (iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ()) != null) {
                    ViewModel viewModel3 = this.LJI;
                    Aweme aweme9 = this.LIZJ;
                    if (aweme9 != null) {
                        seriesId3 = aweme9.getSeriesId();
                    }
                    Long lLIZJ = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZJ(seriesId3, viewModel3);
                    if (lLIZJ != null) {
                        builderAppendQueryParameter4.appendQueryParameter("pre_current_series_aweme_index", String.valueOf(lLIZJ.longValue()));
                    }
                    ViewModel viewModel4 = this.LJI;
                    Aweme aweme10 = this.LIZJ;
                    if (aweme10 != null) {
                        seriesId4 = aweme10.getSeriesId();
                    }
                    Integer numLIZLLL = iRecommondSeriesFlowVMServiceLJIIIIZZ.LIZLLL(seriesId4, viewModel4);
                    if (numLIZLLL != null) {
                        builderAppendQueryParameter4.appendQueryParameter("pre_current_series_material_type", String.valueOf(numLIZLLL.intValue()));
                    }
                }
                iPlayletActivityStartServiceActivity.LIZ(context, builderAppendQueryParameter4.build(), true);
            }
        }
    }
}
