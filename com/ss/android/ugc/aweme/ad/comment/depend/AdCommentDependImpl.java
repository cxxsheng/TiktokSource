package com.ss.android.ugc.aweme.ad.comment.depend;

import X.C0O6E;
import X.C1007470cDO;
import X.C1066150dk2;
import X.C1066250dkC;
import X.C1066260dkD;
import X.C118E;
import X.C21615119bm;
import X.InterfaceC1066290dkG;
import X.InterfaceC1564960qiZ;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.comment.ab.AdCommentClueConfig;
import com.ss.android.ugc.aweme.ad.container.AdContainerService;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.AdComponent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueOpenService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.feed.model.comment.ConvertFeedbackDetailModel;
import com.ss.android.ugc.aweme.feed.widget.ColorIconTextSpan;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout;
import com.ss.android.ugc.aweme.widget.flowlayout.TagFlowLayout;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes18.dex */
public final class AdCommentDependImpl implements IAdCommentDepend {
    public static volatile AdCommentDependImpl LIZ;

    public static AdCommentDependImpl LJIIL() {
        if (LIZ == null) {
            synchronized (AdCommentDependImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdCommentDependImpl();
                }
            }
        }
        return LIZ;
    }

    public static InterfaceC1066290dkG LJIILIIL() {
        return CommercializeGlueService.LJJIFFI().LJIJJ();
    }

    public static IAdCommentDepend LJIIJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdCommentDepend.class, false);
        if (serviceFromMap != null) {
            return (IAdCommentDepend) serviceFromMap;
        }
        return LJIIL();
    }

    public static boolean LJIILL() {
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() instanceof FragmentActivity) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            Activity currentActivity = appMonitor.getCurrentActivity();
            Intrinsics.checkNotNull(currentActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            return commentServiceLLLL.LJJIJIL((FragmentActivity) currentActivity);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.depend.IAdCommentDepend
    public final String LIZ(Comment comment) {
        return C1066250dkC.LIZ(comment);
    }

    public static boolean LJIILJJIL(String str) {
        LJIILIIL().getClass();
        return C118E.LIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.depend.IAdCommentDepend
    public final void LIZJ(Aweme aweme) {
        AdLogService.LJI().onAdEventWithRefer("draw_ad", "otherclick", AwemeRawAdExtensions.LIZIZ(aweme), "comment_button").LJIIIZ();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0dk2, androidx.fragment.app.Fragment] */
    @Override // com.ss.android.ugc.aweme.ad.comment.depend.IAdCommentDepend
    public final C1066150dk2 LJII(long j) {
        ?? r2 = new AbsFragment() { // from class: X.0dk2
            public C1066140dk1 c;

            @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/ad/comment/fragment/LandPageCommentTabFragment";
            }

            @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "LandPageCommentTabFragment";
            }

            @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onDestroyView() {
                super.onDestroyView();
                C1066140dk1 c1066140dk1 = this.c;
                if (c1066140dk1 != null) {
                    C1066200dk7 c1066200dk7 = c1066140dk1.LJJI;
                    if (c1066200dk7 != null) {
                        C19948512ue c19948512ue = new C19948512ue();
                        c19948512ue.LJIIJJI("business_model_v1", "scene_model");
                        SmartService smartService = c1066200dk7.LIZ;
                        if (smartService != null) {
                            smartService.LIZLLL("releaseResource", c19948512ue);
                        }
                    }
                    c1066140dk1.LJJI = null;
                }
                this.c = null;
            }

            @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
            public final void setUserVisibleHint(boolean z) {
                super.setUserVisibleHint(z);
                C1066140dk1 c1066140dk1 = this.c;
                if (c1066140dk1 != null) {
                    c1066140dk1.LJIIIZ = z;
                }
                if (z && c1066140dk1 != null) {
                    c1066140dk1.LIZLLL();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
            @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onViewCreated(android.view.View r21, android.os.Bundle r22) {
                /*
                    r20 = this;
                    java.lang.String r0 = "view"
                    r1 = r21
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                    r0 = r22
                    r10 = r20
                    super.onViewCreated(r1, r0)
                    android.os.Bundle r2 = r10.getArguments()
                    r8 = 0
                    if (r2 == 0) goto Lc1
                    java.lang.String r0 = "ad_id"
                    long r6 = r2.getLong(r0)
                L1c:
                    boolean r2 = r1 instanceof com.ss.android.ugc.aweme.views.RoundedFrameLayout
                    r0 = 0
                    if (r2 == 0) goto L24
                    r0 = r1
                    com.ss.android.ugc.aweme.views.RoundedFrameLayout r0 = (com.ss.android.ugc.aweme.views.RoundedFrameLayout) r0
                L24:
                    r5 = 0
                    if (r0 == 0) goto L2a
                    r0.setRadius(r5)
                L2a:
                    boolean r0 = com.ss.android.ugc.aweme.ad.ab.AdLandingPageCommentTabAB.LIZ()
                    r2 = 8
                    if (r0 == 0) goto L89
                    com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r3 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
                    java.lang.String r0 = java.lang.String.valueOf(r6)
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r3.LJIIJJI(r0)
                    com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
                    if (r0 == 0) goto L75
                    com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel r0 = r0.getAdConvertCommentModel()
                    if (r0 == 0) goto L75
                    com.ss.android.ugc.aweme.feed.model.comment.ConvertFeedbackDetailModel r4 = r0.getConvertFeedbackDetailModel()
                    if (r4 == 0) goto L75
                    java.lang.String r0 = r4.getTip()
                    boolean r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LJIIZILJ(r0)
                    if (r0 == 0) goto L6d
                    r0 = 2131370244(0x7f0a2104, float:1.836049E38)
                    android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                    android.widget.TextView r3 = (android.widget.TextView) r3
                    r3.setVisibility(r5)
                    java.lang.String r0 = r4.getTip()
                    r3.setText(r0)
                L6d:
                    long r3 = r4.getFeedbackCount()
                    int r0 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                    if (r0 != 0) goto L89
                L75:
                    r0 = 2131380294(0x7f0a4846, float:1.8380873E38)
                    android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                    r0.setVisibility(r5)
                    r0 = 2131378127(0x7f0a3fcf, float:1.8376478E38)
                    android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                    r0.setVisibility(r2)
                L89:
                    X.0dk1 r9 = new X.0dk1
                    java.lang.Long r11 = java.lang.Long.valueOf(r6)
                    java.lang.String r12 = "landing_ad"
                    r13 = 0
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.ad.comment.ab.LandPageCommentHighlightAB.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r18 = r0.booleanValue()
                    r19 = 248(0xf8, float:3.48E-43)
                    r14 = r13
                    r15 = r13
                    r16 = r13
                    r17 = r13
                    r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
                    r10.c = r9
                    r9.LIZIZ(r1)
                    X.0dk1 r1 = r10.c
                    if (r1 == 0) goto Lc0
                    android.widget.TextView r0 = r1.LJIIJJI
                    if (r0 == 0) goto Lb9
                    r0.setVisibility(r2)
                Lb9:
                    android.view.View r0 = r1.LJIILIIL
                    if (r0 == 0) goto Lc0
                    r0.setVisibility(r2)
                Lc0:
                    return
                Lc1:
                    r6 = 0
                    goto L1c
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1066150dk2.onViewCreated(android.view.View, android.os.Bundle):void");
            }

            @Override // androidx.fragment.app.Fragment
            public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1eba, viewGroup, false);
            }
        };
        Bundle bundle = new Bundle();
        bundle.putLong("ad_id", j);
        r2.setArguments(bundle);
        return r2;
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.depend.IAdCommentDepend
    public final boolean LJ(Aweme aweme) {
        AwemeStatistics statistics;
        AwemeRawAd awemeRawAdLIZIZ;
        AdConvertCommentModel adConvertCommentModel;
        AwemeRawAd awemeRawAdLIZIZ2;
        AdConvertCommentModel adConvertCommentModel2;
        if (aweme != null && (statistics = aweme.getStatistics()) != null && statistics.getCommentCount() == 0 && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) != null && adConvertCommentModel.getCommentTabOpt() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adConvertCommentModel2 = awemeRawAdLIZIZ2.getAdConvertCommentModel()) != null && adConvertCommentModel2.getConvertFeedbackCount() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.comment.depend.IAdCommentDepend
    public final View LJIIIIZZ(final Activity activity, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AdConvertCommentModel adConvertCommentModel;
        ConvertFeedbackDetailModel convertFeedbackDetailModel;
        if (activity == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) == null || (convertFeedbackDetailModel = adConvertCommentModel.getConvertFeedbackDetailModel()) == null) {
            return null;
        }
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d0703, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_title)).setText(activity.getString(R.string.__res_0x7f111634, CommentDisplayHelper.getDisplayCount(Long.valueOf(convertFeedbackDetailModel.getFeedbackCount()))));
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_3);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) convertFeedbackDetailModel.getIconUrl());
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1y4_res_0x7f0ab5b3)).setText(convertFeedbackDetailModel.getDesc());
        TagFlowLayout tagFlowLayout = (TagFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7x);
        tagFlowLayout.setMaxLine(1);
        final List<String> feedbackTag = convertFeedbackDetailModel.getFeedbackTag();
        tagFlowLayout.setAdapter(new C0O6E<String>(feedbackTag) { // from class: X.08W4
            @Override // X.C0O6E
            public final View LIZ(FlowLayout parent, int i, String str) throws Throwable {
                String tag = str;
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(tag, "tag");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d0704, parent, false);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wnm)).setText(tag);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        });
        return viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [T] */
    @Override // com.ss.android.ugc.aweme.ad.comment.depend.IAdCommentDepend
    public final int LIZLLL(int i, List<TextExtraStruct> list, final Comment comment, String str) {
        String curUserId;
        String strLIZ;
        ?? LIZ2;
        if (comment != null) {
            C1066250dkC.LIZIZ(comment);
            AdComponent adComponent = comment.getAdComponent();
            if (adComponent != null && ((curUserId = AccountProxyService.userService().getCurUserId()) == null || Intrinsics.areEqual(curUserId, comment.getReplyToUserId()))) {
                int type = adComponent.getType();
                String adPageId = adComponent.getAdPageId();
                if (type == 1 && adPageId != null && adPageId.length() != 0 && (strLIZ = C1066250dkC.LIZ(comment)) != null) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    C1066260dkD c1066260dkD = (C1066260dkD) AdCommentClueConfig.LIZ.getValue();
                    if (c1066260dkD != null && (LIZ2 = c1066260dkD.LIZ()) != 0) {
                        objectRef.element = LIZ2;
                        String adPageId2 = adComponent.getAdPageId();
                        String clickId = adComponent.getClickId();
                        String adId = adComponent.getAdId();
                        String creativeId = adComponent.getCreativeId();
                        String strReplace$default = LIZ2;
                        if (adPageId2 != null) {
                            strReplace$default = StringsKt__StringsJVMKt.replace$default((String) LIZ2, "__PAGEID__", adPageId2, false, 4, (Object) null);
                        }
                        if (clickId != null) {
                            String strEncode = Uri.encode(clickId);
                            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                            strReplace$default = StringsKt__StringsJVMKt.replace$default((String) strReplace$default, "__CLICKID__", strEncode, false, 4, (Object) null);
                        }
                        if (adId != null) {
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "__AID__", adId, false, 4, (Object) null);
                        }
                        if (creativeId != null) {
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "__CID__", creativeId, false, 4, (Object) null);
                        }
                        objectRef.element = strReplace$default;
                        TextExtraStruct textExtraStruct = new TextExtraStruct();
                        textExtraStruct.setType(65281);
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        ColorIconTextSpan colorIconTextSpan = new ColorIconTextSpan(appContextManager.getApplicationContext(), strLIZ, appContextManager.getApplicationContext().getResources().getString(R.color.__res_0x7f0601f4), R.drawable.__res_0x7f082bec, appContextManager.getApplicationContext().getResources().getString(R.color.__res_0x7f0601f4), appContextManager.getApplicationContext().getResources().getString(R.color.transparent), 15, 15);
                        colorIconTextSpan.u = 15;
                        colorIconTextSpan.f10139t = 2.0f;
                        textExtraStruct.setCustomSpan(colorIconTextSpan);
                        textExtraStruct.setStart(i);
                        textExtraStruct.setEnd(strLIZ.length() + i);
                        ArrayList arrayList = (ArrayList) list;
                        arrayList.add(textExtraStruct);
                        int end = textExtraStruct.getEnd();
                        final String str2 = "message";
                        if (!Intrinsics.areEqual("message", str)) {
                            str2 = "homepage_hot";
                        }
                        TextExtraStruct textExtraStruct2 = new TextExtraStruct();
                        textExtraStruct2.setType(65281);
                        textExtraStruct2.setCustomSpan(new ClickableSpan() { // from class: X.0dkF
                            @Override // android.text.style.ClickableSpan
                            public final void onClick(View widget) {
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                C1007470cDO c1007470cDO = new C1007470cDO();
                                c1007470cDO.LJFF("link_type", "ad_lead_link");
                                c1007470cDO.LJFF("enter_from", str2);
                                Aweme awemeById = AwemeService.LJIJI().getAwemeById(comment.getAwemeId());
                                IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
                                Intrinsics.checkNotNull(c1007470cDO);
                                iAdAppendLogServiceLJIIIIZZ.LIZJ(awemeById, c1007470cDO);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_comment_link", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.ad.comment.AdCommentClueUtilsKt", "com.ss.android.ugc.aweme.ad.comment.AdCommentClueUtilsKt$handleCommentClueTextExtra$clickableSpan$1$1", "onClick", "(Landroid/view/View;)V", "0");
                                IAdContainerService iAdContainerServiceLJIL = AdContainerService.LJIL();
                                Context context = widget.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                iAdContainerServiceLJIL.LJ(context, objectRef.element);
                            }
                        });
                        textExtraStruct2.setStart(i);
                        textExtraStruct2.setEnd(end);
                        arrayList.add(textExtraStruct2);
                        C1007470cDO c1007470cDO = new C1007470cDO();
                        c1007470cDO.LJFF("link_type", "ad_lead_link");
                        c1007470cDO.LJFF("enter_from", str2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_comment_link", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.ad.comment.AdCommentClueUtilsKt", "com.ss.android.ugc.aweme.ad.comment.AdCommentClueUtilsKt", "handleCommentClueTextExtra", "(ILjava/util/List;Lcom/ss/android/ugc/aweme/comment/model/Comment;Ljava/lang/String;)I", ProfileManager.VERSION);
                        return end;
                    }
                }
            }
        }
        return i;
    }

    public static void LJIILLIIL(Context context, Aweme aweme, C21615119bm adViewController, int i, String str, InterfaceC1564960qiZ adOpenCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        Intrinsics.checkNotNullParameter(adOpenCallBack, "adOpenCallBack");
        ((CommercializeGlueOpenService) LJIILIIL()).LIZJ(context, aweme, adViewController, i, str, adOpenCallBack);
    }
}
