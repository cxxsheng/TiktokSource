package kotlin.jvm.internal;

import X.AbstractC20719615vj;
import X.AbstractC207469160i;
import X.AnonymousClass0221;
import X.C028N;
import X.C041T;
import X.C0WZ9;
import X.C0WZB;
import X.C1015880cQx;
import X.C1016000cR9;
import X.C1350530l8i;
import X.C15L6;
import X.C15PM;
import X.C161Z;
import X.C166J;
import X.C16H1;
import X.C16HB;
import X.C16HC;
import X.C16ND;
import X.C16OA;
import X.C16OB;
import X.C16OK;
import X.C16PX;
import X.C16R8;
import X.C16RG;
import X.C16RH;
import X.C16TR;
import X.C16ZL;
import X.C1909120zff;
import X.C20648215kD;
import X.C20744015zf;
import X.C207527162o;
import X.C207621166e;
import X.C20788016Gd;
import X.C20811116Pa;
import X.C20816316Ra;
import X.C20816416Rb;
import X.C20821816Td;
import X.C21327618Rr;
import X.C929003dN;
import X.C963550b4Y;
import X.InterfaceC1902420zUr;
import X.InterfaceC1912620zlJ;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleLogic;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.pdp.aheadload.AheadLoadLynxManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.collect.component.DitoPoiCollectCardNew;
import com.ss.android.ugc.aweme.commerce.sdk.share.view.EcomActivityLynxDialog;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPanel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.plane.view.ImPlaneEntranceView;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.sparktoyguide.GuideRewardPopupKt;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView;
import com.ss.android.ugc.aweme.poi.album.model.CustomAlbumViewModel;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.photopage.fragment.PoiAlbumFragment;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.RequestStatus;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumPageActivity;
import com.ss.android.ugc.aweme.school.model.SchoolItemList;
import com.ss.android.ugc.aweme.school.select.biz.SelectSchoolModel;
import com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishExtension;
import com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView;
import com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailNewLynxView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class ALambdaS167S1100000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(C20648215kD c20648215kD, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c20648215kD;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(AbstractC207469160i abstractC207469160i, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC207469160i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(C20816316Ra c20816316Ra, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c20816316Ra;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(C20816416Rb c20816416Rb, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c20816416Rb;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(AheadLoadLynxManager aheadLoadLynxManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aheadLoadLynxManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(EcomActivityLynxDialog ecomActivityLynxDialog, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = ecomActivityLynxDialog;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(PoiUgcFlowFeedView poiUgcFlowFeedView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiUgcFlowFeedView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(CustomAlbumViewModel customAlbumViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = customAlbumViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(PoiAlbumPageActivity poiAlbumPageActivity, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiAlbumPageActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(SelectSchoolModel selectSchoolModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = selectSchoolModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(AnchorPublishExtension anchorPublishExtension, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = anchorPublishExtension;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(com.ss.android.ugc.aweme.trade.goods.aheadload.AheadLoadLynxManager aheadLoadLynxManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aheadLoadLynxManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(GoodsDetailBaseLynxView goodsDetailBaseLynxView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = goodsDetailBaseLynxView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(GoodsDetailNewLynxView goodsDetailNewLynxView, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = goodsDetailNewLynxView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(String str, CommentTitleLogic commentTitleLogic, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = commentTitleLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS167S1100000_42(Function1 function1, Function1<? super AbstractC20719615vj, Unit> function12, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        ToolUtils.openInstalledApp((Context) aLambdaS167S1100000_42.l1, aLambdaS167S1100000_42.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        ImPlaneEntranceView it = (ImPlaneEntranceView) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getFirstTabId(), aLambdaS167S1100000_42.s0)) {
            ((Ref.BooleanRef) aLambdaS167S1100000_42.l1).element = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        EventBusWrapper.post(new C20788016Gd(RequestStatus.FAIL, ((Throwable) obj).getMessage()));
        ((AlbumPageModel) aLambdaS167S1100000_42.l1).LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        LynxLoadConfig load = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        load.setInitData(((PoiAlbumPageActivity) aLambdaS167S1100000_42.l1).Z3(aLambdaS167S1100000_42.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS167S1100000_42.l1).invoke(C21327618Rr.LIZIZ(0, 12, aLambdaS167S1100000_42.s0, "create scanner error"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C20648215kD c20648215kD = (C20648215kD) aLambdaS167S1100000_42.l1;
        if (c20648215kD != null) {
            C20648215kD.LIZIZ(c20648215kD, "share_link_short_link", null, 6);
        }
        return aLambdaS167S1100000_42.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C20648215kD c20648215kD = (C20648215kD) aLambdaS167S1100000_42.l1;
        if (c20648215kD != null) {
            C20648215kD.LIZIZ(c20648215kD, "share_link_short_link", null, 6);
        }
        return aLambdaS167S1100000_42.s0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS167S1100000_42 r3, java.lang.Object r4) {
        /*
            com.bytedance.android.ec.model.response.ECCurrentPromotion r4 = (com.bytedance.android.ec.model.response.ECCurrentPromotion) r4
            java.lang.String r0 = "apiData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.List r0 = r4.getPromotions()
            int r0 = r0.size()
            r2 = 0
            if (r0 <= 0) goto L2e
            com.bytedance.android.ec.model.response.ECPromotion r1 = X.C0OP7.LIZJ(r4)
            if (r1 == 0) goto L2e
            java.lang.String r0 = r3.s0
            r1.opType = r0
            if (r1 == 0) goto L2e
            int r0 = r1.statusCode
            if (r0 != 0) goto L2e
            java.lang.Object r0 = r3.l1
            X.0zUr r0 = (X.InterfaceC1902420zUr) r0
            if (r0 == 0) goto L2b
            r0.onSuccess(r1)
        L2b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2e:
            java.lang.Object r0 = r3.l1
            X.0zUr r0 = (X.InterfaceC1902420zUr) r0
            if (r0 == 0) goto L2b
            r0.onError(r2)
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS167S1100000_42.invoke$0(kotlin.jvm.internal.ALambdaS167S1100000_42, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        String string;
        C15PM setState = (C15PM) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String str = aLambdaS167S1100000_42.s0;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            string = aLambdaS167S1100000_42.s0;
        } else {
            Context contextLJFF = ((CommentTitleLogic) aLambdaS167S1100000_42.l1).LJFF();
            if (contextLJFF == null) {
                string = "";
            } else {
                string = ResourceHelper.Companion.getString(contextLJFF, R.string.__res_0x7f11276e, new Object[0]);
            }
        }
        return C15PM.LIZ(setState, null, null, null, string, 7);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        IMUser imUser = (IMUser) obj;
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        GuideRewardPopupKt.LIZIZ(new C15L6(aLambdaS167S1100000_42.s0, true, imUser.getAvatarThumb(), imUser.getNickname()), (Function1) aLambdaS167S1100000_42.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        ((CustomAlbumViewModel) aLambdaS167S1100000_42.l1).k.put(aLambdaS167S1100000_42.s0, CustomAlbumViewModel.RequestStatus.FAIL);
        ((CustomAlbumViewModel) aLambdaS167S1100000_42.l1).j.setValue(aLambdaS167S1100000_42.s0);
        CustomAlbumViewModel customAlbumViewModel = (CustomAlbumViewModel) aLambdaS167S1100000_42.l1;
        String strValueOf = String.valueOf(((Throwable) obj).getMessage());
        customAlbumViewModel.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        customAlbumViewModel.l = strValueOf;
        ((CustomAlbumViewModel) aLambdaS167S1100000_42.l1).i.put(aLambdaS167S1100000_42.s0, Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS167S1100000_42 r3, java.lang.Object r4) {
        /*
            com.bytedance.locallife.cube.api.config.CubeConfig r4 = (com.bytedance.locallife.cube.api.config.CubeConfig) r4
            java.lang.String r0 = "$this$getAheadLoadedLynxDelegate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.locallife.cube.api.config.LynxLoadConfig r2 = r4.getLynxLoadConfig()
            java.lang.Object r1 = r3.l1
            com.bytedance.locallife.pdp.aheadload.AheadLoadLynxManager r1 = (com.bytedance.locallife.pdp.aheadload.AheadLoadLynxManager) r1
            java.lang.String r0 = r3.s0
            java.util.Map r1 = r1.LIZIZ(r0)
            java.util.Map r0 = r2.getCustomGlobalProps()
            if (r0 == 0) goto L22
            r0.putAll(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L25
        L22:
            r2.setCustomGlobalProps(r1)
        L25:
            X.0zq2 r1 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJIL()
            com.bytedance.locallife.cube.api.config.LynxInitConfig r0 = r4.getLynxInitConfig()
            r1.LIZIZ(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS167S1100000_42.invoke$2(kotlin.jvm.internal.ALambdaS167S1100000_42, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        CubeConfig getAheadLoadedLynxDelegate = (CubeConfig) obj;
        Intrinsics.checkNotNullParameter(getAheadLoadedLynxDelegate, "$this$getAheadLoadedLynxDelegate");
        LynxLoadConfig lynxLoadConfig = getAheadLoadedLynxDelegate.getLynxLoadConfig();
        Map<String, Object> mapLIZJ = ((com.ss.android.ugc.aweme.trade.goods.aheadload.AheadLoadLynxManager) aLambdaS167S1100000_42.l1).LIZJ(aLambdaS167S1100000_42.s0);
        Map<String, Object> customGlobalProps = lynxLoadConfig.getCustomGlobalProps();
        if (customGlobalProps != null) {
            customGlobalProps.putAll(mapLIZJ);
        } else {
            lynxLoadConfig.setCustomGlobalProps(mapLIZJ);
        }
        C16R8.LIZ(getAheadLoadedLynxDelegate.getLynxInitConfig());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        C207527162o c207527162oLIZJ;
        String str;
        EventMapBuilder mobClick = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(mobClick, "$this$mobClick");
        mobClick.appendParam("click_area", aLambdaS167S1100000_42.s0);
        C929003dN model = ((DitoPoiCollectCardNew) aLambdaS167S1100000_42.l1).getModel();
        if (model != null && (c207527162oLIZJ = model.LIZJ()) != null) {
            if (c207527162oLIZJ.LJIIJJI()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            mobClick.appendParam("is_highlight", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        String clickFrom = (String) obj;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        ((EcomActivityLynxDialog) aLambdaS167S1100000_42.l1).reportClick(clickFrom);
        EcomActivityLynxDialog ecomActivityLynxDialog = (EcomActivityLynxDialog) aLambdaS167S1100000_42.l1;
        C1350530l8i.LIZIZ("go", ecomActivityLynxDialog.schema, aLambdaS167S1100000_42.s0, ecomActivityLynxDialog.type, null, "open");
        ((EcomActivityLynxDialog) aLambdaS167S1100000_42.l1).goToReport();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        String clickFrom = (String) obj;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        ((EcomActivityLynxDialog) aLambdaS167S1100000_42.l1).reportClick(clickFrom);
        EcomActivityLynxDialog ecomActivityLynxDialog = (EcomActivityLynxDialog) aLambdaS167S1100000_42.l1;
        C1350530l8i.LIZIZ("cross", ecomActivityLynxDialog.schema, aLambdaS167S1100000_42.s0, ecomActivityLynxDialog.type, null, "close");
        ((EcomActivityLynxDialog) aLambdaS167S1100000_42.l1).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        String clickFrom = (String) obj;
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        ((EcomActivityLynxDialog) aLambdaS167S1100000_42.l1).reportClick(clickFrom);
        EcomActivityLynxDialog ecomActivityLynxDialog = (EcomActivityLynxDialog) aLambdaS167S1100000_42.l1;
        C1350530l8i.LIZIZ("go", ecomActivityLynxDialog.schema, aLambdaS167S1100000_42.s0, ecomActivityLynxDialog.type, null, "open");
        ((EcomActivityLynxDialog) aLambdaS167S1100000_42.l1).goToPage(clickFrom);
        ((EcomActivityLynxDialog) aLambdaS167S1100000_42.l1).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        ((AbstractC207469160i) aLambdaS167S1100000_42.l1).getClass();
        ((AbstractC207469160i) aLambdaS167S1100000_42.l1).LIZ(aLambdaS167S1100000_42.s0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCollectFailed: ");
        sb.append(((AbstractC207469160i) aLambdaS167S1100000_42.l1).LIZ.poiName);
        ALog.e("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb), (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        PoiUgcFeedItem poiUgcFeedItemLIZJ;
        C1015880cQx with = (C1015880cQx) obj;
        Intrinsics.checkNotNullParameter(with, "$this$with");
        PoiUgcFlowFeedView poiUgcFlowFeedView = (PoiUgcFlowFeedView) aLambdaS167S1100000_42.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("c9108.d");
        PoiUgcFlowFeedView poiUgcFlowFeedView2 = (PoiUgcFlowFeedView) aLambdaS167S1100000_42.l1;
        C1909120zff model = poiUgcFlowFeedView2.getModel();
        if (model != null) {
            poiUgcFeedItemLIZJ = model.LIZJ();
        } else {
            poiUgcFeedItemLIZJ = null;
        }
        sb.append(poiUgcFlowFeedView2.LJJLJLI(poiUgcFeedItemLIZJ));
        sb.append('_');
        sb.append(aLambdaS167S1100000_42.s0);
        C1015880cQx.LIZ(with, poiUgcFlowFeedView, StringBuilderCache.release(sb), false, false, 24);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        SelectSchoolModel selectSchoolModel;
        C16ND c16nd;
        SchoolItemList res = (SchoolItemList) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        SelectSchoolModel selectSchoolModel2 = (SelectSchoolModel) aLambdaS167S1100000_42.l1;
        selectSchoolModel2.LIZJ = false;
        selectSchoolModel2.LIZLLL = res.getCursor();
        SelectSchoolModel selectSchoolModel3 = (SelectSchoolModel) aLambdaS167S1100000_42.l1;
        int i = selectSchoolModel3.LIZIZ;
        boolean z = true;
        if (i == 1) {
            C16ND c16nd2 = selectSchoolModel3.LJFF;
            if (c16nd2 != null) {
                c16nd2.LIZIZ(selectSchoolModel3.LIZ(true, res.LJJLIIIJLJLI(), res.LJJLIIIJLLLLLLLZ(), StringUtilsKt.isNonNullOrEmpty(aLambdaS167S1100000_42.s0)), res.getHasMore());
            }
        } else {
            selectSchoolModel3.getClass();
            if (i == 2 && (c16nd = (selectSchoolModel = (SelectSchoolModel) aLambdaS167S1100000_42.l1).LJFF) != null) {
                List<C1016000cR9> listLJJLIIIJLJLI = res.LJJLIIIJLJLI();
                List<C1016000cR9> listLJJLIIIJLLLLLLLZ = res.LJJLIIIJLLLLLLLZ();
                String str = aLambdaS167S1100000_42.s0;
                if (str != null && str.length() != 0) {
                    z = false;
                }
                c16nd.LIZ(selectSchoolModel.LIZ(false, listLJJLIIIJLJLI, listLJJLIIIJLLLLLLLZ, z), res.getHasMore());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            AnchorPanel anchorPanel = ((AnchorPublishExtension) aLambdaS167S1100000_42.l1).p;
            if (anchorPanel != null) {
                anchorPanel.dismiss();
            }
            C16ZL c16zl = C16ZL.LIZ;
            Context context = ((AnchorPublishExtension) aLambdaS167S1100000_42.l1).LJIILLIIL().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            List<AnchorPublishStruct> listLJIIIZ = ((AnchorPublishExtension) aLambdaS167S1100000_42.l1).LJIIIZ();
            AnchorPublishStruct anchorPublishStruct = null;
            if (listLJIIIZ != null) {
                Iterator<T> it = listLJIIIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.LIVE_RESERVATION.getTYPE()) {
                        anchorPublishStruct = next;
                        break;
                    }
                }
                anchorPublishStruct = anchorPublishStruct;
            }
            AFLambdaS340S0000000_42 aFLambdaS340S0000000_42 = AFLambdaS340S0000000_42.get$arr$(213);
            c16zl.getClass();
            C16ZL.LIZJ(context, null, anchorPublishStruct, aFLambdaS340S0000000_42);
        } else {
            DmtToast.makeNeutralToast(((AnchorPublishExtension) aLambdaS167S1100000_42.l1).LJIILLIIL().getContext(), aLambdaS167S1100000_42.s0).show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCollectSuccess: ");
        sb.append(aLambdaS167S1100000_42.s0);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb));
        AbstractC207469160i abstractC207469160i = (AbstractC207469160i) aLambdaS167S1100000_42.l1;
        abstractC207469160i.LIZ.setCollectStatus(abstractC207469160i.LIZIZ);
        AbstractC207469160i abstractC207469160i2 = (AbstractC207469160i) aLambdaS167S1100000_42.l1;
        abstractC207469160i2.LIZIZ(abstractC207469160i2.LIZIZ, aLambdaS167S1100000_42.s0);
        AbstractC207469160i abstractC207469160i3 = (AbstractC207469160i) aLambdaS167S1100000_42.l1;
        EventBusWrapper.post(new C20744015zf(abstractC207469160i3.LIZIZ, abstractC207469160i3.LIZ, 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        C16OK c16ok;
        String str;
        C963550b4Y it = (C963550b4Y) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Set<String> setKeySet = it.LIZ.keySet();
        GoodsDetailBaseLynxView goodsDetailBaseLynxView = (GoodsDetailBaseLynxView) aLambdaS167S1100000_42.l1;
        String str2 = aLambdaS167S1100000_42.s0;
        for (Object obj2 : setKeySet) {
            if (!C20821816Td.LIZ(goodsDetailBaseLynxView.getPage().getFragment()) && Intrinsics.areEqual(obj2, AnonymousClass0221.LIZ(str2)) && (c16ok = it.LIZ.get(obj2)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preRequestLiveData: ");
                sb.append(ThreadMethodProxy.currentThread());
                sb.append(" - ");
                ?? model = goodsDetailBaseLynxView.getModel();
                if (model != 0) {
                    str = model.LIZIZ.LIZIZ;
                } else {
                    str = null;
                }
                sb.append(str);
                ALog.i("GoodsDetailLynxView", StringBuilderCache.release(sb));
                if (goodsDetailBaseLynxView.o3) {
                    C16TR c16trE5 = goodsDetailBaseLynxView.getPage().E5();
                    if (c16trE5 != null) {
                        c16trE5.LIZ(goodsDetailBaseLynxView.getDitoViewModel(), goodsDetailBaseLynxView.getDelegate(), (LynxDitoModel) goodsDetailBaseLynxView.getModel(), c16ok);
                    }
                    goodsDetailBaseLynxView.C3 = null;
                } else {
                    goodsDetailBaseLynxView.C3 = c16ok;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        C16OK c16ok;
        String str;
        C963550b4Y it = (C963550b4Y) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Set<String> setKeySet = it.LIZ.keySet();
        GoodsDetailNewLynxView goodsDetailNewLynxView = (GoodsDetailNewLynxView) aLambdaS167S1100000_42.l1;
        String str2 = aLambdaS167S1100000_42.s0;
        for (Object obj2 : setKeySet) {
            if (!C20821816Td.LIZ(goodsDetailNewLynxView.T2.getFragment()) && Intrinsics.areEqual(obj2, AnonymousClass0221.LIZ(str2)) && (c16ok = it.LIZ.get(obj2)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preRequestLiveData: ");
                sb.append(ThreadMethodProxy.currentThread());
                sb.append(" - ");
                ?? model = goodsDetailNewLynxView.getModel();
                if (model != 0) {
                    str = model.LIZIZ.LIZIZ;
                } else {
                    str = null;
                }
                sb.append(str);
                ALog.i("GoodsDetailNewLynxView", StringBuilderCache.release(sb));
                if (goodsDetailNewLynxView.L0) {
                    C16TR c16trE5 = goodsDetailNewLynxView.T2.E5();
                    if (c16trE5 != null) {
                        c16trE5.LIZ(goodsDetailNewLynxView.getDitoViewModel(), goodsDetailNewLynxView.getDelegate(), (LynxDitoModel) goodsDetailNewLynxView.getModel(), c16ok);
                    }
                    goodsDetailNewLynxView.P0 = null;
                } else {
                    goodsDetailNewLynxView.P0 = c16ok;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        C16RH c16rh;
        C20811116Pa c20811116PaZ4;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleCollectButton click current isCollected=");
        sb.append(((C20816316Ra) aLambdaS167S1100000_42.l1).g2);
        ALog.i("GoodsDetailCollect", StringBuilderCache.release(sb));
        C16OA trackResponder = ((C20816316Ra) aLambdaS167S1100000_42.l1).x;
        Intrinsics.checkNotNullParameter(trackResponder, "trackResponder");
        Map<String, String> mapLIZ = trackResponder.LIZ();
        String[] strArr = {"poi_id", "product_id", "poi_enter_page", "poi_enter_method", "enter_from_merge", "detail_enter_page", "detail_enter_method", "personal_enter_page", "personal_enter_method"};
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        do {
            String str = strArr[i];
            String str2 = mapLIZ.get(str);
            if (str2 != null) {
                linkedHashMap.put(str, str2);
            }
            i++;
        } while (i < 9);
        if (AccountProxyService.userService().isLogin()) {
            if (C041T.LIZ(((C20816316Ra) aLambdaS167S1100000_42.l1).b1) && (c16rh = ((C20816316Ra) aLambdaS167S1100000_42.l1).w) != null && (c20811116PaZ4 = c16rh.z4()) != null) {
                c20811116PaZ4.Yk1(((C20816316Ra) aLambdaS167S1100000_42.l1).b1, aLambdaS167S1100000_42.s0, linkedHashMap, !r0.g2);
            }
        } else {
            Context context = ((C20816316Ra) aLambdaS167S1100000_42.l1).getContext();
            final C20816316Ra c20816316Ra = (C20816316Ra) aLambdaS167S1100000_42.l1;
            final String str3 = aLambdaS167S1100000_42.s0;
            AccountProxyService.showLogin(context, "", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.16R4
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    C16RH c16rh2;
                    C20811116Pa c20811116PaZ42;
                    if (C041T.LIZ(c20816316Ra.b1) && (c16rh2 = c20816316Ra.w) != null && (c20811116PaZ42 = c16rh2.z4()) != null) {
                        c20811116PaZ42.Yk1(c20816316Ra.b1, str3, linkedHashMap, !r0.g2);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        C16RG c16rg;
        C16PX c16pxZ4;
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleCollectButton click current isCollected=");
            sb.append(((C20816416Rb) aLambdaS167S1100000_42.l1).n4);
            interfaceC1912620zlJLJIIIIZZ.i("GoodsDetailCollect", StringBuilderCache.release(sb));
        }
        C16OB trackResponder = ((C20816416Rb) aLambdaS167S1100000_42.l1).T;
        Intrinsics.checkNotNullParameter(trackResponder, "trackResponder");
        Map<String, String> mapLIZ = trackResponder.LIZ();
        String[] strArr = {"poi_id", "product_id", "poi_enter_page", "poi_enter_method", "enter_from_merge", "detail_enter_page", "detail_enter_method", "personal_enter_page", "personal_enter_method"};
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        do {
            String str = strArr[i];
            String str2 = mapLIZ.get(str);
            if (str2 != null) {
                linkedHashMap.put(str, str2);
            }
            i++;
        } while (i < 9);
        if (HostServiceUtilsKt.LJI().isLogin()) {
            if (C028N.LIZ(((C20816416Rb) aLambdaS167S1100000_42.l1).H2) && (c16rg = ((C20816416Rb) aLambdaS167S1100000_42.l1).S) != null && (c16pxZ4 = c16rg.z4()) != null) {
                c16pxZ4.Yk1(((C20816416Rb) aLambdaS167S1100000_42.l1).H2, aLambdaS167S1100000_42.s0, linkedHashMap, !r0.n4);
            }
        } else {
            C166J c166jLJI = HostServiceUtilsKt.LJI();
            Context context = ((C20816416Rb) aLambdaS167S1100000_42.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            final C20816416Rb c20816416Rb = (C20816416Rb) aLambdaS167S1100000_42.l1;
            final String str3 = aLambdaS167S1100000_42.s0;
            c166jLJI.LIZ(context, "", "", new C161Z() { // from class: X.16R3
                @Override // X.C161Z
                public final void LIZ() {
                }

                @Override // X.C161Z
                public final void onResultOK() {
                    C16RG c16rg2;
                    C16PX c16pxZ42;
                    if (C028N.LIZ(c20816416Rb.H2) && (c16rg2 = c20816416Rb.S) != null && (c16pxZ42 = c16rg2.z4()) != null) {
                        c16pxZ42.Yk1(c20816416Rb.H2, str3, linkedHashMap, !r0.n4);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        HashMap<String, CustomAlbumViewModel.RequestStatus> map;
        CustomAlbumViewModel.RequestStatus requestStatus;
        String str;
        HashMap<String, AlbumPageInfo> map2;
        AlbumPageInfo albumPageInfo;
        int size;
        C0WZB c0wzb;
        List<T> list;
        List<T> list2;
        if (((String) obj).equals(aLambdaS167S1100000_42.s0)) {
            CustomAlbumViewModel customAlbumViewModel = ((C16HC) aLambdaS167S1100000_42.l1).d;
            String str2 = null;
            if (customAlbumViewModel != null && (map = customAlbumViewModel.k) != null && (requestStatus = map.get(aLambdaS167S1100000_42.s0)) != null) {
                int i = C16HB.LIZ[requestStatus.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            ((C16HC) aLambdaS167S1100000_42.l1)._$_findCachedViewById(R.id.jjs).setVisibility(8);
                            ((C16HC) aLambdaS167S1100000_42.l1)._$_findCachedViewById(R.id.ah6).setVisibility(0);
                            CustomAlbumViewModel customAlbumViewModel2 = ((C16HC) aLambdaS167S1100000_42.l1).d;
                            if (customAlbumViewModel2 != null && (map2 = customAlbumViewModel2.h) != null && (albumPageInfo = map2.get(aLambdaS167S1100000_42.s0)) != null) {
                                C16HC c16hc = (C16HC) aLambdaS167S1100000_42.l1;
                                List<PhotoData> photoData = albumPageInfo.getPhotoData();
                                if (photoData != null) {
                                    C0WZB c0wzb2 = c16hc.g;
                                    if (c0wzb2 != null && c0wzb2.mItems == null && c0wzb2 != null) {
                                        c0wzb2.setData(new ArrayList());
                                    }
                                    C0WZB c0wzb3 = c16hc.g;
                                    if (c0wzb3 != null && (list2 = c0wzb3.mItems) != 0) {
                                        size = list2.size();
                                    } else {
                                        size = 0;
                                    }
                                    int size2 = photoData.size();
                                    if (size2 > size) {
                                        int size3 = photoData.size();
                                        for (int i2 = 0; i2 < size3; i2++) {
                                            if (i2 >= size && (c0wzb = c16hc.g) != null && (list = c0wzb.mItems) != 0) {
                                                final PhotoData photoData2 = photoData.get(i2);
                                                list.add(new Object(photoData2) { // from class: X.0WZD
                                                    public final int LIZ;
                                                    public final Object LIZIZ;

                                                    public final Object[] LIZ() {
                                                        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
                                                    }

                                                    public final boolean equals(Object obj2) {
                                                        if (this == obj2) {
                                                            return true;
                                                        }
                                                        if (obj2 instanceof C0WZD) {
                                                            return CheckNpe.checkEqual(((C0WZD) obj2).LIZ(), LIZ());
                                                        }
                                                        return false;
                                                    }

                                                    public final int hashCode() {
                                                        return Objects.hash(LIZ());
                                                    }

                                                    public final String toString() {
                                                        return CheckNpe.toStringFormat("PictureRecyclerViewAdapter$AlbumData:%s,%s", LIZ());
                                                    }

                                                    {
                                                        Intrinsics.checkNotNullParameter(photoData2, "data");
                                                        this.LIZ = 0;
                                                        this.LIZIZ = photoData2;
                                                    }
                                                });
                                            }
                                        }
                                        C0WZB c0wzb4 = c16hc.g;
                                        if (c0wzb4 != null) {
                                            c0wzb4.notifyItemRangeChanged(size, size2 - size);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        C16HC c16hc2 = (C16HC) aLambdaS167S1100000_42.l1;
                        if (c16hc2.f == 1) {
                            ((DmtStatusView) c16hc2._$_findCachedViewById(R.id.jjs)).showLoading();
                        }
                    }
                } else {
                    C16HC c16hc3 = (C16HC) aLambdaS167S1100000_42.l1;
                    if (c16hc3.f == 1) {
                        ((DmtStatusView) c16hc3._$_findCachedViewById(R.id.jjs)).showError();
                    } else {
                        CustomAlbumViewModel customAlbumViewModel3 = c16hc3.d;
                        if (customAlbumViewModel3 != null) {
                            str = customAlbumViewModel3.l;
                        } else {
                            str = null;
                        }
                        if (C041T.LIZ(str)) {
                            Context context = ((C16HC) aLambdaS167S1100000_42.l1).getContext();
                            CustomAlbumViewModel customAlbumViewModel4 = ((C16HC) aLambdaS167S1100000_42.l1).d;
                            if (customAlbumViewModel4 != null) {
                                str2 = customAlbumViewModel4.l;
                            }
                            DmtToast.makeNeutralToast(context, str2).show();
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS167S1100000_42 aLambdaS167S1100000_42, Object obj) {
        HashMap<String, RequestStatus> map;
        RequestStatus requestStatus;
        String str;
        HashMap<String, AlbumPageInfo> map2;
        AlbumPageInfo albumPageInfo;
        int size;
        RecyclerView recyclerView;
        C0WZ9 c0wz9;
        List<T> list;
        List<T> list2;
        if (((String) obj).equals(aLambdaS167S1100000_42.s0)) {
            C16H1 c16h1 = ((PoiAlbumFragment) aLambdaS167S1100000_42.l1).d;
            String str2 = null;
            if (c16h1 != null && (map = c16h1.u) != null && (requestStatus = map.get(aLambdaS167S1100000_42.s0)) != null) {
                int i = C207621166e.LIZ[requestStatus.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            ((PoiAlbumFragment) aLambdaS167S1100000_42.l1)._$_findCachedViewById(R.id.jjs).setVisibility(8);
                            ((PoiAlbumFragment) aLambdaS167S1100000_42.l1)._$_findCachedViewById(R.id.ah6).setVisibility(0);
                            C16H1 c16h12 = ((PoiAlbumFragment) aLambdaS167S1100000_42.l1).d;
                            if (c16h12 != null && (map2 = c16h12.k) != null && (albumPageInfo = map2.get(aLambdaS167S1100000_42.s0)) != null) {
                                final PoiAlbumFragment poiAlbumFragment = (PoiAlbumFragment) aLambdaS167S1100000_42.l1;
                                List<PhotoData> photoData = albumPageInfo.getPhotoData();
                                if (photoData != null) {
                                    C0WZ9 c0wz92 = poiAlbumFragment.g;
                                    if (c0wz92 != null && c0wz92.mItems == null && c0wz92 != null) {
                                        c0wz92.setData(new ArrayList());
                                    }
                                    C0WZ9 c0wz93 = poiAlbumFragment.g;
                                    if (c0wz93 != null && (list2 = c0wz93.mItems) != 0) {
                                        size = list2.size();
                                    } else {
                                        size = 0;
                                    }
                                    int size2 = photoData.size();
                                    if (size2 > size) {
                                        int size3 = photoData.size();
                                        for (int i2 = 0; i2 < size3; i2++) {
                                            if (i2 >= size && (c0wz9 = poiAlbumFragment.g) != null && (list = c0wz9.mItems) != 0) {
                                                list.add(photoData.get(i2));
                                            }
                                        }
                                        C0WZ9 c0wz94 = poiAlbumFragment.g;
                                        if (c0wz94 != null) {
                                            c0wz94.notifyItemRangeChanged(size, size2 - size);
                                        }
                                        final int i3 = poiAlbumFragment.f11734m;
                                        if (i3 > 0 && !poiAlbumFragment.n && (recyclerView = poiAlbumFragment.e) != null) {
                                            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.16HK
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    LinearLayoutManager linearLayoutManager;
                                                    int top;
                                                    RecyclerView recyclerView2;
                                                    RecyclerView recyclerView3 = poiAlbumFragment.e;
                                                    RecyclerView.LayoutManager layoutManager = null;
                                                    if (recyclerView3 != null) {
                                                        layoutManager = recyclerView3.getLayoutManager();
                                                    }
                                                    if ((layoutManager instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                                                        PoiAlbumFragment poiAlbumFragment2 = poiAlbumFragment;
                                                        int i4 = i3;
                                                        if (!poiAlbumFragment2.n) {
                                                            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                                                            View childAt = linearLayoutManager.getChildAt(iFindFirstVisibleItemPosition);
                                                            if (childAt != null) {
                                                                int top2 = childAt.getTop();
                                                                View childAt2 = linearLayoutManager.getChildAt(iFindFirstVisibleItemPosition + 2);
                                                                if (childAt2 != null) {
                                                                    top = childAt2.getTop();
                                                                } else {
                                                                    top = 0;
                                                                }
                                                                int i5 = ((((i4 - iFindFirstVisibleItemPosition) / 2) * (top - top2)) + top2) - 50;
                                                                if (i5 > 0 && (recyclerView2 = poiAlbumFragment2.e) != null) {
                                                                    recyclerView2.smoothScrollBy(0, i5);
                                                                }
                                                            }
                                                            poiAlbumFragment2.n = true;
                                                        }
                                                    }
                                                }
                                            });
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        PoiAlbumFragment poiAlbumFragment2 = (PoiAlbumFragment) aLambdaS167S1100000_42.l1;
                        if (poiAlbumFragment2.f == 1) {
                            ((DmtStatusView) poiAlbumFragment2._$_findCachedViewById(R.id.jjs)).showLoading();
                        }
                    }
                } else {
                    PoiAlbumFragment poiAlbumFragment3 = (PoiAlbumFragment) aLambdaS167S1100000_42.l1;
                    if (poiAlbumFragment3.f == 1) {
                        ((DmtStatusView) poiAlbumFragment3._$_findCachedViewById(R.id.jjs)).showError();
                    } else {
                        C16H1 c16h13 = poiAlbumFragment3.d;
                        if (c16h13 != null) {
                            str = c16h13.v;
                        } else {
                            str = null;
                        }
                        if (C041T.LIZ(str)) {
                            Context context = ((PoiAlbumFragment) aLambdaS167S1100000_42.l1).getContext();
                            C16H1 c16h14 = ((PoiAlbumFragment) aLambdaS167S1100000_42.l1).d;
                            if (c16h14 != null) {
                                str2 = c16h14.v;
                            }
                            DmtToast.makeNeutralToast(context, str2).show();
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS167S1100000_42(String str, String str2, InterfaceC1902420zUr<ECPromotion> interfaceC1902420zUr) {
        super(1);
        this.$t = interfaceC1902420zUr;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(String str, AbstractC207469160i abstractC207469160i, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = abstractC207469160i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(String str, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(String str, C16HC c16hc, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = c16hc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(String str, DitoPoiCollectCardNew ditoPoiCollectCardNew, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = ditoPoiCollectCardNew;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(String str, AlbumPageModel albumPageModel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = albumPageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1100000_42(String str, PoiAlbumFragment poiAlbumFragment, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = poiAlbumFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS167S1100000_42(String str, String str2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }
}
