package com.ss.android.ugc.aweme.feed.share;

import X.C1027510cji;
import X.C1028530clM;
import X.C1085550eFK;
import X.C1086910eHW;
import X.C1094220eTJ;
import X.C20662215mT;
import X.C20668315nS;
import X.InterfaceC1028570clQ;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS938S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class VideoShareLinkParams extends ShareLinkParams {
    public static final VideoShareLinkParams INSTANCE = new VideoShareLinkParams();

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    public final String LJIILJJIL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return null;
    }

    @Override // X.C1094460eTh
    public final boolean LIZIZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!(sharePackage instanceof AwemeSharePackage)) {
            return false;
        }
        return ((AwemeSharePackage) sharePackage).a.getAwemeControl().canShare();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    public final HashMap<String, String> LJIIL(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        HashMap<String, String> map = new HashMap<>();
        map.put("schema_type", String.valueOf(sharePackage.getExtras().getInt("schema_type", 1)));
        return map;
    }

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    public final HashMap<String, String> LJIIIZ(SharePackage sharePackage) {
        AwemeSharePackage awemeSharePackage;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        User author = null;
        if ((sharePackage instanceof AwemeSharePackage) && (awemeSharePackage = (AwemeSharePackage) sharePackage) != null && (aweme = awemeSharePackage.a) != null) {
            author = aweme.getAuthor();
        }
        return C20668315nS.LIZ(sharePackage, "video_link", author).toParamHashMap();
    }

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    public final String LJIIJ(SharePackage sharePackage) {
        AwemeSharePackage awemeSharePackage;
        Aweme aweme;
        String str;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if ((sharePackage instanceof AwemeSharePackage) && (awemeSharePackage = (AwemeSharePackage) sharePackage) != null && (aweme = awemeSharePackage.a) != null) {
            ShareInfo shareInfo = aweme.getShareInfo();
            if (shareInfo == null || (str = shareInfo.getbelong()) == null || str.length() == 0) {
                return super.LJIIJ(sharePackage);
            }
            return str;
        }
        return super.LJIIJ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    public final String LJIIJJI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String shareLinkDesc = ((AwemeSharePackage) sharePackage).a.getShareInfo().getShareLinkDesc();
        if (!TextUtils.isEmpty(shareLinkDesc)) {
            if (shareLinkDesc == null) {
                return "";
            }
            return shareLinkDesc;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sharePackage.getDescription());
        sb.append(" %s");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0139  */
    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIILIIL(com.ss.android.ugc.aweme.sharer.ui.SharePackage r9) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.share.VideoShareLinkParams.LJIILIIL(com.ss.android.ugc.aweme.sharer.ui.SharePackage):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.share.ShareLinkParams, X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        super.LJ(sharePackage, c20662215mT);
        Aweme awemeExtractAwemeFromSharePackage = ShareUtilImpl.LJJJLIIL().extractAwemeFromSharePackage(sharePackage);
        if (awemeExtractAwemeFromSharePackage != null) {
            IMProxy.get().getShareService().LJIIZILJ(awemeExtractAwemeFromSharePackage.getAid());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJIJ(SharePackage sharePackage, String str) {
        String str2;
        if (C1027510cji.LIZ(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<T> it = C1028530clM.LIZ.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1028570clQ) it.next()).LIZ(sharePackage, jSONObject);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Result.m1866constructorimpl(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                str2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.sha.vid108", "apexint7lifshext1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                str2 = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(str2)) {
                str = str2;
            }
            return str;
        }
        return str;
    }

    @Override // X.C1094460eTh
    public final void LJI(SharePackage sharePackage, C20662215mT c20662215mT) {
        String uid;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!(sharePackage instanceof AwemeSharePackage)) {
            return;
        }
        Aweme aweme = ((AwemeSharePackage) sharePackage).a;
        if (sharePackage.getExtras().getBoolean(ExtraKey.privateType.getValue(), false)) {
            return;
        }
        String str = "";
        String string = sharePackage.getExtras().getString(ExtraKey.enterFrom.getValue(), "");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        User author = aweme.getAuthor();
        if (author != null && (uid = author.getUid()) != null) {
            str = uid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_share_button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_ad_copy_link_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.VideoShareLinkParams", "com.ss.android.ugc.aweme.feed.share.VideoShareLinkParams", "onShowMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }

    @Override // X.C1094460eTh
    public final boolean LIZJ(Context context, SharePackage sharePackage, boolean z) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(sharePackage instanceof AwemeSharePackage)) {
            return true;
        }
        Aweme aweme = ((AwemeSharePackage) sharePackage).a;
        String str = "";
        String eventType = sharePackage.getExtras().getString(ExtraKey.enterFrom.getValue(), "");
        Intrinsics.checkNotNull(eventType);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (CommonAdDataBaseUtils.LJJIL(aweme)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dou_promote_layer_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.VideoShareLinkParams", "com.ss.android.ugc.aweme.feed.share.VideoShareLinkParams", "checkAdxStatus", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)Z", "0");
            if (z) {
                ToastOpt.LIZJ(R.string.__res_0x7f110288, new ALambdaS938S0100000_1(context, 11), context);
            }
            return true;
        }
        if (!aweme.getAwemeControl().canShare()) {
            return true;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            if (z) {
                ToastOpt.LIZJ(R.string.__res_0x7f118a82, AFLambdaS415S0000000_2.get$arr$(26), context);
            }
            return true;
        }
        if ((aweme.getAwemeType() == 13 && !C1085550eFK.LIZIZ(context, aweme, z)) || aweme.getShareInfo() == null) {
            return true;
        }
        C1094220eTJ.LIZ.getClass();
        if (!C1086910eHW.LIZJ(aweme)) {
            return false;
        }
        ShareExtService shareExtServiceExtService = ShareProxyService.extService();
        String aid = aweme.getAid();
        if (aid != null) {
            str = aid;
        }
        shareExtServiceExtService.LJJIIZI(context, str, z);
        return true;
    }
}
