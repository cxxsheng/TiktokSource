package com.ss.android.ugc.aweme.mix.refactor.extension;

import X.C03B7;
import X.C1068800doJ;
import X.C1699210uD6;
import X.InterfaceC1992507kW;
import X.InterfaceC566440M3j;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.mix.api.Source;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class CompilationInnerMobExtension extends DetailFeedMobExtension<CompilationPageParam> {
    public final Lazy dataVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 583));

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean appendParamForPanelEvent(String panelEventName, InterfaceC566440M3j detailParamProvider) {
        Intrinsics.checkNotNullParameter(panelEventName, "panelEventName");
        Intrinsics.checkNotNullParameter(detailParamProvider, "detailParamProvider");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public boolean enableStayTime() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public AnalysisStayTimeFragmentComponent.IEvent stayTimeEvent() {
        return new AnalysisStayTimeFragmentComponent.IEvent() { // from class: X.0uCi
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStart() {
            }

            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void onTimeStop() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.base.component.AnalysisStayTimeFragmentComponent.IEvent
            public final void sendEvent(long j) {
                String str;
                String uid;
                Integer numValueOf;
                String str2;
                String gameContentCollectionId;
                Aweme second;
                User user;
                String strLIZIZ = C1699130uCy.LIZIZ(this.a.getDataVM().Zk1());
                MixVideoParam mixParam = ((CompilationPageParam) this.a.getFeedParam()).getMixParam();
                if (mixParam == null) {
                    mixParam = new MixVideoParam();
                }
                MixStruct mixStructZk1 = this.a.getDataVM().Zk1();
                C1699210uD6 dataVM = this.a.getDataVM();
                Intrinsics.checkNotNullParameter(dataVM, "dataVM");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Pair[] pairArr = new Pair[8];
                pairArr[0] = TuplesKt.to("enter_from", strLIZIZ);
                Integer numValueOf2 = null;
                if (mixStructZk1 != null) {
                    str = mixStructZk1.mixId;
                } else {
                    str = null;
                }
                pairArr[1] = TuplesKt.to("compilation_id", str);
                if (mixStructZk1 != null && (user = mixStructZk1.author) != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                pairArr[2] = TuplesKt.to("author_id", uid);
                pairArr[3] = TuplesKt.to("previous_page", mixParam.getPreviousPage());
                pairArr[4] = TuplesKt.to("pre_compilation_id", mixParam.preMixId);
                pairArr[5] = TuplesKt.to("feed_group_id", mixParam.feedAid);
                pairArr[6] = TuplesKt.to("feed_author_id", mixParam.feedAuthorId);
                if (mixStructZk1 != null) {
                    numValueOf = Integer.valueOf(mixStructZk1.mixPicType);
                } else {
                    numValueOf = null;
                }
                pairArr[7] = TuplesKt.to("mix_pic_type", C1699330uDI.LIZ(numValueOf));
                eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
                MixEventExportExtensionKt.LIZ(eventMapBuilderNewBuilder, null, mixStructZk1, 1);
                eventMapBuilderNewBuilder.appendParam("duration", j);
                if (mixStructZk1 != null) {
                    str2 = mixStructZk1.mixId;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("playlist_id", str2);
                if (mixStructZk1 != null) {
                    gameContentCollectionId = mixStructZk1.getGameContentCollectionId();
                } else {
                    gameContentCollectionId = null;
                }
                eventMapBuilderNewBuilder.appendParam("game_content_collection_id", gameContentCollectionId);
                eventMapBuilderNewBuilder.appendParam("compilation_enter_method", mixParam.compilationEnterMethod);
                if (mixStructZk1 != null && C1694890u68.LIZJ(mixStructZk1)) {
                    eventMapBuilderNewBuilder.appendParam("mix_id", mixStructZk1.mixId);
                    eventMapBuilderNewBuilder.appendParam("mix_category", "compilation");
                    eventMapBuilderNewBuilder.appendParam("mix_name", mixStructZk1.mixName);
                    Pair<? extends Source, ? extends Aweme> value = dataVM.d.getValue();
                    if (value != null && (second = value.getSecond()) != null) {
                        numValueOf2 = Integer.valueOf(second.getSeriesPaidStatus());
                    }
                    eventMapBuilderNewBuilder.appendParam("payment_status", numValueOf2);
                }
                String trackParamsExtra = mixParam.getTrackParamsExtra();
                if (trackParamsExtra != null) {
                    AhaUtil.Companion.getClass();
                    JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(trackParamsExtra);
                    if (jSONObjectString2JSONObject != null) {
                        eventMapBuilderNewBuilder.appendParam("play_video_type", jSONObjectString2JSONObject.optString("play_video_type"));
                        eventMapBuilderNewBuilder.appendParam("feed_group_id", jSONObjectString2JSONObject.optString("feed_group_id"));
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "innerStayTime", "(Ljava/lang/String;JLcom/ss/android/ugc/aweme/mix/model/MixVideoParam;Lcom/ss/android/ugc/aweme/feed/model/MixStruct;Lcom/ss/android/ugc/aweme/mix/refactor/CompilationDataViewModel;)V", ProfileManager.VERSION);
            }
        };
    }

    public final C1699210uD6 getDataVM() {
        return (C1699210uD6) this.dataVM$delegate.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.mob.DetailFeedMobExtension
    public void provideViewHolderParams(C03B7 trackParams, Aweme aweme, IFeedViewHolder viewHolder) {
        String eventType;
        int i;
        MixStruct mixInfo;
        HashMap<String, String> map;
        String enterSource;
        String trackParamsExtra;
        String str;
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        VideoItemParams videoItemParams = viewHolder.getVideoItemParams();
        String str2 = null;
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        } else {
            eventType = null;
        }
        if (Intrinsics.areEqual(eventType, "compilation_play")) {
            MixVideoParam mixParam = ((CompilationPageParam) getFeedParam()).getMixParam();
            if (mixParam != null) {
                str = mixParam.feedAid;
            } else {
                str = null;
            }
            C1068800doJ.LIZ(trackParams, "feed_group_id", str, InterfaceC1992507kW.LIZ);
            MixVideoParam mixParam2 = ((CompilationPageParam) getFeedParam()).getMixParam();
            if (mixParam2 != null) {
                str2 = mixParam2.feedAuthorId;
            }
            C1068800doJ.LIZ(trackParams, "feed_author_id", str2, InterfaceC1992507kW.LIZ);
        }
        MixVideoParam mixParam3 = ((CompilationPageParam) getFeedParam()).getMixParam();
        if (mixParam3 != null && (trackParamsExtra = mixParam3.getTrackParamsExtra()) != null) {
            AhaUtil.Companion.getClass();
            JSONObject jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(trackParamsExtra);
            if (jSONObjectString2JSONObject != null) {
                C1068800doJ.LIZ(trackParams, "play_video_type", jSONObjectString2JSONObject.optString("play_video_type"), InterfaceC1992507kW.LIZ);
                trackParams.LIZJ(jSONObjectString2JSONObject.optString("feed_group_id"), "feed_group_id", true, "default");
            }
        }
        MixVideoParam mixParam4 = ((CompilationPageParam) getFeedParam()).getMixParam();
        if (mixParam4 != null && (enterSource = mixParam4.getEnterSource()) != null && mixParam4.isXTabPage() && !TextUtils.isEmpty(enterSource)) {
            C1068800doJ.LIZ(trackParams, "enter_source", enterSource, InterfaceC1992507kW.LIZ);
        }
        MixVideoParam mixParam5 = ((CompilationPageParam) getFeedParam()).getMixParam();
        if (mixParam5 != null && (map = mixParam5.logExtraMap) != null) {
            C1068800doJ.LIZ(trackParams, "compilation_recommend_type", map.get("compilation_recommend_type"), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(trackParams, "previous_second_page", map.get("previous_second_page"), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(trackParams, "data_type", map.get("data_type"), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(trackParams, "card_type", map.get("card_type"), InterfaceC1992507kW.LIZ);
            C1068800doJ.LIZ(trackParams, "origin_compilation_entrance", map.get("origin_compilation_entrance"), InterfaceC1992507kW.LIZ);
        }
        MixVideoParam mixParam6 = ((CompilationPageParam) getFeedParam()).getMixParam();
        if (mixParam6 != null && (mixInfo = mixParam6.getMixInfo()) != null) {
            i = mixInfo.innerType;
        } else {
            i = 0;
        }
        C1068800doJ.LIZ(trackParams, "inner_type", String.valueOf(i), InterfaceC1992507kW.LIZ);
    }
}
