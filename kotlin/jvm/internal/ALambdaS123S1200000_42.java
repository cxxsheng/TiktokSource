package kotlin.jvm.internal;

import X.C028L;
import X.C028M;
import X.C1081320e8V;
import X.C1094410eTc;
import X.C10EW;
import X.C10EY;
import X.C1349230l6c;
import X.C1349240l6d;
import X.C14PZ;
import X.C14UP;
import X.C15PM;
import X.C16H1;
import X.C16H2;
import X.C16P8;
import X.C16QA;
import X.C16SJ;
import X.C16SK;
import X.C16SM;
import X.C16SN;
import X.C16SV;
import X.C16SW;
import X.C192270103t;
import X.C20583415Zl;
import X.C20664215mn;
import X.C20670515no;
import X.C20686815qR;
import X.C20687115qU;
import X.C20687215qV;
import X.C20688115qe;
import X.C20688215qf;
import X.C20688315qg;
import X.C20788016Gd;
import X.C20816316Ra;
import X.C20816416Rb;
import X.C785430Ukk;
import X.C785440Ukl;
import X.InterfaceC20692015rH;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.impl.inner.BstInnerService;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleLogic;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.presenter.LearningBookDetailTitleBarPresenter;
import com.bytedance.ies.ugc.aweme.book.book.share.BookSharePackage;
import com.bytedance.ies.ugc.aweme.book.book.share.ShareToDailyChannel;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.streak.fake.process.FakeProcessor;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageModel;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumStruct;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.photopage.model.RequestStatus;
import com.ss.android.ugc.aweme.search.vision.share.ShareItemAction;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.setting.model.WebShareMode;
import com.ss.android.ugc.aweme.share.CommandShareParams;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.util.MicroAppPublishHelper;
import com.ss.android.ugc.aweme.trade.goods.share.PoiGoodsShareHandle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ALambdaS123S1200000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1200000_42(C16H1 c16h1, String str, AlbumPageModel albumPageModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = c16h1;
        this.s0 = str;
        this.l2 = albumPageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1200000_42(C20816316Ra c20816316Ra, C20688115qe c20688115qe, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = c20816316Ra;
        this.l1 = c20688115qe;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1200000_42(C20816416Rb c20816416Rb, C20688215qf c20688215qf, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = c20816416Rb;
        this.l1 = c20688215qf;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS123S1200000_42(Activity activity, Activity activity2, String str, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = activity;
        this.s0 = activity2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1200000_42(ShareItemAction shareItemAction, Activity activity, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = shareItemAction;
        this.l1 = activity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS123S1200000_42(Function1 function1, Function1<? super AnchorTransData, Unit> function12, AnchorTransData anchorTransData, String str) {
        super(1);
        this.$t = str;
        this.l2 = function1;
        this.l1 = function12;
        this.s0 = anchorTransData;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        String reason = (String) obj;
        Intrinsics.checkNotNullParameter(reason, "reason");
        ((Function1) aLambdaS123S1200000_42.l2).invoke((AnchorTransData) aLambdaS123S1200000_42.l1);
        MicroAppPublishHelper.LIZIZ((AnchorTransData) aLambdaS123S1200000_42.l1, aLambdaS123S1200000_42.s0, true, reason, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        PushGuideManager.LJIILJJIL(PushGuideManager.LIZ, (PushGuide) aLambdaS123S1200000_42.l1, "close", (Integer) aLambdaS123S1200000_42.l2, (String) obj, aLambdaS123S1200000_42.s0, null, null, 96);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) throws JSONException {
        JSONObject jSONObject = (JSONObject) obj;
        String str = aLambdaS123S1200000_42.s0;
        if (str != null && str.length() != 0) {
            jSONObject.put("bst_btm", aLambdaS123S1200000_42.s0);
        }
        ((BstInnerService) aLambdaS123S1200000_42.l2).appendCurPageInfo(jSONObject);
        ((Function1) aLambdaS123S1200000_42.l1).invoke(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        String string;
        C15PM setState = (C15PM) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String str = aLambdaS123S1200000_42.s0;
        View view = (View) aLambdaS123S1200000_42.l1;
        Context contextLJFF = ((CommentTitleLogic) aLambdaS123S1200000_42.l2).LJFF();
        if (contextLJFF == null) {
            string = "";
        } else {
            string = ResourceHelper.Companion.getString(contextLJFF, R.string.__res_0x7f11276e, new Object[0]);
        }
        return C15PM.LIZ(setState, str, view, null, string, 4);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Activity activity = (Activity) aLambdaS123S1200000_42.l1;
            String channelKey = aLambdaS123S1200000_42.s0;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(channelKey, "channelKey");
            if (C20670515no.LIZ(activity, channelKey, true)) {
                ((Function0) aLambdaS123S1200000_42.l2).invoke();
            }
        } else {
            UIUtils.displayToast((Activity) aLambdaS123S1200000_42.l1, R.string.__res_0x7f114f43);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        Job job;
        C20583415Zl c20583415ZlLIZIZ = ((FakeProcessor) aLambdaS123S1200000_42.l2).LIZJ.LIZIZ(aLambdaS123S1200000_42.s0);
        if (c20583415ZlLIZIZ != null) {
            job = c20583415ZlLIZIZ.LIZIZ;
        } else {
            job = null;
        }
        if (Intrinsics.areEqual(job, (Job) aLambdaS123S1200000_42.l1)) {
            ((FakeProcessor) aLambdaS123S1200000_42.l2).LIZJ.LIZLLL(aLambdaS123S1200000_42.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        ((C16H1) aLambdaS123S1200000_42.l1).u.put(aLambdaS123S1200000_42.s0, RequestStatus.FAIL);
        ((C16H1) aLambdaS123S1200000_42.l1).f4273t.setValue(aLambdaS123S1200000_42.s0);
        C16H1 c16h1 = (C16H1) aLambdaS123S1200000_42.l1;
        String strValueOf = String.valueOf(((Throwable) obj).getMessage());
        c16h1.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c16h1.v = strValueOf;
        ((AlbumPageModel) aLambdaS123S1200000_42.l2).LIZ = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        String contentSource;
        BaseShortVideoContext editModel;
        EditReportModel editReportModel;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((ExtensionMisc) aLambdaS123S1200000_42.l1).getMobParam().getCreationId());
        creativeMobEvent.appendParam("shoot_way", ((ExtensionMisc) aLambdaS123S1200000_42.l1).getMobParam().getShootWay());
        creativeMobEvent.appendParam("content_type", ((ExtensionMisc) aLambdaS123S1200000_42.l1).getContentType());
        IExtensionEditModelDelegate modelDelegate = ((ExtensionMisc) aLambdaS123S1200000_42.l1).getModelDelegate();
        if (modelDelegate != null && (editModel = modelDelegate.getEditModel()) != null && (editReportModel = editModel.getEditReportModel()) != null) {
            contentSource = editReportModel.getContentSource();
        } else {
            contentSource = null;
        }
        creativeMobEvent.appendParam("content_source", contentSource);
        creativeMobEvent.appendParam("is_multi_content", ((ExtensionMisc) aLambdaS123S1200000_42.l1).isMultiContent());
        creativeMobEvent.appendParam("label_type", (Integer) aLambdaS123S1200000_42.l2);
        creativeMobEvent.appendParam("enter_from", aLambdaS123S1200000_42.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            if (Intrinsics.areEqual(((ShareItemAction) aLambdaS123S1200000_42.l2).LIZLLL.key(), "save_local")) {
                DuxToast.showToast((Activity) aLambdaS123S1200000_42.l1, "图片已保存，快去分享吧～", (Drawable) null);
            } else {
                Activity activity = (Activity) aLambdaS123S1200000_42.l1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("图片已保存，正在跳转至");
                sb.append(aLambdaS123S1200000_42.s0);
                sb.append((char) 8230);
                DuxToast.showToast(activity, StringBuilderCache.release(sb), (Drawable) null);
                ShareHelper.goShareChannelMainPage(ShareManager.inst().getShareItem(((ShareItemAction) aLambdaS123S1200000_42.l2).LIZLLL.key()), (Activity) aLambdaS123S1200000_42.l1);
            }
        } else {
            DuxToast.showToast((Activity) aLambdaS123S1200000_42.l1, "图片保存失败，请重试", (Drawable) null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        String str;
        PoiAlbumParams poiAlbumParams;
        PoiBundle poiBundle;
        String str2;
        PoiAlbumParams poiAlbumParams2;
        PoiBundle poiBundle2;
        LynxLoadConfig load = (LynxLoadConfig) obj;
        Intrinsics.checkNotNullParameter(load, "$this$load");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = aLambdaS123S1200000_42.s0;
        JSONObject jSONObject = (JSONObject) aLambdaS123S1200000_42.l1;
        C16H2 c16h2 = (C16H2) aLambdaS123S1200000_42.l2;
        linkedHashMap.put("raw_data", str3);
        linkedHashMap.put("album_bottom_bar_params", jSONObject);
        linkedHashMap.put("enter_from", "album_page");
        C16H1 c16h1 = c16h2.c;
        String str4 = "";
        if (c16h1 == null || (poiAlbumParams2 = c16h1.j) == null || (poiBundle2 = poiAlbumParams2.getPoiBundle()) == null || (str = poiBundle2.poiId) == null) {
            str = "";
        }
        linkedHashMap.put("poi_id", str);
        C16H1 c16h12 = c16h2.c;
        if (c16h12 != null && (poiAlbumParams = c16h12.j) != null && (poiBundle = poiAlbumParams.getPoiBundle()) != null && (str2 = poiBundle.backendType) != null) {
            str4 = str2;
        }
        linkedHashMap.put("poi_backend_type", str4);
        load.setInitData(linkedHashMap);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        AlbumPageInfo albumPageInfoLJJLIIIJLJLI = ((AlbumStruct) obj).LJJLIIIJLJLI();
        if (albumPageInfoLJJLIIIJLJLI != null) {
            AlbumPageInfo albumPageInfo = (AlbumPageInfo) aLambdaS123S1200000_42.l1;
            String str = aLambdaS123S1200000_42.s0;
            List<PhotoData> photoData = albumPageInfoLJJLIIIJLJLI.getPhotoData();
            if (photoData != null) {
                for (Object obj2 : photoData) {
                    List<PhotoData> photoData2 = albumPageInfo.getPhotoData();
                    if (photoData2 != 0) {
                        photoData2.add(obj2);
                    }
                }
            }
            List<String> photoDataForLynx = albumPageInfoLJJLIIIJLJLI.getPhotoDataForLynx();
            if (photoDataForLynx != null) {
                for (Object obj3 : photoDataForLynx) {
                    List<String> photoDataForLynx2 = albumPageInfo.getPhotoDataForLynx();
                    if (photoDataForLynx2 != 0) {
                        photoDataForLynx2.add(obj3);
                    }
                }
            }
            albumPageInfo.setHasMore(albumPageInfoLJJLIIIJLJLI.getHasMore());
            albumPageInfo.setNextOffset(albumPageInfoLJJLIIIJLJLI.getNextOffset());
            EventBusWrapper.post(new C20788016Gd(str, RequestStatus.SUCCESS));
        }
        ((AlbumPageModel) aLambdaS123S1200000_42.l2).LIZ = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        String enterFrom;
        String fromGroupId;
        String fromAuthorId;
        String enterMethod;
        C192270103t c192270103t = (C192270103t) obj;
        LearningBookDetailTitleBarPresenter learningBookDetailTitleBarPresenter = (LearningBookDetailTitleBarPresenter) aLambdaS123S1200000_42.l2;
        String str = aLambdaS123S1200000_42.s0;
        C10EY c10ey = (C10EY) aLambdaS123S1200000_42.l1;
        Intrinsics.checkNotNull(c192270103t);
        learningBookDetailTitleBarPresenter.getClass();
        C1349240l6d c1349240l6d = new C1349240l6d(str);
        c10ey.LJIILJJIL(AccountProxyService.userService().getCurUser().getNickname());
        c1349240l6d.LIZIZ = c10ey;
        c1349240l6d.LIZJ = learningBookDetailTitleBarPresenter.a0().Zk1();
        c1349240l6d.LIZLLL = c192270103t;
        final C1349230l6c param = c1349240l6d.LIZ();
        Intrinsics.checkNotNullParameter(param, "param");
        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        String bookId = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (activityLIZIZ != null) {
            try {
                BookSharePackage bookSharePackageLIZIZ = C14UP.LIZIZ(param);
                SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
                ShareProxyService.shareService().injectUniversalConfig(builder, activityLIZIZ, true);
                ShareDependService.LIZ.getClass();
                C20664215mn.LIZ(builder, C1081320e8V.LIZ().LJJJI(bookSharePackageLIZIZ, "", -1, null));
                builder.addChannel(new ShareToDailyChannel(bookSharePackageLIZIZ));
                builder.addChannel(C14UP.LIZ(bookSharePackageLIZIZ, new WechatChannel()));
                builder.addChannel(C14UP.LIZ(bookSharePackageLIZIZ, new WechatMomentChannel()));
                builder.addChannel(C14UP.LIZ(bookSharePackageLIZIZ, new QQChannel()));
                builder.addChannel(C14UP.LIZ(bookSharePackageLIZIZ, new QzoneChannel()));
                builder.addChannel(C14UP.LIZ(bookSharePackageLIZIZ, new WeiboChannel(activityLIZIZ, null, 2, null)));
                builder.addSheetAction(new QrCodeSharePlatformAction(54, bookSharePackageLIZIZ, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 12));
                builder.addSheetAction(new SheetAction(param) { // from class: X.0l8N
                    public final C1349230l6c a;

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
                    public final int iconId() {
                        return R.drawable.__res_0x7f080ec6;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String key() {
                        return "report_book";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int labelId() {
                        return R.string.__res_0x7f11503c;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String labelText() {
                        return "";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int thinIconId() {
                        return R.drawable.__res_0x7f080ec6;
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

                    {
                        Intrinsics.checkNotNullParameter(param, "params");
                        this.a = param;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void execute(Context context, SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        if (!NetworkStateManager.getInstance().LIZ()) {
                            DuxToast.showText(context, R.string.network_unavailable);
                            return;
                        }
                        ComplianceServiceProvider.reportService().LIZIZ(C1280360jJX.LIZIZ(context), new Uri.Builder().appendQueryParameter("pipeline_id", "289").appendQueryParameter("enter_from", "book_detail").appendQueryParameter("object_id", this.a.LIZ));
                        ComplianceServiceProvider.reportService().LIZLLL("book_detail", "", this.a.LIZ, "", "");
                    }
                });
                builder.sharePackage(bookSharePackageLIZIZ);
                builder.listener(new C1094410eTc() { // from class: X.0l6h
                    @Override // X.C1094410eTc, X.InterfaceC1093650eSO
                    public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                        Intrinsics.checkNotNullParameter(action, "action");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C10EW.LJII(param.LIZJ, action.key());
                    }

                    @Override // X.C1094410eTc, X.InterfaceC1093660eSP
                    public final void LIZJ(InterfaceC1094210eTI channel, boolean z, SharePackage sharePackage, Context context) {
                        Intrinsics.checkNotNullParameter(channel, "channel");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C10EW.LJII(param.LIZJ, channel.key());
                    }
                });
                builder.setSchemeType(54);
                SharePanelConfig sharePanelConfigBuild = builder.build();
                if (!activityLIZIZ.isFinishing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(activityLIZIZ, sharePanelConfigBuild, -1));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.boo.boo.sha.boo10", "osh", "java/lang/Exception", ProfileManager.VERSION);
                DmtToast.makeNeutralToast(activityLIZIZ, R.string.__res_0x7f115039).show();
            }
        }
        BookDetailParams bookDetailParamsZk1 = learningBookDetailTitleBarPresenter.a0().Zk1();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "book_detail");
        if (bookDetailParamsZk1 != null) {
            enterFrom = bookDetailParamsZk1.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_enter_from", enterFrom);
        if (bookDetailParamsZk1 != null) {
            fromGroupId = bookDetailParamsZk1.getFromGroupId();
        } else {
            fromGroupId = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", fromGroupId);
        if (bookDetailParamsZk1 != null) {
            fromAuthorId = bookDetailParamsZk1.getFromAuthorId();
        } else {
            fromAuthorId = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_author_id", fromAuthorId);
        if (bookDetailParamsZk1 != null) {
            enterMethod = bookDetailParamsZk1.getEnterMethod();
        } else {
            enterMethod = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        if (bookDetailParamsZk1 != null) {
            bookId = bookDetailParamsZk1.getBookId();
        }
        eventMapBuilderNewBuilder.appendParam("book_id", bookId);
        C10EW.LIZ(eventMapBuilderNewBuilder, bookDetailParamsZk1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("book_detail_page_share_click", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "com.bytedance.ies.ugc.aweme.book.book.helper.BookMob", "bookClickShare", "(Lcom/bytedance/ies/ugc/aweme/book/book/model/BookDetailParams;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        C16SN c16snLIZJ;
        C16SV c16svLJII;
        C16SN c16snLIZJ2;
        JSONObject jSONObject = null;
        c16svLJII = null;
        C16SV c16svLJII2 = null;
        ((C20816416Rb) aLambdaS123S1200000_42.l2).T.LIZJ("groupon_share_click", "groupon_payment", null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "share");
        linkedHashMap.put("enter_from", "project_detail_page");
        linkedHashMap.put("project_detail_type", ((C20816416Rb) aLambdaS123S1200000_42.l2).S.i7());
        String strLJ = ((C20688215qf) aLambdaS123S1200000_42.l1).LJ();
        C20816416Rb c20816416Rb = (C20816416Rb) aLambdaS123S1200000_42.l2;
        if (strLJ != null && strLJ.length() != 0) {
            Intrinsics.checkNotNull(strLJ);
            linkedHashMap.putAll(HostServiceUtilsKt.LJJJJLL().LJIILL(strLJ, c20816416Rb.T.LIZ()));
        }
        C20816416Rb c20816416Rb2 = (C20816416Rb) aLambdaS123S1200000_42.l2;
        C16SJ c16sj = c20816416Rb2.p4;
        if (c16sj != null) {
            C16P8 model = c20816416Rb2.getModel();
            if (model != null && (c16snLIZJ2 = model.LIZJ()) != null) {
                c16svLJII = c16snLIZJ2.LJII();
            } else {
                c16svLJII = null;
            }
            linkedHashMap.putAll(c16sj.LIZJ(c16svLJII));
        }
        ((C20816416Rb) aLambdaS123S1200000_42.l2).T.LIZIZ("groupbuy_detail_click", linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str = ((C20816416Rb) aLambdaS123S1200000_42.l2).H2;
        if (str != null) {
            linkedHashMap2.put("activity_id", str);
        }
        String str2 = ((C20816416Rb) aLambdaS123S1200000_42.l2).P2;
        if (str2 != null) {
            linkedHashMap2.put("enterprise_tab_extra", str2);
        }
        List<String> list = C028M.LIZ;
        C20687215qV c20687215qV = new C20687215qV(((C20688215qf) aLambdaS123S1200000_42.l1).LJIIL(), C028M.LIZ(((C20688215qf) aLambdaS123S1200000_42.l1).LJI(), linkedHashMap2), CollectionsKt__CollectionsJVMKt.listOf("qzone"), CollectionsKt__CollectionsJVMKt.listOf("copylink"), ((C20688215qf) aLambdaS123S1200000_42.l1).LJIILIIL(), C028M.LIZ(((C20688215qf) aLambdaS123S1200000_42.l1).LJIILLIIL(), linkedHashMap2), "share_native", ((C20688215qf) aLambdaS123S1200000_42.l1).LJII(), CollectionsKt__CollectionsKt.listOf((Object[]) new C14PZ[]{new C14PZ("chat_merge", "", 1, null), new C14PZ("weixin_moments", "", 5, null), new C14PZ("weixin", "", 5, null), new C14PZ("qq", "", 5, null), new C14PZ("weibo", "", 5, null)}));
        C20816416Rb c20816416Rb3 = (C20816416Rb) aLambdaS123S1200000_42.l2;
        C20688215qf buttonInfo = (C20688215qf) aLambdaS123S1200000_42.l1;
        String str3 = aLambdaS123S1200000_42.s0;
        String sessionId = c20816416Rb3.S.getTraceSessionId();
        C16SJ c16sj2 = c20816416Rb3.p4;
        if (c16sj2 != null) {
            C16P8 model2 = c20816416Rb3.getModel();
            if (model2 != null && (c16snLIZJ = model2.LIZJ()) != null) {
                c16svLJII2 = c16snLIZJ.LJII();
            }
            String str4 = c20816416Rb3.H2;
            Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            if (c16svLJII2 == null) {
                jSONObject = new JSONObject();
            } else {
                JSONObject jSONObjectLIZ = C785430Ukk.LIZ(str3);
                try {
                    Result.m1866constructorimpl(jSONObjectLIZ.put("log_params", new JSONObject(MapsKt__MapsKt.plus(c16sj2.LIZJ(c16svLJII2), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("head_enter_method", "click_share_button"))))).put("share_type", 2).put("life_share_ext", HostServiceUtilsKt.LJJJJLL().LJIIIIZZ(buttonInfo.LJ())).put("session_id", sessionId).put("product_id", str4));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.pd.mar.cou11", "pucou1shlp", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                jSONObject = jSONObjectLIZ;
            }
        }
        InterfaceC20692015rH interfaceC20692015rHLJJJJLL = HostServiceUtilsKt.LJJJJLL();
        if (interfaceC20692015rHLJJJJLL != null) {
            Context context = c20816416Rb3.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            interfaceC20692015rHLJJJJLL.LJJIZ((Activity) context, C20688315qg.LIZ(c20687215qV, buttonInfo), c20816416Rb3.T.LIZ(), c20816416Rb3.H2, sessionId, c20816416Rb3.getRootView(), jSONObject);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS123S1200000_42 aLambdaS123S1200000_42, Object obj) {
        C16SM c16smLIZJ;
        C16SW c16swLJII;
        C16SM c16smLIZJ2;
        JSONObject jSONObject = null;
        c16swLJII = null;
        C16SW c16swLJII2 = null;
        ((C20816316Ra) aLambdaS123S1200000_42.l2).x.LIZJ("groupon_share_click", "groupon_payment", null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", "share");
        linkedHashMap.put("enter_from", "project_detail_page");
        linkedHashMap.put("project_detail_type", ((C20816316Ra) aLambdaS123S1200000_42.l2).w.i7());
        String strLJ = ((C20688115qe) aLambdaS123S1200000_42.l1).LJ();
        C20816316Ra c20816316Ra = (C20816316Ra) aLambdaS123S1200000_42.l2;
        if (strLJ != null && strLJ.length() != 0) {
            Intrinsics.checkNotNull(strLJ);
            CommandShareParams commandShareParams = (CommandShareParams) GsonUtil.fromJson(strLJ, CommandShareParams.class);
            PoiMobUtils poiMobUtils = PoiMobUtils.LIZ;
            String lifeShareExt = commandShareParams.getLifeShareExt();
            Map<String, String> mapLIZ = c20816316Ra.x.LIZ();
            poiMobUtils.getClass();
            linkedHashMap.putAll(PoiMobUtils.LJIIZILJ(PoiMobUtils.LIZIZ(lifeShareExt, mapLIZ)));
        }
        C20816316Ra c20816316Ra2 = (C20816316Ra) aLambdaS123S1200000_42.l2;
        C16SK c16sk = c20816316Ra2.u2;
        if (c16sk != null) {
            C16QA model = c20816316Ra2.getModel();
            if (model != null && (c16smLIZJ2 = model.LIZJ()) != null) {
                c16swLJII = c16smLIZJ2.LJII();
            } else {
                c16swLJII = null;
            }
            linkedHashMap.putAll(c16sk.LIZJ(c16swLJII));
        }
        ((C20816316Ra) aLambdaS123S1200000_42.l2).x.LIZIZ("groupbuy_detail_click", linkedHashMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str = ((C20816316Ra) aLambdaS123S1200000_42.l2).b1;
        if (str != null) {
            linkedHashMap2.put("activity_id", str);
        }
        String str2 = ((C20816316Ra) aLambdaS123S1200000_42.l2).g1;
        if (str2 != null) {
            linkedHashMap2.put("enterprise_tab_extra", str2);
        }
        List<String> list = C028L.LIZ;
        C20687115qU c20687115qU = new C20687115qU(((C20688115qe) aLambdaS123S1200000_42.l1).LJIIL(), C028L.LIZ(((C20688115qe) aLambdaS123S1200000_42.l1).LJI(), linkedHashMap2, null, 12), CollectionsKt__CollectionsJVMKt.listOf("qzone"), CollectionsKt__CollectionsJVMKt.listOf("copylink"), ((C20688115qe) aLambdaS123S1200000_42.l1).LJIILIIL(), C028L.LIZ(((C20688115qe) aLambdaS123S1200000_42.l1).LJIIZILJ(), linkedHashMap2, null, 12), "share_native", ((C20688115qe) aLambdaS123S1200000_42.l1).LJII(), CollectionsKt__CollectionsKt.listOf((Object[]) new WebShareMode[]{new WebShareMode("chat_merge", "", 1, null), new WebShareMode("weixin_moments", "", 5, null), new WebShareMode("weixin", "", 5, null), new WebShareMode("qq", "", 5, null), new WebShareMode("weibo", "", 5, null)}));
        C20816316Ra c20816316Ra3 = (C20816316Ra) aLambdaS123S1200000_42.l2;
        C20688115qe buttonInfo = (C20688115qe) aLambdaS123S1200000_42.l1;
        String str3 = aLambdaS123S1200000_42.s0;
        String sessionId = c20816316Ra3.w.getTraceSessionId();
        C16SK c16sk2 = c20816316Ra3.u2;
        if (c16sk2 != null) {
            C16QA model2 = c20816316Ra3.getModel();
            if (model2 != null && (c16smLIZJ = model2.LIZJ()) != null) {
                c16swLJII2 = c16smLIZJ.LJII();
            }
            String str4 = c20816316Ra3.b1;
            Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            if (c16swLJII2 == null) {
                jSONObject = new JSONObject();
            } else {
                JSONObject jSONObjectLIZ = C785440Ukl.LIZ(str3);
                try {
                    Result.m1866constructorimpl(jSONObjectLIZ.put("log_params", new JSONObject(MapsKt__MapsKt.plus(c16sk2.LIZJ(c16swLJII2), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("head_enter_method", "click_share_button"))))).put("share_type", 2).put("life_share_ext", ((CommandShareParams) GsonUtil.fromJson(buttonInfo.LJ(), CommandShareParams.class)).getLifeShareExt()).put("session_id", sessionId).put("product_id", str4));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.mar.cou11", "pucou1shlp", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                jSONObject = jSONObjectLIZ;
            }
        }
        Context context = c20816316Ra3.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        PoiGoodsShareHandle.LIZ((Activity) context, C20686815qR.LIZ(c20687115qU, buttonInfo), c20816316Ra3.x.LIZ(), c20816316Ra3.b1, sessionId, new FloatingTipsParams(c20816316Ra3.getRootView(), null, null, null, null, null, 62), jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1200000_42(BstInnerService bstInnerService, String str, Function1 function1, int i) {
        super(1);
        this.$t = i;
        this.l2 = bstInnerService;
        this.s0 = str;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1200000_42(FakeProcessor fakeProcessor, String str, Job job, int i) {
        super(1);
        this.$t = i;
        this.l2 = fakeProcessor;
        this.s0 = str;
        this.l1 = job;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1200000_42(LearningBookDetailTitleBarPresenter learningBookDetailTitleBarPresenter, String str, C10EY c10ey, int i) {
        super(1);
        this.$t = i;
        this.l2 = learningBookDetailTitleBarPresenter;
        this.s0 = str;
        this.l1 = c10ey;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1200000_42(PushGuide pushGuide, Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = pushGuide;
        this.l2 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1200000_42(ExtensionMisc extensionMisc, Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = extensionMisc;
        this.l2 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1200000_42(String str, View view, CommentTitleLogic commentTitleLogic, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = view;
        this.l2 = commentTitleLogic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1200000_42(String str, JSONObject jSONObject, C16H2 c16h2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
        this.l2 = c16h2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS123S1200000_42(AlbumPageModel albumPageModel, AlbumPageInfo albumPageInfo, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = albumPageModel;
        this.l1 = albumPageInfo;
        this.s0 = str;
    }
}
