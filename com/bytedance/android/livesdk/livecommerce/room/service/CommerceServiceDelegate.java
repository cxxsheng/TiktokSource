package com.bytedance.android.livesdk.livecommerce.room.service;

import X.C1IVP;
import X.C1IVR;
import X.C1IVT;
import X.C1IVU;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.adapter.api.IECLivePlayFragmentCreatedEnv;
import com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter;
import com.bytedance.android.ec.adapter.api.buynow.IECBuyNowService;
import com.bytedance.android.ec.adapter.api.drawer.IECLiveDoubleBallSwipeRefreshLayout;
import com.bytedance.android.ec.adapter.api.drawer.IECLiveDrawerParentAction;
import com.bytedance.android.ec.adapter.api.drawer.ILiveDrawerCommonFragment;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.ECRect;
import com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalWidget;
import com.bytedance.android.ec.adapter.api.linkmic.IECLiveLinkmicService;
import com.bytedance.android.ec.adapter.api.livereplay.IECLiveReplayParams;
import com.bytedance.android.ec.adapter.api.livereplay.IECLiveReplayService;
import com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowLayoutAbility;
import com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowLogAbility;
import com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowWidgetAbility;
import com.bytedance.android.ec.adapter.api.smallwindow.model.LiveAdapterBizWindowAbilityEnv;
import com.bytedance.android.ec.core.utils.ECLiveEntranceMonitor;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.live.api.commerce.IHostCommerceService;
import com.bytedance.android.ec.live.api.commerce.drawer.ILiveDoubleBallSwipeRefreshLayout;
import com.bytedance.android.ec.live.api.commerce.drawer.ILiveDrawerParentAction;
import com.bytedance.android.ec.live.api.commerce.drawer.Provider;
import com.bytedance.android.ec.live.api.commerce.drawer.Router;
import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams;
import com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams;
import com.bytedance.android.ec.live.api.commerce.smallwindow.model.EcomLiveBizWindowAbilityEnv;
import com.bytedance.android.ec.model.live.model.IBTMInfo;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.ec.model.playback.ReplayCards;
import com.bytedance.android.ec.model.playback.ReplayParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.opt.asynctask.IReady;
import com.bytedance.android.ec.opt.asynctask.Policy;
import com.bytedance.android.ec.opt.asynctask.ShoppingAsyncTask;
import com.bytedance.android.ec.opt.asynctask.Task;
import com.bytedance.android.livesdk.livecommerce.utils.ECCartMonitor;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.livesdk.livecommerce.utils.LogRule;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS578S0200000_53;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public final class CommerceServiceDelegate implements IHostCommerceServiceAdapter {
    public static final C1IVT Companion = new Object() { // from class: X.1IVT
    };
    public final IHostCommerceService realService;

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public IECLiveLinkmicService getECLiveLinkmicService() {
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public boolean enableFullLiveCommerce() {
        return this.realService.enableFullLiveCommerce();
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public boolean isProductDetailPageExpanded() {
        return this.realService.isProductDetailPageExpanded();
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public boolean onBackPressed() {
        return this.realService.onBackPressed();
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void updatePromotionList() {
        this.realService.updatePromotionList();
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public IECBuyNowService getBuyNowService() {
        final com.bytedance.android.ec.live.api.commerce.buynow.IECBuyNowService buyNowService = this.realService.getBuyNowService();
        if (buyNowService != null) {
            return new IECBuyNowService() { // from class: X.0JYX
                @Override // com.bytedance.android.ec.adapter.api.buynow.IECBuyNowService
                public final void appendParams(Map<String, Object> targetParams, String str) {
                    Intrinsics.checkNotNullParameter(targetParams, "targetParams");
                    buyNowService.appendParams(targetParams, str);
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public IECLiveReplayService getECLiveReplayService() {
        final com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayService eCLiveReplayService = this.realService.getECLiveReplayService();
        if (eCLiveReplayService != null) {
            return new IECLiveReplayService() { // from class: X.0OH1
                @Override // com.bytedance.android.ec.adapter.api.livereplay.IECLiveReplayService
                public final IECExternalWidget getECProductWidget(Context context, ILiveRoomInfo roomInfo, String replayId, long j, final IECLiveReplayParams params) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
                    Intrinsics.checkNotNullParameter(replayId, "replayId");
                    Intrinsics.checkNotNullParameter(params, "params");
                    return new IECExternalWidget(eCLiveReplayService.getECProductWidget(context, roomInfo, replayId, j, new IBTMInfo() { // from class: X.0OFD
                        @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
                        public final String getGivenProductBtm(Integer num) {
                            return "";
                        }

                        @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
                        public final String getMatchingBtm(Integer num) {
                            return "";
                        }

                        @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
                        public final String getPlayBackBtm(Integer num) {
                            return "";
                        }

                        @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
                        public final String getSimpleSkuBtm(Integer num) {
                            return "";
                        }

                        @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
                        public final String getStepperBtm(Integer num) {
                            return "";
                        }

                        @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
                        public final String get3DBtm(Integer num) {
                            if (num != null) {
                                int iIntValue = num.intValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("a1.b736122.c23154.d45693_i");
                                sb.append(iIntValue);
                                String strRelease = StringBuilderCache.release(sb);
                                if (strRelease != null) {
                                    return strRelease;
                                }
                            }
                            return "a1.b736122.c23154.d45693";
                        }

                        @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
                        public final String getAddCartBtm(Integer num) {
                            if (num != null) {
                                int iIntValue = num.intValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("a1.b736122.c23154.d75823_i");
                                sb.append(iIntValue);
                                String strRelease = StringBuilderCache.release(sb);
                                if (strRelease != null) {
                                    return strRelease;
                                }
                            }
                            return "a1.b736122.c23154.d75823";
                        }

                        @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
                        public final String getButtonBtm(Integer num) {
                            if (num != null) {
                                int iIntValue = num.intValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("a1.b736122.c23154.d671977_i");
                                sb.append(iIntValue);
                                String strRelease = StringBuilderCache.release(sb);
                                if (strRelease != null) {
                                    return strRelease;
                                }
                            }
                            return "a1.b736122.c23154.d671977";
                        }

                        @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
                        public final String getItemBtm(Integer num) {
                            if (num != null) {
                                int iIntValue = num.intValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("a1.b736122.c23154.d0271017_i");
                                sb.append(iIntValue);
                                String strRelease = StringBuilderCache.release(sb);
                                if (strRelease != null) {
                                    return strRelease;
                                }
                            }
                            return "a1.b736122.c23154.d0271017";
                        }
                    }, new com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams() { // from class: X.0OHp
                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final void LIZ(int i, ECUIPromotion eCUIPromotion) {
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final String getEnterFrom() {
                            return "all_live_replay";
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final Map<String, String> getClickProductEventParams() {
                            return IECLiveReplayParams.DefaultImpls.getClickProductEventParams(this);
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final ExplainPlaybackRequest getCommentaryV2QuestParams() {
                            return IECLiveReplayParams.DefaultImpls.getCommentaryV2QuestParams(this);
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final JSONObject getEcomLiveParams() {
                            return params.getEcomLiveParams();
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final ReplayCards getInitialReplayCards() {
                            return IECLiveReplayParams.DefaultImpls.getInitialReplayCards(this);
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final long getInitialReplayCardsServerTime() {
                            return IECLiveReplayParams.DefaultImpls.getInitialReplayCardsServerTime(this);
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final ReplayParams getReplayExtraParams() {
                            return IECLiveReplayParams.DefaultImpls.getReplayExtraParams(this);
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final long getReplayProgress() {
                            return params.getReplayProgress();
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final String getReplayType() {
                            return IECLiveReplayParams.DefaultImpls.getReplayType(this);
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final Map<String, String> getShowProductEventParams() {
                            return IECLiveReplayParams.DefaultImpls.getShowProductEventParams(this);
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final Map<String, String> reportParams() {
                            return params.reportParams();
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final void onChangeFold(boolean z) {
                            IECLiveReplayParams.DefaultImpls.onChangeFold(this, z);
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final void seekReplayProgress(long j2) {
                            params.seekReplayProgress(j2);
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final void addReplayProgressListener(Function2<? super Long, ? super Boolean, Unit> listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            params.addReplayProgressListener(listener);
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final void removeReplayProgressListener(Function2<? super Long, ? super Boolean, Unit> listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            params.removeReplayProgressListener(listener);
                        }

                        @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
                        public final void seekReplayVideo(ECUIPromotion eCUIPromotion, ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, List<ExplainReplaySubTitle> list) {
                            IECLiveReplayParams.DefaultImpls.seekReplayVideo(this, eCUIPromotion, explainPlaybackVideoInfo, eCReplayVideo, list);
                        }
                    })) { // from class: X.0OH0
                        public final com.bytedance.android.ec.live.api.commerce.IECExternalWidget a;

                        @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
                        public final View getView() {
                            return this.a.getView();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
                        public final void onHide() {
                            this.a.onHide();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
                        public final void onLoad() {
                            this.a.onLoad();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
                        public final void onShow() {
                            this.a.onShow();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
                        public final void onUnload() {
                            this.a.onUnload();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
                        public final void onViewDetached() {
                            this.a.onViewDetached();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
                        public final void onViewWillDetach() {
                            this.a.onViewWillDetach();
                        }

                        @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
                        public final boolean onTriggerAnimation(long j2) {
                            return IECExternalWidget.DefaultImpls.onTriggerAnimation(this, j2);
                        }

                        {
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            this.a = widget;
                        }

                        @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
                        public final void onViewAttached(ECRect viewContainerLayoutParam) {
                            Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
                            this.a.onViewAttached(new com.bytedance.android.ec.live.api.commerce.ECRect(viewContainerLayoutParam.getLeft(), viewContainerLayoutParam.getTop(), viewContainerLayoutParam.getWidth(), viewContainerLayoutParam.getHeight()));
                        }

                        @Override // com.bytedance.android.ec.adapter.api.handler.viewinterface.IECExternalView
                        public final void onViewWillAttach(ECRect viewContainerLayoutParam) {
                            Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
                            this.a.onViewWillAttach(new com.bytedance.android.ec.live.api.commerce.ECRect(viewContainerLayoutParam.getLeft(), viewContainerLayoutParam.getTop(), viewContainerLayoutParam.getWidth(), viewContainerLayoutParam.getHeight()));
                        }
                    };
                }
            };
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1IVU, com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowLayoutAbility] */
    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public AbsLiveBizWindowLayoutAbility getLiveBizWindowLayoutAbility() {
        final com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowLayoutAbility liveBizWindowLayoutAbility = this.realService.getLiveBizWindowLayoutAbility();
        if (liveBizWindowLayoutAbility != null) {
            ?? r2 = new AbsLiveBizWindowLayoutAbility() { // from class: X.1IVU
                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.ILiveBizWindowAbility
                public final boolean enable() {
                    return liveBizWindowLayoutAbility.enable();
                }

                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.ILiveBizWindowAbility
                public final String getBizTag() {
                    return liveBizWindowLayoutAbility.getBizTag();
                }

                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowLayoutAbility
                public final FrameLayout.LayoutParams getCloseBtnLayoutParams(FrameLayout.LayoutParams layoutParams) {
                    return liveBizWindowLayoutAbility.getCloseBtnLayoutParams(layoutParams);
                }

                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowLayoutAbility
                public final FrameLayout.LayoutParams getMuteBtnLayoutParams(FrameLayout.LayoutParams layoutParams) {
                    return liveBizWindowLayoutAbility.getMuteBtnLayoutParams(layoutParams);
                }

                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowLayoutAbility
                public final RelativeLayout.LayoutParams getBizWindowLayoutParams(int i, int i2, RelativeLayout.LayoutParams layoutParams) {
                    return liveBizWindowLayoutAbility.getBizWindowLayoutParams(i, i2, layoutParams);
                }
            };
            liveBizWindowLayoutAbility.setAbilityEnv(new ALambdaS578S0200000_53(this, (C1IVU) r2, 4));
            return r2;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1IVP, com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowLogAbility] */
    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public AbsLiveBizWindowLogAbility getLiveBizWindowLogAbility() {
        final com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowLogAbility liveBizWindowLogAbility = this.realService.getLiveBizWindowLogAbility();
        if (liveBizWindowLogAbility != null) {
            ?? r2 = new AbsLiveBizWindowLogAbility() { // from class: X.1IVP
                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.ILiveBizWindowAbility
                public final boolean enable() {
                    return liveBizWindowLogAbility.enable();
                }

                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.ILiveBizWindowAbility
                public final String getBizTag() {
                    return liveBizWindowLogAbility.getBizTag();
                }

                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowLogAbility
                public final Map<String, String> getBizExtra(boolean z) {
                    return liveBizWindowLogAbility.getBizExtra(z);
                }
            };
            liveBizWindowLogAbility.setAbilityEnv(new ALambdaS578S0200000_53(this, (C1IVP) r2, 5));
            return r2;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1IVR, com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowWidgetAbility] */
    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public AbsLiveBizWindowWidgetAbility getLiveBizWindowWidgetAbility() {
        final com.bytedance.android.ec.live.api.commerce.smallwindow.ability.AbsLiveBizWindowWidgetAbility liveBizWindowWidgetAbility = this.realService.getLiveBizWindowWidgetAbility();
        if (liveBizWindowWidgetAbility != null) {
            ?? r2 = new AbsLiveBizWindowWidgetAbility() { // from class: X.1IVR
                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.ILiveBizWindowAbility
                public final boolean enable() {
                    return liveBizWindowWidgetAbility.enable();
                }

                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.ILiveBizWindowAbility
                public final String getBizTag() {
                    return liveBizWindowWidgetAbility.getBizTag();
                }

                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowWidgetAbility
                public final void onAttach() {
                    liveBizWindowWidgetAbility.onAttach();
                }

                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowWidgetAbility
                public final void onBizInteractViewClick() {
                    liveBizWindowWidgetAbility.onBizInteractViewClick();
                }

                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowWidgetAbility
                public final void onDetach() {
                    liveBizWindowWidgetAbility.onDetach();
                }

                @Override // com.bytedance.android.ec.adapter.api.smallwindow.ability.AbsLiveBizWindowWidgetAbility
                public final View getBizInteractView(Context context, int i, int i2) {
                    return liveBizWindowWidgetAbility.getBizInteractView(context, i, i2);
                }
            };
            liveBizWindowWidgetAbility.setAbilityEnv(new ALambdaS578S0200000_53(this, (C1IVR) r2, 6));
            return r2;
        }
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void callInjection() {
        this.realService.callInjection();
        ECLiveEntranceMonitor.trace("callInjection", "CommerceServiceDelegate", false);
        boolean z = ECCartMonitor.LIZ;
        if (!ECCartMonitor.LIZIZ) {
            ECCartMonitor.LIZIZ = true;
            ShoppingAsyncTask.INSTANCE.run(new Task() { // from class: X.0E5T
                public CallbackRunnable _d_p;

                @Override // com.bytedance.android.ec.opt.asynctask.Task
                public final IReady policy() {
                    return Policy.Companion.get().background();
                }

                @Override // java.lang.Runnable
                public final void run() {
                    List<JsonObject> list;
                    Object objValueOf;
                    ((LinkedHashMap) ECCartMonitor.LIZJ).clear();
                    try {
                        Integer num = (Integer) EComABUtils.getLiveSettingValue("ec_live_cart_warning_report", 0);
                        if (num != null && num.intValue() == 1 && (list = GsonUtil.toList((String) EComABUtils.getLiveSettingValue("ec_live_cart_warning_rules", ""), JsonObject[].class)) != null) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                            for (JsonObject jsonObject : list) {
                                C187V c187v = LogRule.Companion;
                                Intrinsics.checkNotNull(jsonObject);
                                c187v.getClass();
                                LogRule logRuleLIZ = C187V.LIZ(jsonObject);
                                if (logRuleLIZ != null) {
                                    Map<String, List<LogRule>> map = ECCartMonitor.LIZJ;
                                    List list2 = (List) ((LinkedHashMap) map).get(logRuleLIZ.getIntrinsicOn());
                                    if (list2 != null) {
                                        objValueOf = Boolean.valueOf(list2.add(logRuleLIZ));
                                    } else {
                                        map.put(logRuleLIZ.getIntrinsicOn(), CollectionsKt__CollectionsKt.mutableListOf(logRuleLIZ));
                                        objValueOf = Unit.INSTANCE;
                                    }
                                } else {
                                    objValueOf = null;
                                }
                                arrayList.add(objValueOf);
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.ECCartMonitor$initRules$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    ECCartMonitor.LIZ = true ^ ECCartMonitor.LIZJ.isEmpty();
                }
            });
        }
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public JSONObject getLiveShoppingData(int i) {
        return this.realService.getLiveShoppingData(i);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void handleWebcastInRoomSchema(Map<String, Object> map) {
        this.realService.handleWebcastInRoomSchema(map);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public boolean initPlayFragmentEnv(IECLivePlayFragmentCreatedEnv iECLivePlayFragmentCreatedEnv) {
        return this.realService.initPlayFragmentEnv(iECLivePlayFragmentCreatedEnv);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void notifyPromotionNum(int i) {
        this.realService.notifyPromotionNum(i);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public boolean showEnterRoomTicketExpandDialog(boolean z) {
        return this.realService.showEnterRoomTicketExpandDialog(z);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void switchFlashConfig(boolean z) {
        this.realService.switchFlashConfig(z);
    }

    public CommerceServiceDelegate(IHostCommerceService realService) {
        Intrinsics.checkNotNullParameter(realService, "realService");
        this.realService = realService;
    }

    public final EcomLiveBizWindowAbilityEnv covertLiveAbilityEnv(LiveAdapterBizWindowAbilityEnv liveAdapterBizWindowAbilityEnv) {
        String roomId;
        String anchorId;
        String requestId;
        Function1<Integer, Boolean> function1IsShowingOnToolbar = null;
        if (liveAdapterBizWindowAbilityEnv != null) {
            roomId = liveAdapterBizWindowAbilityEnv.getRoomId();
            anchorId = liveAdapterBizWindowAbilityEnv.getAnchorId();
            requestId = liveAdapterBizWindowAbilityEnv.getRequestId();
            function1IsShowingOnToolbar = liveAdapterBizWindowAbilityEnv.isShowingOnToolbar();
        } else {
            roomId = null;
            anchorId = null;
            requestId = null;
        }
        return new EcomLiveBizWindowAbilityEnv(roomId, requestId, anchorId, function1IsShowingOnToolbar);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public ILiveDrawerCommonFragment getLiveDrawerCommonFragment(final IECLiveDrawerParentAction parentAction) {
        Intrinsics.checkNotNullParameter(parentAction, "parentAction");
        Router.RouterBuilder routerBuilder = new Router.RouterBuilder("ec://liveDrawerCommonFragment");
        routerBuilder.addParam(ILiveDrawerParentAction.class, new Provider<ILiveDrawerParentAction>() { // from class: X.1IL9
            @Override // com.bytedance.android.ec.live.api.commerce.drawer.Provider
            public final ILiveDrawerParentAction create() {
                final IECLiveDrawerParentAction iECLiveDrawerParentAction = parentAction;
                return new ILiveDrawerParentAction() { // from class: X.1IL8
                    @Override // com.bytedance.android.ec.live.api.commerce.drawer.ILiveDrawerParentAction
                    public final void closeLoading() {
                        iECLiveDrawerParentAction.closeLoading();
                    }

                    @Override // com.bytedance.android.ec.live.api.commerce.drawer.ILiveDrawerParentAction
                    public final void showLoading() {
                        iECLiveDrawerParentAction.showLoading();
                    }

                    @Override // com.bytedance.android.ec.live.api.commerce.drawer.ILiveDrawerParentAction
                    public final ILiveDoubleBallSwipeRefreshLayout createRefreshLayout(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        final IECLiveDoubleBallSwipeRefreshLayout iECLiveDoubleBallSwipeRefreshLayoutCreateRefreshLayout = iECLiveDrawerParentAction.createRefreshLayout(context);
                        return new ILiveDoubleBallSwipeRefreshLayout() { // from class: X.1ILB
                            @Override // com.bytedance.android.ec.live.api.commerce.drawer.ILiveDoubleBallSwipeRefreshLayout
                            public final ViewGroup getView() {
                                return iECLiveDoubleBallSwipeRefreshLayoutCreateRefreshLayout.getView();
                            }

                            @Override // com.bytedance.android.ec.live.api.commerce.drawer.ILiveDoubleBallSwipeRefreshLayout
                            public final boolean isRefreshing() {
                                return iECLiveDoubleBallSwipeRefreshLayoutCreateRefreshLayout.isRefreshing();
                            }

                            @Override // com.bytedance.android.ec.live.api.commerce.drawer.ILiveDoubleBallSwipeRefreshLayout
                            public final void setEnabledPull(boolean z) {
                                iECLiveDoubleBallSwipeRefreshLayoutCreateRefreshLayout.setEnabledPull(z);
                            }

                            @Override // com.bytedance.android.ec.live.api.commerce.drawer.ILiveDoubleBallSwipeRefreshLayout
                            public final void setRefreshing(boolean z) {
                                iECLiveDoubleBallSwipeRefreshLayoutCreateRefreshLayout.setRefreshing(z);
                            }

                            @Override // com.bytedance.android.ec.live.api.commerce.drawer.ILiveDoubleBallSwipeRefreshLayout
                            public final void setOnRefreshListener(final ILiveDoubleBallSwipeRefreshLayout.OnRefreshListener onRefreshListener) {
                                IECLiveDoubleBallSwipeRefreshLayout.OnECRefreshListener onECRefreshListener;
                                IECLiveDoubleBallSwipeRefreshLayout iECLiveDoubleBallSwipeRefreshLayout = iECLiveDoubleBallSwipeRefreshLayoutCreateRefreshLayout;
                                if (onRefreshListener != null) {
                                    onECRefreshListener = new IECLiveDoubleBallSwipeRefreshLayout.OnECRefreshListener() { // from class: X.1ILC
                                        @Override // com.bytedance.android.ec.adapter.api.drawer.IECLiveDoubleBallSwipeRefreshLayout.OnECRefreshListener
                                        public final void onRefresh() {
                                            onRefreshListener.onRefresh();
                                        }
                                    };
                                } else {
                                    onECRefreshListener = null;
                                }
                                iECLiveDoubleBallSwipeRefreshLayout.setOnRefreshListener(onECRefreshListener);
                            }
                        };
                    }

                    @Override // com.bytedance.android.ec.live.api.commerce.drawer.ILiveDrawerParentAction
                    public final void enterRoom(String room, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(room, "room");
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        iECLiveDrawerParentAction.enterRoom(room, bundle);
                    }

                    @Override // com.bytedance.android.ec.live.api.commerce.drawer.ILiveDrawerParentAction
                    public final void logEvent(String event, String str, Map<String, String> logMap) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(logMap, "logMap");
                        iECLiveDrawerParentAction.logEvent(event, str, logMap);
                    }

                    @Override // com.bytedance.android.ec.live.api.commerce.drawer.ILiveDrawerParentAction
                    public final Disposable dislikeCard(long j, long j2, String requestId, String enterMethod, Function1<? super Boolean, Unit> callback) {
                        Intrinsics.checkNotNullParameter(requestId, "requestId");
                        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        return iECLiveDrawerParentAction.dislikeCard(j, j2, requestId, enterMethod, callback);
                    }
                };
            }
        });
        final com.bytedance.android.ec.live.api.commerce.drawer.ILiveDrawerCommonFragment iLiveDrawerCommonFragmentRouteToFragment = this.realService.routeToFragment(routerBuilder.build());
        if (iLiveDrawerCommonFragmentRouteToFragment != null) {
            return new ILiveDrawerCommonFragment() { // from class: X.1IVW
                @Override // com.bytedance.android.ec.adapter.api.drawer.ILiveDrawerCommonFragment
                public final Fragment getFragment() {
                    return iLiveDrawerCommonFragmentRouteToFragment.getFragment();
                }

                @Override // com.bytedance.android.ec.adapter.api.drawer.ILiveDrawerCommonFragment
                public final void refresh() {
                    iLiveDrawerCommonFragmentRouteToFragment.refresh();
                }

                @Override // com.bytedance.android.ec.adapter.api.drawer.ILiveDrawerCommonFragment
                public final long tabId() {
                    return iLiveDrawerCommonFragmentRouteToFragment.tabId();
                }

                @Override // com.bytedance.android.ec.adapter.api.drawer.ILiveDrawerCommonFragment
                public final void tabOnClick() {
                    iLiveDrawerCommonFragmentRouteToFragment.tabOnClick();
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void chooseCategory(String str, String str2) {
        this.realService.chooseCategory(str, str2);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void sendMessage(JSONObject jSONObject, Function1<? super JSONObject, Unit> function1) {
        this.realService.sendMessage(jSONObject, function1);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void hookECOMLiveParams(String params, Bundle bundle) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.realService.hookECOMLiveParams(params, bundle);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public boolean showExitRoomTicketExpandDialog(boolean z, Runnable afterInterceptRunnable) {
        Intrinsics.checkNotNullParameter(afterInterceptRunnable, "afterInterceptRunnable");
        return this.realService.showExitRoomTicketExpandDialog(z, afterInterceptRunnable);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public DialogFragment showLiveFlashFragment(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        DialogFragment dialogFragmentShowLiveFlashFragment = this.realService.showLiveFlashFragment(context, bundle);
        Intrinsics.checkNotNullExpressionValue(dialogFragmentShowLiveFlashFragment, "showLiveFlashFragment(...)");
        return dialogFragmentShowLiveFlashFragment;
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public Fragment showLivePromotionListFragment(Context context, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.realService.showLivePromotionListFragment(context, new IOpenPromotionListParams() { // from class: X.1Gmm
            @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
            public final String entryName() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    return jSONObject2.optString("entry_name");
                }
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.param.IOpenPromotionListParams
            public final String getCouponId() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 != null) {
                    return jSONObject2.optString("coupon_id");
                }
                return null;
            }
        });
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void setEnterRoomInfo(Context context, String str, Bundle bundle) {
        this.realService.setEnterRoomInfo(context, str, bundle);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void setAddress(String addressId, int i, String str) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        this.realService.setAddress(addressId, i, str);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void tryShowLiveFlashFragment(Context context, Bundle bundle, Function1<? super DialogFragment, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.realService.tryShowLiveFlashFragment(context, bundle, function1);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void tryShowSaasCouponDialog(Context context, Bundle args, Function1<? super JSONObject, Unit> callBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.realService.tryShowSaasCouponDialog(context, args, callBack);
    }

    @Override // com.bytedance.android.ec.adapter.api.IHostCommerceServiceAdapter
    public void roomEnter(String roomId, String anchorId, String str, Map<String, String> eventParmas) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(eventParmas, "eventParmas");
        this.realService.roomEnter(roomId, anchorId, str, eventParmas);
    }
}
