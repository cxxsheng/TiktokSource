package kotlin.jvm.internal;

import X.C05PK;
import X.C0OP7;
import X.C16NA;
import X.C16P8;
import X.C16QA;
import X.C16SM;
import X.C16SN;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1910320zhb;
import X.C1910330zhc;
import X.C1914050znc;
import X.C20529715Eu;
import X.C20685715qG;
import X.C20778616Cn;
import X.C20799516Ko;
import X.C20799716Kq;
import X.C344601Fh;
import X.C344701Fi;
import X.C345401Fp;
import X.C638110Oti;
import X.RunnableC207645167c;
import android.content.Context;
import android.net.Uri;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ec.model.response.ECCurrentPromotion;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.jedi.arch.State;
import com.bytedance.jedi.arch.ext.list.ListState;
import com.bytedance.jedi.arch.ext.list.Payload;
import com.bytedance.locallife.dito.common.model.LynxDitoModel;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.host.poi.view.PoiCityFeedDitoView;
import com.bytedance.locallife.host.poi.view.PoiGridFeedAwemeView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGood;
import com.ss.android.ugc.aweme.commerce.sdk.collection.GoodListState;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.model.PoiCollectListState;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.AlreadyOpenException;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.MessageTabPushBannerHandler;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.routercheck.SchemaCheckUtil;
import com.ss.android.ugc.aweme.socialnotice.viewmodel.LikeUserListState;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class AFLambdaS457S0000000_42 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(35);
    public final int $t;

    public static AFLambdaS457S0000000_42 get$arr$(int i) {
        AFLambdaS457S0000000_42 aFLambdaS457S0000000_42 = (AFLambdaS457S0000000_42) arr$.get(i);
        if (aFLambdaS457S0000000_42 != null) {
            return aFLambdaS457S0000000_42;
        }
        arr$.compareAndSet(i, null, new AFLambdaS457S0000000_42(i));
        return (AFLambdaS457S0000000_42) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS457S0000000_42(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        State state = (State) obj;
        Intrinsics.checkNotNullParameter(state, "$this$null");
        return state;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        if (((Throwable) obj2) == null) {
            MessageTabPushBannerHandler.Companion.LIZLLL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        List it = (List) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        C20529715Eu k = (C20529715Eu) obj;
        Intrinsics.checkNotNullParameter(k, "k");
        return k.LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        C345401Fp key = (C345401Fp) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        key.getClass();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        C344601Fh key = (C344601Fh) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        key.getClass();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        C344701Fi key = (C344701Fi) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        key.getClass();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        boolean z;
        Intrinsics.checkNotNullParameter((List) obj2, "<anonymous parameter 1>");
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C16P8(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<C16SN>(viewModel, treeNode) { // from class: X.16P9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new LynxDitoModel(viewModel, treeNode) { // from class: X.16Nm
            /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
            @Override // com.bytedance.locallife.dito.common.model.LynxDitoModel, com.bytedance.locallife.dito.model.BaseDitoModel
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LJFF() {
                /*
                    Method dump skipped, instructions count: 339
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20807116Nm.LJFF():java.lang.String");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        GoodListState inject = (GoodListState) obj;
        ListState<CollectionGood, C20799716Kq> it = (ListState) obj2;
        Intrinsics.checkNotNullParameter(inject, "$this$inject");
        Intrinsics.checkNotNullParameter(it, "it");
        return inject.copy(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        PoiCollectListState inject = (PoiCollectListState) obj;
        ListState<C05PK, Payload> it = (ListState) obj2;
        Intrinsics.checkNotNullParameter(inject, "$this$inject");
        Intrinsics.checkNotNullParameter(it, "it");
        return inject.copy(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        String longImage = (String) obj;
        QRCodeInfo qrcode = (QRCodeInfo) obj2;
        Intrinsics.checkNotNullParameter(longImage, "longImage");
        Intrinsics.checkNotNullParameter(qrcode, "qrcode");
        return new C20685715qG(longImage, qrcode);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.AFLambdaS457S0000000_42 r0, java.lang.Object r1, java.lang.Object r2) {
        /*
            java.util.List r2 = (java.util.List) r2
            java.lang.String r0 = "curV"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            if (r1 == 0) goto L17
            boolean r0 = r2.isEmpty()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L17
        L12:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L17:
            r1 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS457S0000000_42.invoke$2(kotlin.jvm.internal.AFLambdaS457S0000000_42, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        PoiSpuRateListState inject = (PoiSpuRateListState) obj;
        ListState<C20778616Cn, C20799516Ko> it = (ListState) obj2;
        Intrinsics.checkNotNullParameter(inject, "$this$inject");
        Intrinsics.checkNotNullParameter(it, "it");
        return inject.copy(inject.poiId, inject.spuId, inject.rateAwemeType, inject.poiRateAwemeResponse, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        LikeUserListState inject = (LikeUserListState) obj;
        ListState<User, C16NA> it = (ListState) obj2;
        Intrinsics.checkNotNullParameter(inject, "$this$inject");
        Intrinsics.checkNotNullParameter(it, "it");
        return inject.copy(it, inject.noticeId, inject.type);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$26(kotlin.jvm.internal.AFLambdaS457S0000000_42 r0, java.lang.Object r1, java.lang.Object r2) {
        /*
            java.util.List r2 = (java.util.List) r2
            java.lang.String r0 = "curV"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            if (r1 == 0) goto L17
            boolean r0 = r2.isEmpty()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L17
        L12:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L17:
            r1 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS457S0000000_42.invoke$26(kotlin.jvm.internal.AFLambdaS457S0000000_42, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.AFLambdaS457S0000000_42 r0, java.lang.Object r1, java.lang.Object r2) {
        /*
            java.util.List r2 = (java.util.List) r2
            java.lang.String r0 = "curV"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            if (r1 == 0) goto L17
            boolean r0 = r2.isEmpty()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L17
        L12:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L17:
            r1 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS457S0000000_42.invoke$3(kotlin.jvm.internal.AFLambdaS457S0000000_42, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C16QA(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) obj;
        C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C16QA(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        final com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel<C16SM>(viewModel, treeNode) { // from class: X.16QB
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        final com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel viewModel = (com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel) obj;
        final C1910320zhb treeNode = (C1910320zhb) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel(viewModel, treeNode) { // from class: X.16Nk
            @Override // com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel, com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel
            public final String LJFF() {
                Object objCreateFailure;
                C967790bBO c967790bBO;
                boolean zAreEqual;
                Object objCreateFailure2;
                String str;
                Map<String, String> template;
                Map<String, Object> map;
                String strLJFF = super.LJFF();
                C20807416Np c20807416Np = C20807516Nq.LIZ;
                if (C20807516Nq.LIZIZ(DitoExtUtilsKt.LJ(this.LIZ))) {
                    try {
                        objCreateFailure = (C20811116Pa) ViewModelProviders.of(this.LIZ.a).get(C20811116Pa.class);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.v.goo24", "gvholk", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Object obj3 = null;
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    C20811116Pa c20811116Pa = (C20811116Pa) objCreateFailure;
                    Map<String, C967790bBO> mapLJ = C20807516Nq.LIZ.LJ();
                    if (mapLJ != null) {
                        c967790bBO = mapLJ.get(this.LIZIZ.LIZIZ);
                    } else {
                        c967790bBO = null;
                    }
                    if (c20811116Pa != null && (map = c20811116Pa.e) != null) {
                        zAreEqual = Intrinsics.areEqual(((LinkedHashMap) map).get("use_cache_dito_page"), Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    if (zAreEqual && c967790bBO != null) {
                        try {
                            DitoNode ditoNode = this.LIZIZ.LIZ;
                            if (ditoNode != null && (template = ditoNode.getTemplate()) != null) {
                                str = template.get("url");
                            } else {
                                str = null;
                            }
                            Uri uri = Uri.parse(str);
                            String queryParameter = uri.getQueryParameter("channel");
                            String queryParameter2 = uri.getQueryParameter("bundle");
                            if (Intrinsics.areEqual(c967790bBO.LIZ(), queryParameter2) && Intrinsics.areEqual(c967790bBO.LIZIZ(), queryParameter)) {
                                objCreateFailure2 = queryParameter + '/' + queryParameter2;
                            } else {
                                objCreateFailure2 = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.tra16.goo.v.goo24", "gvholk", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                            obj3 = objCreateFailure2;
                        }
                        String str2 = (String) obj3;
                        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
                            strLJFF = this.LIZIZ.LIZIZ + '/' + str2;
                        }
                    }
                }
                C1910320zhb c1910320zhb = this.LIZIZ;
                c1910320zhb.getClass();
                if (Intrinsics.areEqual(C1910320zhb.LJIIJ(c1910320zhb), "float")) {
                    return strLJFF + this.LIZ.y.get("dito_trace_session_id");
                }
                return strLJFF;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.AFLambdaS457S0000000_42 r0, java.lang.Object r1, java.lang.Object r2) {
        /*
            java.util.List r2 = (java.util.List) r2
            java.lang.String r0 = "curV"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            if (r1 == 0) goto L17
            boolean r0 = r2.isEmpty()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L17
        L12:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L17:
            r1 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS457S0000000_42.invoke$4(kotlin.jvm.internal.AFLambdaS457S0000000_42, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        boolean z = SchemaCheckUtil.LIZ;
        ThreadPoolHelper.getIOExecutor().execute(new RunnableC207645167c((PoiBundle) obj, (String) obj2));
        return new C1914050znc();
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<unused var>");
        return new PoiGridFeedAwemeView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        final DitoViewModel viewModel = (DitoViewModel) obj;
        final C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new BaseDitoModel<Aweme>(viewModel, treeNode) { // from class: X.16KA
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewModel, treeNode);
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                Intrinsics.checkNotNullParameter(treeNode, "treeNode");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter((C1910330zhc) obj2, "<unused var>");
        return new PoiCityFeedDitoView(context, null, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        DitoViewModel viewModel = (DitoViewModel) obj;
        C1910330zhc treeNode = (C1910330zhc) obj2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        return new C16P8(viewModel, treeNode);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        ECCurrentPromotion explainCardResp = (ECCurrentPromotion) obj;
        ECCurrentPromotion relatedCardResp = (ECCurrentPromotion) obj2;
        Intrinsics.checkNotNullParameter(explainCardResp, "explainCardResp");
        Intrinsics.checkNotNullParameter(relatedCardResp, "relatedCardResp");
        ECPromotion eCPromotionLIZJ = C0OP7.LIZJ(explainCardResp);
        Boolean bool = Boolean.TRUE;
        return new C638110Oti(C0OP7.LJI(eCPromotionLIZJ, bool), C0OP7.LJI(C0OP7.LIZJ(relatedCardResp), bool));
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS457S0000000_42 aFLambdaS457S0000000_42, Object obj, Object obj2) {
        Throwable th = (Throwable) obj2;
        if (th != null && !(th instanceof AlreadyOpenException)) {
            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), "开启消息提醒失败", 0, 12);
        } else {
            C1745020vOz.LJIIIIZZ(C1740710vI2.LIZJ(), "已开启消息提醒", 0, 12);
            if (th == null) {
                MessageTabPushBannerHandler.Companion.LIZLLL();
            }
        }
        return Unit.INSTANCE;
    }
}
