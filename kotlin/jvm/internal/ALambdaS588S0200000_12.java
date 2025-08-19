package kotlin.jvm.internal;

import O.O;
import X.C09E0;
import X.C0KDE;
import X.C0KXL;
import X.C0L46;
import X.C0L47;
import X.C0L82;
import X.C0LAA;
import X.C0LHN;
import X.C0LHP;
import X.C0LHS;
import X.C1028260ckv;
import X.C1329760kbD;
import X.C1515905pq;
import X.C1516005pr;
import X.C1731240v2l;
import X.C1838840xqJ;
import X.C1G59;
import X.C418520GMl;
import X.C500770Jdg;
import X.C502410JgK;
import X.C520050KKy;
import X.C524500Kar;
import X.C535900KtF;
import X.C543580LDl;
import X.C545590LLe;
import X.C829170WXw;
import X.InterfaceC499970JcO;
import X.InterfaceC519920KKl;
import X.InterfaceC539640KzH;
import X.InterfaceC559180Lph;
import X.InterfaceC830620WbR;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.view.View;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.sticker.CustomSticker;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.google.gson.Gson;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.capcut.CrossDiversionDeeplinkRouter;
import com.ss.android.ugc.aweme.commerce.service.models.BaseDetailPromotion;
import com.ss.android.ugc.aweme.commerce.service.models.DetailPromotion;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.enterprise.challenge.ChallengeListActivity;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.ecom.CommodityShareVideoComposerKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.sire.cell.SireUtils$Text;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageAnimFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMChangeStoryImageFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoAnimFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.video.IMChangeStoryVideoFeedViewHolder;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareImageHandler;
import com.ss.android.ugc.aweme.openshare.ShareToContactsActivity;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationPublishMethod;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ui.upload.ChooseImageActivity;
import com.ss.android.ugc.aweme.poi.ui.upload.PoiImgUploadPreviewList;
import com.ss.android.ugc.aweme.poi.ui.upload.PoiUploadImgPreviewAdapter;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryFunctionManagePage;
import com.ss.android.ugc.aweme.profile.cardentry.cardmanage.CardEntryServiceManagePage;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.panel.SearchAIPanelAlbum;
import com.ss.android.ugc.aweme.search.component.ui.input.panel.v2.SearchAIPanelAlbumV2;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.chapter.IChapterService;
import com.ss.android.ugc.aweme.services.composer.ComposerType;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.share_story.abs.LocalTestShareLiveToDailySetting;
import com.ss.android.ugc.aweme.services.share_story.layout.Align;
import com.ss.android.ugc.aweme.services.share_story.layout.Constraints;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt;
import com.ss.android.ugc.aweme.services.share_story.util.SerializerUtilKt;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.types.upload_image.StickerUploadImageProcessorImpl;
import com.ss.android.ugc.aweme.teen.host.ui.PluginLoadingDialogFragment;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginManager;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bduploader.BDImageInfo;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.music.MusicApplyType;
import com.ss.ugc.aweme.music.MusicConfigStrategy;
import com.ss.ugc.aweme.music.MusicType;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes5.dex */
public class ALambdaS588S0200000_12 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(C1515905pq c1515905pq, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1515905pq;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(C1516005pr c1516005pr, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1516005pr;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(C0KDE c0kde, C0KDE c0kde2, CompletionBlock<C0KDE> completionBlock) {
        super(2);
        this.$t = completionBlock;
        this.l1 = c0kde;
        this.l0 = c0kde2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(C524500Kar c524500Kar, C0L82 c0l82, int i) {
        super(2);
        this.$t = i;
        this.l1 = c524500Kar;
        this.l0 = c0l82;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(C0LHS c0lhs, ShareToContactsActivity shareToContactsActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = c0lhs;
        this.l1 = shareToContactsActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(C1028260ckv c1028260ckv, C1028260ckv c1028260ckv2, ObservableEmitter<List<DetailPromotion>> observableEmitter) {
        super(2);
        this.$t = observableEmitter;
        this.l1 = c1028260ckv;
        this.l0 = c1028260ckv2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(Activity activity, Activity activity2, Function1<? super VideoComposer, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = activity;
        this.l0 = activity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(View view, InterfaceC830620WbR interfaceC830620WbR, int i) {
        super(2);
        this.$t = i;
        this.l1 = view;
        this.l0 = interfaceC830620WbR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(Message message, IMChangeStoryImageFeedViewHolder iMChangeStoryImageFeedViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = message;
        this.l1 = iMChangeStoryImageFeedViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(Message message, IMChangeStoryVideoAnimFeedViewHolder iMChangeStoryVideoAnimFeedViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = message;
        this.l1 = iMChangeStoryVideoAnimFeedViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(Message message, IMChangeStoryVideoFeedViewHolder iMChangeStoryVideoFeedViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = message;
        this.l1 = iMChangeStoryVideoFeedViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(CompletionBlock completionBlock, CompletionBlock<InterfaceC519920KKl> completionBlock2, XPoiCreationPublishMethod xPoiCreationPublishMethod) {
        super(2);
        this.$t = xPoiCreationPublishMethod;
        this.l0 = completionBlock;
        this.l1 = completionBlock2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(CrossDiversionDeeplinkRouter crossDiversionDeeplinkRouter, Activity activity, int i) {
        super(2);
        this.$t = i;
        this.l1 = crossDiversionDeeplinkRouter;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(ChallengeListActivity challengeListActivity, User user, int i) {
        super(2);
        this.$t = i;
        this.l1 = challengeListActivity;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(FilePreviewActivity filePreviewActivity, FileContent fileContent, int i) {
        super(2);
        this.$t = i;
        this.l1 = filePreviewActivity;
        this.l0 = fileContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(FilePreviewActivity filePreviewActivity, FilePreviewActivity filePreviewActivity2, Pair<String, FileContent> pair) {
        super(2);
        this.$t = pair;
        this.l1 = filePreviewActivity;
        this.l0 = filePreviewActivity2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(PoiImgUploadPreviewList poiImgUploadPreviewList, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = poiImgUploadPreviewList;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(CardEntryFunctionManagePage cardEntryFunctionManagePage, Runnable runnable, int i) {
        super(2);
        this.$t = i;
        this.l1 = cardEntryFunctionManagePage;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(CardEntryServiceManagePage cardEntryServiceManagePage, Runnable runnable, int i) {
        super(2);
        this.$t = i;
        this.l1 = cardEntryServiceManagePage;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(SearchAIPanelAlbum searchAIPanelAlbum, Creation creation, int i) {
        super(2);
        this.$t = i;
        this.l1 = searchAIPanelAlbum;
        this.l0 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(SearchAIPanelAlbumV2 searchAIPanelAlbumV2, Creation creation, int i) {
        super(2);
        this.$t = i;
        this.l1 = searchAIPanelAlbumV2;
        this.l0 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl, StickerUploadImageProcessorImpl stickerUploadImageProcessorImpl2, List<String> list) {
        super(2);
        this.$t = list;
        this.l1 = stickerUploadImageProcessorImpl;
        this.l0 = stickerUploadImageProcessorImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(Function1 function1, Function1<? super String, Unit> function12, Message message) {
        super(2);
        this.$t = message;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(CancellableContinuation cancellableContinuation, CancellableContinuation<? super Bitmap> cancellableContinuation2, C524500Kar c524500Kar) {
        super(2);
        this.$t = c524500Kar;
        this.l0 = cancellableContinuation;
        this.l1 = cancellableContinuation2;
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
    public ALambdaS588S0200000_12(Aweme aweme, Context context, int i) {
        super(2);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(CustomSticker customSticker, CustomSticker customSticker2, ArrayList<CustomSticker> arrayList) {
        super(2);
        this.$t = arrayList;
        this.l0 = customSticker;
        this.l1 = customSticker2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        Flow map = (Flow) obj;
        String realFilePath = (String) obj2;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        Intrinsics.checkNotNullParameter(realFilePath, "realFilePath");
        CustomSticker customSticker = (CustomSticker) aLambdaS588S0200000_12.l0;
        ArrayList arrayList = (ArrayList) aLambdaS588S0200000_12.l1;
        customSticker.setPath(realFilePath);
        arrayList.add(customSticker);
        return customSticker;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        C0LHN request = (C0LHN) obj;
        C0LHP c0lhp = (C0LHP) obj2;
        Intrinsics.checkNotNullParameter(request, "request");
        if (c0lhp == null) {
            C0LHS c0lhs = (C0LHS) aLambdaS588S0200000_12.l0;
            c0lhs.getClass();
            EventBusWrapper.unregister(c0lhs);
        }
        ((ShareToContactsActivity) aLambdaS588S0200000_12.l1).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((CardEntryFunctionManagePage) aLambdaS588S0200000_12.l1).uV((Runnable) aLambdaS588S0200000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((CardEntryServiceManagePage) aLambdaS588S0200000_12.l1).uV((Runnable) aLambdaS588S0200000_12.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(Map map, Map<ComposerType<?, ?>, C500770Jdg> map2, ComposerType<Object, Object> composerType) {
        super(2);
        this.$t = composerType;
        this.l0 = map;
        this.l1 = map2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        FileManageUtil fileManageUtil = FileManageUtil.LIZ;
        FilePreviewActivity filePreviewActivity = (FilePreviewActivity) aLambdaS588S0200000_12.l1;
        String str = (String) ((Pair) aLambdaS588S0200000_12.l0).getFirst();
        FileContent fileContent = (FileContent) ((Pair) aLambdaS588S0200000_12.l0).getSecond();
        fileManageUtil.getClass();
        FileManageUtil.LJII(filePreviewActivity, str, fileContent);
        ((FilePreviewActivity) aLambdaS588S0200000_12.l1).Z3("click_open_others", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        IChapterService loadServiceByUser = (IChapterService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Map) aLambdaS588S0200000_12.l1).putAll(loadServiceByUser.getPublishMobMap(((PublishModel) aLambdaS588S0200000_12.l0).getEditModel()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        if (((Boolean) obj).booleanValue()) {
            Continuation continuation = (Continuation) aLambdaS588S0200000_12.l0;
            Boolean bool = Boolean.TRUE;
            Result.m1866constructorimpl(bool);
            continuation.resumeWith(bool);
        } else {
            C535900KtF.LJ(((IMShareImageHandler) aLambdaS588S0200000_12.l1).LJIIIZ, "requestPermission fail");
            Continuation continuation2 = (Continuation) aLambdaS588S0200000_12.l0;
            Boolean bool2 = Boolean.FALSE;
            Result.m1866constructorimpl(bool2);
            continuation2.resumeWith(bool2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((CrossDiversionDeeplinkRouter) aLambdaS588S0200000_12.l1).doRoute((Activity) aLambdaS588S0200000_12.l0, false);
        C543580LDl.LJ("continue", ((CrossDiversionDeeplinkRouter) aLambdaS588S0200000_12.l1).logExtraMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        C0LHN request = (C0LHN) obj;
        C0LHP response = (C0LHP) obj2;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        ((C0LHS) aLambdaS588S0200000_12.l0).LIZIZ((ShareToContactsActivity) aLambdaS588S0200000_12.l1, request, response, 0);
        ((ShareToContactsActivity) aLambdaS588S0200000_12.l1).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter((Map) obj, "<unused var>");
        if (bitmap != null) {
            CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS588S0200000_12.l0;
            Result.m1866constructorimpl(bitmap);
            cancellableContinuation.resumeWith(bitmap);
        } else {
            C524500Kar.LIZ((CancellableContinuation) aLambdaS588S0200000_12.l0, (C524500Kar) aLambdaS588S0200000_12.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        String tag = (String) obj;
        final Function1 builder = (Function1) obj2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Map map = (Map) aLambdaS588S0200000_12.l0;
        ComposerType composerType = (ComposerType) aLambdaS588S0200000_12.l1;
        Object c500770Jdg = map.get(composerType);
        if (c500770Jdg == null) {
            c500770Jdg = new C500770Jdg();
            map.put(composerType, c500770Jdg);
        }
        ((C500770Jdg) c500770Jdg).LIZ.put(tag, new InterfaceC499970JcO<Object, Object>() { // from class: X.0Jdf
            @Override // X.InterfaceC499970JcO
            public final Function1<Object, Object> create() {
                return builder;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        BDImageInfo infoNotNull = (BDImageInfo) obj2;
        Intrinsics.checkNotNullParameter(infoNotNull, "infoNotNull");
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("index:");
        sb.append(iIntValue);
        sb.append(" complete");
        C1G59.LJIILJJIL(c418520GMl, "RealTimeDuetSticker", StringBuilderCache.release(sb));
        ((StickerUploadImageProcessorImpl) aLambdaS588S0200000_12.l1).e.put(((List) aLambdaS588S0200000_12.l0).get(iIntValue), infoNotNull);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        int i;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        String str = TeenPluginManager.LIZ;
        if (zBooleanValue) {
            i = 2;
        } else {
            i = 1;
        }
        TeenPluginManager.LIZJ = i;
        ((Function2) aLambdaS588S0200000_12.l0).invoke(Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2));
        TransmitHandler transmitHandler = TeenPluginManager.LIZIZ;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS588S0200000_12.l1;
        transmitHandler.post(new Runnable() { // from class: X.0KFB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C405450FoK.LIZ(4, "TeenPluginManager", "PluginLoadingDialogFragment dismiss");
                PluginLoadingDialogFragment pluginLoadingDialogFragment = objectRef.element;
                if (pluginLoadingDialogFragment != null) {
                    pluginLoadingDialogFragment.dismiss();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((C0KDE) aLambdaS588S0200000_12.l1).setBusinessCode(0);
        CompletionBlock.DefaultImpls.onSuccess$default((CompletionBlock) aLambdaS588S0200000_12.l0, (C0KDE) aLambdaS588S0200000_12.l1, null, 2, null);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        Challenge challenge = (Challenge) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        if (!((ChallengeListActivity) aLambdaS588S0200000_12.l1).b.contains(Integer.valueOf(iIntValue))) {
            ((ChallengeListActivity) aLambdaS588S0200000_12.l1).b.add(Integer.valueOf(iIntValue));
            C1329760kbD.LIZ("challenge_show", "show_original_tag", challenge, (User) aLambdaS588S0200000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        C0L46 storyInfo = (C0L46) obj;
        C0L47 finalDisplayCanvasArea = (C0L47) obj2;
        Intrinsics.checkNotNullParameter(storyInfo, "storyInfo");
        Intrinsics.checkNotNullParameter(finalDisplayCanvasArea, "finalDisplayCanvasArea");
        Activity context = (Activity) aLambdaS588S0200000_12.l1;
        Lazy lazy = CommodityShareVideoComposerKt.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        ((Function1) aLambdaS588S0200000_12.l0).invoke(VideoComposerDslKt.videoComposer(new ALambdaS485S0200000_12(storyInfo, finalDisplayCanvasArea, 92)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((SireUtils$Text) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Message) obj2, "<unused var>");
        Function1 function1 = (Function1) aLambdaS588S0200000_12.l1;
        String uuid = ((Message) aLambdaS588S0200000_12.l0).getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        function1.invoke(uuid);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        FilePreviewActivity filePreviewActivity = (FilePreviewActivity) aLambdaS588S0200000_12.l1;
        FileContent fileContent = (FileContent) aLambdaS588S0200000_12.l0;
        Message message = filePreviewActivity.e;
        if (message == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
            message = null;
        }
        C1731240v2l.LJFF(filePreviewActivity, fileContent, message, null, null, 24);
        ((FilePreviewActivity) aLambdaS588S0200000_12.l1).Z3("click_share", false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(FileContent fileContent, FilePreviewActivity filePreviewActivity, int i) {
        super(2);
        this.$t = i;
        this.l0 = fileContent;
        this.l1 = filePreviewActivity;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        FileManageUtil fileManageUtil = FileManageUtil.LIZ;
        FilePreviewActivity filePreviewActivity = (FilePreviewActivity) aLambdaS588S0200000_12.l1;
        String str = (String) ((Pair) aLambdaS588S0200000_12.l0).getFirst();
        String name = ((FileContent) ((Pair) aLambdaS588S0200000_12.l0).getSecond()).getName();
        if (name == null) {
            name = "";
        }
        fileManageUtil.getClass();
        FileManageUtil.LJIIIIZZ(filePreviewActivity, str, name);
        ((FilePreviewActivity) aLambdaS588S0200000_12.l1).Z3("click_save", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Recall Image uuid = ");
        sb.append(str);
        sb.append(" quoteMsgUUid = ");
        sb.append(((Message) aLambdaS588S0200000_12.l0).getUuid());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (Intrinsics.areEqual(str, ((Message) aLambdaS588S0200000_12.l0).getUuid())) {
            ((IMChangeStoryImageAnimFeedViewHolder) aLambdaS588S0200000_12.l1).LJJIIZI((Message) aLambdaS588S0200000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Recall Image uuid = ");
        sb.append(str);
        sb.append(" quoteMsgUUid = ");
        sb.append(((Message) aLambdaS588S0200000_12.l0).getUuid());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (Intrinsics.areEqual(str, ((Message) aLambdaS588S0200000_12.l0).getUuid())) {
            ((IMChangeStoryImageFeedViewHolder) aLambdaS588S0200000_12.l1).K = CommonExtKt.LJIILIIL((Message) aLambdaS588S0200000_12.l0);
            ((IMChangeStoryImageFeedViewHolder) aLambdaS588S0200000_12.l1).LJJIIZI((Message) aLambdaS588S0200000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Recall Image uuid = ");
        sb.append(str);
        sb.append(" quoteMsgUUid = ");
        sb.append(((Message) aLambdaS588S0200000_12.l0).getUuid());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (Intrinsics.areEqual(str, ((Message) aLambdaS588S0200000_12.l0).getUuid())) {
            ((IMChangeStoryVideoAnimFeedViewHolder) aLambdaS588S0200000_12.l1).LJJJJJ((Message) aLambdaS588S0200000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Recall Image uuid = ");
        sb.append(str);
        sb.append(" quoteMsgUUid = ");
        sb.append(((Message) aLambdaS588S0200000_12.l0).getUuid());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (Intrinsics.areEqual(str, ((Message) aLambdaS588S0200000_12.l0).getUuid())) {
            ((IMChangeStoryVideoFeedViewHolder) aLambdaS588S0200000_12.l1).L1 = CommonExtKt.LJIILIIL((Message) aLambdaS588S0200000_12.l0);
            ((IMChangeStoryVideoFeedViewHolder) aLambdaS588S0200000_12.l1).LJJJJJ((Message) aLambdaS588S0200000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        EndResult result = (EndResult) obj;
        PublishModel model = (PublishModel) obj2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        if (result instanceof C502410JgK) {
            CompletionBlock completionBlock = (CompletionBlock) aLambdaS588S0200000_12.l0;
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC519920KKl.class);
            ((InterfaceC519920KKl) xBaseModelCreateXModel).setErrorCode(0);
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            XPoiCreationPublishMethod xPoiCreationPublishMethod = (XPoiCreationPublishMethod) aLambdaS588S0200000_12.l1;
            int i = XPoiCreationPublishMethod.f;
            xPoiCreationPublishMethod.LIZJ(0, 0, null);
        }
        if (result instanceof C520050KKy) {
            XPoiCreationPublishMethod.LIZLLL((XPoiCreationPublishMethod) aLambdaS588S0200000_12.l1, (CompletionBlock) aLambdaS588S0200000_12.l0, 204, "作品发布失败", 204, ((C520050KKy) result).LIZ.toString(), 32);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        IComposerService iComposerServiceComposerService = loadServiceByUser.composerService();
        FragmentActivity fragmentActivity = ((SearchAIPanelAlbum) aLambdaS588S0200000_12.l1).LIZ;
        AlbumComposer album = ((Creation) aLambdaS588S0200000_12.l0).getAlbum();
        Intrinsics.checkNotNull(album);
        iComposerServiceComposerService.startAlbum(fragmentActivity, album, ((Creation) aLambdaS588S0200000_12.l0).getEditor(), (PublishComposer) null, ((Creation) aLambdaS588S0200000_12.l0).getBizData(), ((Creation) aLambdaS588S0200000_12.l0).getFeatureConfig(), ((Creation) aLambdaS588S0200000_12.l0).getFlowConfig(), (Callback) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        IComposerService iComposerServiceComposerService = loadServiceByUser.composerService();
        FragmentActivity fragmentActivity = ((SearchAIPanelAlbumV2) aLambdaS588S0200000_12.l1).LIZ;
        AlbumComposer album = ((Creation) aLambdaS588S0200000_12.l0).getAlbum();
        Intrinsics.checkNotNull(album);
        iComposerServiceComposerService.startAlbum(fragmentActivity, album, ((Creation) aLambdaS588S0200000_12.l0).getEditor(), (PublishComposer) null, ((Creation) aLambdaS588S0200000_12.l0).getBizData(), ((Creation) aLambdaS588S0200000_12.l0).getFeatureConfig(), ((Creation) aLambdaS588S0200000_12.l0).getFlowConfig(), (Callback) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        List list = (List) obj;
        String str = (String) obj2;
        Disposable disposable = ((C1028260ckv) aLambdaS588S0200000_12.l1).g;
        if (disposable != null && !disposable.isDisposed()) {
            if (list != null) {
                ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS588S0200000_12.l0;
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : list) {
                    BaseDetailPromotion baseDetailPromotion = (BaseDetailPromotion) obj3;
                    Intrinsics.checkNotNullParameter(baseDetailPromotion, "<this>");
                    if (baseDetailPromotion.getStatus() == 2) {
                        arrayList.add(obj3);
                    }
                }
                observableEmitter.onNext(arrayList);
            } else if (str != null) {
                ((ObservableEmitter) aLambdaS588S0200000_12.l0).onError(new Throwable(str));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        C0LAA.LIZIZ(((Aweme) aLambdaS588S0200000_12.l0).getAid(), str2, "StartShareTask", "[silent publish started]", false);
        if (Intrinsics.areEqual(str, "-1111")) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1181c5, (Context) aLambdaS588S0200000_12.l1);
        } else {
            C0LAA.LIZIZ(((Aweme) aLambdaS588S0200000_12.l0).getAid(), str2, "StartShareTask", "[binding publish]", false);
            Intent intentPutStringArrayListExtra = new Intent().putStringArrayListExtra("multi_publish_id", CollectionsKt__CollectionsKt.arrayListOf(str));
            Intrinsics.checkNotNullExpressionValue(intentPutStringArrayListExtra, "putStringArrayListExtra(...)");
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().processPublish((FragmentActivity) ((Context) aLambdaS588S0200000_12.l1), intentPutStringArrayListExtra);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        DialogInterface dialog = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        AhaUtil.Companion.getClass();
        Context context = ((View) aLambdaS588S0200000_12.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C829170WXw.LIZ(context, ((InterfaceC830620WbR) aLambdaS588S0200000_12.l0).getDebugInfo(), TokenCert.Companion.with("bpea-mlvideo_danmaku_copy"));
        DuxToast.showText(((View) aLambdaS588S0200000_12.l1).getContext().getApplicationContext(), "已复制");
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((DialogFragment) obj2, "<unused var>");
        Message message = null;
        if (IMExtensionsKt.isNonNullOrEmpty(((FileContent) aLambdaS588S0200000_12.l0).getFileId())) {
            InterfaceC559180Lph interfaceC559180LphLIZ = C1838840xqJ.LIZIZ.LIZ();
            Message message2 = ((FilePreviewActivity) aLambdaS588S0200000_12.l1).e;
            if (message2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
            } else {
                message = message2;
            }
            long conversationShortId = message.getConversationShortId();
            String fileId = ((FileContent) aLambdaS588S0200000_12.l0).getFileId();
            if (fileId == null) {
                fileId = "";
            }
            interfaceC559180LphLIZ.LJIIJJI(conversationShortId, fileId);
        } else {
            InterfaceC559180Lph interfaceC559180LphLIZ2 = C1838840xqJ.LIZIZ.LIZ();
            Message message3 = ((FilePreviewActivity) aLambdaS588S0200000_12.l1).e;
            if (message3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileMessage");
            } else {
                message = message3;
            }
            interfaceC559180LphLIZ2.LIZ(message);
        }
        ((FilePreviewActivity) aLambdaS588S0200000_12.l1).Z3("remove_from_group_favorites", false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS588S0200000_12(Message message, IMChangeStoryImageAnimFeedViewHolder iMChangeStoryImageAnimFeedViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = message;
        this.l1 = iMChangeStoryImageAnimFeedViewHolder;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        AppCompatDialog dialog = (AppCompatDialog) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    MobClickCombiner.onEvent((Activity) aLambdaS588S0200000_12.l0, "live_image_popup", "cancel");
                }
            } else {
                InterfaceC539640KzH headUploadHelper = ((C1515905pq) aLambdaS588S0200000_12.l1).LIZ.getHeadUploadHelper();
                if (headUploadHelper != null) {
                    headUploadHelper.LJIIJ(0);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "");
                eventMapBuilderNewBuilder.appendParam("enter_method", "");
                eventMapBuilderNewBuilder.appendParam("postion", "photo_album");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_upload_phone_method", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.subaccount.AccountAvatarPresenter", "com.ss.android.ugc.aweme.account.business.subaccount.AccountAvatarPresenter$openChooseAvatarBottomSheet$1", "invoke", "(Landroidx/appcompat/app/AppCompatDialog;I)V", "0");
            }
        } else {
            InterfaceC539640KzH headUploadHelper2 = ((C1515905pq) aLambdaS588S0200000_12.l1).LIZ.getHeadUploadHelper();
            if (headUploadHelper2 != null) {
                headUploadHelper2.LJIIJJI(0);
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "");
            eventMapBuilderNewBuilder2.appendParam("enter_method", "");
            eventMapBuilderNewBuilder2.appendParam("postion", "take_picture");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_upload_phone_method", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.account.business.subaccount.AccountAvatarPresenter", "com.ss.android.ugc.aweme.account.business.subaccount.AccountAvatarPresenter$openChooseAvatarBottomSheet$1", "invoke", "(Landroidx/appcompat/app/AppCompatDialog;I)V", "0");
        }
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        AppCompatDialog dialog = (AppCompatDialog) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue == 2) {
                    MobClickCombiner.onEvent((Activity) aLambdaS588S0200000_12.l0, "live_image_popup", "cancel");
                }
            } else {
                InterfaceC539640KzH headUploadHelper = ((C1516005pr) aLambdaS588S0200000_12.l1).LIZ.getHeadUploadHelper();
                if (headUploadHelper != null) {
                    headUploadHelper.LJIIJ(0);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "");
                eventMapBuilderNewBuilder.appendParam("enter_method", "");
                eventMapBuilderNewBuilder.appendParam("postion", "photo_album");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_upload_phone_method", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mobile.v3.presenter.AvatarPresenterV3", "com.ss.android.ugc.aweme.mobile.v3.presenter.AvatarPresenterV3$openChooseAvatarBottomSheet$1", "invoke", "(Landroidx/appcompat/app/AppCompatDialog;I)V", "0");
            }
        } else {
            InterfaceC539640KzH headUploadHelper2 = ((C1516005pr) aLambdaS588S0200000_12.l1).LIZ.getHeadUploadHelper();
            if (headUploadHelper2 != null) {
                headUploadHelper2.LJIIJJI(0);
            }
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "");
            eventMapBuilderNewBuilder2.appendParam("enter_method", "");
            eventMapBuilderNewBuilder2.appendParam("postion", "take_picture");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_upload_phone_method", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.mobile.v3.presenter.AvatarPresenterV3", "com.ss.android.ugc.aweme.mobile.v3.presenter.AvatarPresenterV3$openChooseAvatarBottomSheet$1", "invoke", "(Landroidx/appcompat/app/AppCompatDialog;I)V", "0");
        }
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        Object objCreateFailure;
        PoiUploadImgPreviewAdapter poiUploadImgPreviewAdapter = ((PoiImgUploadPreviewList) aLambdaS588S0200000_12.l1).f;
        if (((ArrayList) poiUploadImgPreviewAdapter.c).size() >= poiUploadImgPreviewAdapter.f) {
            Context context = (Context) aLambdaS588S0200000_12.l0;
            String string = context.getString(R.string.__res_0x7f11689d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(((PoiImgUploadPreviewList) aLambdaS588S0200000_12.l1).f.f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            DmtToast.makeNeutralToast(context, str).show();
        } else {
            final Context ctx = (Context) aLambdaS588S0200000_12.l0;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            try {
                objCreateFailure = File.createTempFile(O.C("Dy_poi_", new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date())), ".jpg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(ctx, Environment.DIRECTORY_PICTURES));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.cam38", "createCacheCaptureFile", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
                objCreateFailure = null;
            }
            final File file = (File) objCreateFailure;
            if (file != null) {
                C0KXL.LIZ = Uri.fromFile(file);
                if (ctx instanceof Activity) {
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with((Activity) ctx, TokenCert.Companion.with("bpea-poi_upload_img_by_camera_request_permission"));
                    ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
                    ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KX0
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List<String> list, List<String> list2) {
                            Intrinsics.checkNotNullParameter(list, "<unused var>");
                            Intrinsics.checkNotNullParameter(list2, "<unused var>");
                            if (z) {
                                Uri uriLIZ = C0I88.LIZ(ctx, file);
                                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                                intent.putExtra("output", uriLIZ);
                                intent.addFlags(3);
                                if (intent.resolveActivity(((ContextWrapper) ctx).getPackageManager()) != null) {
                                    Activity activity = (Activity) ctx;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 17776);
                                    activity.overridePendingTransition(R.anim.bottom_in, 0);
                                    return;
                                }
                                return;
                            }
                            DmtToast.makeNeutralToast(ctx, R.string.__res_0x7f1166c2).show();
                        }
                    });
                }
            }
            ((PoiImgUploadPreviewList) aLambdaS588S0200000_12.l1).LIZIZ("on_site");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        String str;
        PoiUploadImgPreviewAdapter poiUploadImgPreviewAdapter = ((PoiImgUploadPreviewList) aLambdaS588S0200000_12.l1).f;
        List<String> list = poiUploadImgPreviewAdapter.c;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (StringsKt__StringsJVMKt.startsWith$default((String) next, "file", false, 2, null)) {
                arrayList.add(next);
            }
        }
        if (arrayList.size() >= poiUploadImgPreviewAdapter.f) {
            Context context = (Context) aLambdaS588S0200000_12.l0;
            String string = context.getString(R.string.__res_0x7f11689d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(((PoiImgUploadPreviewList) aLambdaS588S0200000_12.l1).f.f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            DmtToast.makeNeutralToast(context, str2).show();
        } else {
            final Context context2 = (Context) aLambdaS588S0200000_12.l0;
            final PoiBundle poiBundle = ((PoiImgUploadPreviewList) aLambdaS588S0200000_12.l1).f.a;
            final ArrayList arrayList2 = new ArrayList(((PoiImgUploadPreviewList) aLambdaS588S0200000_12.l1).f.c);
            Intrinsics.checkNotNullParameter(context2, "context");
            if (context2 instanceof Activity) {
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with((Activity) context2, TokenCert.Companion.with("bpea-poi_choose_image_activity_request_permission"));
                String[] strArr = new String[1];
                if (Build.VERSION.SDK_INT >= 33) {
                    str = "android.permission.READ_MEDIA_IMAGES";
                } else {
                    str = "android.permission.READ_EXTERNAL_STORAGE";
                }
                strArr[0] = str;
                ezPermissionRequestBuilderWith.permissions(strArr);
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KXf
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> list2, List<String> list3) {
                        Intrinsics.checkNotNullParameter(list2, "<unused var>");
                        Intrinsics.checkNotNullParameter(list3, "<unused var>");
                        if (z) {
                            Intent intent = new Intent(context2, (Class<?>) ChooseImageActivity.class);
                            intent.putExtra("poi_bundle", poiBundle);
                            intent.putStringArrayListExtra("chosen_photos", arrayList2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context2, intent, 17769);
                            ((Activity) context2).overridePendingTransition(R.anim.bottom_in, 0);
                            return;
                        }
                        DmtToast.makeNegativeToast(context2, R.string.__res_0x7f1166c4, 0).show();
                    }
                });
            }
            ((PoiImgUploadPreviewList) aLambdaS588S0200000_12.l1).LIZIZ("photo_album");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(PublishModel publishModel, PublishModel publishModel2, Map<String, String> map) {
        super(2);
        this.$t = map;
        this.l0 = publishModel;
        this.l1 = publishModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(Continuation continuation, Continuation<? super Boolean> continuation2, IMShareImageHandler iMShareImageHandler) {
        super(2);
        this.$t = iMShareImageHandler;
        this.l0 = continuation;
        this.l1 = continuation2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS588S0200000_12 aLambdaS588S0200000_12, Object obj, Object obj2) {
        String string;
        String shareEnterMethod;
        LiveSharePackage liveSharePackage;
        String ownerName;
        Long lValueOf;
        String ownerId;
        String str;
        String string2;
        String str2;
        String anchorId;
        String shareEnterFrom;
        String anchorId2;
        String ownerName2;
        String ownerName3;
        String strSerialize;
        List<TextExtra> arrayList;
        String string3;
        String shareEnterFrom2;
        ShareParams shareParams;
        IRoom room;
        ShareParams shareParams2;
        ShareParams shareParams3;
        IRoom room2;
        ShareParams shareParams4;
        IRoom room3;
        ShareParams shareParams5;
        ShareParams shareParams6;
        IRoom room4;
        ShareParams shareParams7;
        ShareParams shareParams8;
        ShareParams shareParams9;
        com.ss.android.ugc.aweme.services.share_story.layout.View viewFindViewById;
        Constraints constraints;
        Align top;
        DynamicLayout dynamicLayout = (DynamicLayout) obj;
        String pic = (String) obj2;
        Intrinsics.checkNotNullParameter(pic, "pic");
        if (dynamicLayout != null && (viewFindViewById = DynamicLayoutExtKt.findViewById(dynamicLayout, "placeholderContainer")) != null && (constraints = viewFindViewById.getConstraints()) != null && (top = constraints.getTop()) != null) {
            top.setOffset(Float.valueOf(-100.0f));
        }
        C524500Kar c524500Kar = (C524500Kar) aLambdaS588S0200000_12.l1;
        C0L82 c0l82 = (C0L82) aLambdaS588S0200000_12.l0;
        String str3 = c0l82.LIZ;
        List<TextExtra> list = c0l82.LIZIZ;
        LiveSharePackage liveSharePackage2 = c524500Kar.LIZIZ;
        if (liveSharePackage2 != null) {
            ShareImageToStoryModel shareImageToStoryModel = new ShareImageToStoryModel(new ArrayList(), "", "", "", false, new LinkedHashMap(), null, new ArrayList(), null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), null, null, null, new ArrayList(), null, null, null, null, new ArrayList());
            String str4 = "";
            shareImageToStoryModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(pic));
            ShareParams shareParams10 = liveSharePackage2.a;
            String str5 = "null";
            if (shareParams10 == null || (string = Long.valueOf(shareParams10.getRoomId()).toString()) == null) {
                string = "null";
            }
            shareImageToStoryModel.setShareFromKey(string);
            shareImageToStoryModel.setShareFromType("8");
            shareImageToStoryModel.setEnterFrom("live");
            ShareParams shareParams11 = liveSharePackage2.a;
            if (shareParams11 == null || (shareEnterMethod = shareParams11.getShareEnterMethod()) == null) {
                shareEnterMethod = "null";
            }
            shareImageToStoryModel.setEnterMethod(shareEnterMethod);
            SharePackage sharePackage = c524500Kar.LIZJ.a;
            if (sharePackage instanceof LiveSharePackage) {
                liveSharePackage = (LiveSharePackage) sharePackage;
            } else {
                liveSharePackage = null;
            }
            Pair[] pairArr = new Pair[8];
            StringBuilder sb = StringBuilderCache.get();
            if (liveSharePackage != null && (shareParams9 = liveSharePackage.a) != null) {
                ownerName = shareParams9.getOwnerName();
            } else {
                ownerName = null;
            }
            sb.append(ownerName);
            sb.append("的直播间");
            pairArr[0] = TuplesKt.to("jumpTitle", StringBuilderCache.release(sb));
            Uri.Builder builderBuildUpon = Uri.parse("sslocal://webcast_room").buildUpon();
            if (liveSharePackage != null && (shareParams8 = liveSharePackage.a) != null) {
                lValueOf = Long.valueOf(shareParams8.getRoomId());
            } else {
                lValueOf = null;
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("room_id", String.valueOf(lValueOf));
            if (liveSharePackage != null && (shareParams7 = liveSharePackage.a) != null) {
                ownerId = shareParams7.getOwnerId();
            } else {
                ownerId = null;
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("user_id", String.valueOf(ownerId)).appendQueryParameter("need_switch_to_profile", ProfileManager.VERSION).appendQueryParameter("enter_method", "share_to_diary");
            Intrinsics.checkNotNullExpressionValue(builderAppendQueryParameter2, "appendQueryParameter(...)");
            if (LocalTestShareLiveToDailySetting.getEnable()) {
                builderAppendQueryParameter2.appendQueryParameter("enter_from_merge", "homepage_familiar");
            }
            if (liveSharePackage != null && (shareParams6 = liveSharePackage.a) != null && (room4 = shareParams6.getRoom()) != null && room4.isMergeFirstShow()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[1] = TuplesKt.to("jumpUrl", builderAppendQueryParameter2.appendQueryParameter("is_first_play", str).appendQueryParameter("show_toast", ProfileManager.VERSION).build().toString());
            if (liveSharePackage == null || (shareParams5 = liveSharePackage.a) == null || (string2 = Long.valueOf(shareParams5.getRoomId()).toString()) == null) {
                string2 = "";
            }
            pairArr[2] = TuplesKt.to("roomID", string2);
            if (liveSharePackage != null && (shareParams4 = liveSharePackage.a) != null && (room3 = shareParams4.getRoom()) != null && room3.isMergeFirstShow()) {
                str2 = "1000";
            } else {
                str2 = "2";
            }
            pairArr[3] = TuplesKt.to("livingStatus", str2);
            if (liveSharePackage == null || (shareParams3 = liveSharePackage.a) == null || (room2 = shareParams3.getRoom()) == null || (anchorId = room2.getAnchorId()) == null) {
                anchorId = "";
            }
            pairArr[4] = TuplesKt.to("authorUid", anchorId);
            pairArr[5] = TuplesKt.to("enterMethod", "share_to_diary");
            if (liveSharePackage == null || (shareParams2 = liveSharePackage.a) == null || (shareEnterFrom = shareParams2.getShareEnterFrom()) == null) {
                shareEnterFrom = "";
            }
            pairArr[6] = TuplesKt.to("enterFromMerge", shareEnterFrom);
            if (liveSharePackage == null || (shareParams = liveSharePackage.a) == null || (room = shareParams.getRoom()) == null || (anchorId2 = room.getAnchorId()) == null) {
                anchorId2 = "";
            }
            pairArr[7] = TuplesKt.to("anchorId", anchorId2);
            shareImageToStoryModel.setExtraInfo(MapsKt__MapsKt.mutableMapOf(pairArr));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('@');
            ShareParams shareParams12 = liveSharePackage2.a;
            if (shareParams12 != null) {
                ownerName2 = shareParams12.getOwnerName();
            } else {
                ownerName2 = null;
            }
            sb2.append(ownerName2);
            sb2.append("直播间");
            shareImageToStoryModel.setTitle1(StringBuilderCache.release(sb2));
            Music music = new Music(MusicConfigStrategy.NoneMusic, null, null, null, null, null, MusicType.DEFAULT, null, null, null, null, null, null, null, MusicApplyType.MUSIC_APPLY_TYPE_DEFAULT);
            music.setShowMusicCapsule(Boolean.TRUE);
            music.setStrategy(MusicConfigStrategy.Hot);
            shareImageToStoryModel.setMusic(music);
            shareImageToStoryModel.setNeedImageIcon(Boolean.FALSE);
            ShareParams shareParams13 = liveSharePackage2.a;
            if (shareParams13 != null && (shareEnterFrom2 = shareParams13.getShareEnterFrom()) != null) {
                str5 = shareEnterFrom2;
            }
            shareImageToStoryModel.setShootEnterFrom(str5);
            c524500Kar.LIZJ.getClass();
            Gson gsonLIZ = C09E0.LIZ();
            Pair[] pairArr2 = new Pair[1];
            HashMap[] mapArr = new HashMap[2];
            Pair[] pairArr3 = new Pair[2];
            pairArr3[0] = TuplesKt.to("biz", "5");
            ShareParams shareParams14 = liveSharePackage2.a;
            if (shareParams14 == null || (ownerName3 = shareParams14.getOwnerName()) == null) {
                ownerName3 = "";
            }
            pairArr3[1] = TuplesKt.to(MiPushMessage.KEY_CONTENT, ownerName3);
            mapArr[0] = MapsKt__MapsKt.hashMapOf(pairArr3);
            Pair[] pairArr4 = new Pair[2];
            pairArr4[0] = TuplesKt.to("biz", "7");
            ShareParams shareParams15 = liveSharePackage2.a;
            if (shareParams15 != null && (string3 = Long.valueOf(shareParams15.getRoomId()).toString()) != null) {
                str4 = string3;
            }
            pairArr4[1] = TuplesKt.to(MiPushMessage.KEY_CONTENT, str4);
            mapArr[1] = MapsKt__MapsKt.hashMapOf(pairArr4);
            pairArr2[0] = TuplesKt.to("related_review_content", CollectionsKt__CollectionsKt.arrayListOf(mapArr));
            String json = GsonProtectorUtils.toJson(gsonLIZ, MapsKt__MapsKt.hashMapOf(pairArr2));
            json.toString();
            shareImageToStoryModel.setUnmodifiablePublishParams(json);
            if (dynamicLayout != null) {
                strSerialize = SerializerUtilKt.serialize(dynamicLayout);
            } else {
                strSerialize = null;
            }
            shareImageToStoryModel.setDynamicLayout(strSerialize);
            shareImageToStoryModel.setPublishTitle(str3);
            if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                arrayList = new ArrayList<>();
            }
            shareImageToStoryModel.setTextExtra(arrayList);
            IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
            Context context = c524500Kar.LIZ;
            ShareToDailyChannel shareToDailyChannel = c524500Kar.LIZJ;
            shareToDailyChannel.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            NoticeSessionUtilsKt.runOnMain(shareToDailyChannel, new ALambdaS549S0200000_24(shareToDailyChannel, context, 91));
            iToolsExternalBusinessServiceLJJJJZI.LJJIJLIJ(context, shareImageToStoryModel, new C545590LLe(shareToDailyChannel, context, null, new Ref.LongRef()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS588S0200000_12(Function2 function2, Function2<? super Boolean, ? super Boolean, Unit> function22, Ref.ObjectRef<PluginLoadingDialogFragment> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l0 = function2;
        this.l1 = function22;
    }
}
