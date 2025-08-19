package com.ss.android.ugc.aweme.commercialize.utils;

import X.AbstractC1566370qkq;
import X.C1050820dLJ;
import X.C116Q;
import X.C1554290qRM;
import X.C1554370qRU;
import X.C1554520qRj;
import X.C1556020qU9;
import X.C1556130qUK;
import X.C1564770qiG;
import X.C1564800qiJ;
import X.C1566350qko;
import X.C1566360qkp;
import X.C1569200qpP;
import X.C1672030tVG;
import X.C19818112Zc;
import X.C20234413zf;
import X.C21400218iD;
import X.C21403518ik;
import X.C215288197b;
import X.C21615119bm;
import X.C788130Up6;
import X.InterfaceC1564960qiZ;
import X.InterfaceC1676770tcu;
import Y.AObjectS198S0200000_31;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.settings.QianChuanAdBtmSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppAdUtils;
import com.ss.android.ugc.aweme.util.FeedCommentDialogParam;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AdOpenUtilsService implements IAdOpenUtilsService {
    public static volatile AdOpenUtilsService LIZ;

    public static AdOpenUtilsService LIZJ() {
        if (LIZ == null) {
            synchronized (AdOpenUtilsService.class) {
                if (LIZ == null) {
                    LIZ = new AdOpenUtilsService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final void LJJIJLIJ() {
    }

    public static IAdOpenUtilsService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdOpenUtilsService.class, false);
        if (serviceFromMap != null) {
            return (IAdOpenUtilsService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJ(String str) {
        return AbstractC1566370qkq.LJIIJJI(str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJII(String str) {
        return AbstractC1566370qkq.LJJII(str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final String LJIJ(String str) {
        return AbstractC1566370qkq.LJ(str, "live_project_detail_show_pid_feed_photo");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final JSONObject LJJIFFI(String cid) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(cid, "cid");
        String str = C1564770qiG.LIZ;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String str2 = C1564770qiG.LIZIZ;
            if (str2 == null || str2.length() == 0) {
                z2 = true;
            }
            if (!z2 && Intrinsics.areEqual(cid, C1564770qiG.LIZ)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cid", C1564770qiG.LIZ);
                    jSONObject.put("log_extra", C1564770qiG.LIZIZ);
                    Result.m1866constructorimpl(jSONObject);
                    obj = jSONObject;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.adr7", "gadi", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                Object obj2 = obj;
                if (zM1872isFailureimpl) {
                    obj2 = null;
                }
                JSONObject jSONObject2 = (JSONObject) obj2;
                C1564770qiG.LIZ = null;
                C1564770qiG.LIZIZ = null;
                return jSONObject2;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final void LJIIIIZZ(Aweme aweme, String str) {
        AbstractC1566370qkq.LJJIII(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final void LJIILIIL(Context context, String str) {
        AbstractC1566370qkq.LJJIJIIJI(context, str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJI(Context context, Aweme aweme) {
        return MiniAppAdUtils.LIZJ(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJIIJ(Context context, Aweme aweme) {
        return AbstractC1566370qkq.LJIIZILJ(context, aweme, 33);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final void LJIJI(AwemeRawAd awemeRawAd, String str) {
        AbstractC1566370qkq.LIZIZ(awemeRawAd, str, "live_project_detail_show_pid_feed_button");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final String LJJIJIIJI(String str, boolean z) {
        return AbstractC1566370qkq.LIZLLL(str, z);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LIZIZ(Context context, Aweme aweme) {
        return C21400218iD.LIZLLL().LJFF(context, aweme, 0);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final void LJIJJ(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            AbstractC1566370qkq.LIZIZ(awemeRawAdLIZIZ, awemeRawAdLIZIZ.getOpenUrl(), str);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJJIII(Context context, Aweme aweme) {
        C21400218iD.LIZLLL().getClass();
        return C1564800qiJ.LJ(context, aweme, null, 54);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJJIL(Context context, Aweme aweme) {
        return C116Q.LIZIZ(54, context, aweme, true, false);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean startAdsAppActivity(Context context, String str) {
        C1672030tVG.LIZJ(str);
        return C215288197b.LIZIZ.startAdsAppActivity(context, str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final void LJIILJJIL(final Context context, final Aweme aweme) {
        C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(aweme), "follow", null);
        c19818112ZcLJ.LIZLLL("bg_button", "refer");
        c19818112ZcLJ.LJIIIZ();
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(context, "general_search", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.0qkn
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    C1569200qpP.LJJIJIL(context, aweme, "bg_button");
                }
            });
        } else {
            C1569200qpP.LJJIJIL(context, aweme, "bg_button");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final void LJIIZILJ(Activity activity, Aweme aweme) {
        C21403518ik.LIZ.getClass();
        if (!C21403518ik.LIZJ(aweme)) {
            return;
        }
        IAdLandPageService iAdLandPageService = IAdLandPageService.CC.get();
        C1556130qUK c1556130qUK = new C1556130qUK();
        c1556130qUK.LIZ(new AObjectS198S0200000_31(activity, aweme, 1));
        iAdLandPageService.initAdLightWebPageView(activity, (C1556020qU9) c1556130qUK.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJJI(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tel:");
            sb.append(Uri.encode(str));
            return AbstractC1566370qkq.LJJIJIIJIL(context, new Intent("android.intent.action.DIAL", Uri.parse(StringBuilderCache.release(sb))));
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJJIIZI(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                return AbstractC1566370qkq.LJJIJIIJIL(context, Intent.createChooser(intent, ""));
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJJIIJ(Activity activity, Aweme aweme) {
        C20234413zf c20234413zf;
        if (activity == 0 || aweme == null) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, (LifecycleOwner) activity);
        if (interfaceC1676770tcu == null) {
            return false;
        }
        Fragment fragmentSY0 = interfaceC1676770tcu.SY0();
        if (!(fragmentSY0 instanceof C20234413zf) || (c20234413zf = (C20234413zf) fragmentSY0) == null) {
            return false;
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aweme.getAid(), "homepage_hot", 0, CommentListScene.HYBRID);
        videoCommentPageParam.forceRefresh(false);
        videoCommentPageParam.setEnterFrom("homepage_hot");
        videoCommentPageParam.setLocatePageType(9);
        videoCommentPageParam.setEnterCommentMethod("click_comment_button");
        FeedCommentDialogParam.LIZ(c20234413zf, c20234413zf.v, aweme, videoCommentPageParam, "");
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LJIILJJIL(activity, videoCommentPageParam, C1050820dLJ.LIZ(aweme));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final String LJJIIJZLJL(String str, String str2) {
        boolean z;
        boolean z2 = false;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (str == null || str.length() == 0) {
                z2 = true;
            }
            if (!z2 && ((Boolean) QianChuanAdBtmSetting.LIZ.getValue()).booleanValue()) {
                try {
                    Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                    builderBuildUpon.appendQueryParameter("source_btm_token", str2);
                    str = builderBuildUpon.build().toString();
                    return str;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.qia1", "abtmtokturwitch", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final void LJIIL(Context context, Aweme aweme, int i) {
        AbstractC1566370qkq.LIZJ(context, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJFF(Context context, Aweme aweme, int i) {
        return AbstractC1566370qkq.LJIIZILJ(context, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final void LJIJJLI(Context context, String str, Boolean bool) {
        C1672030tVG.LIZIZ(context, str, bool.booleanValue());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final String LJIL(AwemeRawAd awemeRawAd, String str, String str2) {
        return C1566360qkp.LIZIZ(awemeRawAd, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJJIJIL(Context context, Aweme aweme, String str) {
        return AbstractC1566370qkq.LJIILJJIL(context, aweme, str, 10);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean openAdOpenUrl(Context context, String str, boolean z) {
        return AbstractC1566370qkq.LJIILLIIL(context, str, z, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final String LJIILL(Aweme aweme, String str, Fragment fragment) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String strLIZJ = C1566360qkp.LIZJ(str);
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createJumpSourceBtmToken(strLIZJ, pageFinderVia, CommonAdUtilsKt.LJ(aweme));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJJIIZ(Activity activity, Aweme aweme, int i) {
        if (aweme != null && aweme.isAd()) {
            return AbstractC1566370qkq.LJIILJJIL(activity, aweme, AwemeRawAdExtensions.LIZIZ(aweme).getFormUrl(), i);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final String LJJIJL(View view, Aweme aweme, String str) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String strLIZJ = C1566360qkp.LIZJ(str);
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createJumpSourceBtmToken(strLIZJ, pageFinderVia, CommonAdUtilsKt.LJ(aweme));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean openAdWebUrl(Context context, String str, String str2) {
        C1554290qRM c1554290qRM = new C1554290qRM();
        c1554290qRM.LIZ = context;
        c1554290qRM.LJIIIZ = str;
        c1554290qRM.LIZIZ = str2;
        return AdContainerServiceProvider.LIZ().LJIIL(c1554290qRM.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final void LJIILLIIL(String str, String str2, Aweme aweme, C1554520qRj c1554520qRj) {
        C1566360qkp.LIZ(str, str2, aweme, c1554520qRj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJJIJ(Context context, String str, String str2, Map map) {
        IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
        C1554290qRM c1554290qRM = new C1554290qRM();
        c1554290qRM.LIZ = context;
        c1554290qRM.LJIIIZ = str;
        c1554290qRM.LIZIZ = str2;
        c1554290qRM.LIZJ = false;
        c1554290qRM.LIZLLL = map;
        return iAdContainerServiceLIZ.LJIIL(c1554290qRM.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJJII(Context context, String str, String str2, C1554370qRU c1554370qRU) {
        IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
        C1554290qRM c1554290qRM = new C1554290qRM();
        c1554290qRM.LIZ = context;
        c1554290qRM.LJIIIZ = str;
        c1554290qRM.LIZIZ = str2;
        c1554290qRM.LIZJ = false;
        c1554290qRM.LIZLLL = null;
        c1554290qRM.LJ = true;
        c1554290qRM.LJFF = c1554370qRU;
        return iAdContainerServiceLIZ.LJIIL(c1554290qRM.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LIZLLL(Context context, Aweme aweme, C21615119bm c21615119bm, int i, InterfaceC1564960qiZ interfaceC1564960qiZ) {
        return LJJ(context, aweme, c21615119bm, i, null, interfaceC1564960qiZ);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    public final boolean LJJ(Context context, Aweme aweme, C21615119bm c21615119bm, int i, String str, InterfaceC1564960qiZ interfaceC1564960qiZ) {
        C1566350qko c1566350qko;
        if (i == 86) {
            c1566350qko = new C1566350qko();
            c1566350qko.LIZ = true;
        } else {
            c1566350qko = null;
        }
        return C1569200qpP.LJJIJL(context, aweme, c21615119bm, i, str, interfaceC1564960qiZ, c1566350qko);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00d4  */
    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdOpenUtilsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJIIJIL(android.content.Context r8, com.ss.android.ugc.aweme.feed.model.Aweme r9, com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, int r15, X.C1566330qkm r16, int r17, org.json.JSONObject r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService.LJJIJIIJIL(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, X.0qkm, int, org.json.JSONObject, java.lang.String):boolean");
    }
}
