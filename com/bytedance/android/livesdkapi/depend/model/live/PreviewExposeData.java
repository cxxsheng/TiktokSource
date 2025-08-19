package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0AF9;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PreviewExposeData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PreviewExposeData extends FlexModelBase<IPreviewExposeData> implements IPreviewExposeData, InterfaceC2508409lX, C07WH {
    public static final C0AF9 Companion = new C0AF9();
    public static final InterfaceC21248117ym<PreviewExposeData> META;
    public static final InterfaceC21252217zR meta_alive_checker;
    public static final InterfaceC21252217zR meta_chat_group_extend_data;
    public static final InterfaceC21252217zR meta_chat_msgs;
    public static final InterfaceC21252217zR meta_client_component;
    public static final InterfaceC21252217zR meta_enter_public_area_animation;
    public static final InterfaceC21252217zR meta_et_data;
    public static final InterfaceC21252217zR meta_feed_live_idea_guide;
    public static final InterfaceC21252217zR meta_force_insertion;
    public static final InterfaceC21252217zR meta_growth_task;
    public static final InterfaceC21252217zR meta_is_aweme_video_feed;
    public static final InterfaceC21252217zR meta_is_preview_use_websocket;
    public static final InterfaceC21252217zR meta_message_scroll_after_ms;
    public static final InterfaceC21252217zR meta_message_scroll_interval_ms;
    public static final InterfaceC21252217zR meta_metas;
    public static final InterfaceC21252217zR meta_need_realtime;
    public static final InterfaceC21252217zR meta_portrait_data;
    public static final InterfaceC21252217zR meta_preview_exit_guide;
    public static final InterfaceC21252217zR meta_preview_exit_guide_list;
    public static final InterfaceC21252217zR meta_preview_extend_area;
    public static final InterfaceC21252217zR meta_preview_guide;
    public static final InterfaceC21252217zR meta_preview_im_extend;
    public static final InterfaceC21252217zR meta_preview_intro;
    public static final InterfaceC21252217zR meta_preview_promotion;
    public static final InterfaceC21252217zR meta_revenue_data;
    public static final InterfaceC21252217zR meta_scroll_after_ms;
    public static final InterfaceC21252217zR meta_show_name_abbreviation;
    public static final InterfaceC21252217zR meta_show_preview_cards;
    public static final InterfaceC21252217zR meta_show_uv_pv;
    public static final InterfaceC21252217zR meta_style;
    public static final InterfaceC21252217zR meta_switch;

    @SerializedName("alive_checker")
    public int aliveChecker;

    @SerializedName("chat_group_extend_data")
    public List<? extends IChatGroupExtendData> chatGroupExtendDataList;

    @SerializedName("chat_msgs")
    public List<PreviewChatMessage> chatMessages;

    @SerializedName("client_component")
    public ClientComponent clientComponent;
    public NullableCachedModelProperty<ClientComponent> clientComponentDelegate;

    @SerializedName("enter_public_area_animation")
    public EnterPublicAreaAnimation enterPublicAreaAnimation;
    public NullableCachedModelProperty<EnterPublicAreaAnimation> enterPublicAreaAnimationDelegate;

    @SerializedName("et_data")
    public List<PreviewEtData> etDataList;

    @SerializedName("force_insertion")
    public List<PreviewMeta> forceInsertion;

    @SerializedName("growth_task")
    public GrowthTask growthTask;
    public NullableCachedModelProperty<GrowthTask> growthTaskDelegate;

    @SerializedName("is_preview_use_websocket")
    public int isPreviewUseWebSocket;
    public boolean isShowMoreTime;

    @SerializedName("feed_live_idea_guide")
    public PreviewLiveAnchorPointGuideData liveAnchorPointGuideData;
    public NullableCachedModelProperty<PreviewLiveAnchorPointGuideData> liveAnchorPointGuideDataDelegate;

    @SerializedName("message_scroll_after_ms")
    public long messageScrollAfterMs;

    @SerializedName("message_scroll_interval_ms")
    public long messageScrollIntervalMs;

    @SerializedName("metas")
    public List<PreviewMeta> metas;

    @SerializedName("need_realtime")
    public boolean needRealtime;

    @SerializedName("portrait_data")
    public PortraitData portraitData;
    public NullableCachedModelProperty<PortraitData> portraitDataDelegate;

    @SerializedName("preview_exit_guide")
    public PreviewExitGuideData previewExitGuideData;
    public NullableCachedModelProperty<PreviewExitGuideData> previewExitGuideDataDelegate;

    @SerializedName("preview_exit_guide_list")
    public List<? extends IPreviewExitGuideData> previewExitGuideDataList;

    @SerializedName("preview_extend_area")
    public PreviewExtendArea previewExtend;
    public NullableCachedModelProperty<PreviewExtendArea> previewExtendDelegate;

    @SerializedName("preview_guide")
    public PreviewGuide previewGuide;
    public NullableCachedModelProperty<PreviewGuide> previewGuideDelegate;

    @SerializedName("preview_im_extend")
    public PreviewIMExtend previewIMExtend;
    public NullableCachedModelProperty<PreviewIMExtend> previewIMExtendDelegate;

    @SerializedName("preview_intro")
    public String previewIntro;

    @SerializedName("preview_promotion")
    public PreviewPromotion previewPromotion;
    public NullableCachedModelProperty<PreviewPromotion> previewPromotionDelegate;

    @SerializedName("switch")
    public PreviewSwitch previewSwitch;
    public NullableCachedModelProperty<PreviewSwitch> previewSwitchDelegate;

    @SerializedName("revenue_data")
    public RevenueData revenueData;
    public NullableCachedModelProperty<RevenueData> revenueDataDelegate;

    @SerializedName("scroll_after_ms")
    public long scrollAfterMs;

    @SerializedName("show_name_abbreviation")
    public int showNameAbberviation;

    @SerializedName("show_preview_cards")
    public boolean showPreviewCards;

    @SerializedName("show_uv_pv")
    public int showUvPv;

    @SerializedName("style")
    public int style;

    @SerializedName("is_aweme_video_feed")
    public boolean supportReplace;

    @Deprecated(message = "后续用previewExitGuideDataList")
    public static /* synthetic */ void getPreviewExitGuideData$annotations() {
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public int getAliveChecker() {
        return ((Integer) getDataNode().get(meta_alive_checker, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public List<IChatGroupExtendData> getChatGroupExtendDataList() {
        return (List) getDataNode().get(meta_chat_group_extend_data, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public List<PreviewChatMessage> getChatMessages() {
        return (List) getDataNode().get(meta_chat_msgs, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public ClientComponent getClientComponent() {
        return this.clientComponentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public EnterPublicAreaAnimation getEnterPublicAreaAnimation() {
        return this.enterPublicAreaAnimationDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public List<PreviewEtData> getEtDataList() {
        return (List) getDataNode().get(meta_et_data, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public List<PreviewMeta> getForceInsertion() {
        return (List) getDataNode().get(meta_force_insertion, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public GrowthTask getGrowthTask() {
        return this.growthTaskDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public PreviewLiveAnchorPointGuideData getLiveAnchorPointGuideData() {
        return this.liveAnchorPointGuideDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public long getMessageScrollAfterMs() {
        Integer num = (Integer) getDataNode().get(meta_message_scroll_after_ms, Integer.valueOf((int) 0));
        return (num == null ? null : Long.valueOf(num.longValue())).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public long getMessageScrollIntervalMs() {
        Integer num = (Integer) getDataNode().get(meta_message_scroll_interval_ms, Integer.valueOf((int) 0));
        return (num == null ? null : Long.valueOf(num.longValue())).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public List<PreviewMeta> getMetas() {
        return (List) getDataNode().get(meta_metas, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public boolean getNeedRealtime() {
        return ((Boolean) getDataNode().get(meta_need_realtime, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public PortraitData getPortraitData() {
        return this.portraitDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public PreviewExitGuideData getPreviewExitGuideData() {
        return this.previewExitGuideDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public List<IPreviewExitGuideData> getPreviewExitGuideDataList() {
        return (List) getDataNode().get(meta_preview_exit_guide_list, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public PreviewExtendArea getPreviewExtend() {
        return this.previewExtendDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public PreviewGuide getPreviewGuide() {
        return this.previewGuideDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public PreviewIMExtend getPreviewIMExtend() {
        return this.previewIMExtendDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public String getPreviewIntro() {
        return (String) getDataNode().get(meta_preview_intro, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public PreviewPromotion getPreviewPromotion() {
        return this.previewPromotionDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public PreviewSwitch getPreviewSwitch() {
        return this.previewSwitchDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public RevenueData getRevenueData() {
        return this.revenueDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public long getScrollAfterMs() {
        Integer num = (Integer) getDataNode().get(meta_scroll_after_ms, Integer.valueOf((int) 0));
        return (num == null ? null : Long.valueOf(num.longValue())).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public int getShowNameAbberviation() {
        return ((Integer) getDataNode().get(meta_show_name_abbreviation, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public boolean getShowPreviewCards() {
        return ((Boolean) getDataNode().get(meta_show_preview_cards, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public int getShowUvPv() {
        return ((Integer) getDataNode().get(meta_show_uv_pv, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public int getStyle() {
        return ((Integer) getDataNode().get(meta_style, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public boolean getSupportReplace() {
        return ((Boolean) getDataNode().get(meta_is_aweme_video_feed, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public int isPreviewUseWebSocket() {
        return ((Integer) getDataNode().get(meta_is_preview_use_websocket, 0)).intValue();
    }

    public void setAliveChecker(int i) {
        getDataNode().set(meta_alive_checker, Integer.valueOf(i));
    }

    public void setChatGroupExtendDataList(List<? extends IChatGroupExtendData> list) {
        getDataNode().set(meta_chat_group_extend_data, list);
    }

    public void setChatMessages(List<PreviewChatMessage> list) {
        getDataNode().set(meta_chat_msgs, list);
    }

    public void setClientComponent(ClientComponent clientComponent) {
        this.clientComponentDelegate.setValue(clientComponent);
    }

    public void setEnterPublicAreaAnimation(EnterPublicAreaAnimation enterPublicAreaAnimation) {
        this.enterPublicAreaAnimationDelegate.setValue(enterPublicAreaAnimation);
    }

    public void setEtDataList(List<PreviewEtData> list) {
        getDataNode().set(meta_et_data, list);
    }

    public void setForceInsertion(List<PreviewMeta> list) {
        getDataNode().set(meta_force_insertion, list);
    }

    public void setGrowthTask(GrowthTask growthTask) {
        this.growthTaskDelegate.setValue(growthTask);
    }

    public void setLiveAnchorPointGuideData(PreviewLiveAnchorPointGuideData previewLiveAnchorPointGuideData) {
        this.liveAnchorPointGuideDataDelegate.setValue(previewLiveAnchorPointGuideData);
    }

    public void setMessageScrollAfterMs(long j) {
        getDataNode().set(meta_message_scroll_after_ms, Integer.valueOf((int) j));
    }

    public void setMessageScrollIntervalMs(long j) {
        getDataNode().set(meta_message_scroll_interval_ms, Integer.valueOf((int) j));
    }

    public void setMetas(List<PreviewMeta> list) {
        getDataNode().set(meta_metas, list);
    }

    public void setNeedRealtime(boolean z) {
        getDataNode().set(meta_need_realtime, Boolean.valueOf(z));
    }

    public void setPortraitData(PortraitData portraitData) {
        this.portraitDataDelegate.setValue(portraitData);
    }

    public void setPreviewExitGuideData(PreviewExitGuideData previewExitGuideData) {
        this.previewExitGuideDataDelegate.setValue(previewExitGuideData);
    }

    public void setPreviewExitGuideDataList(List<? extends IPreviewExitGuideData> list) {
        getDataNode().set(meta_preview_exit_guide_list, list);
    }

    public void setPreviewExtend(PreviewExtendArea previewExtendArea) {
        this.previewExtendDelegate.setValue(previewExtendArea);
    }

    public void setPreviewGuide(PreviewGuide previewGuide) {
        this.previewGuideDelegate.setValue(previewGuide);
    }

    public void setPreviewIMExtend(PreviewIMExtend previewIMExtend) {
        this.previewIMExtendDelegate.setValue(previewIMExtend);
    }

    public void setPreviewIntro(String str) {
        getDataNode().set(meta_preview_intro, str);
    }

    public void setPreviewPromotion(PreviewPromotion previewPromotion) {
        this.previewPromotionDelegate.setValue(previewPromotion);
    }

    public void setPreviewSwitch(PreviewSwitch previewSwitch) {
        this.previewSwitchDelegate.setValue(previewSwitch);
    }

    public void setPreviewUseWebSocket(int i) {
        getDataNode().set(meta_is_preview_use_websocket, Integer.valueOf(i));
    }

    public void setRevenueData(RevenueData revenueData) {
        this.revenueDataDelegate.setValue(revenueData);
    }

    public void setScrollAfterMs(long j) {
        getDataNode().set(meta_scroll_after_ms, Integer.valueOf((int) j));
    }

    public void setShowNameAbberviation(int i) {
        getDataNode().set(meta_show_name_abbreviation, Integer.valueOf(i));
    }

    public void setShowPreviewCards(boolean z) {
        getDataNode().set(meta_show_preview_cards, Boolean.valueOf(z));
    }

    public void setShowUvPv(int i) {
        getDataNode().set(meta_show_uv_pv, Integer.valueOf(i));
    }

    public void setStyle(int i) {
        getDataNode().set(meta_style, Integer.valueOf(i));
    }

    public void setSupportReplace(boolean z) {
        getDataNode().set(meta_is_aweme_video_feed, Boolean.valueOf(z));
    }

    public final boolean isShowMoreTime() {
        return this.isShowMoreTime;
    }

    public PreviewExposeData() {
        super(IPreviewExposeData.class);
        this.previewGuideDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_preview_guide, null);
        this.previewExtendDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_preview_extend_area, null);
        this.previewSwitchDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_switch, null);
        this.clientComponentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_client_component, null);
        this.previewIMExtendDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_preview_im_extend, null);
        this.previewPromotionDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_preview_promotion, null);
        this.enterPublicAreaAnimationDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_enter_public_area_animation, null);
        this.growthTaskDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_growth_task, null);
        this.liveAnchorPointGuideDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_feed_live_idea_guide, null);
        this.previewExitGuideDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_preview_exit_guide, null);
        this.revenueDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_revenue_data, null);
        this.portraitDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_portrait_data, null);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("style", 1, c260330A2a, null);
        meta_style = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("preview_guide", 2, new C21247617yh("webcast.data.PreviewExposeData.PreviewGuide"), AFLambdaS301S0000000_5.get$arr$(2629));
        meta_preview_guide = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("metas", 3, new C1607280rop(new C21247617yh("webcast.data.PreviewExposeData.Meta")), AFLambdaS301S0000000_5.get$arr$(2624));
        meta_metas = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("chat_msgs", 4, new C1607280rop(new C21247617yh("webcast.data.PreviewExposeData.ChatMessage")), AFLambdaS301S0000000_5.get$arr$(2617));
        meta_chat_msgs = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("force_insertion", 5, new C1607280rop(new C21247617yh("webcast.data.PreviewExposeData.Meta")), AFLambdaS301S0000000_5.get$arr$(2622));
        meta_force_insertion = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("scroll_after_ms", 6, c260330A2a, null);
        meta_scroll_after_ms = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("message_scroll_after_ms", 8, c260330A2a, null);
        meta_message_scroll_after_ms = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("message_scroll_interval_ms", 9, c260330A2a, null);
        meta_message_scroll_interval_ms = c21247917yk8;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("need_realtime", 7, c260360A2d, null);
        meta_need_realtime = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("preview_intro", 10, C260390A2g.LIZJ, null);
        meta_preview_intro = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("preview_extend_area", 11, new C21247617yh("webcast.data.PreviewExposeData.PreviewExtendArea"), AFLambdaS301S0000000_5.get$arr$(2628));
        meta_preview_extend_area = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("show_uv_pv", 12, c260330A2a, null);
        meta_show_uv_pv = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("show_name_abbreviation", 13, c260330A2a, null);
        meta_show_name_abbreviation = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("switch", 14, new C21247617yh("webcast.data.PreviewExposeData.PreviewSwitch"), AFLambdaS301S0000000_5.get$arr$(2633));
        meta_switch = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("client_component", 27, new C21247617yh("webcast.data.ClientComponent"), AFLambdaS301S0000000_5.get$arr$(2618));
        meta_client_component = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("is_aweme_video_feed", 16, c260360A2d, null);
        meta_is_aweme_video_feed = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("show_preview_cards", 17, c260360A2d, null);
        meta_show_preview_cards = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("is_preview_use_websocket", 15, c260330A2a, null);
        meta_is_preview_use_websocket = c21247917yk18;
        C21247917yk c21247917yk19 = new C21247917yk("preview_im_extend", 19, new C21247617yh("webcast.data.PreviewExposeData.PreviewIMExtend"), AFLambdaS301S0000000_5.get$arr$(2630));
        meta_preview_im_extend = c21247917yk19;
        C21247917yk c21247917yk20 = new C21247917yk("preview_promotion", 18, new C21247617yh("webcast.data.PreviewExposeData.PreviewPromotion"), AFLambdaS301S0000000_5.get$arr$(2631));
        meta_preview_promotion = c21247917yk20;
        C21247917yk c21247917yk21 = new C21247917yk("et_data", 20, new C1607280rop(new C21247617yh("webcast.data.PreviewExposeData.EtData")), AFLambdaS301S0000000_5.get$arr$(2620));
        meta_et_data = c21247917yk21;
        C21247917yk c21247917yk22 = new C21247917yk("alive_checker", 21, c260330A2a, null);
        meta_alive_checker = c21247917yk22;
        C21247917yk c21247917yk23 = new C21247917yk("enter_public_area_animation", 22, new C21247617yh("webcast.data.EnterPublicAreaAnimation"), AFLambdaS301S0000000_5.get$arr$(2619));
        meta_enter_public_area_animation = c21247917yk23;
        C21247917yk c21247917yk24 = new C21247917yk("growth_task", 24, new C21247617yh("webcast.data.PreviewExposeData.GrowthTask"), AFLambdaS301S0000000_5.get$arr$(2623));
        meta_growth_task = c21247917yk24;
        C21247917yk c21247917yk25 = new C21247917yk("feed_live_idea_guide", 30, new C21247617yh("webcast.data.PreviewExposeData.FeedLiveIdeaGuide"), AFLambdaS301S0000000_5.get$arr$(2621));
        meta_feed_live_idea_guide = c21247917yk25;
        C21247917yk c21247917yk26 = new C21247917yk("preview_exit_guide", 25, new C21247617yh("webcast.data.PreviewExposeData.PreviewExitGuide"), AFLambdaS301S0000000_5.get$arr$(2626));
        meta_preview_exit_guide = c21247917yk26;
        C21247917yk c21247917yk27 = new C21247917yk("preview_exit_guide_list", 26, new C1607280rop(new C21247617yh("webcast.data.PreviewExposeData.PreviewExitGuide")), AFLambdaS301S0000000_5.get$arr$(2627));
        meta_preview_exit_guide_list = c21247917yk27;
        C21247917yk c21247917yk28 = new C21247917yk("revenue_data", 31, new C21247617yh("webcast.data.PreviewExposeData.RevenueData"), AFLambdaS301S0000000_5.get$arr$(2632));
        meta_revenue_data = c21247917yk28;
        C21247917yk c21247917yk29 = new C21247917yk("portrait_data", 32, new C21247617yh("webcast.data.PreviewExposeData.PortraitData"), AFLambdaS301S0000000_5.get$arr$(2625));
        meta_portrait_data = c21247917yk29;
        C21247917yk c21247917yk30 = new C21247917yk("chat_group_extend_data", 29, new C1607280rop(new C21247617yh("webcast.data.ChatGroupExtendData")), AFLambdaS301S0000000_5.get$arr$(2616));
        meta_chat_group_extend_data = c21247917yk30;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk28, c21247917yk18, c21247917yk29, c21247917yk30, c21247917yk9, c21247917yk23, c21247917yk11, c21247917yk25, c21247917yk21, c21247917yk27, c21247917yk6, c21247917yk16, c21247917yk14, c21247917yk22, c21247917yk26, c21247917yk4, c21247917yk12, c21247917yk19, c21247917yk15, c21247917yk3, c21247917yk7, c21247917yk5, c21247917yk2, c21247917yk13, c21247917yk17, c21247917yk24, c21247917yk8, c21247917yk, c21247917yk10, c21247917yk20};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewExposeData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 30);
        META = new C21247817yj(PreviewExposeData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public final void setShowMoreTime(boolean z) {
        this.isShowMoreTime = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.tools.kcp.modelx.runtime.FlexModel] */
    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData
    public void setPreviewExtendFlex(IPreviewExtendArea iPreviewExtendArea) {
        PreviewExtendArea previewExtendArea = null;
        if (iPreviewExtendArea != null) {
            ?? flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(iPreviewExtendArea);
            if (flexOriginInstance != 0) {
                previewExtendArea = flexOriginInstance;
            }
            previewExtendArea = previewExtendArea;
        }
        setPreviewExtend(previewExtendArea);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewExposeData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.previewGuideDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_preview_guide, null);
        this.previewExtendDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_preview_extend_area, null);
        this.previewSwitchDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_switch, null);
        this.clientComponentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_client_component, null);
        this.previewIMExtendDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_preview_im_extend, null);
        this.previewPromotionDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_preview_promotion, null);
        this.enterPublicAreaAnimationDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_enter_public_area_animation, null);
        this.growthTaskDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_growth_task, null);
        this.liveAnchorPointGuideDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_feed_live_idea_guide, null);
        this.previewExitGuideDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_preview_exit_guide, null);
        this.revenueDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_revenue_data, null);
        this.portraitDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_portrait_data, null);
        getDataNode().initWith(reader, META);
    }
}
