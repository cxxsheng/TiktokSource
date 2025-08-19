package com.ss.android.ugc.aweme.topic.ui.viewholder;

import X.AbstractC1023460cdB;
import X.C1073260dvV;
import X.C878160YQh;
import X.C889310Ynu;
import X.C889330Ynw;
import X.C889360Ynz;
import X.C890010Yp2;
import X.InterfaceC537170KvI;
import X.InterfaceC861170Xjc;
import X.InterfaceC887030YkE;
import X.InterfaceC887450Yku;
import X.InterfaceC889340Ynx;
import X.InterfaceC892700YtN;
import android.content.Context;
import android.view.View;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchBullet;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.ui.h;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.topic.base.BaseTopicVPContainerFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class TopicBulletViewHolder extends AbsSearchViewHolder implements InterfaceC892700YtN, InterfaceC887450Yku {
    public static final /* synthetic */ int x = 0;
    public final RecyclerView h;
    public final AbstractC1023460cdB<?, ?> i;
    public final CachalotContext j;
    public InterfaceC861170Xjc k;
    public final SearchBackgroundConfig l;

    /* renamed from: m, reason: collision with root package name */
    public final a0 f13638m;
    public final Lazy n;
    public final Lazy o;
    public String p;
    public int q;
    public SearchBullet r;
    public C890010Yp2 s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f13639t;
    public final Lazy u;
    public final Lazy v;
    public final C889310Ynu w;

    public TopicBulletViewHolder() {
        throw null;
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance g() {
        return null;
    }

    @Override // X.InterfaceC888890YnE
    public final InterfaceC861170Xjc E0() {
        return this.k;
    }

    @Override // X.InterfaceC892700YtN
    public final AbstractC1023460cdB<?, ?> getModel() {
        return this.i;
    }

    @Override // X.InterfaceC892700YtN
    public final SearchBackgroundConfig getSearchBgConfig() {
        return this.l;
    }

    @Override // X.InterfaceC887450Yku
    public final InterfaceC887030YkE LJJJJZI() {
        return LJLJI();
    }

    @Override // X.InterfaceC892700YtN
    public final ItemMobParam a() {
        return LJJJIL();
    }

    @Override // X.InterfaceC887500Ykz
    public final void onViewRecycled() {
        C890010Yp2 c890010Yp2 = this.s;
        if (c890010Yp2 != null) {
            c890010Yp2.onViewRecycled();
        }
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance LJLJI() {
        return (IFeedbackEntrance) this.f13639t.getValue();
    }

    public final BaseTopicVPContainerFragment s2() {
        return (BaseTopicVPContainerFragment) this.n.getValue();
    }

    @Override // X.InterfaceC888890YnE
    public final void LLJILLL(InterfaceC861170Xjc interfaceC861170Xjc) {
        this.k = null;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Subscribe
    public final void onSearchCardStatusChanged(C889360Ynz event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            this.q = event.LIZIZ;
            String str = event.LIZLLL;
            switch (str.hashCode()) {
                case -1618328215:
                    if (!str.equals("video_digg")) {
                    }
                    u2(event);
                    break;
                case -1254239756:
                    if (!str.equals("comment_digg_cancel")) {
                    }
                    t2(event);
                    break;
                case 795146757:
                    if (!str.equals("comment_digg")) {
                    }
                    t2(event);
                    break;
                case 1301523984:
                    if (!str.equals("video_digg_cancel")) {
                    }
                    u2(event);
                    break;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.top6.ui.vie.top42", "oseacarstacha1", "org/json/JSONException", ProfileManager.VERSION);
            InterfaceC537170KvI interfaceC537170KvI = event.LJI;
            if (interfaceC537170KvI != null) {
                interfaceC537170KvI.onFailed(0, e.getMessage());
            }
            CompletionBlock<InterfaceC889340Ynx> completionBlock = event.LJII;
            if (completionBlock != null) {
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, message, null, 4, null);
            }
        }
    }

    @Subscribe
    public final void onOpenSearchSharePanelEvent(C889330Ynw event) {
        Aweme aweme;
        String string;
        DynamicPatch dynamicPatchLIZ;
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(event, "event");
        this.q = event.LIZJ;
        SearchBullet searchBullet = this.r;
        String aid = null;
        if (searchBullet != null && (dynamicPatchLIZ = searchBullet.LIZ()) != null && (awemeList = dynamicPatchLIZ.getAwemeList()) != null) {
            aweme = awemeList.get(event.LIZJ);
            if (aweme != null) {
                aid = aweme.getAid();
            }
        } else {
            aweme = null;
        }
        if (Intrinsics.areEqual(aid, event.LIZ)) {
            BaseTopicVPContainerFragment baseTopicVPContainerFragmentS2 = s2();
            if (baseTopicVPContainerFragmentS2 != null && !baseTopicVPContainerFragmentS2.getUserVisibleHint()) {
                return;
            }
            LJJJIL().LJIL(AFLambdaS353S0000000_1.get$arr$(438));
            JSONObject jSONObject = event.LIZLLL;
            if (jSONObject != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNull(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt == null || (string = objOpt.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put(next, string);
                }
                LJJJIL().LJJIIJZLJL = linkedHashMap;
            }
            C878160YQh.LIZ.LIZ(LJJJIL());
            ((C1073260dvV) this.u.getValue()).LJII(event.LIZLLL, aweme);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSearchCardStatusEvent(X.C889680YoV r7) throws org.json.JSONException {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.discover.model.SearchBullet r0 = r6.r
            r3 = 0
            if (r0 == 0) goto L5e
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r0 = r0.LIZ()
            if (r0 == 0) goto L5e
            java.util.List r1 = r0.getAwemeList()
            if (r1 == 0) goto L5e
            int r0 = r6.q
            java.lang.Object r2 = r1.get(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            if (r2 == 0) goto L5f
            java.lang.String r1 = r2.getAid()
        L24:
            java.lang.String r0 = r7.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La6
            java.lang.String r5 = r7.LIZ
            java.lang.String r4 = r7.LIZIZ
            java.lang.String r1 = r7.LIZJ
            org.json.JSONObject r0 = r7.LIZLLL
            r6.v2(r5, r4, r1, r0)
            java.lang.String r1 = r7.LIZIZ
            java.lang.String r0 = "video_digg"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4b
            java.lang.String r1 = r7.LIZIZ
            java.lang.String r0 = "video_digg_cancel"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La6
        L4b:
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r1 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            if (r2 == 0) goto L5c
            java.lang.String r0 = r2.getAid()
        L55:
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r1.getAwemeById(r0)
            if (r1 != 0) goto L61
            return
        L5c:
            r0 = r3
            goto L55
        L5e:
            r2 = r3
        L5f:
            r1 = r3
            goto L24
        L61:
            if (r2 == 0) goto L71
            int r0 = r1.getUserDigg()
            r2.setUserDigg(r0)
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r1.getStatistics()
            r2.setStatistics(r0)
        L71:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "TopicBulletViewHolder, onSearchCardStatusEvent, awemeId = "
            r2.append(r0)
            java.lang.String r0 = r1.getAid()
            r2.append(r0)
            java.lang.String r0 = " isDigg = "
            r2.append(r0)
            int r0 = r1.getUserDigg()
            r2.append(r0)
            java.lang.String r0 = ", count = "
            r2.append(r0)
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r1.getStatistics()
            if (r0 == 0) goto La0
            long r0 = r0.getDiggCount()
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
        La0:
            r2.append(r3)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.ui.viewholder.TopicBulletViewHolder.onSearchCardStatusEvent(X.0YoV):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[ORIG_RETURN, RETURN] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onOpenSearchCommentPanelEvent(X.C889320Ynv r13) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.ui.viewholder.TopicBulletViewHolder.onOpenSearchCommentPanelEvent(X.0Ynv):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d A[PHI: r9 r10
      0x003d: PHI (r9v3 com.ss.android.ugc.aweme.feed.model.Aweme) = (r9v1 com.ss.android.ugc.aweme.feed.model.Aweme), (r9v5 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:13:0x0023, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x003d: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:13:0x0023, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t2(X.C889360Ynz r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.ui.viewholder.TopicBulletViewHolder.t2(X.0Ynz):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0162 A[PHI: r8 r13
      0x0162: PHI (r8v4 java.lang.String) = (r8v0 java.lang.String), (r8v5 java.lang.String) binds: [B:13:0x0027, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0162: PHI (r13v3 com.ss.android.ugc.aweme.feed.model.Aweme) = (r13v1 com.ss.android.ugc.aweme.feed.model.Aweme), (r13v5 com.ss.android.ugc.aweme.feed.model.Aweme) binds: [B:13:0x0027, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u2(X.C889360Ynz r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.topic.ui.viewholder.TopicBulletViewHolder.u2(X.0Ynz):void");
    }

    public final void v2(String str, String str2, String str3, JSONObject jSONObject) throws JSONException {
        C890010Yp2 c890010Yp2 = this.s;
        if (c890010Yp2 != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("aweme_id", str);
            jSONObject2.put("action", str2);
            jSONObject2.put("source", str3);
            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
            c890010Yp2.LJJZZI("searchCardStatusChange", jSONObject2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0Ynu] */
    public TopicBulletViewHolder(RecyclerView recyclerView, final BulletWrapperView itemView, AbstractC1023460cdB abstractC1023460cdB, CachalotContext cachalotContext) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.h = recyclerView;
        this.i = abstractC1023460cdB;
        this.j = cachalotContext;
        this.k = null;
        this.l = null;
        Object objLJFF = cachalotContext.LJFF("ScrollStateManager");
        Intrinsics.checkNotNull(objLJFF, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewScrollStateManager");
        this.f13638m = (a0) objLJFF;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1045));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1046));
        this.p = "challenge";
        this.f13639t = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1044));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(587));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1043));
        this.w = new h() { // from class: X.0Ynu
            @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
            public final void oZ(Exception exc, Aweme aweme) {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
            public final void onItemDiggSuccess(Pair<String, Integer> pair) {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
            public final void setPresenter(C1074340dxF c1074340dxF) {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
            public final Context getContext() {
                Context context = itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return context;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.ui.h
            public final boolean isViewValid() {
                BaseTopicVPContainerFragment baseTopicVPContainerFragmentS2 = this.s2();
                if (baseTopicVPContainerFragmentS2 != null && baseTopicVPContainerFragmentS2.isViewValid() && itemView.getVisibility() == 0) {
                    return true;
                }
                return false;
            }
        };
    }
}
