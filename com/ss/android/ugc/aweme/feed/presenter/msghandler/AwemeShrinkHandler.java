package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C1020630cYc;
import X.C1020750cYo;
import X.C1020770cYq;
import X.C1020780cYr;
import X.C1022650cbs;
import X.C1240930iHw;
import X.C140Z;
import X.C1968307gc;
import X.C920790Zxa;
import X.C920800Zxb;
import X.C997103oM;
import X.InterfaceC1024010ce4;
import android.os.Trace;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAwemeShrinkFixAB;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiment.AwemeShrinkCleanExperiment;
import com.ss.android.ugc.aweme.feed.experiment.AwemeShrinkExperiment;
import com.ss.android.ugc.aweme.feed.experiments.LiveDupFeedShrinkOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.handler.TetrisHandlerGroup;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class AwemeShrinkHandler extends TetrisHandlerGroup<C1020750cYo<FeedItemList>, C1020630cYc> {
    public static final C1020770cYq Companion = new Object() { // from class: X.0cYq
    };
    public int deleteCount;
    public final Lazy feedDataHandleStream$delegate;
    public int fetchNumber;
    public boolean isFirstShrink;
    public long lastShrinkTimestamp;
    public int shrinkIndex;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeShrinkHandler", f = "AwemeShrinkHandler.kt", i = {0}, l = {BaseNotice.CREATOR, IMOptSubThreadExperiment.ALL_OPEN}, m = "handle", n = {"chain"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeShrinkHandler$handle$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AwemeShrinkHandler.this.handle(null, this);
        }
    }

    private final InterfaceC1024010ce4 getFeedDataHandleStream() {
        return (InterfaceC1024010ce4) this.feedDataHandleStream$delegate.getValue();
    }

    public AwemeShrinkHandler() {
        super(true);
        this.isFirstShrink = true;
        this.feedDataHandleStream$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(556));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    @Override // com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws org.json.JSONException {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeShrinkHandler.AnonymousClass1
            if (r0 == 0) goto L64
            r6 = r9
            com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeShrinkHandler$handle$1 r6 = (com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeShrinkHandler.AnonymousClass1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L64
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L28
            if (r0 == r3) goto L4d
            if (r0 != r4) goto L6a
            kotlin.ResultKt.throwOnFailure(r1)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.Object r2 = r8.LIZIZ()
            X.0cYc r2 = (X.C1020630cYc) r2
            java.lang.Object r1 = r8.request()
            X.0cYo r1 = (X.C1020750cYo) r1
            java.lang.String r0 = "AwemeShrinkHandler"
            android.os.Trace.beginSection(r0)
            r7.shrinkAwemeList(r2, r1)
            android.os.Trace.endSection()
            r6.L$0 = r8
            r6.label = r3
            java.lang.Object r0 = r7.triggerChildren(r8, r6)
            if (r0 != r5) goto L54
            return r5
        L4d:
            java.lang.Object r8 = r6.L$0
            X.0cY9 r8 = (X.InterfaceC1020340cY9) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L54:
            java.lang.Object r1 = r8.request()
            r0 = 0
            r6.L$0 = r0
            r6.label = r4
            java.lang.Object r0 = r8.LIZ(r1, r6)
            if (r0 != r5) goto L25
            return r5
        L64:
            com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeShrinkHandler$handle$1 r6 = new com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeShrinkHandler$handle$1
            r6.<init>(r9)
            goto L12
        L6a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeShrinkHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void shrinkAwemeList(C1020630cYc c1020630cYc, C1020750cYo<FeedItemList> c1020750cYo) throws JSONException {
        int size;
        int size2;
        IBaseListFragmentPanel iBaseListFragmentPanelLl;
        C1968307gc c1968307gc;
        List<Aweme> items;
        int i;
        String aid;
        long j;
        FeedItemList feedItemList;
        List<Aweme> items2;
        Aweme aweme;
        C1022650cbs c1022650cbsLJJJJZ;
        BaseListFragmentPanel baseListFragmentPanel;
        C140Z c140z;
        FeedItemList feedItemList2;
        FeedItemList data = c1020630cYc.getData();
        if (data != null) {
            size = data.size();
        } else {
            size = 0;
        }
        if (c1020750cYo != null && (feedItemList2 = c1020750cYo.LIZ) != null) {
            size2 = feedItemList2.size();
        } else {
            size2 = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.fetchNumber++;
        C1020780cYr.LIZIZ = false;
        C1020780cYr.LIZJ = size2;
        c1020630cYc.getListQueryType();
        C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awemeShrinkStartNum=");
        sb.append(AwemeShrinkExperiment.LIZJ());
        sb.append(",awemeShrinkDeleteNum=");
        sb.append(AwemeShrinkExperiment.LIZ());
        sb.append(", model.size=");
        sb.append(size);
        sb.append(", resp.size=");
        sb.append(size2);
        sb.append(", queryType=");
        sb.append(c1020630cYc.getListQueryType());
        sb.append(", pullType=");
        sb.append(c1020630cYc.e);
        sb.append(" model.remainCount=");
        sb.append(c1020630cYc.j);
        c1240930iHw.info("AwemeShrinkHandler", StringBuilderCache.release(sb));
        Fragment fragment = c1020630cYc.b;
        if ((fragment instanceof C140Z) && (c140z = (C140Z) fragment) != null) {
            iBaseListFragmentPanelLl = c140z.Ll();
        } else {
            iBaseListFragmentPanelLl = null;
        }
        if ((iBaseListFragmentPanelLl instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) iBaseListFragmentPanelLl) != null) {
            c1968307gc = baseListFragmentPanel.maxVisitIndexWithShrinkProvider;
        } else {
            c1968307gc = null;
        }
        if (((Boolean) AwemeShrinkCleanExperiment.LIZ.getValue()).booleanValue()) {
            if (c1020630cYc.getListQueryType() == 1) {
                C1020780cYr.LIZ = 0;
            }
            if (c1020630cYc.getListQueryType() != 4 && c1968307gc != null) {
                c1968307gc.LIZ = -1;
            }
        } else if (c1020630cYc.getListQueryType() != 4) {
            C1020780cYr.LIZ = 0;
        }
        if (AwemeShrinkExperiment.LIZIZ() && c1020630cYc.getListQueryType() == 4 && AwemeShrinkExperiment.LIZ() >= size2) {
            int i2 = size + size2;
            FeedItemList data2 = c1020630cYc.getData();
            if (data2 != null && (items = data2.getItems()) != null && AwemeShrinkExperiment.LIZJ() > AwemeShrinkExperiment.LIZ() && i2 > AwemeShrinkExperiment.LIZJ()) {
                Trace.beginSection("invoke shrink");
                int iMin = Math.min(AwemeShrinkExperiment.LIZ(), items.size());
                List<Aweme> listSubList = items.subList(0, iMin);
                if (((Boolean) LiveDupFeedShrinkOpt.LIZ.getValue()).booleanValue()) {
                    for (Aweme aweme2 : listSubList) {
                        if (aweme2.isLive() && aweme2.getAid() != null) {
                            Map<String, C920800Zxb> map = C920790Zxa.LIZ;
                            String aid2 = aweme2.getAid();
                            Intrinsics.checkNotNull(aid2);
                            aweme2.getAid();
                            Long liveUnSelectTime = aweme2.liveUnSelectTime;
                            Intrinsics.checkNotNullExpressionValue(liveUnSelectTime, "liveUnSelectTime");
                            map.put(aid2, new C920800Zxb(liveUnSelectTime.longValue()));
                        }
                    }
                }
                ArrayList arrayList = new ArrayList(listSubList);
                listSubList.clear();
                this.deleteCount += iMin;
                C1020780cYr.LIZ += iMin;
                if (c1968307gc != null) {
                    i = 0;
                    c1968307gc.LIZ = Math.max(0, c1968307gc.LIZ - iMin);
                } else {
                    i = 0;
                }
                if (FeedAwemeShrinkFixAB.LIZ() && (c1022650cbsLJJJJZ = c1020630cYc.LJJJJZ()) != null) {
                    c1022650cbsLJJJJZ.LIZ = Math.max(i, c1022650cbsLJJJJZ.LIZ - iMin);
                }
                C1240930iHw c1240930iHw2 = C1240930iHw.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("触发删除 startNum: ");
                sb2.append(AwemeShrinkExperiment.LIZJ());
                sb2.append(", deleteNum: ");
                sb2.append(iMin);
                sb2.append(",respSize=");
                sb2.append(size2);
                sb2.append(", leftList.size=");
                sb2.append(items.size());
                sb2.append(",newSize= ");
                sb2.append(size);
                sb2.append(",resultCount=");
                sb2.append(i2);
                sb2.append(",newFirstAid = ");
                if (c1020750cYo != null && (feedItemList = c1020750cYo.LIZ) != null && (items2 = feedItemList.getItems()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(items2, 0)) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb2.append(aid);
                c1240930iHw2.info("AwemeShrinkHandler", StringBuilderCache.release(sb2));
                Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) items);
                if (aweme3 != null) {
                    aweme3.setDeleteWhenLoadMoreOnRecommendPage(true);
                }
                if (this.isFirstShrink) {
                    j = C997103oM.LIZ.LJIIIIZZ;
                } else {
                    j = this.lastShrinkTimestamp;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                mobShrink(this.isFirstShrink, this.deleteCount, jCurrentTimeMillis2 - j, i2);
                this.lastShrinkTimestamp = jCurrentTimeMillis2;
                this.isFirstShrink = false;
                C1020780cYr.LIZIZ = true;
                InterfaceC1024010ce4 feedDataHandleStream = getFeedDataHandleStream();
                if (feedDataHandleStream != null) {
                    feedDataHandleStream.LJIIIIZZ((int) (jCurrentTimeMillis2 - jCurrentTimeMillis), arrayList);
                }
                Trace.endSection();
            }
        }
    }

    private final void mobShrink(boolean z, int i, long j, int i2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_first", z);
            jSONObject.put("delete_all_count", i);
            jSONObject.put("first_shrink_duration", j);
            jSONObject.put("fetch_number", this.fetchNumber);
            int i3 = this.shrinkIndex + 1;
            this.shrinkIndex = i3;
            jSONObject.put("shrink_index", i3);
            jSONObject.put("count_mark", i2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_aweme_shrink_result", jSONObject, "com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeShrinkHandler", "com.ss.android.ugc.aweme.feed.presenter.msghandler.AwemeShrinkHandler", "mobShrink", "(ZIJI)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.msg.awe77", "mshr", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
