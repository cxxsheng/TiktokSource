package com.ss.android.ugc.aweme.header;

import X.C1994307ko;
import X.C562730LvQ;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.SearchFeedParam;
import com.ss.android.ugc.aweme.header.AbsPoiCommentHeaderView;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorCommentStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public abstract class AbsPoiCommentHeaderView extends AbsCommentHeaderView {
    public static final /* synthetic */ int n = 0;
    public int j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public volatile PoiBundle f10330m;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public void LJIJ() {
        super.LJIJ();
        LJJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public void LIZIZ() {
        ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.168E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbsPoiCommentHeaderView absPoiCommentHeaderView = this.a;
                absPoiCommentHeaderView.f10330m = absPoiCommentHeaderView.LJJII();
            }
        });
    }

    public final String LJJIII() {
        AnchorInfo anchorInfo;
        String logExtra;
        if (LJIIL() && (anchorInfo = LIZLLL().getAnchorInfo()) != null && (logExtra = anchorInfo.getLogExtra()) != null) {
            try {
                return new JSONObject(logExtra).optString("life_anchor_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.he.abs7", "gancenso", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return null;
    }

    public final boolean LJJIIZI() {
        if (!Intrinsics.areEqual(LJII(), "general_search") && !Intrinsics.areEqual(LJII(), "search_result") && !Intrinsics.areEqual(LJII(), "compilation_detail") && !Intrinsics.areEqual(LJII(), "playlist_detail") && !Intrinsics.areEqual(LJII(), "search_experience")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ() {
        /*
            r17 = this;
            r6 = r17
            java.lang.String r0 = r6.LJII()
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJJJL(r0)
            r7 = 0
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LIZLLL()
            boolean r0 = com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils.LJJJJL(r0)
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r3 = X.C21400218iD.LIZIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.LIZLLL()
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r2 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L25:
            java.lang.String r1 = "comment_ad"
            java.lang.String r0 = "othershow"
            X.12Zc r2 = r3.LJ(r1, r2, r0, r7)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "poi"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        L37:
            X.0LvQ r1 = X.C1994307ko.b
            android.content.Context r0 = r6.a
            r1.getClass()
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = X.C562730LvQ.LIZ(r0)
            com.ss.android.ugc.aweme.feed.param.PoiFeedParam r0 = r0.getPoiFeedParam()
            if (r0 == 0) goto Lae
            java.util.Map r13 = r0.getTrackerData()
        L4c:
            android.content.Context r1 = r6.a
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lac
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto Lac
            com.ss.android.ugc.aweme.feed.services.ICommonFeedService r0 = com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl.LJJJ()
            java.lang.Object r1 = r0.tryGetCurVideoItemParams(r1)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r1
            if (r1 == 0) goto Lac
            int r0 = r1.LJIJ()
            int r0 = r0 + 1
            java.lang.Integer r14 = java.lang.Integer.valueOf(r0)
        L70:
            X.168t r5 = new X.168t
            java.lang.String r0 = "life_comment_entrance_show"
            r5.<init>(r0)
            X.0lFg r4 = new X.0lFg
            com.ss.android.ugc.aweme.feed.model.Aweme r3 = r6.LIZLLL()
            java.lang.String r2 = r6.LJII()
            android.content.Context r1 = r6.a
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L8a
            r7 = r1
            android.app.Activity r7 = (android.app.Activity) r7
        L8a:
            r4.<init>(r7, r3, r2)
            r5.LJFF(r4)
            X.168n r7 = new X.168n
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = r6.LIZLLL()
            java.lang.String r9 = r6.LJII()
            com.ss.android.ugc.aweme.poi.anchor.AnchorType r10 = com.ss.android.ugc.aweme.poi.anchor.AnchorType.Poi
            r11 = 0
            java.lang.String r12 = r6.l
            r16 = 568(0x238, float:7.96E-43)
            r15 = r11
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r5.LJFF(r7)
            r5.LIZJ()
            return
        Lac:
            r14 = r7
            goto L70
        Lae:
            r13 = r7
            goto L4c
        Lb0:
            r2 = r7
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.AbsPoiCommentHeaderView.LJJIIJ():void");
    }

    public final boolean LJJIJ() {
        String searchStyle;
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context context = this.a;
        c562730LvQ.getClass();
        SearchFeedParam searchFeedParam = C562730LvQ.LIZ(context).getSearchFeedParam();
        if (searchFeedParam != null) {
            searchStyle = searchFeedParam.getSearchStyle();
        } else {
            searchStyle = null;
        }
        if (!Intrinsics.areEqual(LJII(), "general_search") && !Intrinsics.areEqual(LJII(), "search_result") && !Intrinsics.areEqual(LJI(), "general_search") && !Intrinsics.areEqual(LJII(), "search_ecommerce") && !Intrinsics.areEqual(LJII(), "search_order_center") && !Intrinsics.areEqual(searchStyle, "commodity_center") && !Intrinsics.areEqual(LJII(), "compilation_detail") && !Intrinsics.areEqual(LJII(), "playlist_detail") && !Intrinsics.areEqual(LJII(), "compilation_play")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x07fe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.poi.model.PoiBundle LJJII() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2048
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.AbsPoiCommentHeaderView.LJJII():com.ss.android.ugc.aweme.poi.model.PoiBundle");
    }

    public static String LJJIFFI(String str) throws JSONException {
        boolean z;
        JSONObject jSONObject;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.he.abs7", "apunuordpar", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = new JSONObject();
        }
        if (jSONObject.has("unused_order_ids")) {
            jSONObject.put("has_unused_order_label", ProfileManager.VERSION);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        return str;
    }

    public final void LJJIIJZLJL(PoiStruct poiStruct) {
        if (LJJIIZI()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            LJJ(eventMapBuilderNewBuilder, poiStruct);
            LJJI("anchor_entrance_show", eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.header.AbsPoiCommentHeaderView", "com.ss.android.ugc.aweme.header.AbsPoiCommentHeaderView", "mobAnchorEntranceShow", "(Lcom/ss/android/ugc/aweme/poi/model/PoiStruct;)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJI(java.lang.String r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            if (r0 == 0) goto Lf5
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lf5
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Lf5
            r0.longValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            java.lang.String r6 = "anchor_type"
            java.lang.String r5 = ""
            if (r0 == 0) goto Lfd
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto Lfd
            java.lang.String r1 = r0.getLogExtra()
            if (r1 == 0) goto Lfd
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L38
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L38
            java.lang.String r4 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r6)     // Catch: java.lang.Throwable -> L38
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L38
            goto L4b
        L38:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.he.abs7"
            java.lang.String r2 = "senadm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L4b:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto Lfb
            r4 = r5
        L52:
            com.ss.android.ugc.aweme.commercialize.log.IAdLogService r2 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            r3 = 0
            if (r0 == 0) goto Lf8
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L61:
            java.lang.String r0 = "anchor"
            X.12Zc r2 = r2.LJ(r0, r1, r8, r3)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r7.LJII()
            r2.LIZJ(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            if (r0 == 0) goto L7c
            java.lang.String r1 = r0.getAuthorUid()
            if (r1 != 0) goto L7d
        L7c:
            r1 = r5
        L7d:
            java.lang.String r0 = "author_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            if (r0 == 0) goto L94
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L94
            java.lang.String r1 = r0.getId()
            if (r1 != 0) goto L95
        L94:
            r1 = r5
        L95:
            java.lang.String r0 = "anchor_id"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            if (r0 == 0) goto La7
            java.lang.String r0 = r0.getGroupId()
            if (r0 == 0) goto La7
            r5 = r0
        La7:
            java.lang.String r0 = "group_id"
            r2.LIZJ(r5, r0)
            r2.LIZJ(r4, r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            if (r0 == 0) goto Lf6
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lf6
            int r0 = r0.getStock_type()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lc3:
            java.lang.String r0 = "stock_type"
            r2.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Ldc
            com.ss.android.ugc.aweme.commercialize.model.AdEventData r0 = r0.getAdEventData()
            if (r0 == 0) goto Ldc
            java.lang.String r3 = r0.getHardtosoft()
        Ldc:
            java.lang.String r0 = "hardtosoft"
            r2.LIZJ(r3, r0)
            r0 = 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "cardcomment"
            r2.LIZJ(r1, r0)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_ad"
            r2.LIZLLL(r0, r1)
            r2.LJIIIZ()
        Lf5:
            return
        Lf6:
            r1 = r3
            goto Lc3
        Lf8:
            r1 = r3
            goto L61
        Lfb:
            if (r4 != 0) goto L52
        Lfd:
            r4 = r5
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.AbsPoiCommentHeaderView.LJJIJIIJI(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0194 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017f  */
    /* JADX WARN: Type inference failed for: r3v32, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(android.view.View r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 973
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.AbsPoiCommentHeaderView.LJIILL(android.view.View):boolean");
    }

    public final void LJJ(EventMapBuilder eventMapBuilder, PoiStruct poiStruct) {
        PoiItemExtStruct poiItemExtStruct;
        PoiAnchorCommentStruct anchorComment;
        Map<String, String> logExtra;
        if (!LJIIL()) {
            return;
        }
        eventMapBuilder.appendParam("anchor_type", "poi");
        eventMapBuilder.appendParam("enter_from", LJII());
        eventMapBuilder.appendParam("prop_id", poiStruct.poiId);
        eventMapBuilder.appendParam("group_id", LIZLLL().getAid());
        eventMapBuilder.appendParam("author_id", LIZLLL().getAuthorUid());
        eventMapBuilder.appendParam("impr_id", LJIIIZ().getRequestId());
        PoiExtJsonStruct poiExtJsonStruct = poiStruct.poiJsonStruct;
        if (poiExtJsonStruct != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (anchorComment = poiItemExtStruct.getAnchorComment()) != null && (logExtra = anchorComment.getLogExtra()) != null) {
            for (Map.Entry<String, String> entry : logExtra.entrySet()) {
                eventMapBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
        Aweme awemeLIZLLL = LIZLLL();
        Intrinsics.checkNotNull(eventMapBuilder);
        iAdAppendLogServiceLJIIIIZZ.LIZIZ(awemeLIZLLL, eventMapBuilder);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(java.lang.String r11, com.ss.android.ugc.aweme.app.event.EventMapBuilder r12) throws org.json.JSONException {
        /*
            r10 = this;
            android.content.Context r8 = r10.a
            boolean r0 = r8 instanceof androidx.fragment.app.FragmentActivity
            r5 = 0
            if (r0 == 0) goto L2c
            android.app.Activity r8 = (android.app.Activity) r8
        L9:
            X.1IUN r9 = X.C1IUN.LIZJ
            X.0YQc r1 = r9.LLZZJLIL()
            java.lang.String r4 = "search_params"
            java.lang.String r3 = "click_comment"
            java.lang.String r2 = "enter_method"
            if (r1 == 0) goto L2e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.LIZLLL()
            org.json.JSONObject r0 = r1.LIZLLL(r8, r0)
            if (r0 == 0) goto L2e
            r0.put(r2, r3)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            r12.appendParam(r4, r0)
            return
        L2c:
            r8 = r5
            goto L9
        L2e:
            X.0Y0O r7 = r9.F()
            com.ss.android.ugc.aweme.search.ParamsBundle r6 = new com.ss.android.ugc.aweme.search.ParamsBundle
            r6.<init>()
            java.lang.Class<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = com.ss.android.ugc.aweme.feed.model.Aweme.class
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.LIZLLL()
            r6.put(r1, r0)
            r0 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "poi_display_position"
            r6.put(r0, r1)
            java.util.Map r1 = r7.LIZIZ(r8, r11, r6)
            if (r1 == 0) goto L59
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>(r1)
            r12.appendParam(r0)
            return
        L59:
            boolean r0 = r10.LJJIJ()
            if (r0 == 0) goto Lbe
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r9.r()
            java.lang.String r7 = ""
            if (r0 == 0) goto L70
            java.lang.String r1 = r0.LJIIL
            if (r1 != 0) goto L71
        L70:
            r1 = r7
        L71:
            java.lang.String r0 = "search_id"
            r6.put(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.LIZLLL()
            java.lang.String r1 = X.C21564919Ky.LIZJ(r0)
            java.lang.String r0 = "search_result_id"
            r6.put(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.LIZLLL()
            if (r0 == 0) goto Lce
            boolean r1 = r0.isCollectionType()
            r0 = 1
            if (r1 != r0) goto Lce
        L90:
            java.lang.String r1 = "list_item_id"
            if (r0 == 0) goto Lbf
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.LIZLLL()
            if (r0 == 0) goto La1
            java.lang.String r0 = r0.getCollectionId()
            if (r0 == 0) goto La1
            r7 = r0
        La1:
            r6.put(r1, r7)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.LIZLLL()
            if (r0 == 0) goto Lae
            java.lang.String r5 = r0.getAid()
        Lae:
            java.lang.String r0 = "search_third_item_id"
            org.json.JSONObject r0 = r6.put(r0, r5)
        Lb4:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            r12.appendParam(r4, r0)
            r12.appendParam(r2, r3)
        Lbe:
            return
        Lbf:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.LIZLLL()
            if (r0 == 0) goto Lc9
            java.lang.String r5 = r0.getAid()
        Lc9:
            org.json.JSONObject r0 = r6.put(r1, r5)
            goto Lb4
        Lce:
            r0 = 0
            goto L90
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.AbsPoiCommentHeaderView.LJJI(java.lang.String, com.ss.android.ugc.aweme.app.event.EventMapBuilder):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIZ(com.ss.android.ugc.aweme.poi.model.PoiStruct r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.AbsPoiCommentHeaderView.LJJIIZ(com.ss.android.ugc.aweme.poi.model.PoiStruct, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsPoiCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = "0";
        this.l = "";
    }
}
