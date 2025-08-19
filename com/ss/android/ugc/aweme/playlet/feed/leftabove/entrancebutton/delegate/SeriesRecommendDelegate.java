package com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate;

import X.AbstractC1106470en4;
import X.C1102940ehN;
import X.C1691750u14;
import X.C1693080u3D;
import X.C1697090u9g;
import X.InterfaceC790590Ut4;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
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
import com.ss.android.ugc.aweme.playlet.feed.leftabove.entrancebutton.delegate.SeriesRecommendDelegate;
import com.ss.android.ugc.aweme.playlet.service.IPlayletActivityStartService;
import com.ss.android.ugc.aweme.playlet.service.IRecommondSeriesFlowVMService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.service.RecommendSeriesFlowVMService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes19.dex */
public final class SeriesRecommendDelegate extends AbstractC1106470en4 {
    public static final /* synthetic */ int LJIIL = 0;
    public ViewModel LJI;
    public FragmentManager LJIIJJI;
    public SeriesRecommendButtonState LJFF = SeriesRecommendButtonState.NONE;
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 280));
    public final C1102940ehN LJIIIIZZ = new InterfaceC790590Ut4() { // from class: X.0ehN
        @Override // X.InterfaceC790590Ut4
        public final void LJI(Fragment fragment, FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "<unused var>");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (!(fragment instanceof InterfaceC1056080dTn)) {
                SeriesRecommendDelegate seriesRecommendDelegate = this.a;
                if (seriesRecommendDelegate.LJFF == SeriesRecommendDelegate.SeriesRecommendButtonState.AUTO_ENTER) {
                    seriesRecommendDelegate.LJIIIIZZ();
                }
            }
        }
    };
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 281));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 283));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class SeriesRecommendButtonState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SeriesRecommendButtonState[] $VALUES;
        public static final SeriesRecommendButtonState AFTER_AUTO_ENTER;
        public static final SeriesRecommendButtonState AUTO_ENTER;
        public static final SeriesRecommendButtonState MANUAL_ENTER;
        public static final SeriesRecommendButtonState NONE;

        public static EnumEntries<SeriesRecommendButtonState> getEntries() {
            return $ENTRIES;
        }

        public static SeriesRecommendButtonState[] values() {
            return (SeriesRecommendButtonState[]) $VALUES.clone();
        }

        static {
            SeriesRecommendButtonState seriesRecommendButtonState = new SeriesRecommendButtonState("NONE", 0);
            NONE = seriesRecommendButtonState;
            SeriesRecommendButtonState seriesRecommendButtonState2 = new SeriesRecommendButtonState("AUTO_ENTER", 1);
            AUTO_ENTER = seriesRecommendButtonState2;
            SeriesRecommendButtonState seriesRecommendButtonState3 = new SeriesRecommendButtonState("MANUAL_ENTER", 2);
            MANUAL_ENTER = seriesRecommendButtonState3;
            SeriesRecommendButtonState seriesRecommendButtonState4 = new SeriesRecommendButtonState("AFTER_AUTO_ENTER", 3);
            AFTER_AUTO_ENTER = seriesRecommendButtonState4;
            SeriesRecommendButtonState[] seriesRecommendButtonStateArr = {seriesRecommendButtonState, seriesRecommendButtonState2, seriesRecommendButtonState3, seriesRecommendButtonState4};
            $VALUES = seriesRecommendButtonStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(seriesRecommendButtonStateArr);
        }

        public static SeriesRecommendButtonState valueOf(String str) {
            return (SeriesRecommendButtonState) Enum.valueOf(SeriesRecommendButtonState.class, str);
        }

        public SeriesRecommendButtonState(String str, int i) {
        }
    }

    public final EntertainmentButtonInfo LJFF() {
        return (EntertainmentButtonInfo) this.LJIIIZ.getValue();
    }

    @Override // X.AbstractC1106470en4
    public final void LIZJ() {
        this.LJI = null;
        FragmentManager fragmentManager = this.LJIIJJI;
        if (fragmentManager != null) {
            fragmentManager.removeFragmentOnAttachListener(this.LJIIIIZZ);
        }
        this.LJIIJJI = null;
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    public final void LJII() {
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
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        if (this.LJFF == SeriesRecommendButtonState.NONE) {
            if (C1693080u3D.LJII(this.LIZJ) || C1693080u3D.LJI(this.LIZJ)) {
                this.LJFF = SeriesRecommendButtonState.MANUAL_ENTER;
                EntertainmentButtonInfo entertainmentButtonInfoLJFF = LJFF();
                if (entertainmentButtonInfoLJFF != null) {
                    LJII();
                    QContext qContext = this.LIZIZ;
                    if (qContext == null || (lifecycleOwner = qContext.lifecycleOwner()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesRecommendDelegate$tryMoveToMunualEnter$1$1(this, entertainmentButtonInfoLJFF, null), 3, null);
                }
            }
        }
    }

    public final void LJIIIIZZ() {
        QContext qContext;
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        SeriesRecommendButtonState seriesRecommendButtonState = this.LJFF;
        if (seriesRecommendButtonState != SeriesRecommendButtonState.AUTO_ENTER && seriesRecommendButtonState != SeriesRecommendButtonState.MANUAL_ENTER) {
            return;
        }
        this.LJFF = SeriesRecommendButtonState.AFTER_AUTO_ENTER;
        LJII();
        EntertainmentButtonInfo entertainmentButtonInfoLJFF = LJFF();
        if (entertainmentButtonInfoLJFF == null || (qContext = this.LIZIZ) == null || (lifecycleOwner = qContext.lifecycleOwner()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesRecommendDelegate$tryMoveToAfterAutoEnter$1$1(this, entertainmentButtonInfoLJFF, null), 3, null);
    }

    @Override // X.AbstractC1106470en4
    public final void LIZLLL(FeedPlayProgressParam param) {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        LifecycleOwner lifecycleOwner2;
        LifecycleCoroutineScope lifecycleScope2;
        LifecycleOwner lifecycleOwner3;
        LifecycleCoroutineScope lifecycleScope3;
        Intrinsics.checkNotNullParameter(param, "param");
        if (LJFF() != null) {
            long jLIZLLL = param.LIZLLL() - param.LJ();
            long jLongValue = ((Number) this.LJIIJ.getValue()).longValue();
            SeriesRecommendButtonState seriesRecommendButtonState = this.LJFF;
            SeriesRecommendButtonState seriesRecommendButtonState2 = SeriesRecommendButtonState.MANUAL_ENTER;
            if (seriesRecommendButtonState == seriesRecommendButtonState2) {
                if (jLIZLLL <= jLongValue && jLIZLLL >= 5000 && seriesRecommendButtonState == seriesRecommendButtonState2) {
                    this.LJFF = SeriesRecommendButtonState.AUTO_ENTER;
                    LJII();
                    QContext qContext = this.LIZIZ;
                    if (qContext == null || (lifecycleOwner3 = qContext.lifecycleOwner()) == null || (lifecycleScope3 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner3)) == null) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(lifecycleScope3, null, null, new SeriesRecommendDelegate$tryMoveToAutoEnter$1(this, jLIZLLL, jLongValue, null), 3, null);
                    return;
                }
                return;
            }
            SeriesRecommendButtonState seriesRecommendButtonState3 = SeriesRecommendButtonState.AUTO_ENTER;
            if (seriesRecommendButtonState != seriesRecommendButtonState3 || seriesRecommendButtonState != seriesRecommendButtonState3) {
                return;
            }
            if (jLIZLLL > jLongValue) {
                this.LJFF = seriesRecommendButtonState2;
                EntertainmentButtonInfo entertainmentButtonInfoLJFF = LJFF();
                if (entertainmentButtonInfoLJFF == null) {
                    return;
                }
                LJII();
                QContext qContext2 = this.LIZIZ;
                if (qContext2 == null || (lifecycleOwner2 = qContext2.lifecycleOwner()) == null || (lifecycleScope2 = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2)) == null) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope2, null, null, new SeriesRecommendDelegate$onAutoEnterProgressChange$1$1(this, entertainmentButtonInfoLJFF, null), 3, null);
                return;
            }
            QContext qContext3 = this.LIZIZ;
            if (qContext3 != null && (lifecycleOwner = qContext3.lifecycleOwner()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new SeriesRecommendDelegate$onAutoEnterProgressChange$2(this, jLIZLLL, jLongValue, null), 3, null);
            }
            if (jLIZLLL >= 600) {
                return;
            }
            EntertainmentButtonInfo entertainmentButtonInfoLJFF2 = LJFF();
            if (entertainmentButtonInfoLJFF2 != null) {
                LJ(entertainmentButtonInfoLJFF2.schema, true);
            }
            LJI("auto_inner", true);
            LJIIIIZZ();
        }
    }

    public final void LJI(String enterMethod, boolean z) {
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

    public final void LJ(String str, boolean z) {
        String eventType;
        String aid;
        Context context;
        String eventType2;
        String eventType3;
        String groupId;
        String string;
        int i;
        GrantByStrategyConfig grantByStrategyConfig;
        String str2;
        String seriesId;
        String eventType4;
        String aid2;
        SeriesPlayDetailInfo seriesPlayDetailInfo;
        if (str != null) {
            VideoItemParams videoItemParams = this.LIZLLL;
            String str3 = "";
            if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
                eventType = "";
            }
            Aweme aweme = this.LIZJ;
            String seriesId2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            String strLJIL = C1697090u9g.LJIL(aweme, str, eventType, "innerplay_recommend", null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_group_id", String.valueOf(aid))));
            if (strLJIL != null) {
                IPlayletActivityStartService iPlayletActivityStartServiceActivity = PlayletServiceProvider.INSTANCE.activity();
                QContext qContext = this.LIZIZ;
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
                Aweme aweme2 = this.LIZJ;
                if (aweme2 != null) {
                    groupId = aweme2.getGroupId();
                } else {
                    groupId = null;
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("group_id", groupId).appendQueryParameter("hide_panel", ProfileManager.VERSION);
                Aweme aweme3 = this.LIZJ;
                if (aweme3 != null && (seriesPlayDetailInfo = aweme3.seriesPlayInfo) != null) {
                    string = Long.valueOf(seriesPlayDetailInfo.seriesAwemeIndex).toString();
                } else {
                    string = null;
                }
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("series_aweme_index", string);
                if (!z) {
                    Aweme aweme4 = this.LIZJ;
                    if (aweme4 != null) {
                        aid2 = aweme4.getAid();
                    } else {
                        aid2 = null;
                    }
                    builderAppendQueryParameter4.appendQueryParameter("aid", aid2);
                }
                VideoItemParams videoItemParams4 = this.LIZLLL;
                if (videoItemParams4 != null && (eventType4 = videoItemParams4.getEventType()) != null) {
                    str3 = eventType4;
                }
                Map<String, String> mapLJII = C1697090u9g.LJII(str3, null, null, this.LIZJ, null, Boolean.FALSE);
                if (mapLJII != null) {
                    for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                        builderAppendQueryParameter4.appendQueryParameter(entry.getKey(), entry.getValue());
                    }
                }
                long seriesCurrentEpisode = 0;
                if (z) {
                    Aweme aweme5 = this.LIZJ;
                    if (aweme5 != null) {
                        seriesCurrentEpisode = aweme5.getSeriesCurrentEpisode();
                    }
                    i = ((int) seriesCurrentEpisode) + 1;
                } else {
                    Aweme aweme6 = this.LIZJ;
                    if (aweme6 != null) {
                        seriesCurrentEpisode = aweme6.getSeriesCurrentEpisode();
                    }
                    i = (int) seriesCurrentEpisode;
                }
                builderAppendQueryParameter4.appendQueryParameter("from_order", String.valueOf(i));
                HashMap map = new HashMap();
                IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ = RecommendSeriesFlowVMService.LJIIIIZZ();
                if (iRecommondSeriesFlowVMServiceLJIIIIZZ != null) {
                    ViewModel viewModel = this.LJI;
                    Aweme aweme7 = this.LIZJ;
                    if (aweme7 != null) {
                        seriesId = aweme7.getSeriesId();
                    } else {
                        seriesId = null;
                    }
                    String strLJFF = iRecommondSeriesFlowVMServiceLJIIIIZZ.LJFF(seriesId, viewModel);
                    if (strLJFF != null) {
                        map.put("pre_current_episode", strLJFF);
                    }
                }
                Aweme aweme8 = this.LIZJ;
                if (aweme8 != null && (grantByStrategyConfig = aweme8.grantByStrategyConfig) != null && (str2 = grantByStrategyConfig.grantStrategyType) != null) {
                    map.put("strategy_type", str2);
                }
                builderAppendQueryParameter4.appendQueryParameter("log_extra", FormatExtensionKtKt.toJSONString(map));
                IRecommondSeriesFlowVMService iRecommondSeriesFlowVMServiceLJIIIIZZ2 = RecommendSeriesFlowVMService.LJIIIIZZ();
                if (iRecommondSeriesFlowVMServiceLJIIIIZZ2 != null) {
                    ViewModel viewModel2 = this.LJI;
                    Aweme aweme9 = this.LIZJ;
                    if (aweme9 != null) {
                        seriesId2 = aweme9.getSeriesId();
                    }
                    String strLIZ = iRecommondSeriesFlowVMServiceLJIIIIZZ2.LIZ(seriesId2, viewModel2);
                    if (strLIZ != null) {
                        builderAppendQueryParameter4.appendQueryParameter("recommend_info", strLIZ);
                    }
                }
                iPlayletActivityStartServiceActivity.LIZ(context, builderAppendQueryParameter4.build(), true);
            }
        }
    }

    @Override // X.AbstractC1106470en4
    public final void LIZIZ(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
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
        ViewModelProviders.of(qContext.activity()).get(C1691750u14.class);
        this.LJFF = SeriesRecommendButtonState.NONE;
        FragmentManager supportFragmentManager = qContext.activity().getSupportFragmentManager();
        this.LJIIJJI = supportFragmentManager;
        if (supportFragmentManager != null) {
            supportFragmentManager.addFragmentOnAttachListener(this.LJIIIIZZ);
        }
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }
}
