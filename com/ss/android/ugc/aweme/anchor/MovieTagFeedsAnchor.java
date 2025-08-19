package com.ss.android.ugc.aweme.anchor;

import X.C1031790cqc;
import X.C1289540jYL;
import X.C1339690krE;
import X.C1340460ksT;
import X.C1340480ksV;
import X.C1343770kxo;
import X.C1384390m1K;
import X.C1972707hK;
import X.InterfaceC818030VwE;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CreativeMovieTagAnchorConfig;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService;
import com.ss.android.ugc.aweme.services.template.IImuseTemplateService;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.MvInfo;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class MovieTagFeedsAnchor extends ToolsDoubleLineAnchor implements InterfaceC818030VwE {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f8600O = 0;
    public final Activity B;
    public final String C;
    public final C1384390m1K D;
    public boolean E;
    public boolean F;
    public String G;
    public int H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f8601J;
    public String K;
    public final Lazy L;
    public boolean M;
    public final Lazy N;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor
    public final C1340460ksT LJJIFFI() {
        return (C1340460ksT) this.N.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor, com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LIZLLL() {
        super.LIZLLL();
        C1343770kxo.LIZIZ.LJI(this.l, this.C, this);
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).smartVideoAnchorService().startPreloadGuideImage(this.l, this.f8601J);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor, com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJ() {
        super.LJ();
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).smartVideoAnchorService().stopPreloadGuideImage();
    }

    @Override // X.InterfaceC818030VwE
    public final void LJI() {
        this.d.setGravity(17);
        LJIIIZ();
        this.E = true;
        this.F = false;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_show", LJJIIJ(), "com.ss.android.ugc.aweme.anchor.MovieTagFeedsAnchor", "com.ss.android.ugc.aweme.anchor.MovieTagFeedsAnchor", "mobAnchorShowRealImpl", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor
    public final boolean LJJI() {
        boolean z;
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        Pair<Integer, String> currentApplyTemplateInfo = ((IImuseTemplateService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IImuseTemplateService.class))).getCurrentApplyTemplateInfo(this.l);
        if (currentApplyTemplateInfo != null && currentApplyTemplateInfo.getFirst().intValue() == 14) {
            z = true;
        } else {
            z = false;
        }
        if (!LJJIFFI().LIZJ() || this.v == QUIModuleBusinessScene.COMMENT || z) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC818030VwE
    public final void LIZIZ() throws NumberFormatException {
        AnchorInfo anchorInfo;
        String extra;
        long j;
        boolean z;
        String strOptString;
        Aweme aweme = this.l;
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                String strOptString2 = new JSONObject(extra).optString("mv_info");
                if (strOptString2 != null) {
                    JSONObject jSONObject = new JSONObject(strOptString2);
                    String strOptString3 = jSONObject.optString("user_count");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        Intrinsics.checkNotNull(strOptString3);
                        j = Long.parseLong(strOptString3);
                    } else {
                        j = -1;
                    }
                    UrlModel urlModel = (UrlModel) GsonProtectorUtils.fromJson(new Gson(), jSONObject.optString("icon_url"), UrlModel.class);
                    C1343770kxo c1343770kxo = C1343770kxo.LIZIZ;
                    if (!c1343770kxo.LJFF()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.E = z;
                    DmtTextView dmtTextView = this.f;
                    ImageView imageView = this.e;
                    DmtTextView dmtTextView2 = this.d;
                    RemoteImageView remoteImageView = this.c;
                    Context context = dmtTextView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c1343770kxo.LJIIJ(dmtTextView, imageView, dmtTextView2, remoteImageView, c1343770kxo.LIZLLL(j, context), urlModel);
                    this.F = true;
                    JSONObject jSONObjectLJJIIJ = LJJIIJ();
                    JSONObject jSONObject2 = this.f8671m;
                    if (jSONObject2 == null || (strOptString = jSONObject2.optString("request_id")) == null) {
                        strOptString = "";
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("show_anchor_popup", jSONObjectLJJIIJ.put("impr_id", strOptString), "com.ss.android.ugc.aweme.anchor.MovieTagFeedsAnchor", "com.ss.android.ugc.aweme.anchor.MovieTagFeedsAnchor", "switchToCreationGuide", "()V", "0");
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.an.mov6", "swtcregu", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final JSONObject LJJIIJ() {
        String strOptString;
        String authorUid;
        String aid;
        String str;
        AnchorInfo anchorInfo;
        Integer type;
        String strLIZIZ;
        String strLIZLLL;
        boolean z;
        JSONObject jSONObject = this.f8671m;
        String str2 = "";
        if (jSONObject == null || (strOptString = jSONObject.optString("request_id")) == null) {
            strOptString = "";
        }
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId(strOptString);
        C1289540jYL c1289540jYL = new C1289540jYL();
        c1289540jYL.LIZIZ("log_pb", C1972707hK.LIZ.LIZ(logPbBean));
        Aweme aweme = this.l;
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        c1289540jYL.LIZIZ("author_id", authorUid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        c1289540jYL.LIZIZ("group_id", aid);
        String str3 = this.C;
        if (str3 == null) {
            str3 = "";
        }
        c1289540jYL.LIZIZ("enter_from", str3);
        String str4 = this.G;
        if (str4 == null) {
            str4 = "";
        }
        c1289540jYL.LIZIZ("mv_id", str4);
        c1289540jYL.LIZIZ("anchor_type", "mv_page");
        String str5 = this.I;
        if (str5 == null) {
            str5 = "";
        }
        c1289540jYL.LIZIZ("mv_type", str5);
        c1289540jYL.LIZIZ("mv_loki_id", this.K);
        if (!LJJI() && StringExtKt.isNotNullOrEmpty(LJJII(this.l))) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1289540jYL.LIZIZ("is_dual_text", str);
        ServiceManager serviceManager = ServiceManager.get();
        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
        Pair<Integer, String> currentApplyTemplateInfo = ((IImuseTemplateService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(IImuseTemplateService.class))).getCurrentApplyTemplateInfo(this.l);
        if (currentApplyTemplateInfo != null) {
            this.G = currentApplyTemplateInfo.getSecond();
            if (currentApplyTemplateInfo.getFirst().intValue() == 14) {
                z = true;
            } else {
                z = false;
            }
            this.M = z;
        }
        if (this.M) {
            String str6 = this.G;
            if (str6 != null) {
                str2 = str6;
            }
            c1289540jYL.LIZIZ("pic_template_list", str2);
        }
        C1340480ksV c1340480ksV = this.A;
        if (c1340480ksV != null) {
            if (StringExtKt.isNotNullOrEmpty(c1340480ksV.LIZ())) {
                c1289540jYL.LIZIZ("dual_text_op_title", c1340480ksV.LIZ());
            }
            if (c1340480ksV.LIZLLL() >= 0) {
                c1289540jYL.LIZ(Integer.valueOf(c1340480ksV.LIZLLL()), "dual_text_friends_cnt");
            }
            if (c1340480ksV.LJ() >= 0) {
                c1289540jYL.LIZ(Integer.valueOf(c1340480ksV.LJ()), "dual_text_user_cnt");
            }
        }
        Aweme aweme3 = this.l;
        if (aweme3 != null && (anchorInfo = aweme3.getAnchorInfo()) != null && (type = anchorInfo.getType()) != null && type.intValue() == 1003) {
            Aweme aweme4 = this.l;
            if (aweme4 != null && (strLIZLLL = AwemeUtilKt.LIZLLL(aweme4)) != null) {
                c1289540jYL.LIZIZ("mv_provider", strLIZLLL);
            }
            Aweme aweme5 = this.l;
            if (aweme5 != null && (strLIZIZ = AwemeUtilKt.LIZIZ(aweme5)) != null) {
                c1289540jYL.LIZIZ("mv_ability", strLIZIZ);
            }
        }
        Intrinsics.checkNotNull(c1289540jYL);
        C1031790cqc.LIZIZ(c1289540jYL, this.o);
        JSONObject jSONObjectLIZJ = c1289540jYL.LIZJ();
        Intrinsics.checkNotNullExpressionValue(jSONObjectLIZJ, "build(...)");
        return jSONObjectLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", LJJIIJ(), "com.ss.android.ugc.aweme.anchor.MovieTagFeedsAnchor", "com.ss.android.ugc.aweme.anchor.MovieTagFeedsAnchor", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02a1 A[PHI: r1
      0x02a1: PHI (r1v17 com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) = 
      (r1v16 com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct)
      (r1v18 com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct)
     binds: [B:111:0x028e, B:115:0x029f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03d4  */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.view.View r20) {
        /*
            Method dump skipped, instructions count: 1028
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.anchor.MovieTagFeedsAnchor.onClick(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor
    public final void LJJIII(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LJJI()) {
            return;
        }
        IAVMobService iAVMobServiceProvideMobService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("success", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("msg", msg);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "mv");
        iAVMobServiceProvideMobService.onEventV3("tools_double_line_anchor_show", eventMapBuilderNewBuilder.builder());
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.tools.ToolsDoubleLineAnchor, com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException {
        Boolean boolValueOf;
        MvInfo mvInfo;
        String extra;
        Object objCreateFailure;
        String id;
        super.LJIILLIIL(jSONObject, aweme);
        if (aweme != null) {
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
                try {
                    this.H = new JSONObject(extra).optInt("mv_type");
                    AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                    if (anchorInfo2 == null || (id = anchorInfo2.getId()) == null) {
                        id = "";
                    }
                    this.G = id;
                    String strOptString = new JSONObject(extra).optString("loki_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    this.K = strOptString;
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.an.mov6", "bi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                }
                this.f8601J = extra;
            }
            C1339690krE c1339690krE = C1339690krE.LIZ;
            int i = this.H;
            int awemeType = aweme.getAwemeType();
            List<MvInfo> list = aweme.mvInfo;
            if (list != null && (mvInfo = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                boolValueOf = Boolean.valueOf(mvInfo.isImageTemplate);
            } else {
                boolValueOf = null;
            }
            int i2 = aweme.isDynamicTemplate;
            c1339690krE.getClass();
            this.I = C1339690krE.LIZJ(i, awemeType, i2, boolValueOf);
        }
    }

    public final void LJJIIJZLJL(final String str, final String str2, final String str3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        Activity activity = this.B;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.anchor.MovieTagFeedsAnchor$launchAlbumUsePreset$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                IPixelPlasticService iPixelPlasticServicePixelPlasticService = execute.pixelPlasticService();
                Activity activity2 = this.this$0.B;
                String str4 = str2;
                String str5 = str;
                PixelPlasticEnterFrom.PageAnchor pageAnchor = PixelPlasticEnterFrom.PageAnchor.INSTANCE;
                String name = pageAnchor.getName();
                String str6 = this.this$0.C;
                if (str6 == null) {
                    str6 = "";
                }
                IPixelPlasticService.DefaultImpls.launchToAlbum$default(iPixelPlasticServicePixelPlasticService, activity2, str4, false, new PixelPlasticContextModel("mv_page", str5, name, pageAnchor, str6, null, new PixelPlasticPerformanceMob(jCurrentTimeMillis, 0L, 0L, 0L, false, 0L, false, 0, 0L, false, false, "", 0L, false, 0L, 0L, "", 0L, false, "", 0L, 0L, 0L, -1L), new PixelPlasticExtra(str3, null, null), null, null, null, null, null, 0, null), null, false, 0, null, null, 496, null);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MovieTagFeedsAnchor(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.B = activity;
        this.C = str;
        this.D = (C1384390m1K) CreativeMovieTagAnchorConfig.LIZIZ.getValue();
        this.E = true;
        this.G = "";
        this.H = -1;
        this.K = "";
        this.L = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(69));
        this.N = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(63));
    }
}
