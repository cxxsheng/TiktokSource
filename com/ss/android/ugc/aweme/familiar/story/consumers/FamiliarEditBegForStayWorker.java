package com.ss.android.ugc.aweme.familiar.story.consumers;

import X.AbstractC715900Rvt;
import X.C0S0W;
import X.C0S0X;
import X.C0S0Y;
import X.C0S3S;
import X.C2268221DjV;
import X.C2301931Ewm;
import X.C2301941Ewn;
import X.C2301951Ewo;
import X.C410370FwG;
import X.C420420GTt;
import X.C430240GnD;
import X.C430840GoB;
import X.C680160QfL;
import X.C680170QfM;
import X.C701330RWe;
import X.C715870Rvq;
import X.C716260RwT;
import X.C716270RwU;
import X.C716280RwV;
import X.C739390Ssg;
import X.C744790T3i;
import X.C744800T3j;
import X.C765500Tth;
import X.InterfaceC497690JWy;
import X.InterfaceC680210QfQ;
import X.InterfaceC715850Rvo;
import X.InterfaceC716300RwX;
import X.InterfaceC719860S5l;
import X.InterfaceC765020Tsv;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.FamiliarVideoEditUtil;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.ISocialBrandService;
import com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.social.SocialData;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class FamiliarEditBegForStayWorker extends AbstractC715900Rvt<C715870Rvq> implements InterfaceC680210QfQ, Observer<Pair<? extends Integer, ? extends String>> {
    public static final C716260RwT j;
    public static final /* synthetic */ KProperty<Object>[] k;
    public static final String l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f9750m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;

    /* renamed from: t, reason: collision with root package name */
    public static final String f9751t;
    public static final String u;
    public static final String v;
    public static final String w;
    public final ObjectContainer a;
    public DuxMultiStylePrompt b;
    public final FragmentActivity c;
    public final Lazy d;
    public final Lazy e;
    public final C0S0Y f;
    public final List<Pair<C0S0Y, Integer>> g;
    public boolean h;
    public boolean i;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0RwT] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FamiliarEditBegForStayWorker.class, "editToolbarApi", "getEditToolbarApi()Lcom/ss/android/ugc/gamora/editor/toolbar/EditToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl);
        k = new KProperty[]{propertyReference1Impl};
        j = new Object() { // from class: X.0RwT
        };
        String string = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d12);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        l = string;
        String string2 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d15);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        f9750m = string2;
        String string3 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d14);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        n = string3;
        String string4 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d11);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        o = string4;
        String string5 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d13);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        p = string5;
        q = ISocialBrandService.DefaultImpls.replaceBrand$default(IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).socialBrandService(), R.string.__res_0x7f110d18, (Map) null, 2, (Object) null);
        Intrinsics.checkNotNullExpressionValue(C765500Tth.LIZIZ().getString(R.string.__res_0x7f1171b4), "getString(...)");
        String string6 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d1d);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        r = string6;
        String string7 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d0f);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        s = string7;
        String string8 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110686);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        f9751t = string8;
        Intrinsics.checkNotNullExpressionValue(C765500Tth.LIZIZ().getString(R.string.__res_0x7f11361c), "getString(...)");
        Intrinsics.checkNotNullExpressionValue(C765500Tth.LIZIZ().getString(R.string.__res_0x7f110112), "getString(...)");
        String string9 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f113619);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        u = string9;
        String string10 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f117749);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        v = string10;
        String string11 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f11361a);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        w = string11;
    }

    public final void LJFF(C715870Rvq c715870Rvq) {
        LIZIZ("save_draft", c715870Rvq.LIZ, new ALambdaS541S0200000_16(c715870Rvq, this, 32));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        DuxMultiStylePrompt duxMultiStylePrompt;
        Pair t2 = (Pair) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (t2.getFirst() != null && (duxMultiStylePrompt = this.b) != null) {
            duxMultiStylePrompt.LIZJ();
        }
    }

    public static boolean LIZLLL(VideoPublishEditModel videoPublishEditModel) {
        List<CanvasSegment> sourceInfo;
        MvCreateVideoData mvCreateVideoData;
        CanvasVideoData canvasVideoData;
        List<CanvasSegment> sourceInfo2;
        CanvasVideoData canvasVideoData2;
        CanvasVideoData canvasVideoData3;
        CanvasExtra extra;
        CanvasExtra extra2;
        if (VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel) != 61 || TextUtils.equals(VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel), "shoot")) {
            return false;
        }
        CanvasVideoData canvasVideoData4 = videoPublishEditModel.canvasVideoData;
        if (canvasVideoData4 != null) {
            sourceInfo = canvasVideoData4.getSourceInfo();
        } else {
            sourceInfo = null;
        }
        if ((C410370FwG.LIZ(sourceInfo) || (canvasVideoData = videoPublishEditModel.canvasVideoData) == null || (sourceInfo2 = canvasVideoData.getSourceInfo()) == null || sourceInfo2.size() != 1 || (((canvasVideoData2 = videoPublishEditModel.canvasVideoData) != null && (extra2 = canvasVideoData2.getExtra()) != null && extra2.getCanvasType() == 1) || ((canvasVideoData3 = videoPublishEditModel.canvasVideoData) != null && (extra = canvasVideoData3.getExtra()) != null && extra.getCanvasType() == 2))) && ((mvCreateVideoData = videoPublishEditModel.mvCreateVideoData) == null || mvCreateVideoData.getImageCount() != 1)) {
            return false;
        }
        return true;
    }

    public final void LJ(C715870Rvq c715870Rvq) {
        String strLIZIZ;
        String str;
        ((IFamiliarToolsServiceProxy) FamiliarVideoEditUtil.LIZLLL.getValue()).LIZLLL();
        C2301941Ewn c2301941Ewn = C2301941Ewn.LIZ;
        boolean z = c715870Rvq.LIZIZ;
        String strLJJJLZIJ = VideoPublishEditModelExtKt.LJJJLZIJ(c715870Rvq.LIZ);
        boolean z2 = this.h;
        DuxMultiStylePrompt duxMultiStylePrompt = this.b;
        String str2 = "";
        if (duxMultiStylePrompt == null || (strLIZIZ = duxMultiStylePrompt.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        if (c715870Rvq.LIZJ) {
            str = "2";
        } else {
            str = "3";
        }
        boolean z3 = this.i;
        String shootWay = c715870Rvq.LIZ.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        String creationId = c715870Rvq.LIZ.getEditContextModel().getCreationId();
        if (creationId != null) {
            str2 = creationId;
        }
        c2301941Ewn.LIZJ(new C2301931Ewm(z, strLJJJLZIJ, z2, strLIZIZ, str, z3, new C2301951Ewo(shootWay, str2, VideoPublishEditModelExtKt.LJIL(c715870Rvq.LIZ), VideoPublishEditModelExtKt.LJIJJ(c715870Rvq.LIZ), "video_edit_page"), null, 128));
    }

    public FamiliarEditBegForStayWorker(ObjectContainer diContainer) {
        MutableLiveData mutableLiveDataWj0;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        FragmentActivity fragmentActivity = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.c = fragmentActivity;
        C680160QfL c680160QfLLIZIZ = C680170QfM.LIZIZ(diContainer, InterfaceC719860S5l.class);
        this.d = GamoraAlsExtKt.LIZIZ(this, C0S3S.class);
        this.e = GamoraAlsExtKt.LIZIZ(this, InterfaceC716300RwX.class);
        this.f = new C0S0Y(l, Integer.valueOf(R.drawable.__res_0x7f082591), true, null, null, 24);
        this.g = CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair(new C0S0Y(r, Integer.valueOf(R.drawable.__res_0x7f08259a), false, null, null, 28), 2), new Pair(new C0S0Y(q, Integer.valueOf(R.drawable.__res_0x7f082597), false, null, null, 28), 4)});
        try {
            InterfaceC719860S5l interfaceC719860S5l = (InterfaceC719860S5l) c680160QfLLIZIZ.getValue(this, k[0]);
            if (interfaceC719860S5l != null && (mutableLiveDataWj0 = interfaceC719860S5l.Wj0()) != null) {
                mutableLiveDataWj0.observe(fragmentActivity, this);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.sto2.con36.fam2", "obs1cle", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJI(C715870Rvq c715870Rvq) {
        boolean z;
        DuxMultiStylePrompt.Style style;
        C0S0X c0s0x;
        DuxMultiStylePrompt duxMultiStylePromptLIZJ;
        C716280RwV c716280RwVLIZ;
        if (c715870Rvq.LIZ.isSimpleRedPacketVideo() && c715870Rvq.LIZ.redPacketInfo.c2cHasPaid()) {
            z = true;
            style = DuxMultiStylePrompt.Style.ACTION_SHEET;
        } else {
            z = false;
            style = DuxMultiStylePrompt.Style.POP_OVER;
        }
        if (z) {
            c0s0x = new C0S0X(null, C739390Ssg.LIZJ(R.string.__res_0x7f110fe5), 12);
        } else if (style == DuxMultiStylePrompt.Style.ALERT_DIALOG) {
            if (c715870Rvq.LIZ.isKtvMode()) {
                c0s0x = new C0S0X(f9751t, null, 14);
            } else {
                c0s0x = new C0S0X(s, null, 14);
            }
        } else {
            c0s0x = null;
        }
        Pair pair = new Pair(new C0S0W(LIZJ(c715870Rvq, style, 2), c0s0x), style);
        C0S0W c0s0w = (C0S0W) pair.getFirst();
        DuxMultiStylePrompt.Style style2 = (DuxMultiStylePrompt.Style) pair.getSecond();
        if (style2 == DuxMultiStylePrompt.Style.POP_OVER) {
            C744800T3j c744800T3j = c715870Rvq.LJII;
            if (c744800T3j != null && (c716280RwVLIZ = C744790T3i.LIZ(c744800T3j)) != null) {
                duxMultiStylePromptLIZJ = C716270RwU.LIZ(this.c, c0s0w, c716280RwVLIZ, null);
            } else {
                return;
            }
        } else {
            duxMultiStylePromptLIZJ = C716270RwU.LIZJ(this.c, style2, c0s0w, null, null);
        }
        this.b = duxMultiStylePromptLIZJ;
        duxMultiStylePromptLIZJ.LJ(new ALambdaS489S0200000_16(this, c715870Rvq, 77));
        DuxMultiStylePrompt duxMultiStylePrompt = this.b;
        if (duxMultiStylePrompt != null) {
            duxMultiStylePrompt.LJFF(0, 0);
        }
        LJ(c715870Rvq);
    }

    @Override // X.AbstractC715900Rvt
    public final boolean LIZ(InterfaceC715850Rvo interfaceC715850Rvo) {
        String defaultCircleId;
        List<AVChallenge> challenges;
        ChallengeCenter challengeCenter;
        CommerceModel commerceModel;
        SocialData socialData;
        String shootWay;
        NearbyModel nearbyModel;
        CommentVideoModel commentVideoModel;
        C715870Rvq event = (C715870Rvq) interfaceC715850Rvo;
        Intrinsics.checkNotNullParameter(event, "event");
        VideoPublishEditModel videoPublishEditModel = event.LIZ;
        Intent intent = this.c.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        FamiliarVideoEditUtil familiarVideoEditUtil = FamiliarVideoEditUtil.LIZJ;
        if ((videoPublishEditModel != null && (commentVideoModel = videoPublishEditModel.commentVideoModel) != null && commentVideoModel.getType() == 5) || 0 != 0) {
            return false;
        }
        FamiliarVideoEditUtil familiarVideoEditUtil2 = FamiliarVideoEditUtil.LIZJ;
        if (familiarVideoEditUtil2.LIZJ()) {
            return false;
        }
        if (videoPublishEditModel != null && (nearbyModel = videoPublishEditModel.nearbyModel) != null) {
            defaultCircleId = nearbyModel.getDefaultCircleId();
        } else {
            defaultCircleId = null;
        }
        if (!TextUtils.isEmpty(defaultCircleId) || VideoPublishEditModelExt.LJJIIZI(videoPublishEditModel)) {
            return false;
        }
        if (videoPublishEditModel != null) {
            EditReportModel editReportModel = videoPublishEditModel.getEditReportModel();
            if ((editReportModel != null && (shootWay = editReportModel.getShootWay()) != null && C701330RWe.LJJIJLIJ(shootWay)) || videoPublishEditModel.isBirthdayBlessMv()) {
                return false;
            }
            challenges = videoPublishEditModel.getChallenges();
            challengeCenter = videoPublishEditModel.getChallengeCenter();
            commerceModel = videoPublishEditModel.getCommerceModel();
        } else {
            challenges = null;
            challengeCenter = null;
            commerceModel = null;
        }
        if (familiarVideoEditUtil2.LJ(challenges, challengeCenter, commerceModel)) {
            return false;
        }
        if ((videoPublishEditModel != null && videoPublishEditModel.isRealDraft()) || Intrinsics.areEqual(intent.getStringExtra("shoot_way"), "album_tab_upload")) {
            return false;
        }
        if (videoPublishEditModel != null && (socialData = videoPublishEditModel.getSocialData()) != null && socialData.getExtraSocialExpressType() == 5) {
            return false;
        }
        if (event.LIZ.isSocialExpressStory() && !event.LIZ.isQuickShareToEditPage()) {
            if (!event.LIZJ) {
                VideoPublishEditModel videoPublishEditModel2 = event.LIZ;
                if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{53, 62, 119, 66}).contains(Integer.valueOf(VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel2))) && (VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel2) != 61 || !(!LIZLLL(videoPublishEditModel2)))) {
                    return false;
                }
            }
            DuxMultiStylePrompt duxMultiStylePrompt = this.b;
            if (duxMultiStylePrompt != null && duxMultiStylePrompt.LIZLLL()) {
                return true;
            }
            DuxMultiStylePrompt.Style style = DuxMultiStylePrompt.Style.ACTION_SHEET;
            DuxMultiStylePrompt duxMultiStylePromptLIZJ = C716270RwU.LIZJ(this.c, style, new C0S0W(LIZJ(event, style, 4), null), null, null);
            this.b = duxMultiStylePromptLIZJ;
            duxMultiStylePromptLIZJ.LJ(new ALambdaS489S0200000_16(this, event, 76));
            DuxMultiStylePrompt duxMultiStylePrompt2 = this.b;
            if (duxMultiStylePrompt2 != null) {
                duxMultiStylePrompt2.LJFF(0, 0);
            }
            LJ(event);
            return true;
        }
        if (event.LIZJ) {
            DuxMultiStylePrompt duxMultiStylePrompt3 = this.b;
            if (duxMultiStylePrompt3 != null && duxMultiStylePrompt3.LIZLLL()) {
                return true;
            }
            LJI(event);
            return true;
        }
        if (event.LIZ.isSocialExpressStory()) {
            return false;
        }
        VideoPublishEditModel videoPublishEditModel3 = event.LIZ;
        List<String> list = VideoPublishEditModelExtKt.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel3, "<this>");
        if ((videoPublishEditModel3.getImportVideoCount() == 1 && TextUtils.equals(VideoPublishEditModelExtKt.LJIL(videoPublishEditModel3), UGCMonitor.TYPE_VIDEO) && TextUtils.equals(VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel3), "upload")) || LIZLLL(event.LIZ) || VideoPublishEditModelExtKt.LJLI(event.LIZ)) {
            return false;
        }
        EditUiConfigSessionReference editUiConfigSessionReference = event.LIZ.editUiConfig;
        if (editUiConfigSessionReference != null && editUiConfigSessionReference.getDisableBegForStayDialog()) {
            return false;
        }
        DuxMultiStylePrompt duxMultiStylePrompt4 = this.b;
        if (duxMultiStylePrompt4 != null && duxMultiStylePrompt4.LIZLLL()) {
            return true;
        }
        LJI(event);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(String str, VideoPublishEditModel videoPublishEditModel, Function0<Unit> function0) {
        boolean zIsLogin;
        T t2;
        InterfaceC497690JWy accountService;
        try {
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            C420420GTt c420420GTt = new C420420GTt(zIsLogin);
            T t3 = 0;
            if (zIsLogin) {
                t2 = 0;
            } else {
                C430840GoB c430840GoB = new C430840GoB();
                c430840GoB.LIZ.putString("shoot_way", videoPublishEditModel.getEditReportModel().getShootWay());
                c430840GoB.LIZ.putString("content_source", VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel));
                c430840GoB.LIZ.putString("content_type", VideoPublishEditModelExtKt.LJIL(videoPublishEditModel));
                CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(this.c, "video_edit_page", str, c430840GoB.LIZ));
                t2 = Unit.INSTANCE;
            }
            c420420GTt.LIZJ = t2;
            if (zIsLogin) {
                function0.invoke();
                t3 = Unit.INSTANCE;
            }
            c420420GTt.LIZIZ = t3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.sto2.con36.fam2", "chloganddonex", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0057 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C0S0Y> LIZJ(X.C715870Rvq r10, com.ss.android.ugc.aweme.view.DuxMultiStylePrompt.Style r11, int r12) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarEditBegForStayWorker.LIZJ(X.0Rvq, com.ss.android.ugc.aweme.view.DuxMultiStylePrompt$Style, int):java.util.List");
    }
}
