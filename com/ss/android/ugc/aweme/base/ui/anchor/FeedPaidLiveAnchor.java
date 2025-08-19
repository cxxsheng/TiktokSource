package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1031790cqc;
import X.C1544500qBZ;
import X.C1697090u9g;
import X.C1700320uEt;
import X.C280180Arl;
import X.C930390aD4;
import X.C960300azJ;
import X.InterfaceC1697150u9m;
import android.app.Activity;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.playlet.experiment.VideoAnchorIntoPlayletInnerOptExperiment;
import com.ss.android.ugc.aweme.playlet.service.IPlayletHelperService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.setting.VideoAnchorIntoPlayletInnerOptSetting;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FeedPaidLiveAnchor extends BaseFeedsAnchor {
    public final IAdSupportService A;
    public final TransmitHandler B;
    public long C;
    public final HashMap<String, String> D;
    public final Activity x;
    public final String y;
    public final C1700320uEt z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJ() {
        String strLJIIIZ;
        super.LJ();
        QmiHandler.removeCallbacksAndMessages2(this.B, null);
        InterfaceC1697150u9m interfaceC1697150u9mLJI = C1697090u9g.LJI();
        if (this.z.LIZ(this.x, null) || interfaceC1697150u9mLJI == null || (strLJIIIZ = interfaceC1697150u9mLJI.LJIIIZ("previous_page")) == null || strLJIIIZ.length() == 0) {
            String str = this.y;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            C1697090u9g.LJIJJLI(str, "from_content_id");
            String str3 = this.y;
            if (str3 != null) {
                str2 = str3;
            }
            C1697090u9g.LJIJJLI(str2, "from_content_type");
        }
    }

    public final String LJJIIJ() {
        if (this.A.LIZ(this.l)) {
            if (CommonAdDataBaseUtils.LJJJJL(this.l) && !CommonAdDataBaseUtils.LJJJJLI(this.l)) {
                return "dou_plus";
            }
            return "effective_ad";
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LIZLLL() {
        String aid;
        AnchorInfo anchorInfo;
        String openUrl;
        Object objCreateFailure;
        String strLJIIIZ;
        InterfaceC1697150u9m interfaceC1697150u9mLJI = C1697090u9g.LJI();
        boolean z = false;
        if (this.z.LIZ(this.x, null) || interfaceC1697150u9mLJI == null || (strLJIIIZ = interfaceC1697150u9mLJI.LJIIIZ("previous_page")) == null || strLJIIIZ.length() == 0) {
            String str = this.y;
            Aweme aweme = this.l;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            C1697090u9g.LIZ(str, "from_content_id", aid);
            C1697090u9g.LIZ(this.y, "from_content_type", UGCMonitor.TYPE_VIDEO);
        }
        super.LIZLLL();
        this.C = System.currentTimeMillis();
        Aweme aweme2 = this.l;
        if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null && (openUrl = anchorInfo.getOpenUrl()) != null && openUrl.length() != 0 && VideoAnchorIntoPlayletInnerOptExperiment.LIZ()) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            final Ref.LongRef longRef = new Ref.LongRef();
            long j = 1;
            longRef.element = 1L;
            try {
                Uri uri = Uri.parse(openUrl);
                String host = uri.getHost();
                String path = uri.getPath();
                objectRef.element = uri.getQueryParameter("playlet_id");
                String queryParameter = uri.getQueryParameter("from_order");
                if (queryParameter != null) {
                    j = Long.parseLong(queryParameter);
                }
                longRef.element = j;
                if (TextUtils.equals(host, "playlet") && !TextUtils.equals(path, "/detail") && StringExtKt.isNotNullOrEmpty((String) objectRef.element)) {
                    z = true;
                }
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.fee32", "pre3ser2d", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            if (((Boolean) objCreateFailure).booleanValue()) {
                this.B.postDelayed(new Runnable() { // from class: X.0Ecm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IPlayletHelperService playletHelper = PlayletServiceProvider.INSTANCE.getPlayletHelper();
                        String str2 = objectRef.element;
                        playletHelper.LJIL(Boolean.FALSE, Long.valueOf(longRef.element), str2, null, null);
                    }
                }, ((C960300azJ) VideoAnchorIntoPlayletInnerOptSetting.LIZIZ.getValue()).LIZIZ() * 1000);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        AnchorInfo anchorInfo;
        IAppLogDepend iAppLogDepend;
        String aid;
        String authorUid;
        String id;
        String titleTag;
        String title;
        String str;
        Object obj;
        String aid2;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            String str2 = this.y;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.y);
            Aweme aweme2 = this.l;
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            Aweme aweme3 = this.l;
            if (aweme3 == null || (authorUid = aweme3.getAuthorUid()) == null) {
                authorUid = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            Aweme aweme4 = this.l;
            if (aweme4 == null || (anchorInfo4 = aweme4.getAnchorInfo()) == null || (id = anchorInfo4.getId()) == null) {
                id = "";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", id);
            eventMapBuilderNewBuilder.appendParam("anchor_type", "liveshow_ticket");
            Aweme aweme5 = this.l;
            if (aweme5 == null || (anchorInfo3 = aweme5.getAnchorInfo()) == null || (titleTag = anchorInfo3.getTitleTag()) == null) {
                titleTag = "";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_title_tag", titleTag);
            Aweme aweme6 = this.l;
            if (aweme6 == null || (anchorInfo2 = aweme6.getAnchorInfo()) == null || (title = anchorInfo2.getTitle()) == null) {
                title = "";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_title", title);
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.y);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_label");
            boolean zLJJIIJZLJL = LJJIIJZLJL(anchorInfo);
            String str4 = ProfileManager.VERSION;
            if (!zLJJIIJZLJL) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_creator_anchor", str);
            String strLJJIIJ = LJJIIJ();
            if (strLJJIIJ == null) {
                strLJJIIJ = "";
            }
            eventMapBuilderNewBuilder.appendParam("is_other_channel", strLJJIIJ);
            eventMapBuilderNewBuilder.appendParam("ticket_entrance", "video_anchor");
            eventMapBuilderNewBuilder.appendParam("buyticket_module_form", "video_anchor");
            eventMapBuilderNewBuilder.appendParam("paidcontent_type", "liveshow_ticket");
            Map mapLJJIII = LJJIII(anchorInfo);
            if (mapLJJIII == null || (obj = mapLJJIII.get("ticket_type")) == null) {
                obj = "";
            }
            eventMapBuilderNewBuilder.appendParam("ticket_type", obj);
            if (!LJJIIZ(anchorInfo)) {
                str4 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_pending_pkg", str4);
            Aweme aweme7 = this.l;
            if (aweme7 != null && (aid2 = aweme7.getAid()) != null) {
                str3 = aid2;
            }
            eventMapBuilderNewBuilder.appendParam("from_content_id", str3);
            eventMapBuilderNewBuilder.appendParam("from_content_type", UGCMonitor.TYPE_VIDEO);
            C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.D);
            iAppLogDepend.onEventV3Map("anchor_entrance_show", C1697090u9g.LJII(str2, "anchor_entrance_show", eventMapBuilderNewBuilder.builder(), null, null, Boolean.FALSE));
        }
    }

    public static Map LJJIII(AnchorInfo anchorInfo) {
        try {
            return (Map) GsonUtil.fromJson(anchorInfo.getLogExtra(), (Class) new HashMap().getClass());
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.an.fee32", "glex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return null;
        }
    }

    public static boolean LJJIIZ(AnchorInfo anchorInfo) {
        Double d;
        if (anchorInfo == null) {
            return false;
        }
        Map mapLJJIII = LJJIII(anchorInfo);
        Object obj = null;
        if (mapLJJIII != null) {
            obj = mapLJJIII.get("is_pending_pkg");
        }
        if (!(obj instanceof Double) || (d = (Double) obj) == null || ((int) d.doubleValue()) != 1) {
            return false;
        }
        return true;
    }

    public final boolean LJJIIJZLJL(AnchorInfo anchorInfo) {
        String string;
        Object obj;
        Map mapLJJIII = LJJIII(anchorInfo);
        String authorUid = null;
        if (mapLJJIII != null && (obj = mapLJJIII.get("owner_id")) != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            Aweme aweme = this.l;
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            }
            if (TextUtils.equals(authorUid, string)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final Uri LJJI(Uri uri) {
        boolean z;
        JSONObject jSONObjectString2JSONObject;
        String aid;
        String authorUid;
        try {
            String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "anchor_log_extra");
            if (queryParameterSafely != null && queryParameterSafely.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                jSONObjectString2JSONObject = new JSONObject();
            } else {
                AhaUtil.Companion.getClass();
                jSONObjectString2JSONObject = Json.INSTANCE.string2JSONObject(queryParameterSafely);
                if (jSONObjectString2JSONObject == null) {
                    jSONObjectString2JSONObject = new JSONObject();
                }
            }
            C280180Arl.LIZJ("from_content_type", UGCMonitor.TYPE_VIDEO, jSONObjectString2JSONObject);
            Aweme aweme = this.l;
            String str = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            C280180Arl.LIZJ("from_content_id", aid, jSONObjectString2JSONObject);
            Aweme aweme2 = this.l;
            if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
                str = authorUid;
            }
            C280180Arl.LIZJ("from_author_id", str, jSONObjectString2JSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectString2JSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return LJJIJ(uri, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.fee32", "aplex", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return uri;
        }
    }

    public final void LJJIIZI(String str) {
        if (this.C != 0) {
            HashMap map = new HashMap();
            map.put("bar_name", "video_anchor");
            map.put("bar_type", "playlet");
            if (str == null) {
                str = "";
            }
            map.put("series_id", str);
            map.put("duration", String.valueOf(System.currentTimeMillis() - this.C));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("bar_show_to_click_stay_time", map, "com.ss.android.ugc.aweme.base.ui.anchor.FeedPaidLiveAnchor", "com.ss.android.ugc.aweme.base.ui.anchor.FeedPaidLiveAnchor", "mobBarShowToClickDuration", "(Ljava/lang/String;)V", "0");
            this.C = 0L;
        }
    }

    public final void LJJIFFI(Uri.Builder builder) {
        String aid;
        String authorUid;
        AnchorInfo anchorInfo;
        String str;
        String authorUid2;
        Uri.Builder builderAppendQueryParameter = builder.appendQueryParameter("entrance_form", "video_anchor").appendQueryParameter("enter_from_merge", this.y).appendQueryParameter("from", this.y).appendQueryParameter("enter_method", "click_label").appendQueryParameter("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(this.l)).appendQueryParameter("ticket_entrance", "video_anchor").appendQueryParameter("buyticket_module_form", "video_anchor").appendQueryParameter("action_type", "click").appendQueryParameter("from_content_type", UGCMonitor.TYPE_VIDEO);
        Aweme aweme = this.l;
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("from_content_id", aid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("from_author_id", authorUid);
        Aweme aweme3 = this.l;
        if (aweme3 != null && (authorUid2 = aweme3.getAuthorUid()) != null) {
            str2 = authorUid2;
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("anchor_id", str2);
        Aweme aweme4 = this.l;
        if (aweme4 != null) {
            anchorInfo = aweme4.getAnchorInfo();
        } else {
            anchorInfo = null;
        }
        if (LJJIIZ(anchorInfo)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builderAppendQueryParameter4.appendQueryParameter("is_pending_pkg", str).appendQueryParameter("enter_method_for_performance", "video_anchor");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJI(java.lang.String r12) {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.l
            if (r0 == 0) goto Lab
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto Lab
            java.lang.Long r0 = r0.getCreativeId()
            if (r0 == 0) goto Lab
            r0.longValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.l
            java.lang.String r4 = "anchor_type"
            java.lang.String r3 = ""
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto Lb0
            java.lang.String r1 = r0.getLogExtra()
            if (r1 == 0) goto Lb0
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L34
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L34
            java.lang.String r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r0, r4)     // Catch: java.lang.Throwable -> L34
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L34
            goto L47
        L34:
            r6 = move-exception
            java.lang.String r5 = "c.s.a.u.aw.ba.ui.an.fee32"
            java.lang.String r2 = "senadm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m1866constructorimpl(r2)
        L47:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto Lae
            r2 = r3
        L4e:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.l
            if (r0 == 0) goto Lac
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r7 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
        L56:
            java.lang.String r5 = "anchor"
            r8 = 0
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            r6 = r12
            r10 = r8
            X.12Zc r5 = X.C19818012Zb.LIZIZ(r5, r6, r7, r8, r9, r10)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r11.y
            r5.LIZJ(r0, r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.l
            if (r0 == 0) goto L72
            java.lang.String r1 = r0.getAuthorUid()
            if (r1 != 0) goto L73
        L72:
            r1 = r3
        L73:
            java.lang.String r0 = "author_id"
            r5.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.l
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r0.getAnchorInfo()
            if (r0 == 0) goto L88
            java.lang.String r1 = r0.getId()
            if (r1 != 0) goto L89
        L88:
            r1 = r3
        L89:
            java.lang.String r0 = "anchor_id"
            r5.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r11.l
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.getGroupIdForMob()
            if (r0 == 0) goto L99
            r3 = r0
        L99:
            java.lang.String r0 = "group_id"
            r5.LIZJ(r3, r0)
            r5.LIZJ(r2, r4)
            java.lang.String r1 = "refer"
            java.lang.String r0 = "feed_anchor_ad"
            r5.LIZLLL(r0, r1)
            r5.LJIIIZ()
        Lab:
            return
        Lac:
            r7 = 0
            goto L56
        Lae:
            if (r2 != 0) goto L4e
        Lb0:
            r2 = r3
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.FeedPaidLiveAnchor.LJJIJIIJI(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        AwemeRawAd awemeRawAdLIZIZ;
        AnchorInfo anchorInfo;
        IAppLogDepend iAppLogDepend;
        String aid;
        String authorUid;
        String id;
        String titleTag;
        String title;
        String str;
        Object obj;
        String aid2;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            String str2 = this.y;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.y);
            Aweme aweme2 = this.l;
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            Aweme aweme3 = this.l;
            if (aweme3 == null || (authorUid = aweme3.getAuthorUid()) == null) {
                authorUid = "";
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            Aweme aweme4 = this.l;
            if (aweme4 == null || (anchorInfo4 = aweme4.getAnchorInfo()) == null || (id = anchorInfo4.getId()) == null) {
                id = "";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", id);
            eventMapBuilderNewBuilder.appendParam("anchor_type", "liveshow_ticket");
            Aweme aweme5 = this.l;
            if (aweme5 == null || (anchorInfo3 = aweme5.getAnchorInfo()) == null || (titleTag = anchorInfo3.getTitleTag()) == null) {
                titleTag = "";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_title_tag", titleTag);
            Aweme aweme6 = this.l;
            if (aweme6 == null || (anchorInfo2 = aweme6.getAnchorInfo()) == null || (title = anchorInfo2.getTitle()) == null) {
                title = "";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_title", title);
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.y);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_label");
            boolean zLJJIIJZLJL = LJJIIJZLJL(anchorInfo);
            String str4 = ProfileManager.VERSION;
            if (!zLJJIIJZLJL) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_creator_anchor", str);
            String strLJJIIJ = LJJIIJ();
            if (strLJJIIJ == null) {
                strLJJIIJ = "";
            }
            eventMapBuilderNewBuilder.appendParam("is_other_channel", strLJJIIJ);
            eventMapBuilderNewBuilder.appendParam("ticket_entrance", "video_anchor");
            eventMapBuilderNewBuilder.appendParam("buyticket_module_form", "video_anchor");
            eventMapBuilderNewBuilder.appendParam("paidcontent_type", "liveshow_ticket");
            Map mapLJJIII = LJJIII(anchorInfo);
            if (mapLJJIII == null || (obj = mapLJJIII.get("ticket_type")) == null) {
                obj = "";
            }
            eventMapBuilderNewBuilder.appendParam("ticket_type", obj);
            if (!LJJIIZ(anchorInfo)) {
                str4 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_pending_pkg", str4);
            C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.D);
            Aweme aweme7 = this.l;
            if (aweme7 != null && (aid2 = aweme7.getAid()) != null) {
                str3 = aid2;
            }
            eventMapBuilderNewBuilder.appendParam("from_content_id", str3);
            eventMapBuilderNewBuilder.appendParam("from_content_type", UGCMonitor.TYPE_VIDEO);
            iAppLogDepend.onEventV3Map("anchor_entrance_click", C1697090u9g.LJII(str2, "anchor_entrance_click", eventMapBuilderNewBuilder.builder(), null, null, Boolean.FALSE));
        }
        Aweme aweme8 = this.l;
        if (aweme8 != null && aweme8.isAd()) {
            LJJIJIIJI("anchor_ad_entrance_click");
            Aweme aweme9 = this.l;
            if (aweme9 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme9)) != null && awemeRawAdLIZIZ.getStock_type() == 1) {
                LJJIJIIJI("click");
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0152  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r20) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.anchor.FeedPaidLiveAnchor.onClick(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException {
        String openUrl;
        String strPut = null;
        if (aweme != null) {
            try {
                AnchorInfo anchorInfo = aweme.getAnchorInfo();
                if (anchorInfo != null && (openUrl = anchorInfo.getOpenUrl()) != null) {
                    Uri uri = Uri.parse(openUrl);
                    Intrinsics.checkNotNull(uri);
                    String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "anchor_add_entrance");
                    if (queryParameterSafely != null) {
                        this.D.put("anchor_add_entrance", queryParameterSafely);
                    }
                    String queryParameterSafely2 = SchemaUtilsKt.getQueryParameterSafely(uri, "star_id");
                    if (queryParameterSafely2 != null) {
                        this.D.put("star_id", queryParameterSafely2);
                    }
                    String queryParameterSafely3 = SchemaUtilsKt.getQueryParameterSafely(uri, "star_task_id");
                    if (queryParameterSafely3 != null) {
                        strPut = this.D.put("star_task_id", queryParameterSafely3);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.fee32", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(strPut);
        super.LJIILLIIL(jSONObject, aweme);
    }

    public final Uri LJJIJ(Uri uri, String str) {
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str2 : queryParameterNames) {
            if (!Intrinsics.areEqual(str2, "anchor_log_extra")) {
                builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
            }
        }
        builderClearQuery.appendQueryParameter("anchor_log_extra", str);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public final String LJJII(Uri uri, String str) {
        Object objCreateFailure;
        Object obj = null;
        if (!VideoAnchorIntoPlayletInnerOptExperiment.LIZ()) {
            return null;
        }
        String strLJII = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJII(str);
        if (!StringExtKt.isNotNullOrEmpty(strLJII)) {
            return null;
        }
        try {
            String queryParameter = uri.getQueryParameter("group_id");
            objCreateFailure = "";
            if (queryParameter == null) {
                queryParameter = "";
            }
            String queryParameter2 = uri.getQueryParameter("aid");
            if (queryParameter2 != null) {
                queryParameter = queryParameter2;
            }
            if (StringExtKt.isNotNullOrEmpty(queryParameter) && !TextUtils.equals(queryParameter, strLJII)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("replace, originAwemeId: ");
                sb.append(queryParameter);
                sb.append(", newAwemeId: ");
                sb.append(strLJII);
                ALog.i("FeedPaidLiveAnchor", StringBuilderCache.release(sb));
            }
            String string = uri.buildUpon().appendQueryParameter("aid", strLJII).build().toString();
            String str2 = this.y;
            if (str2 == null) {
                str2 = "";
            }
            String strLJIL = C1697090u9g.LJIL(null, string, str2, "video_anchor", null, null);
            if (strLJIL != null) {
                objCreateFailure = strLJIL;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.fee32", "bunesc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPaidLiveAnchor(Activity activity, ViewGroup parent, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
        this.z = new C1700320uEt(true);
        this.A = LiveAdSupportService.LJIJ();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedPaidLiveAnchor_<init>_mHandler");
        this.B = transmitHandler;
        this.D = new HashMap<>();
    }
}
