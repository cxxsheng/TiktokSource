package com.ss.android.ugc.tools.edgeai;

import X.C20786516Fo;
import X.C2268221DjV;
import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.edgeai.Datasource;
import com.ss.edgeai.EdgeAi;
import com.ss.edgeai.EdgeAiRegistry;
import com.ss.edgeai.remote.Response;
import com.ss.edgeai.utils.EventParams;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class EdgeAiWrapper {
    public static WeakReference<EdgeAiWrapper> LIZJ;
    public final String LIZ;
    public final EdgeAi LIZIZ;

    public EdgeAiWrapper(String str, EdgeAi edgeAi) {
        this.LIZ = str;
        this.LIZIZ = edgeAi;
    }

    public static final class Companion {
        public static void LIZIZ(String name, Map map) {
            EdgeAiWrapper edgeAiWrapper;
            EdgeAi edgeAi;
            Intrinsics.checkNotNullParameter(name, "name");
            WeakReference<EdgeAiWrapper> weakReference = EdgeAiWrapper.LIZJ;
            if (weakReference != null && (edgeAiWrapper = weakReference.get()) != null && (edgeAi = edgeAiWrapper.LIZIZ) != null) {
                edgeAi.onEvent(name, (Map<String, String>) map);
            }
        }

        @JvmStatic
        public static EdgeAiWrapper LIZ(Context context, String creationId) {
            EdgeAiWrapper edgeAiWrapper;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(creationId, "creationId");
            WeakReference<EdgeAiWrapper> weakReference = EdgeAiWrapper.LIZJ;
            EdgeAi edgeAi = null;
            if (weakReference != null && (edgeAiWrapper = weakReference.get()) != null && Intrinsics.areEqual(creationId, edgeAiWrapper.LIZ)) {
                return edgeAiWrapper;
            }
            if (ABManager.getInstance().getBooleanValue(true, "tool_enable_edge_ai", 31744, false) || ABManager.getInstance().getBooleanValue(true, "tool_enable_edge_ai_preload_edit_page_music", 31744, false)) {
                edgeAi = new EdgeAi(context, new EdgeAiRegistry() { // from class: com.ss.android.ugc.tools.edgeai.EdgeAiWrapper$Companion$getOrCreate$1
                    @Override // com.ss.edgeai.EdgeAiRegistry
                    public final String getBaseUrl() {
                        return "https://effect.snssdk.com";
                    }

                    @Override // com.ss.edgeai.EdgeAiRegistry
                    public final int getAid() {
                        return ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ();
                    }

                    @Override // com.ss.edgeai.EdgeAiRegistry
                    public final String getAppVersion() {
                        return ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
                    }

                    @Override // com.ss.edgeai.EdgeAiRegistry
                    public final String getDeviceId() {
                        C2268221DjV.LIZ().getApplicationService().getClass();
                        return TeaAgent.getServerDeviceId();
                    }

                    @Override // com.ss.edgeai.EdgeAiRegistry
                    public final String getUserId() {
                        return C2268221DjV.LIZ().getAccountService().getCurrentUserID();
                    }

                    @Override // com.ss.edgeai.EdgeAiRegistry
                    public final String getAppName() {
                        return String.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZ());
                    }

                    @Override // com.ss.edgeai.EdgeAiRegistry
                    public final Response.Config getConfig() {
                        Response.Config config = new Response.Config();
                        config.eventRules = new ArrayList();
                        config.triggerEvents = new ArrayList();
                        List<Response.EventRule> list = config.eventRules;
                        Response.EventRule eventRule = new Response.EventRule();
                        eventRule.paramName = "shoot_way";
                        eventRule.eventName = "enter_video_shoot_page";
                        eventRule.inputName = "shoot_way";
                        eventRule.type = "one_hot";
                        Response.OneHotValueRuleContent oneHotValueRuleContent = new Response.OneHotValueRuleContent();
                        eventRule.oneHotRule = oneHotValueRuleContent;
                        oneHotValueRuleContent.other = "other";
                        oneHotValueRuleContent.enums = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"direct_shoot", "prop_page", "single_song"});
                        list.add(eventRule);
                        List<Response.EventRule> list2 = config.eventRules;
                        Response.EventRule eventRule2 = new Response.EventRule();
                        eventRule2.paramName = "prop_id";
                        eventRule2.eventName = "enter_video_shoot_page";
                        eventRule2.inputName = "enter_video_shoot_page_has_prop";
                        eventRule2.type = "nonnull";
                        list2.add(eventRule2);
                        List<Response.EventRule> list3 = config.eventRules;
                        Response.EventRule eventRule3 = new Response.EventRule();
                        eventRule3.paramName = "prop_id";
                        eventRule3.eventName = "enter_video_shoot_page";
                        eventRule3.inputName = "enter_video_shoot_page_has_no_prop";
                        eventRule3.type = "null";
                        list3.add(eventRule3);
                        List<Response.EventRule> list4 = config.eventRules;
                        Response.EventRule eventRule4 = new Response.EventRule();
                        eventRule4.paramName = "shoot_way";
                        eventRule4.eventName = "enter_video_edit_page";
                        eventRule4.inputName = "shoot_way";
                        eventRule4.type = "one_hot";
                        Response.OneHotValueRuleContent oneHotValueRuleContent2 = new Response.OneHotValueRuleContent();
                        eventRule4.oneHotRule = oneHotValueRuleContent2;
                        oneHotValueRuleContent2.other = "other";
                        oneHotValueRuleContent2.enums = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"direct_shoot", "prop_page", "single_song"});
                        list4.add(eventRule4);
                        List<Response.EventRule> list5 = config.eventRules;
                        Response.EventRule eventRule5 = new Response.EventRule();
                        eventRule5.paramName = "video_cnt";
                        eventRule5.eventName = "enter_video_edit_page";
                        eventRule5.inputName = "enter_video_edit_page_video_cnt";
                        eventRule5.type = "float";
                        list5.add(eventRule5);
                        List<Response.EventRule> list6 = config.eventRules;
                        Response.EventRule eventRule6 = new Response.EventRule();
                        eventRule6.paramName = "music_id";
                        eventRule6.eventName = "enter_video_edit_page";
                        eventRule6.inputName = "enter_video_edit_page_has_music";
                        eventRule6.type = "nonnull";
                        list6.add(eventRule6);
                        List<Response.EventRule> list7 = config.eventRules;
                        Response.EventRule eventRule7 = new Response.EventRule();
                        eventRule7.paramName = "music_id";
                        eventRule7.eventName = "enter_video_edit_page";
                        eventRule7.inputName = "enter_video_edit_page_has_no_music";
                        eventRule7.type = "null";
                        list7.add(eventRule7);
                        List<Response.EventRule> list8 = config.eventRules;
                        Response.EventRule eventRule8 = new Response.EventRule();
                        eventRule8.paramName = "shoot_way";
                        eventRule8.eventName = "enter_video_edit_page";
                        eventRule8.inputName = "edit_text_click_shoot_way";
                        eventRule8.type = "one_hot";
                        Response.OneHotValueRuleContent oneHotValueRuleContent3 = new Response.OneHotValueRuleContent();
                        eventRule8.oneHotRule = oneHotValueRuleContent3;
                        oneHotValueRuleContent3.other = "other";
                        oneHotValueRuleContent3.enums = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"direct_shoot", "prop_page", "single_song", "others_share"});
                        list8.add(eventRule8);
                        List<Response.EventRule> list9 = config.eventRules;
                        Response.EventRule eventRule9 = new Response.EventRule();
                        eventRule9.paramName = "content_source";
                        eventRule9.eventName = "enter_video_edit_page";
                        eventRule9.inputName = "enter_video_edit_page_content_source";
                        eventRule9.type = "one_hot";
                        Response.OneHotValueRuleContent oneHotValueRuleContent4 = new Response.OneHotValueRuleContent();
                        eventRule9.oneHotRule = oneHotValueRuleContent4;
                        oneHotValueRuleContent4.other = "other";
                        oneHotValueRuleContent4.enums = CollectionsKt__CollectionsJVMKt.listOf("shoot");
                        list9.add(eventRule9);
                        List<Response.EventRule> list10 = config.eventRules;
                        Response.EventRule eventRule10 = new Response.EventRule();
                        eventRule10.paramName = "prop_list";
                        eventRule10.eventName = "enter_video_edit_page";
                        eventRule10.inputName = "enter_video_edit_page_has_prop";
                        eventRule10.type = "nonnull";
                        list10.add(eventRule10);
                        List<Response.EventRule> list11 = config.eventRules;
                        Response.EventRule eventRule11 = new Response.EventRule();
                        eventRule11.paramName = "prop_list";
                        eventRule11.eventName = "enter_video_edit_page";
                        eventRule11.inputName = "enter_video_edit_page_has_no_prop";
                        eventRule11.type = "null";
                        list11.add(eventRule11);
                        List<Response.EventRule> list12 = config.eventRules;
                        Response.EventRule eventRule12 = new Response.EventRule();
                        eventRule12.paramName = "shoot_way";
                        eventRule12.eventName = "enter_video_edit_page";
                        eventRule12.inputName = "edit_text_click_shoot_way";
                        eventRule12.type = "one_hot";
                        Response.OneHotValueRuleContent oneHotValueRuleContent5 = new Response.OneHotValueRuleContent();
                        eventRule12.oneHotRule = oneHotValueRuleContent5;
                        oneHotValueRuleContent5.other = "other";
                        oneHotValueRuleContent5.enums = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"direct_shoot", "prop_page", "single_song", "others_share"});
                        list12.add(eventRule12);
                        List<Response.TriggerEvent> list13 = config.triggerEvents;
                        Response.TriggerEvent triggerEvent = new Response.TriggerEvent();
                        triggerEvent.eventName = "enter_video_shoot_page";
                        triggerEvent.algorithmName = "prop_click_rate";
                        list13.add(triggerEvent);
                        return config;
                    }

                    @Override // com.ss.edgeai.EdgeAiRegistry
                    public void onEvent(String name, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        CreativeMonitorExperiment.LJII(name, new ALambdaS896S0100000_12(jSONObject, 1135));
                    }
                });
                edgeAi.addDatasource(new Datasource() { // from class: X.1CzH
                    @Override // com.ss.edgeai.Datasource
                    public final String getScope() {
                        return null;
                    }

                    @Override // com.ss.edgeai.Datasource
                    public final Float getValue(String name, EventParams eventParams) {
                        Intrinsics.checkNotNullParameter(name, "name");
                        if (Intrinsics.areEqual(name, "overall_score")) {
                            float byteBenchDeviceScore = IExternalService.Companion.ensureReady().benchmarkService().getByteBenchDeviceScore();
                            if (byteBenchDeviceScore >= 0.0f) {
                                return Float.valueOf(byteBenchDeviceScore);
                            }
                            return null;
                        }
                        return null;
                    }
                });
            }
            EdgeAiWrapper edgeAiWrapper2 = new EdgeAiWrapper(creationId, edgeAi);
            EdgeAiWrapper.LIZJ = new WeakReference<>(edgeAiWrapper2);
            return edgeAiWrapper2;
        }
    }
}
