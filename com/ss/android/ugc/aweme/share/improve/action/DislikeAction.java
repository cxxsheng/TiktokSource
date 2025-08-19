package com.ss.android.ugc.aweme.share.improve.action;

import X.C03CW;
import X.C0M60;
import X.C0YR2;
import X.C1022300cbJ;
import X.C1083510eC2;
import X.C1091320eOd;
import X.C1301740js1;
import X.C1363470lTa;
import X.C14BS;
import X.C1697090u9g;
import X.C16EO;
import X.C1837340xnt;
import X.C21588319Ty;
import X.C21612319bK;
import X.C2253641D2p;
import X.InterfaceC1067450dm8;
import X.InterfaceC21612419bL;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdHintPersonalRecommendService;
import com.ss.android.ugc.aweme.ad.feed.feedback.IAdHintPersonalRecommendService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.event.DislikeEventV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.improve.action.DislikeAction;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class DislikeAction implements SheetAction, InterfaceC21612419bL {
    public static final String h = ChannelKey.dislike.getValue();
    public final Aweme a;
    public final String b;
    public final String c;
    public final String d;
    public SharePackage e;
    public final int f;
    public final C21612319bK g;

    @Override // X.InterfaceC21612419bL
    public final void b4() {
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean badge() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean dismissForDisableAction() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final boolean enable() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int labelId() {
        return R.string.__res_0x7f116314;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String labelText() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int thinIconId() {
        return R.drawable.__res_0x7f0859d5;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final String key() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final int iconId() {
        SharePackage sharePackage = this.e;
        if (sharePackage != null && ShareFeedImpl.LJJI().LJIJJ(sharePackage)) {
            return R.drawable.__res_0x7f08335a;
        }
        if (C1083510eC2.LIZ) {
            return R.drawable.__res_0x7f0859c1;
        }
        if (C1363470lTa.LIZJ) {
            return R.drawable.__res_0x7f083359;
        }
        if (TiktokSkinHelper.isNightMode()) {
            return R.drawable.__res_0x7f08335a;
        }
        return R.drawable.__res_0x7f083358;
    }

    @Override // X.InterfaceC21612419bL
    public final void oa() {
        ALambdaS928S0100000_44 aLambdaS928S0100000_44 = new ALambdaS928S0100000_44(this, 191);
        IAdHintPersonalRecommendService iAdHintPersonalRecommendServiceLJ = AdHintPersonalRecommendService.LJ();
        if (iAdHintPersonalRecommendServiceLJ.LIZIZ(this.a)) {
            iAdHintPersonalRecommendServiceLJ.LIZLLL(this.a, aLambdaS928S0100000_44);
        } else {
            iAdHintPersonalRecommendServiceLJ.LIZ(AwemeRawAdExtensions.LIZIZ(this.a));
            aLambdaS928S0100000_44.invoke(null);
        }
    }

    public final int LIZ() {
        Bundle extras;
        if (C14BS.LIZIZ.LJII().LLLIILIL(AppMonitor.INSTANCE.getCurrentActivity())) {
            return R.string.__res_0x7f112543;
        }
        int i = C1022300cbJ.LIZ;
        if (C1022300cbJ.LIZIZ(this.a, this.b)) {
            int i2 = this.f;
            if (i2 == 0) {
                return R.string.__res_0x7f113166;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        return R.string.__res_0x7f113167;
                    }
                } else {
                    return R.string.__res_0x7f113168;
                }
            } else {
                return R.string.__res_0x7f113165;
            }
        }
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            SharePackage sharePackage = this.e;
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null && extras.getInt("button_type", 0) == 6) {
                return R.string.__res_0x7f111a54;
            }
            if (!Intrinsics.areEqual(this.b, "homepage_square")) {
                return R.string.__res_0x7f113166;
            }
            return R.string.__res_0x7f111a5f;
        }
        return R.string.__res_0x7f112548;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void setLabel(TextView textView) {
        C0M60.LIZ(this, textView);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onFirstVisibleToUser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void onIconViewAttachedToWindow(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x02da, code lost:
    
        if (X.C840490WrM.LIZJ() == com.ss.android.ugc.aweme.dislike.demension.PanelViewType.TYPE_V3) goto L103;
     */
    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void execute(android.content.Context r28, com.ss.android.ugc.aweme.sharer.ui.SharePackage r29) {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.improve.action.DislikeAction.execute(android.content.Context, com.ss.android.ugc.aweme.sharer.ui.SharePackage):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DislikeAction(Aweme aweme, String str, String str2, int i, int i2) {
        String str3;
        int i3 = i;
        String str4 = (i2 & 4) != 0 ? "click_share_button" : str2;
        if ((i2 & 16) != 0) {
            str3 = "";
        } else {
            str3 = null;
        }
        this((i2 & 64) != 0 ? 0 : i3, aweme, null, str, str4, str3);
    }

    public DislikeAction(int i, Aweme aweme, SharePackage sharePackage, String eventType, String enterMethod, String videoSource) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(videoSource, "videoSource");
        this.a = aweme;
        this.b = eventType;
        this.c = enterMethod;
        this.d = videoSource;
        this.e = sharePackage;
        this.f = i;
        this.g = new C21612319bK(eventType);
    }

    /* JADX WARN: Type inference failed for: r0v91, types: [T, kotlin.Unit] */
    public final void LIZJ(DislikeEventV2 dislikeEventV2, String str, final Context context, final SharePackage sharePackage, int i, String str2, String str3, String str4, int i2) {
        FeedLiveShareParams feedLiveShareParams;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        Object objCreateFailure;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Map<String, String> mapLIZIZ;
        String string;
        dislikeEventV2.LIZJ = this.b;
        dislikeEventV2.LJJJJIZL(this.a);
        dislikeEventV2.LJJIIJZLJL = C16EO.LIZIZ(this.a);
        dislikeEventV2.LJJJJZ = C16EO.LIZJ(this.a);
        dislikeEventV2.LJJJJZI = this.c;
        dislikeEventV2.LJJJLZIJ = C16EO.LJIIIIZZ(this.a);
        dislikeEventV2.LJJJLIIL = C16EO.LJJIJ(this.a);
        dislikeEventV2.LJJJZ = "detail";
        dislikeEventV2.LJJL = this.a.isForwardAweme() ? 1 : 0;
        dislikeEventV2.LJJLI = C16EO.LIZIZ(this.a.getForwardItem());
        dislikeEventV2.LJJLIIIIJ = C16EO.LIZJ(this.a.getForwardItem());
        dislikeEventV2.LJJLIIIJ = this.a.getAwemeType();
        dislikeEventV2.LJJJJI = str;
        dislikeEventV2.LJJLIIIJILLIZJL = FeedPinchService.INSTANCE.isFromPinchStableView(context, this.b, this.a);
        Serializable serializable = sharePackage.getExtras().getSerializable("feed_live_share_params");
        if (serializable instanceof FeedLiveShareParams) {
            feedLiveShareParams = (FeedLiveShareParams) serializable;
        } else {
            feedLiveShareParams = null;
        }
        dislikeEventV2.LJJJJJ = feedLiveShareParams;
        dislikeEventV2.LJJLJ = CommonAdDataBaseUtils.LJIIIZ(this.a);
        dislikeEventV2.LJFF("from_page", sharePackage.getExtras().getString("from_page"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i);
        dislikeEventV2.LIZLLL("is_meteormode", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(this.b, "landscape_mode") || Intrinsics.areEqual(str2, "type_landscape")) {
            dislikeEventV2.LIZLLL("video_source", this.d);
            dislikeEventV2.LIZLLL("is_landscape_status", ProfileManager.VERSION);
            String string2 = sharePackage.getExtras().getString("is_fitscreen");
            String str5 = "0";
            if (string2 == null) {
                string2 = "0";
            }
            String string3 = sharePackage.getExtras().getString("is_landscape_first");
            if (string3 != null) {
                str5 = string3;
            }
            dislikeEventV2.LIZLLL("is_fitscreen", string2);
            dislikeEventV2.LIZLLL("is_landscape_first", str5);
        }
        if (Intrinsics.areEqual(sharePackage.getExtras().get("previous_page"), "homepage_mediumvideo")) {
            Set<String> setKeySet = sharePackage.getExtras().keySet();
            List<String> listLJI = MLVideoCommonMobExtentionsKt.LJI();
            Intrinsics.checkNotNull(setKeySet);
            for (String str6 : setKeySet) {
                Object obj = sharePackage.getExtras().get(str6);
                if (listLJI.contains(str6)) {
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    dislikeEventV2.LIZLLL(str6, string);
                }
            }
            dislikeEventV2.LIZLLL("is_landscape_status", ProfileManager.VERSION);
            dislikeEventV2.LIZLLL("ancestor_enter_method", sharePackage.getExtras().getString("ancestor_enter_method"));
            dislikeEventV2.LIZLLL("is_related_video_page", sharePackage.getExtras().getString("is_related_video_page"));
            dislikeEventV2.LIZLLL("is_first_video", sharePackage.getExtras().getString("is_first_video"));
        }
        if (C1837340xnt.LIZIZ(sharePackage.getExtras(), "long_article_extra") != null && (!r0.isEmpty()) && (mapLIZIZ = C1837340xnt.LIZIZ(sharePackage.getExtras(), "long_article_extra")) != null) {
            for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                value.toString();
                dislikeEventV2.LIZLLL(key, value);
            }
        }
        if (Intrinsics.areEqual(sharePackage.getExtras().get("enter_from"), "related_video_page")) {
            dislikeEventV2.LIZLLL("log_pb", sharePackage.getExtras().getString("log_pb"));
            dislikeEventV2.LIZLLL("previous_page", sharePackage.getExtras().getString("previous_page"));
            dislikeEventV2.LIZLLL("entrance", sharePackage.getExtras().getString("entrance"));
        }
        if (Intrinsics.areEqual(this.b, "general_search") && Intrinsics.areEqual(this.c, "long_press")) {
            try {
                objCreateFailure = new JSONObject().put("search_id", str4).put("search_result_id", sharePackage.getExtras().getString("search_result_id", "")).put("search_keyword", sharePackage.getExtras().getString("search_keyword", ""));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.imp.act1.DislikeAction", "uploadDislikeMob", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject = (JSONObject) objCreateFailure;
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            dislikeEventV2.LIZLLL("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        String str7 = "dislike";
        if (Intrinsics.areEqual(this.b, "general_search") || Intrinsics.areEqual(this.b, "search_result")) {
            dislikeEventV2.LIZLLL("action_page", str3);
            dislikeEventV2.LIZLLL("search_id", str4);
            dislikeEventV2.appendExtraParams(C0YR2.LIZLLL(this.a, "dislike", this.b));
        }
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        dislikeEventV2.LIZLLL("is_friend_watching", c2253641D2p.LJJZ(this.a));
        dislikeEventV2.LIZLLL("friend_user_id", c2253641D2p.LJIIIZ(this.a, true));
        C21588319Ty.LIZIZ.LJFF(this.a, context, new DislikeAction$uploadDislikeMob$1$3(dislikeEventV2));
        dislikeEventV2.LJIJJ(new InterfaceC1067450dm8() { // from class: X.0eCg
            @Override // X.InterfaceC1067450dm8
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1067450dm8
            public final InterfaceC1067450dm8 parentTrackNode() {
                Context context2 = context;
                DislikeAction dislikeAction = this;
                return C1079320e5H.LIZIZ(context2, dislikeAction.b, dislikeAction.a.getAid());
            }

            @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
            public final void w9(C03B7 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                C1082900eB3.LIZ(sharePackage.getExtras()).w9(params);
            }
        }, new String[0]);
        C1091320eOd.LIZ.LIZ();
        if (i2 == 6) {
            str7 = "click_mute_author";
        }
        dislikeEventV2.LIZLLL("dislike_type", str7);
        dislikeEventV2.LIZLLL("is_from_graphic_detail", String.valueOf(sharePackage.getExtras().getInt("is_from_graphic_detail", 0)));
        String strLIZ = C1301740js1.LIZ(MobTracker.INSTANCE, this.b, this.a);
        if (strLIZ != null) {
            ((HashMap) dislikeEventV2.LJIILIIL).put("from_group_id", strLIZ);
        }
        Map<String, String> map = dislikeEventV2.LJIILIIL;
        Map mapLJII = MobTracker.LJII(this.a, this.b, false);
        if (mapLJII == null) {
            mapLJII = MapsKt__MapsKt.emptyMap();
        }
        ((HashMap) map).putAll(mapLJII);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        dislikeEventV2.LIZ(new C03CW(this.a));
        dislikeEventV2.LIZLLL("btm_id", sharePackage.getExtras().getString("btm_id"));
        Map<String, String> mapLJII2 = C1697090u9g.LJII(this.b, "dislike", MapsKt__MapsKt.emptyMap(), this.a, null, Boolean.FALSE);
        if (mapLJII2 != null) {
            for (Map.Entry<String, String> entry2 : mapLJII2.entrySet()) {
                dislikeEventV2.LIZLLL(entry2.getKey(), entry2.getValue());
            }
        }
        try {
            JSONObject videoTagsV2Json = this.a.getVideoTagsV2Json();
            if (videoTagsV2Json != null && (jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject("level3")) != null && (strOptString = jSONObjectOptJSONObject.optString("tag_id")) != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                dislikeEventV2.LIZLLL("music_tag_id", strOptString);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sha.imp.act1.DislikeAction", "uploadDislikeMob", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        dislikeEventV2.post();
    }
}
