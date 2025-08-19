package com.ss.android.ugc.aweme.material.service;

import X.C1006140cBF;
import X.C1324910kTO;
import X.C1324980kTV;
import X.C1324990kTW;
import X.C1325050kTc;
import X.C1325540kUP;
import X.C19816012Yh;
import X.C781090Udk;
import X.C897603Vz;
import Y.AFunctionS461S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableString;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.experiment.VideoCutActivityEntranceSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.material.IFamiliarVideoCutService;
import com.ss.android.ugc.aweme.material.VideoCutDetailApi;
import com.ss.android.ugc.aweme.material.VideoCutDetailUtils;
import com.ss.android.ugc.aweme.material.videocut.TemplateInfo;
import com.ss.android.ugc.aweme.material.videocut.VideoCutDataExtension;
import com.ss.android.ugc.aweme.material.videocut.VideoCutDetailFeedParamNew;
import com.ss.android.ugc.aweme.material.videocut.VideoCutDetailUIExtension;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FamiliarVideoCutServiceImpl implements IFamiliarVideoCutService {
    public static volatile FamiliarVideoCutServiceImpl LIZ;

    public static FamiliarVideoCutServiceImpl LJIJJLI() {
        if (LIZ == null) {
            synchronized (FamiliarVideoCutServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FamiliarVideoCutServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final void LIZIZ() {
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        VideoCutDetailUtils.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final boolean LIZJ() {
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        return VideoCutDetailUtils.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final String LJFF() {
        return C1324910kTO.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final boolean LJIJI() {
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        return VideoCutDetailUtils.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final boolean LJI() {
        return ABManager.getInstance().getBooleanValue(true, "enable_template_creator_activity_entrance", 31744, false);
    }

    public static IFamiliarVideoCutService LJIJJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarVideoCutService.class, false);
        if (serviceFromMap != null) {
            return (IFamiliarVideoCutService) serviceFromMap;
        }
        return LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final String LJ() {
        String iconUrl = ((VideoCutActivityEntranceSettings.Config) VideoCutActivityEntranceSettings.LIZIZ.getValue()).getIconUrl();
        if (iconUrl == null) {
            return "";
        }
        return iconUrl;
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final String LJIILLIIL() {
        String entranceUrl = ((VideoCutActivityEntranceSettings.Config) VideoCutActivityEntranceSettings.LIZIZ.getValue()).getEntranceUrl();
        if (entranceUrl == null) {
            return "";
        }
        return entranceUrl;
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final Observable<C19816012Yh> LJIIIZ() {
        VideoCutDetailApi.LIZ.getClass();
        Observable<C19816012Yh> map = C1325050kTc.LIZ("douyin_dl_lv2_tr").map(new AFunctionS461S0100000_28(AFLambdaS386S0000000_28.get$arr$(78), 6));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final void LJII(C1324990kTW request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        VideoCutDetailUtils.LJIJI(request);
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final void LJIIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1325540kUP.LIZJ(context);
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final void LJIIL(C1324980kTV request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        VideoCutDetailUtils.LJIILJJIL(request);
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final boolean LJIILJJIL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        return VideoCutDetailUtils.LJIIIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final void LJIJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        VideoCutDetailUtils.LJIJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final Observable<C781090Udk> LJIIJJI(long j) {
        C1325050kTc c1325050kTc = VideoCutDetailApi.LIZ;
        String json = GsonProtectorUtils.toJson(new Gson(), CollectionsKt__CollectionsJVMKt.listOf(new C897603Vz(j, 1)));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Observable<C781090Udk> map = C1325050kTc.LIZIZ(c1325050kTc, json, C1324910kTO.LIZIZ(), C1006140cBF.LIZJ(), IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).momentsService().getEffectSdkVersion()).map(new AFunctionS461S0100000_28(AFLambdaS377S0000000_19.get$arr$(399), 6));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final String LIZLLL(Integer num, String str, String str2) {
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        return VideoCutDetailUtils.LJII(num, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final void LJIILIIL(FragmentActivity activity, String downloadUrl, HashMap map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        C1325540kUP.LIZ(activity, downloadUrl, map);
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final void LJIIIIZZ(Activity activity, String str, String str2, Map map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Lazy lazy = VideoCutDetailUtils.LIZIZ;
        VideoCutDetailUtils.LJIILL(null, activity, str, str2, "record_inspire_card", null, map);
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final SpannableString LIZ(Context context, String plainText, String privilegeListName, String privilegeListURL, String privacyPolicyName, String privacyPolicyURL, String featureDescName, String featureDescUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(plainText, "plainText");
        Intrinsics.checkNotNullParameter(privilegeListName, "privilegeListName");
        Intrinsics.checkNotNullParameter(privilegeListURL, "privilegeListURL");
        Intrinsics.checkNotNullParameter(privacyPolicyName, "privacyPolicyName");
        Intrinsics.checkNotNullParameter(privacyPolicyURL, "privacyPolicyURL");
        Intrinsics.checkNotNullParameter(featureDescName, "featureDescName");
        Intrinsics.checkNotNullParameter(featureDescUrl, "featureDescUrl");
        return VideoCutDetailUtils.LJIILLIIL(context, plainText, privilegeListName, privilegeListURL, privacyPolicyName, privacyPolicyURL, featureDescName, featureDescUrl, null);
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final void LJIILL(String status, int i, int i2, long j, String authorId, String groupId, String str, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        VideoCutDetailUtils.LJIIL(status, i, i2, j, authorId, groupId, str, map, null, 256);
    }

    @Override // com.ss.android.ugc.aweme.material.IFamiliarVideoCutService
    public final void LJIIZILJ(Context context, long j, int i, String templateTitle, String templateCoverUrl, String templateAuthorId, String enterFrom, Aweme aweme) {
        String groupIdForMob;
        String authorUid;
        String authorUid2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(templateTitle, "templateTitle");
        Intrinsics.checkNotNullParameter(templateCoverUrl, "templateCoverUrl");
        Intrinsics.checkNotNullParameter(templateAuthorId, "templateAuthorId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        VideoCutDetailFeedParamNew videoCutDetailFeedParamNew = new VideoCutDetailFeedParamNew();
        videoCutDetailFeedParamNew.setTemplateId(j);
        videoCutDetailFeedParamNew.setChannelName("jianying_douyin_bar_android");
        String str = "";
        if (aweme == null || (groupIdForMob = aweme.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        videoCutDetailFeedParamNew.setItemId(groupIdForMob);
        videoCutDetailFeedParamNew.setEventType("video_cut_template_aweme_detail");
        videoCutDetailFeedParamNew.setPageType(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        videoCutDetailFeedParamNew.setEnterBarFrom(BottomBarName.VIDEO_CUT_TEMPLATE.getNameValue());
        videoCutDetailFeedParamNew.setPreviousPage(enterFrom);
        videoCutDetailFeedParamNew.setTemplateInfo(new TemplateInfo(templateAuthorId, i, templateTitle, templateCoverUrl));
        videoCutDetailFeedParamNew.setFromEntrance("bottom_bar");
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        videoCutDetailFeedParamNew.setAuthorId(authorUid);
        detailFeedRouterBuildRoute.feedParam(videoCutDetailFeedParamNew);
        detailFeedRouterBuildRoute.uiExtension(VideoCutDetailUIExtension.class);
        detailFeedRouterBuildRoute.dataExtension(VideoCutDataExtension.class, null);
        detailFeedRouterBuildRoute.withParam("page_type", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        detailFeedRouterBuildRoute.withParam("from_entrance", "bottom_bar");
        detailFeedRouterBuildRoute.withParam("diversion_enter_from", enterFrom);
        if (aweme != null && (authorUid2 = aweme.getAuthorUid()) != null) {
            str = authorUid2;
        }
        detailFeedRouterBuildRoute.withParam("author_id", str);
        detailFeedRouterBuildRoute.open();
    }
}
