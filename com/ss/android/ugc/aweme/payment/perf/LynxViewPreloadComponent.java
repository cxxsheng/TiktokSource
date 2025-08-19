package com.ss.android.ugc.aweme.payment.perf;

import X.C1694570u5c;
import X.C1694680u5n;
import X.C1694730u5s;
import X.C1697090u9g;
import X.InterfaceC1129310fNu;
import X.InterfaceC1659530tB6;
import X.InterfaceC1694710u5q;
import X.InterfaceC1697150u9m;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.payment.experiment.LynxViewPreloadExperiment;
import com.ss.android.ugc.aweme.payment.experiment.WorkType;
import com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class LynxViewPreloadComponent extends AbsFeedComponent implements JsEventSubscriber {
    public boolean j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LynxViewPreloadComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        AnnieXLynxView annieXLynxView;
        int i;
        FragmentActivity nullableActivity = getNullableActivity();
        LynxViewPreloadManager lynxViewPreloadManager = LynxViewPreloadManager.LIZ;
        if (nullableActivity == null) {
            ALog.i("LynxViewPreloadManager", "releasePreloadLynxView, activity is null, skip");
        } else {
            String strValueOf = String.valueOf(nullableActivity.hashCode());
            Set<String> setKeySet = LynxViewPreloadManager.LIZJ.map().keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setKeySet) {
                String str = (String) obj;
                Intrinsics.checkNotNull(str);
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "_", 0, false, 6, (Object) null);
                if (iLastIndexOf$default >= 0 && (i = iLastIndexOf$default + 1) < str.length() && TextUtils.equals(str.subSequence(i, str.length()), strValueOf)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1694680u5n c1694680u5n = (C1694680u5n) LynxViewPreloadManager.LIZJ.LIZLLL(it.next());
                if (c1694680u5n != null && (annieXLynxView = c1694680u5n.LIZ) != null) {
                    annieXLynxView.destroy();
                }
            }
        }
        EventCenter.unregisterJsEventSubscriber("pay_panel_load_recall", this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxViewPreloadComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        if (FeedPinchService.INSTANCE.isUnderPinchDependentActivity(this.a.getActivityP(), getEventType())) {
            return;
        }
        boolean zLJIIL = this.a.feedViewPagerContext().LJIIL();
        boolean zLJIIJJI = this.a.feedViewPagerContext().LJIIJJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageScrollStateChanged, currentIndex = ");
        sb.append(LJJLIL());
        sb.append(", state:");
        sb.append(i);
        sb.append(", eventType=");
        sb.append(this.a.getFeedParamP().getEventType());
        sb.append(", isDraggingDown=");
        sb.append(zLJIIJJI);
        sb.append(" isDraggingUp=");
        sb.append(zLJIIL);
        ALog.i("LynxViewPreloadComponent", StringBuilderCache.release(sb));
        if (i == 2) {
            LJJZ(LJJLIL());
        }
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Map<String, Object> map;
        String string;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive jsEvent:");
        sb.append(jsEvent.getEventName());
        sb.append(", ");
        XReadableMap params = jsEvent.getParams();
        if (params != null) {
            map = params.toMap();
        } else {
            map = null;
        }
        sb.append(map);
        ALog.i("LynxViewPreloadComponent", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(jsEvent.getEventName(), "pay_panel_load_recall")) {
            XReadableMap params2 = jsEvent.getParams();
            if (params2 == null || (string = params2.getString("client_session_id")) == null) {
                string = "";
            }
            LynxViewPreloadManager lynxViewPreloadManager = LynxViewPreloadManager.LIZ;
            LynxViewPreloadManager.LIZLLL.add(string);
        }
    }

    public final void LJJZ(int i) {
        Aweme item;
        VideoItemParams videoItemParams;
        VideoItemParams videoItemParams2;
        String eventType;
        String enterFrom;
        String previousPage;
        String enterBarFrom;
        String playletFromGroupId;
        if (LynxViewPreloadExperiment.LIZIZ() != WorkType.ASYNC_BIND && (item = this.a.feedDataContext().getItem(i + 1)) != null) {
            ALog.i("LynxViewPreloadComponent", "preload");
            FragmentActivity nullableActivity = getNullableActivity();
            String eventType2 = this.a.getFeedParamP().getEventType();
            String str = "";
            if (eventType2 == null) {
                eventType2 = "";
            }
            IFeedViewHolder currentViewHolderP = this.a.getCurrentViewHolderP();
            if (currentViewHolderP != null && (videoItemParams2 = currentViewHolderP.getVideoItemParams()) != null) {
                videoItemParams = new VideoItemParams();
                FeedParam feedParam = new FeedParam();
                FeedParam feedParamLJJ = videoItemParams2.LJJ();
                if (feedParamLJJ != null) {
                    eventType = feedParamLJJ.getEventType();
                } else {
                    eventType = null;
                }
                feedParam.setEventType(eventType);
                FeedParam feedParamLJJ2 = videoItemParams2.LJJ();
                if (feedParamLJJ2 != null) {
                    enterFrom = feedParamLJJ2.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                feedParam.setEnterFrom(enterFrom);
                FeedParam feedParamLJJ3 = videoItemParams2.LJJ();
                if (feedParamLJJ3 != null) {
                    previousPage = feedParamLJJ3.getPreviousPage();
                } else {
                    previousPage = null;
                }
                feedParam.setPreviousPage(previousPage);
                FeedParam feedParamLJJ4 = videoItemParams2.LJJ();
                if (feedParamLJJ4 != null) {
                    enterBarFrom = feedParamLJJ4.getEnterBarFrom();
                } else {
                    enterBarFrom = null;
                }
                feedParam.setEnterBarFrom(enterBarFrom);
                feedParam.setAid(item.getAid());
                InterfaceC1697150u9m interfaceC1697150u9mLJI = C1697090u9g.LJI();
                if (interfaceC1697150u9mLJI != null && interfaceC1697150u9mLJI.LJIILLIIL()) {
                    playletFromGroupId = item.getPlayletFromGroupId();
                    if (playletFromGroupId == null) {
                        playletFromGroupId = item.getAid();
                    }
                } else {
                    Aweme aweme = videoItemParams2.getAweme();
                    if (aweme != null) {
                        playletFromGroupId = aweme.getPlayletFromGroupId();
                    } else {
                        playletFromGroupId = null;
                    }
                }
                feedParam.playletFromGroupId = playletFromGroupId;
                videoItemParams.LJLILLLLZI(feedParam);
                String eventType3 = this.a.getFeedParamP().getEventType();
                if (eventType3 == null) {
                    eventType3 = "";
                }
                videoItemParams.LJLIIIL(eventType3);
                videoItemParams.LJJLIIIJJI(item);
            } else {
                videoItemParams = null;
            }
            long j = InterfaceC1694710u5q.LIZ;
            String eventType4 = this.a.getFeedParamP().getEventType();
            if (eventType4 != null) {
                str = eventType4;
            }
            C1694730u5s.LIZ(nullableActivity, eventType2, videoItemParams, item, j, new C1694570u5c(str, null));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        String aid;
        super.onPageSelected(i);
        if (FeedPinchService.INSTANCE.isUnderPinchDependentActivity(this.a.getActivityP(), getEventType())) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected, position:");
        sb.append(i);
        sb.append(", eventType=");
        sb.append(this.a.getFeedParamP().getEventType());
        ALog.d("LynxViewPreloadComponent", StringBuilderCache.release(sb));
        if (this.j) {
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null) {
                aid = currentAweme.getAid();
            } else {
                aid = null;
            }
            if (!Intrinsics.areEqual(aid, this.a.getFeedParamP().getAid()) && (Intrinsics.areEqual(this.a.getFeedParamP().getEventType(), "playlet") || (this.a.getActivityP() instanceof InterfaceC1129310fNu))) {
                return;
            }
            LJJZ(i);
            this.j = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventCenter.registerJsEventSubscriber("pay_panel_load_recall", this);
    }
}
