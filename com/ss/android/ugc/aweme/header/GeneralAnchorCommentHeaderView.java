package com.ss.android.ugc.aweme.header;

import X.C1972707hK;
import X.C882420Ycn;
import X.InterfaceC1057970dWq;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class GeneralAnchorCommentHeaderView extends AbsCommentHeaderView {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10331m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10332t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d1f1e;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.GENERAL_ANCHOR;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final Map<String, String> LIZ() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("comment_show", ProfileManager.VERSION));
    }

    public final TextView LJJI() {
        return (TextView) this.r.getValue();
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final void LJIJ() {
        super.LJIJ();
        LJJ("anchor_entrance_show");
        LJJIIJZLJL("anchor_ad_entrance_show", "", false);
        LJJIII(this, "othershow", "page", true, false, 8);
        LJJIFFI();
    }

    public final boolean LJJIIJ() {
        String extra;
        AnchorInfo anchorInfo;
        try {
            Aweme awemeLIZLLL = LIZLLL();
            if (awemeLIZLLL == null || (anchorInfo = awemeLIZLLL.getAnchorInfo()) == null || (extra = anchorInfo.getExtra()) == null) {
                extra = "{}";
            }
            return new JSONObject(extra).optBoolean("should_ad_track", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.he.gen2", "shoadtra", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void LJJII() throws JSONException {
        AnchorInfo anchorInfo;
        String extra;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        Aweme awemeLIZLLL = LIZLLL();
        if (awemeLIZLLL != null && (anchorInfo = awemeLIZLLL.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            String logExtra = null;
            if (LJJIIJ()) {
                JSONObject jSONObject = new JSONObject(extra);
                String strOptString = jSONObject.optString("comment_open_url");
                if (strOptString == null) {
                    strOptString = "";
                }
                Uri.Builder builderBuildUpon = Uri.parse(strOptString).buildUpon();
                Aweme awemeLIZLLL2 = LIZLLL();
                if (awemeLIZLLL2 != null && (anchorInfo3 = awemeLIZLLL2.getAnchorInfo()) != null) {
                    logExtra = anchorInfo3.getLogExtra();
                }
                jSONObject.put("comment_open_url", builderBuildUpon.appendQueryParameter("log_extra", logExtra).appendQueryParameter(MiPushMessage.KEY_EXTRA, extra).build().toString());
                Aweme awemeLIZLLL3 = LIZLLL();
                if (awemeLIZLLL3 != null && (anchorInfo2 = awemeLIZLLL3.getAnchorInfo()) != null) {
                    anchorInfo2.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIFFI() {
        /*
            r7 = this;
            boolean r0 = r7.LJIIL()
            if (r0 != 0) goto L7
            return
        L7:
            com.ss.android.ugc.aweme.live.ILiveOuterService r1 = com.ss.android.ugc.aweme.live.LiveOuterService.LLLLLLIL()
            if (r1 == 0) goto Lb1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L3b
            java.lang.String r0 = r0.getOpenUrl()
        L1b:
            boolean r0 = r1.LLJJIJI(r0)
            if (r0 == 0) goto Lb1
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            java.lang.String r4 = "1"
            java.lang.String r5 = ""
            if (r0 == 0) goto L6b
            java.lang.String r0 = r0.getExtra()
            if (r0 == 0) goto L6b
            goto L3d
        L3b:
            r0 = 0
            goto L1b
        L3d:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L53
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L53
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Throwable -> L53
            java.lang.String r0 = "simple_game_info_msg"
            java.lang.String r0 = r1.optString(r0, r5)     // Catch: java.lang.Throwable -> L53
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L53
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L56
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L56
            goto L67
        L53:
            r3 = move-exception
            r6 = r2
            goto L57
        L56:
            r3 = move-exception
        L57:
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.s.a.u.aw.he.gen2"
            java.lang.String r0 = "moancgai"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
        L67:
            kotlin.Result.m1865boximpl(r0)
            r2 = r6
        L6b:
            int r0 = r2.length()
            if (r0 > 0) goto Lb1
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            java.lang.Long r0 = r0.authorUserId
            if (r0 == 0) goto L83
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto L84
        L83:
            r1 = r5
        L84:
            java.lang.String r0 = "promote_id"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LIZLLL()
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L94
            r5 = r0
        L94:
            java.lang.String r0 = "video_id"
            r2.appendParam(r0, r5)
            java.lang.String r0 = "is_comment"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "dygame_anchor_data_null"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.header.GeneralAnchorCommentHeaderView"
            java.lang.String r3 = "com.ss.android.ugc.aweme.header.GeneralAnchorCommentHeaderView"
            java.lang.String r4 = "monitorAnchorGameInfo"
            java.lang.String r5 = "()V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
        Lb1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.GeneralAnchorCommentHeaderView.LJJIFFI():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0147  */
    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 1282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.GeneralAnchorCommentHeaderView.LIZIZ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00f1  */
    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(android.view.View r14) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.GeneralAnchorCommentHeaderView.LJIILL(android.view.View):boolean");
    }

    public final void LJJ(String str) {
        HashMap<? extends String, ? extends String> map;
        AnchorInfo anchorInfo;
        String logExtra;
        Integer type;
        String id;
        String logExtra2;
        if (!LJIIL() || LIZLLL().getAnchorInfo() == null) {
            return;
        }
        String openUrl = null;
        try {
            AnchorInfo anchorInfo2 = LIZLLL().getAnchorInfo();
            if (anchorInfo2 != null) {
                logExtra2 = anchorInfo2.getLogExtra();
            } else {
                logExtra2 = null;
            }
            map = (HashMap) GsonUtil.fromJson(logExtra2, (Class) new HashMap().getClass());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.he.gen2", "mob2genanc", "java/lang/Throwable", ProfileManager.VERSION);
            map = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(map);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_comment");
        eventMapBuilderNewBuilder.appendParam("enter_from", LJII());
        String aid = LIZLLL().getAid();
        String str2 = "";
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        String authorUid = LIZLLL().getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        AnchorInfo anchorInfo3 = LIZLLL().getAnchorInfo();
        if (anchorInfo3 != null && (id = anchorInfo3.getId()) != null) {
            str2 = id;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str2);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZ(new LogPbBean()));
        AnchorInfo anchorInfo4 = LIZLLL().getAnchorInfo();
        Intrinsics.checkNotNull(anchorInfo4);
        eventMapBuilderNewBuilder.appendParam("anchor_title", anchorInfo4.getTitle());
        AnchorInfo anchorInfo5 = LIZLLL().getAnchorInfo();
        Intrinsics.checkNotNull(anchorInfo5);
        eventMapBuilderNewBuilder.appendParam("anchor_title_tag", anchorInfo5.getTitleTag());
        IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
        Aweme awemeLIZLLL = LIZLLL();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        iAdAppendLogServiceLJIIIIZZ.LIZIZ(awemeLIZLLL, eventMapBuilderNewBuilder);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
        if (awemeRawAdLIZIZ != null) {
            eventMapBuilderNewBuilder.appendParam("cid", awemeRawAdLIZIZ.getCreativeIdStr());
            eventMapBuilderNewBuilder.appendParam("log_extra", awemeRawAdLIZIZ.getLogExtra());
        }
        AnchorInfo anchorInfo6 = LIZLLL().getAnchorInfo();
        if (anchorInfo6 != null && (type = anchorInfo6.getType()) != null && type.intValue() == 13017) {
            LogPbBean logPbBean = new LogPbBean();
            logPbBean.setImprId(LIZLLL().getRequestId());
            eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZ(logPbBean));
        }
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            AnchorInfo anchorInfo7 = LIZLLL().getAnchorInfo();
            if (anchorInfo7 != null) {
                openUrl = anchorInfo7.getOpenUrl();
            }
            if (iLiveOuterServiceLLLLLLIL.LLJJIJI(openUrl) && (anchorInfo = LIZLLL().getAnchorInfo()) != null && (logExtra = anchorInfo.getLogExtra()) != null) {
                JSONObject jSONObject = new JSONObject(logExtra);
                eventMapBuilderNewBuilder.appendParam("promote_game_name", jSONObject.optString("promote_game_name"));
                eventMapBuilderNewBuilder.appendParam("review_version", jSONObject.opt("review_version"));
                eventMapBuilderNewBuilder.appendParam("anchor_text_id", jSONObject.opt("anchor_text_id"));
                eventMapBuilderNewBuilder.appendParam("dygame_promote_instance_id", jSONObject.optString("dygame_promote_instance_id"));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.header.GeneralAnchorCommentHeaderView", "com.ss.android.ugc.aweme.header.GeneralAnchorCommentHeaderView", "MobGeneralAnchor", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralAnchorCommentHeaderView(Context context, ViewGroup viewGroup, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, viewGroup, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 218));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 217));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 232));
        this.f10331m = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 219));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 230));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 220));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 229));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 222));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 223));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 231));
        this.f10332t = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 224));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 227));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 225));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 228));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 226));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 221));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(java.lang.String r10, java.lang.String r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.GeneralAnchorCommentHeaderView.LJJIIJZLJL(java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIII(com.ss.android.ugc.aweme.header.GeneralAnchorCommentHeaderView r21, java.lang.String r22, java.lang.String r23, boolean r24, boolean r25, int r26) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.GeneralAnchorCommentHeaderView.LJJIII(com.ss.android.ugc.aweme.header.GeneralAnchorCommentHeaderView, java.lang.String, java.lang.String, boolean, boolean, int):void");
    }
}
