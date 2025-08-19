package com.ss.android.ugc.aweme.feed.ui.masklayer2.action;

import X.C1027220cjF;
import X.C1082860eAz;
import X.C1D8Q;
import X.C2255111D8g;
import X.InterfaceC1083590eCA;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LruCache;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.ILiveLongPressPanelService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.IMShareVideoSuccessMobFixExp;
import com.ss.android.ugc.aweme.im.service.experiment.ImTakeSameStyleAddBtnSetting;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.aweme.poi.service.IPoiLiveService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS84S0210000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class IMShareAction extends OptionAction {

    /* renamed from: t, reason: collision with root package name */
    public static final LruCache<String, String> f10110t = new LruCache<>(5);
    public final ActionsManager h;
    public final IMContact i;
    public final boolean j;
    public final SharePackage k;
    public final Function1<Boolean, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10111m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final String q;
    public InterfaceC1083590eCA r;
    public Function1<? super Map<String, String>, Unit> s;

    public IMShareAction() {
        throw null;
    }

    public final boolean LJI() {
        Aweme aweme;
        ILiveLongPressPanelService iLiveLongPressPanelService;
        if ((!((Boolean) this.h.v.getValue()).booleanValue() || (iLiveLongPressPanelService = (ILiveLongPressPanelService) ServiceManager.getService(ILiveLongPressPanelService.class)) == null || !iLiveLongPressPanelService.isNewLiveLongPressPanelEnable()) && (aweme = this.b) != null && aweme.isLive() && this.n) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        if (!TextUtils.equals(this.h.n.getItemType(), "pic") && !TextUtils.equals(this.h.n.getItemType(), "story_video")) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v58, types: [T, kotlin.Unit] */
    public final void LJIIIZ() {
        String ownerUserIdString;
        Long lValueOf;
        String requestId;
        boolean z;
        String str;
        String conversationId;
        Room roomLIZ;
        Room roomLIZ2;
        String uid;
        Aweme aweme;
        Room roomLIZ3;
        Room roomLIZ4;
        HashMap map = new HashMap();
        map.put("enter_from_merge", this.h.c);
        map.put("enter_method", "live_cell");
        map.put("action_type", "click");
        map.put("share_platform", "chat_merge");
        Aweme aweme2 = this.h.b;
        Long lValueOf2 = null;
        if (aweme2 != null && (roomLIZ4 = AwemeUtilsKt.LIZ(aweme2)) != null) {
            ownerUserIdString = roomLIZ4.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        map.put("anchor_id", ownerUserIdString);
        Aweme aweme3 = this.h.b;
        if (aweme3 != null && (roomLIZ3 = AwemeUtilsKt.LIZ(aweme3)) != null) {
            lValueOf = Long.valueOf(roomLIZ3.getId());
        } else {
            lValueOf = null;
        }
        map.put("room_id", String.valueOf(lValueOf));
        Aweme aweme4 = this.h.b;
        if (aweme4 != null) {
            requestId = aweme4.getRequestId();
        } else {
            requestId = null;
        }
        map.put("request_id", requestId);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        map.put("event_page", "live");
        ActionsManager actionsManager = this.h;
        if (actionsManager != null && (aweme = actionsManager.b) != null && aweme.isAd()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_ad", str);
        IMContact iMContact = this.i;
        if (iMContact instanceof IMUser) {
            IMUser iMUser = (IMUser) iMContact;
            if (iMUser != null) {
                uid = iMUser.getUid();
            } else {
                uid = null;
            }
            map.put("to_user_id", String.valueOf(uid));
        } else if (iMContact instanceof IMConversation) {
            IMConversation iMConversation = (IMConversation) iMContact;
            if (iMConversation != null) {
                conversationId = iMConversation.getConversationId();
            } else {
                conversationId = null;
            }
            map.put("conversation_id", String.valueOf(conversationId));
        }
        Aweme aweme5 = this.h.b;
        if (aweme5 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme5)) != null && roomLIZ.lifeGrouponInfo != null) {
            IPoiLiveService iPoiLiveServiceLJIL = PoiLiveServiceDelegate.LJIL();
            Aweme aweme6 = this.h.b;
            if (aweme6 != null && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme6)) != null) {
                lValueOf2 = Long.valueOf(roomLIZ2.getId());
            }
            String strValueOf = String.valueOf(lValueOf2);
            String str2 = this.h.c;
            if (iPoiLiveServiceLJIL != null) {
                iPoiLiveServiceLJIL.LJIIL(strValueOf, str2, map);
            }
        }
        try {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(this.h.u);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            for (Map.Entry<String, Object> entry : btmSDK.createReportParams("c0.d0", pageFinderVia).entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    map.put(key, value.toString());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.mas1.act1.IMShareAction", "llivsh", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_share", map, "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction", "logLiveShare", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (LJII() && !IMProxy.get().getShareService().LJLIL(this.h.n, this.i)) {
            return;
        }
        C2255111D8g.LIZIZ.LJI(new C1D8Q(this.b, CollectionsKt__CollectionsKt.mutableListOf(this.i), new ALambdaS84S0210000_24(this, PrivacyPermissionService.LIZIZ.LIZ(this.b), v, 1)));
    }

    public final String LJ(String str) {
        List<TextExtraStruct> textExtra;
        String strReplace$default = str;
        Aweme aweme = this.b;
        if (aweme != null && (textExtra = aweme.getTextExtra()) != null) {
            Iterator<T> it = textExtra.iterator();
            while (it.hasNext()) {
                String hashTagName = ((TextExtraStruct) it.next()).getHashTagName();
                if (hashTagName != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('#');
                    sb.append(hashTagName);
                    sb.append(' ');
                    if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('#');
                        sb2.append(hashTagName);
                        sb2.append(' ');
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, StringBuilderCache.release(sb2), "", false, 4, (Object) null);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append('#');
                        sb3.append(hashTagName);
                        if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) StringBuilderCache.release(sb3), false, 2, (Object) null)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append('#');
                            sb4.append(hashTagName);
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, StringBuilderCache.release(sb4), "", false, 4, (Object) null);
                        }
                    }
                }
            }
        }
        return strReplace$default;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(final View v) {
        final String str;
        String str2;
        String str3;
        String aid;
        String desc;
        String strRelease;
        Intrinsics.checkNotNullParameter(v, "v");
        if (Intrinsics.areEqual(this.h.n.getItemType(), "aweme")) {
            RelationService.INSTANCE.feedService().LJIIL(this.h.n.getExtras().getString("aid"), "share");
        }
        this.h.n.getExtras().putInt("key_message_source", 0);
        this.h.n.getExtras().putString("process_id", UUID.randomUUID().toString());
        final String string = this.h.n.getExtras().getString("enter_from");
        if (string == null) {
            string = this.c;
        }
        if (this.d.length() == 0) {
            str = "long_press";
        } else {
            str = this.d;
        }
        String str4 = "";
        if (TextUtils.equals(this.q, "text")) {
            this.h.n.getExtras().putString("rec_share_content_type", "text");
            LruCache<String, String> lruCache = f10110t;
            Aweme aweme = this.b;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            String str5 = lruCache.get(aid);
            if (str5 != null) {
                Aweme aweme2 = this.b;
                if (aweme2 == null || (desc = aweme2.getDesc()) == null) {
                    desc = "";
                }
                String strLJ = LJ(desc);
                if (TextUtils.isEmpty(strLJ)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("分享给你: ");
                    sb.append(str5);
                    sb.append(" 点击链接看看吧！");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("分享给你: ");
                    sb2.append(strLJ);
                    sb2.append(' ');
                    sb2.append(str5);
                    sb2.append(" 点击链接看看吧！");
                    strRelease = StringBuilderCache.release(sb2);
                }
                this.h.n.getExtras().putString("rec_share_content", strRelease);
            }
        }
        if (!IMShareVideoSuccessMobFixExp.LIZ()) {
            this.h.n.getExtras().putBoolean("ignore_pipe_line_video_success_report", true);
        } else {
            this.h.n.getExtras().remove("ignore_pipe_line_video_success_report");
        }
        if (ImTakeSameStyleAddBtnSetting.LIZ()) {
            Bundle extras = this.h.n.getExtras();
            Aweme aweme3 = this.b;
            if (aweme3 == null || (str2 = (String) aweme3.getOtherParam("sticker_id")) == null) {
                str2 = "";
            }
            extras.putString("sticker_id", str2);
            Bundle extras2 = this.h.n.getExtras();
            Aweme aweme4 = this.b;
            if (aweme4 != null && (str3 = (String) aweme4.getOtherParam("effect_ugc_id")) != null) {
                str4 = str3;
            }
            extras2.putString("effect_ugc_id", str4);
        }
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(this.h.n.getExtras().getString("ecom_share_track_params"), this.h.n.getItemType(), "chat_merge", "chat_merge", string, CollectionsKt__CollectionsJVMKt.listOf(this.i));
        IMProxy.get().getShareService().LJJIJ(v.getContext(), this.i, this.h.n, new Callback() { // from class: X.0eCD
            /* JADX WARN: Removed duplicated region for block: B:126:0x0300  */
            /* JADX WARN: Removed duplicated region for block: B:132:0x032c  */
            /* JADX WARN: Removed duplicated region for block: B:149:0x0381  */
            /* JADX WARN: Removed duplicated region for block: B:151:0x0388  */
            /* JADX WARN: Removed duplicated region for block: B:154:0x03a4  */
            /* JADX WARN: Removed duplicated region for block: B:162:0x03df  */
            /* JADX WARN: Removed duplicated region for block: B:172:0x042b  */
            /* JADX WARN: Removed duplicated region for block: B:175:0x0436  */
            /* JADX WARN: Removed duplicated region for block: B:197:0x0485  */
            /* JADX WARN: Removed duplicated region for block: B:205:0x04aa  */
            /* JADX WARN: Removed duplicated region for block: B:208:0x04d2  */
            /* JADX WARN: Removed duplicated region for block: B:211:0x04dd  */
            /* JADX WARN: Removed duplicated region for block: B:219:0x0546  */
            /* JADX WARN: Removed duplicated region for block: B:232:0x05a7  */
            /* JADX WARN: Removed duplicated region for block: B:235:0x05c2  */
            /* JADX WARN: Removed duplicated region for block: B:238:0x05db  */
            /* JADX WARN: Removed duplicated region for block: B:246:0x0689  */
            /* JADX WARN: Removed duplicated region for block: B:253:0x06df  */
            /* JADX WARN: Removed duplicated region for block: B:256:0x06eb  */
            /* JADX WARN: Removed duplicated region for block: B:262:0x0757  */
            /* JADX WARN: Removed duplicated region for block: B:287:0x081d  */
            /* JADX WARN: Removed duplicated region for block: B:307:0x089f  */
            /* JADX WARN: Removed duplicated region for block: B:309:0x08bd  */
            /* JADX WARN: Removed duplicated region for block: B:318:0x0914  */
            /* JADX WARN: Removed duplicated region for block: B:319:0x0918  */
            /* JADX WARN: Removed duplicated region for block: B:321:0x091e  */
            /* JADX WARN: Removed duplicated region for block: B:322:0x0921  */
            /* JADX WARN: Removed duplicated region for block: B:323:0x0925  */
            /* JADX WARN: Removed duplicated region for block: B:339:? A[RETURN, SYNTHETIC] */
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run(java.lang.Object r33) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 2384
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1083620eCD.run(java.lang.Object):void");
            }
        });
    }

    public final C1082860eAz LJFF(View view, String str, String str2) {
        String str3;
        C1082860eAz c1082860eAz = new C1082860eAz();
        c1082860eAz.LIZ = this.b;
        c1082860eAz.LIZIZ = this.i;
        c1082860eAz.LIZJ = str;
        boolean z = this.j;
        if (z) {
            str2 = "icon";
        }
        c1082860eAz.LIZLLL = str2;
        if (z) {
            str3 = "chat_head";
        } else {
            str3 = "";
        }
        c1082860eAz.LJ = str3;
        ActionsManager actionsManager = this.h;
        c1082860eAz.LJFF = actionsManager.g;
        c1082860eAz.LJI = actionsManager.h;
        c1082860eAz.LJII = actionsManager.n.getExtras().getString("request_id");
        c1082860eAz.LJIIIIZZ = Integer.valueOf(FeedPinchService.INSTANCE.isFromPinchStableView(view.getContext(), str, this.b));
        c1082860eAz.LJIIIZ = this.h.n.getExtras().getString("click_btn");
        return c1082860eAz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareAction(ActionsManager actionsManager, IMContact contact, boolean z, SharePackage sharePackage, Function1 function1, int i) {
        super(actionsManager);
        z = (i & 4) != 0 ? false : z;
        sharePackage = (i & 8) != 0 ? null : sharePackage;
        function1 = (i & 16) != 0 ? null : function1;
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        Intrinsics.checkNotNullParameter(contact, "contact");
        this.h = actionsManager;
        this.i = contact;
        this.j = z;
        this.k = sharePackage;
        this.l = function1;
        this.o = true;
        this.q = "aweme";
    }
}
