package com.ss.android.ugc.aweme.sticker.common.canvas;

import X.AbstractC1666920tN1;
import X.C0L9F;
import X.C0LIE;
import X.C0LIK;
import X.C0XNL;
import X.C1093580eSH;
import X.C1665280tKN;
import X.C1675660tb7;
import X.InterfaceC1666970tN6;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class CanvasInteractStickerView extends AbstractC1666920tN1 {
    public String n;
    public boolean o;
    public C0LIK p;
    public final Lazy q;

    public final C0LIK getShareDailyInfo() {
        return this.p;
    }

    public final String getTitle() {
        return this.n;
    }

    @Override // X.AbstractC1666920tN1
    public final void LJ() {
        C0LIK c0lik = this.p;
        if (c0lik != null) {
            c0lik.LIZIZ();
        }
    }

    private final C1675660tb7 getOnExitDetailFeedListener() {
        return (C1675660tb7) this.q.getValue();
    }

    @Override // X.AbstractC1666920tN1
    public final void LIZLLL() {
        LJIIJ("share_to_story_show_jump_bubble");
        LJIIIZ("livesdk_live_show");
    }

    @Override // X.AbstractC1666920tN1
    public final void LIZJ() {
        C0LIK c0lik = this.p;
        if (c0lik != null) {
            c0lik.LIZ();
        }
        LJIIIZ("livesdk_share_to_diary_click");
        LJIIJ("share_to_story_click_jump_bubble");
    }

    @Override // X.AbstractC1666920tN1
    public String getBubbleTitle() {
        String str;
        String str2;
        VideoShareInfoStruct videoShareInfoStruct;
        InteractStickerStruct data = getData();
        if (data != null && (videoShareInfoStruct = data.postShareInfo) != null) {
            str = videoShareInfoStruct.extra;
        } else {
            str = null;
        }
        String strLJIIJJI = LJIIJJI(str);
        if (this.o) {
            C0LIK c0lik = this.p;
            if (c0lik == null || (str2 = c0lik.LIZJ) == null) {
                return "";
            }
            return str2;
        }
        if (!TextUtils.isEmpty(strLJIIJJI)) {
            return strLJIIJJI;
        }
        return this.n;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getJumpToAid() {
        /*
            r6 = this;
            java.lang.String r5 = "1"
            r4 = 0
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r6.getData()     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L31
            com.ss.ugc.aweme.VideoShareInfoStruct r0 = r0.postShareInfo     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L31
            java.lang.String r0 = r0.extra     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L31
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L63
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L63
            java.lang.String r0 = "jumpUrl"
            java.lang.String r3 = r1.optString(r0)     // Catch: java.lang.Throwable -> L63
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r6.getData()     // Catch: java.lang.Throwable -> L63
            r2 = 0
            if (r0 == 0) goto L2d
            int r1 = r0.getType()     // Catch: java.lang.Throwable -> L63
            r0 = 23
            if (r1 != r0) goto L2d
            r0 = 1
            goto L2e
        L2d:
            r0 = 0
        L2e:
            if (r0 == 0) goto L31
            goto L33
        L31:
            r1 = r4
            goto L5d
        L33:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Throwable -> L63
            java.lang.String r1 = "detail"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r1, r2, r0, r4)     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r6.getData()     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L61
            com.ss.ugc.aweme.VideoShareInfoStruct r0 = r0.postShareInfo     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L61
            java.lang.String r0 = r0.shareFromType     // Catch: java.lang.Throwable -> L63
        L4b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L31
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r6.getData()     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L31
            com.ss.ugc.aweme.VideoShareInfoStruct r0 = r0.postShareInfo     // Catch: java.lang.Throwable -> L63
            if (r0 == 0) goto L31
            java.lang.String r1 = r0.shareFromKey     // Catch: java.lang.Throwable -> L63
        L5d:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L63
            goto L74
        L61:
            r0 = r4
            goto L4b
        L63:
            r3 = move-exception
            java.lang.String r2 = "gjutaid"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "c.s.a.u.aw.st.com.can1.can2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r5)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r1)
        L74:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L7b
            r1 = r4
        L7b:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L8c
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r6.getData()
            if (r0 == 0) goto L8b
            com.ss.ugc.aweme.VideoShareInfoStruct r0 = r0.videoShareInfo
            if (r0 == 0) goto L8b
            java.lang.String r4 = r0.awemeId
        L8b:
            return r4
        L8c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.common.canvas.CanvasInteractStickerView.getJumpToAid():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x021b A[Catch: Exception -> 0x0230, TRY_LEAVE, TryCatch #0 {Exception -> 0x0230, blocks: (B:66:0x013c, B:68:0x015c, B:69:0x015e, B:74:0x0169, B:103:0x01f3, B:105:0x01fb, B:107:0x01ff, B:110:0x0205, B:112:0x021b, B:102:0x01ee, B:83:0x017f, B:85:0x018d, B:87:0x0191, B:90:0x0197, B:92:0x01ab, B:93:0x01af, B:95:0x01b5, B:97:0x01c5, B:98:0x01cd, B:100:0x01d3), top: B:233:0x00a3, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017f A[Catch: Exception -> 0x0230, TRY_ENTER, TryCatch #0 {Exception -> 0x0230, blocks: (B:66:0x013c, B:68:0x015c, B:69:0x015e, B:74:0x0169, B:103:0x01f3, B:105:0x01fb, B:107:0x01ff, B:110:0x0205, B:112:0x021b, B:102:0x01ee, B:83:0x017f, B:85:0x018d, B:87:0x0191, B:90:0x0197, B:92:0x01ab, B:93:0x01af, B:95:0x01b5, B:97:0x01c5, B:98:0x01cd, B:100:0x01d3), top: B:233:0x00a3, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c5 A[Catch: Exception -> 0x01ed, TryCatch #2 {Exception -> 0x01ed, blocks: (B:95:0x01b5, B:97:0x01c5, B:98:0x01cd, B:100:0x01d3), top: B:237:0x01b5, outer: #0 }] */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.bytedance.router.SmartRoute] */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter] */
    /* JADX WARN: Type inference failed for: r2v9, types: [com.bytedance.router.SmartRoute] */
    @Override // X.AbstractC1666920tN1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.common.canvas.CanvasInteractStickerView.LIZIZ():void");
    }

    public final void setShareDailyInfo(C0LIK c0lik) {
        this.p = c0lik;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.n = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasInteractStickerView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = "";
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1000));
    }

    public final String LJIIJJI(String str) {
        try {
            String strOptString = new JSONObject(str).optString("jumpTitle");
            Intrinsics.checkNotNull(strOptString);
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.can1.can2", "pabubtitfj", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @Override // X.AbstractC1666920tN1, X.InterfaceC1665500tKj
    public final void X9(boolean z) {
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        if (c1093580eSH.LIZLLL().isContinuePlayEnable(getAweme(), null) && !z) {
            c1093580eSH.LIZLLL().removePlayRecord(getAweme());
        }
    }

    @Override // X.AbstractC1666920tN1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.can1.can2", "com_ss_android_ugc_aweme_sticker_common_canvas_CanvasInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC1666920tN1
    public final void LJFF(MotionEvent motionEvent) {
        String str;
        VideoShareInfoStruct videoShareInfoStruct;
        String str2;
        VideoShareInfoStruct videoShareInfoStruct2;
        if (motionEvent == null) {
            return;
        }
        InteractStickerStruct data = getData();
        String str3 = null;
        if (data != null && (videoShareInfoStruct2 = data.postShareInfo) != null) {
            str = videoShareInfoStruct2.extra;
        } else {
            str = null;
        }
        String strLJIIJJI = LJIIJJI(str);
        if (this.o) {
            C0LIK c0lik = this.p;
            if (c0lik != null) {
                if (c0lik.LIZ) {
                    str2 = c0lik.LIZJ;
                } else {
                    return;
                }
            } else {
                str2 = null;
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
        }
        if (!this.o) {
            InteractStickerStruct data2 = getData();
            if (data2 != null && (videoShareInfoStruct = data2.videoShareInfo) != null) {
                str3 = videoShareInfoStruct.authorName;
            }
            if (TextUtils.isEmpty(str3) && TextUtils.isEmpty(strLJIIJJI)) {
                return;
            }
        }
        super.LJFF(motionEvent);
    }

    public final void LJIIJ(String str) {
        String aid;
        String authorUid;
        String str2;
        String str3;
        Map<? extends String, ? extends String> mapLIZ;
        C1665280tKN c1665280tKN;
        String str4;
        VideoShareInfoStruct videoShareInfoStruct;
        VideoShareInfoStruct videoShareInfoStruct2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = getAweme();
        String str5 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = getAweme();
        Integer num = null;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        InteractStickerStruct data = getData();
        if (data == null || (videoShareInfoStruct2 = data.postShareInfo) == null || (str2 = videoShareInfoStruct2.shareFromKey) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("share_from_key", str2);
        InteractStickerStruct data2 = getData();
        if (data2 == null || (videoShareInfoStruct = data2.postShareInfo) == null || (str3 = videoShareInfoStruct.shareFromType) == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("share_from_type", str3);
        InteractStickerParams interactStickerParams = getInteractStickerParams();
        if (interactStickerParams != null && (c1665280tKN = interactStickerParams.LJIJI) != null && (str4 = c1665280tKN.LIZ) != null) {
            str5 = str4;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str5);
        InteractStickerStruct data3 = getData();
        if (data3 != null) {
            mapLIZ = C0L9F.LIZ(data3);
        } else {
            mapLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam(mapLIZ);
        Aweme aweme3 = getAweme();
        if (aweme3 != null) {
            num = aweme3.categoryDa;
        }
        eventMapBuilderNewBuilder.appendParam("category_da", num);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.canvas.CanvasInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.canvas.CanvasInteractStickerView", "mobShareBubbleEvent", "(Ljava/lang/String;)V", "0");
    }

    public final void LJIIIZ(String str) {
        String str2;
        String aid;
        String str3;
        C1665280tKN c1665280tKN;
        VideoShareInfoStruct videoShareInfoStruct;
        try {
            InteractStickerStruct data = getData();
            String authorUid = null;
            if (data != null && (videoShareInfoStruct = data.postShareInfo) != null) {
                str2 = videoShareInfoStruct.extra;
            } else {
                str2 = null;
            }
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString = jSONObject.optString("roomId");
            if (strOptString == null) {
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Aweme aweme = getAweme();
            String str4 = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            Aweme aweme2 = getAweme();
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            eventMapBuilderNewBuilder.appendParam("share_room_id", strOptString);
            String strOptString2 = jSONObject.optString("authorUid");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("share_anchor_id", strOptString2);
            InteractStickerParams interactStickerParams = getInteractStickerParams();
            if (interactStickerParams == null || (c1665280tKN = interactStickerParams.LJIJI) == null || (str3 = c1665280tKN.LIZ) == null) {
                str3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
            eventMapBuilderNewBuilder.appendParam("share_type", "live");
            String strOptString3 = jSONObject.optString("enterMethod");
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", strOptString3);
            String strOptString4 = jSONObject.optString("enterFromMerge");
            if (strOptString4 != null) {
                str4 = strOptString4;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str4);
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
            if (!(!mapCreateReportParams.isEmpty())) {
                PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
            }
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                if (entry.getValue() != null) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sticker.common.canvas.CanvasInteractStickerView", "com.ss.android.ugc.aweme.sticker.common.canvas.CanvasInteractStickerView", "mobLiveBubbleEvent", "(Ljava/lang/String;)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.can1.can2", "mlivbube", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC1666920tN1
    public final void LJIIIIZZ(float f, float f2) {
        super.LJIIIIZZ(f, f2);
        C1093580eSH.LIZIZ.LIZLLL().tryPreloadIfNotCached(getJumpToAid());
    }

    @Override // X.AbstractC1666920tN1, X.InterfaceC1665500tKj
    public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
        String strRelease;
        String strOptString;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.W9(data, interactStickerParams, interactSceneType, aweme, callback);
        setAweme(aweme);
        String str2 = null;
        if (data.videoShareInfo != null) {
            StringBuilder sb = StringBuilderCache.get();
            VideoShareInfoStruct videoShareInfoStruct = data.videoShareInfo;
            if (videoShareInfoStruct != null) {
                str = videoShareInfoStruct.authorName;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append(" 的作品");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "作者不详";
        }
        this.n = strRelease;
        VideoShareInfoStruct videoShareInfoStruct2 = data.postShareInfo;
        if (videoShareInfoStruct2 != null && videoShareInfoStruct2.extra != null) {
            if (videoShareInfoStruct2 != null) {
                str2 = videoShareInfoStruct2.extra;
            }
            try {
                strOptString = new JSONObject(str2).optString("share_from_open");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.com.can1.can2", "pashf", "java/lang/Exception", ProfileManager.VERSION);
                strOptString = "";
            }
            boolean zEquals = TextUtils.equals(strOptString, "open_platform");
            this.o = zEquals;
            if (zEquals) {
                OpenPlatformServiceImpl.LJJIII().LJIILIIL(data.postShareInfo, new C0LIE() { // from class: X.0tb5
                    @Override // X.C0LIE
                    public final void LIZ(C0LIK shareDailyInfo) {
                        Intrinsics.checkNotNullParameter(shareDailyInfo, "shareDailyInfo");
                        this.LIZ.setShareDailyInfo(shareDailyInfo);
                    }
                });
            }
        }
    }
}
