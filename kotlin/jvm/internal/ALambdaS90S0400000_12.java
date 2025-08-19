package kotlin.jvm.internal;

import X.C02S6;
import X.C041T;
import X.C0K3X;
import X.C0K5P;
import X.C0K5R;
import X.C0K5T;
import X.C0K9S;
import X.C0KL4;
import X.C0KL7;
import X.C0KMP;
import X.C0KMR;
import X.C0KN7;
import X.C0KNJ;
import X.C0KNK;
import X.C0KNM;
import X.C0L82;
import X.C0L83;
import X.C0L8H;
import X.C0LAL;
import X.C0LLN;
import X.C0RLG;
import X.C0RLH;
import X.C1868270ybm;
import X.C2344021GiT;
import X.C2354121Gyl;
import X.C2354161Gyp;
import X.C423120Gbj;
import X.C500200Jcl;
import X.C505110Jkg;
import X.C520400KMh;
import X.C520480KMp;
import X.C520490KMq;
import X.C528980Ki5;
import X.C788130Up6;
import X.C947380aeT;
import X.InterfaceC1658930tA8;
import X.InterfaceC499850JcC;
import X.InterfaceC500160Jch;
import X.InterfaceC516270K6k;
import X.InterfaceC520550KMw;
import X.InterfaceC528970Ki4;
import X.InterfaceC947270aeI;
import Y.ACallableS392S0100000_4;
import Y.AConsumerS99S0100000_12;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ActivityCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import bolts.Task;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creationkit.jni.INPPreprocessCustomInfoCallback;
import com.bytedance.creationkit.jni.NPCustomRequestInfo;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.salamander.endlive.FOLLOW_ANIMATION;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumMobUtilsKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentAsStoryHelper;
import com.ss.android.ugc.aweme.forward.comment.longpress.item.ForwardCommentPresentV2$silentPublish$1;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hybrid.RequestSystemContactPermissionMethod;
import com.ss.android.ugc.aweme.im.sdk.media.process.MediaProcessor;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.LabelTabSessionListLogic;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.mediachoose.IVideoLegalCheckerAndToastServiceImpl;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationAssetMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreateFileMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiSelectAssetMethod;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.ISmartVideoAnchorService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.flow.result.AlbumFlowItem;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.IMAlbumFlowResult;
import com.ss.android.ugc.aweme.services.external.ability.PoiAvMusicHolder;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.services.social.GenerateStickerConfig;
import com.ss.android.ugc.aweme.services.social.VideoEditGenerateInfo;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS25S0500000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public class ALambdaS90S0400000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(C2344021GiT c2344021GiT, C2344021GiT c2344021GiT2, Message message, UrlModel urlModel, Function1<? super Pair<C2354121Gyl, ? extends Map<String, String>>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = c2344021GiT;
        this.l1 = c2344021GiT2;
        this.l3 = message;
        this.l2 = urlModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(Activity activity, Activity activity2, CompletionBlock<C0K5P> completionBlock, InterfaceC516270K6k interfaceC516270K6k, Creation creation) {
        super(1);
        this.$t = creation;
        this.l1 = activity;
        this.l0 = activity2;
        this.l3 = completionBlock;
        this.l2 = interfaceC516270K6k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(Activity activity, Activity activity2, Creation creation, CompletionBlock<C0K5R> completionBlock, XPoiCreationEditMethod xPoiCreationEditMethod) {
        super(1);
        this.$t = xPoiCreationEditMethod;
        this.l0 = activity;
        this.l2 = activity2;
        this.l1 = creation;
        this.l3 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(Intent intent, Intent intent2, ArrayList<C0KNM> arrayList, VideoPublishEditModel videoPublishEditModel, Activity activity) {
        super(1);
        this.$t = activity;
        this.l2 = intent;
        this.l3 = intent2;
        this.l1 = arrayList;
        this.l0 = videoPublishEditModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(Fragment fragment, Fragment fragment2, Fragment fragment3, ViewGroup viewGroup, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = fragment;
        this.l3 = fragment2;
        this.l0 = fragment3;
        this.l1 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, WeakReference<FragmentActivity> weakReference, VideoEditGenerateInfo videoEditGenerateInfo, Pair<Integer, Integer> pair) {
        super(1);
        this.$t = pair;
        this.l0 = fragmentActivity;
        this.l1 = fragmentActivity2;
        this.l2 = weakReference;
        this.l3 = videoEditGenerateInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0400000_12(LabelTabSessionListLogic labelTabSessionListLogic, SessionListState.LoadMoreStatus loadMoreStatus, Ref.BooleanRef booleanRef, TraceLog traceLog, int i) {
        super(1);
        this.$t = i;
        this.l3 = labelTabSessionListLogic;
        this.l0 = loadMoreStatus;
        this.l1 = booleanRef;
        this.l2 = traceLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(IVideoLegalCheckerAndToastServiceImpl iVideoLegalCheckerAndToastServiceImpl, IVideoLegalCheckerAndToastServiceImpl iVideoLegalCheckerAndToastServiceImpl2, Function3<? super String, ? super Long, ? super Boolean, Unit> function3, MediaModel mediaModel, Function4<? super String, ? super Long, ? super Integer, ? super String, Unit> function4) {
        super(1);
        this.$t = function4;
        this.l3 = iVideoLegalCheckerAndToastServiceImpl;
        this.l2 = iVideoLegalCheckerAndToastServiceImpl2;
        this.l0 = function3;
        this.l1 = mediaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(XPoiGetPresetDataMethod xPoiGetPresetDataMethod, XPoiGetPresetDataMethod xPoiGetPresetDataMethod2, InterfaceC520550KMw interfaceC520550KMw, com.bytedance.ies.xbridge.model.idl.CompletionBlock<C0KNJ> completionBlock, AVPublishInfo aVPublishInfo) {
        super(1);
        this.$t = aVPublishInfo;
        this.l3 = xPoiGetPresetDataMethod;
        this.l2 = xPoiGetPresetDataMethod2;
        this.l1 = interfaceC520550KMw;
        this.l0 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(XPoiGetPresetDataMethod xPoiGetPresetDataMethod, XPoiGetPresetDataMethod xPoiGetPresetDataMethod2, AVPublishInfo aVPublishInfo, InterfaceC520550KMw interfaceC520550KMw, com.bytedance.ies.xbridge.model.idl.CompletionBlock<C0KNJ> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l3 = xPoiGetPresetDataMethod;
        this.l0 = xPoiGetPresetDataMethod2;
        this.l2 = aVPublishInfo;
        this.l1 = interfaceC520550KMw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(XPoiSelectAssetMethod xPoiSelectAssetMethod, XPoiSelectAssetMethod xPoiSelectAssetMethod2, IBDXBridgeContext iBDXBridgeContext, C0KMP c0kmp, CompletionBlock<C0KMR> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l3 = xPoiSelectAssetMethod;
        this.l0 = xPoiSelectAssetMethod2;
        this.l2 = iBDXBridgeContext;
        this.l1 = c0kmp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0400000_12(EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizData bizData, Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l2 = editComposerCompat;
        this.l3 = publishComposer;
        this.l0 = bizData;
        this.l1 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0400000_12(VideoComposer videoComposer, PublishComposer publishComposer, BizData bizData, Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoComposer;
        this.l3 = publishComposer;
        this.l0 = bizData;
        this.l1 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0400000_12(EditorComposer editorComposer, PublishComposer publishComposer, BizData bizData, Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l2 = editorComposer;
        this.l3 = publishComposer;
        this.l0 = bizData;
        this.l1 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(WeakReference weakReference, WeakReference<FragmentActivity> weakReference2, ObservableEmitter<Boolean> observableEmitter, MusicModel musicModel, Bundle bundle) {
        super(1);
        this.$t = bundle;
        this.l1 = weakReference;
        this.l2 = weakReference2;
        this.l3 = observableEmitter;
        this.l0 = musicModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(Function1 function1, Function1<? super Function1<? super Boolean, Boolean>, Unit> function12, Function1<? super Function1<? super FOLLOW_ANIMATION, ? extends FOLLOW_ANIMATION>, Unit> function13, Ref.ObjectRef<InterfaceC500160Jch> objectRef, C947380aeT c947380aeT) {
        super(1);
        this.$t = c947380aeT;
        this.l2 = function1;
        this.l3 = function12;
        this.l0 = function13;
        this.l1 = objectRef;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        List<C520480KMp> albumAssertList = (List) obj;
        Intrinsics.checkNotNullParameter(albumAssertList, "albumAssertList");
        ((XPoiSelectAssetMethod) aLambdaS90S0400000_12.l3).LIZJ((IBDXBridgeContext) aLambdaS90S0400000_12.l0, (C0KMP) aLambdaS90S0400000_12.l2, albumAssertList, (CompletionBlock) aLambdaS90S0400000_12.l1, "images");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        List<C520480KMp> albumAssertList = (List) obj;
        Intrinsics.checkNotNullParameter(albumAssertList, "albumAssertList");
        ((XPoiSelectAssetMethod) aLambdaS90S0400000_12.l3).LIZJ((IBDXBridgeContext) aLambdaS90S0400000_12.l0, (C0KMP) aLambdaS90S0400000_12.l2, albumAssertList, (CompletionBlock) aLambdaS90S0400000_12.l1, "shoot");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Activity activity = (Activity) aLambdaS90S0400000_12.l1;
        final CompletionBlock completionBlock = (CompletionBlock) aLambdaS90S0400000_12.l0;
        final InterfaceC516270K6k interfaceC516270K6k = (InterfaceC516270K6k) aLambdaS90S0400000_12.l3;
        final Creation creation = (Creation) aLambdaS90S0400000_12.l2;
        execute.asyncService(activity, "XPoiCreateFileMethod", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreateFileMethod$handle$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                final CompletionBlock<C0K5P> completionBlock2 = completionBlock;
                final InterfaceC516270K6k interfaceC516270K6k2 = interfaceC516270K6k;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreateFileMethod$handle$1$1$onLoad$1
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "XPoiCreateFileMethod.CallbackTag";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, final IFlowResult iFlowResult, String mediaSource) {
                        String strJoinToString$default;
                        String strJoinToString$default2;
                        String str2;
                        List<String> first;
                        List<String> second;
                        List<String> second2;
                        List<String> first2;
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        String str3 = null;
                        if (Intrinsics.areEqual(actionTag, "RecordBackFlowControl")) {
                            CompletionBlock<C0K5P> completionBlock3 = completionBlock2;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0K5P.class);
                            C0K5P c0k5p = (C0K5P) xBaseModelCreateXModel;
                            c0k5p.setMaterials(CollectionsKt__CollectionsKt.emptyList());
                            String lowerCase = flowPage.name().toLowerCase();
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            c0k5p.setContentSource(lowerCase);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                        if (z) {
                            if (flowPage == FlowPage.ALBUM && Intrinsics.areEqual(actionTag, "AlbumFileFlowControlNextService") && (iFlowResult instanceof IMAlbumFlowResult)) {
                                final ArrayList arrayList = new ArrayList();
                                final InterfaceC516270K6k interfaceC516270K6k3 = interfaceC516270K6k2;
                                Observable observableMerge = Observable.merge(Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreateFileMethod$handle$1$1$onLoad$1$onResult$3
                                    @Override // io.reactivex.ObservableOnSubscribe
                                    public final void subscribe(ObservableEmitter<C0K5T> emitter) {
                                        String uri;
                                        T next;
                                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                                        Iterator<T> it = ((IMAlbumFlowResult) iFlowResult).getResult().iterator();
                                        while (true) {
                                            uri = null;
                                            if (it.hasNext()) {
                                                next = it.next();
                                                AlbumFlowItem albumFlowItem = (AlbumFlowItem) next;
                                                if (albumFlowItem.isVideo() && !TextUtils.isEmpty(albumFlowItem.getUri())) {
                                                    break;
                                                }
                                            } else {
                                                next = (T) null;
                                                break;
                                            }
                                        }
                                        AlbumFlowItem albumFlowItem2 = next;
                                        if (albumFlowItem2 != null) {
                                            uri = albumFlowItem2.getUri();
                                        }
                                        if (TextUtils.isEmpty(uri)) {
                                            emitter.onComplete();
                                            return;
                                        }
                                        int i2 = XPoiCreateFileMethod.d;
                                        Uri uri2 = Uri.parse(uri);
                                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                                        XPoiCreateFileMethod.Companion.LIZJ(XPoiCreateFileMethod.Companion.LIZ(uri2), interfaceC516270K6k3.getVideoToken(), new ALambdaS843S0100000_12(emitter, (ObservableEmitter<String>) 282), new ALambdaS949S0100000_12(emitter, (ObservableEmitter<C500200Jcl>) 41));
                                    }
                                }), Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreateFileMethod$handle$1$1$onLoad$1$onResult$4
                                    @Override // io.reactivex.ObservableOnSubscribe
                                    public final void subscribe(ObservableEmitter<C0K5T> emitter) {
                                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                                        List<AlbumFlowItem> result = ((IMAlbumFlowResult) iFlowResult).getResult();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (T t2 : result) {
                                            AlbumFlowItem albumFlowItem = (AlbumFlowItem) t2;
                                            if (!albumFlowItem.isVideo() && !TextUtils.isEmpty(albumFlowItem.getUri())) {
                                                arrayList2.add(t2);
                                            }
                                        }
                                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                                        Iterator it = arrayList2.iterator();
                                        while (it.hasNext()) {
                                            AlbumFlowItem albumFlowItem2 = (AlbumFlowItem) it.next();
                                            int i2 = XPoiCreateFileMethod.d;
                                            Uri uri = Uri.parse(albumFlowItem2.getUri());
                                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                            arrayList3.add(XPoiCreateFileMethod.Companion.LIZ(uri));
                                        }
                                        ArrayList arrayList4 = new ArrayList();
                                        Iterator it2 = arrayList3.iterator();
                                        while (it2.hasNext()) {
                                            Object next = it2.next();
                                            if (!TextUtils.isEmpty((String) next)) {
                                                arrayList4.add(next);
                                            }
                                        }
                                        int i3 = XPoiCreateFileMethod.d;
                                        XPoiCreateFileMethod.Companion.LIZIZ(arrayList4, new ALambdaS843S0100000_12(emitter, (ObservableEmitter<String>) 283), new ALambdaS896S0100000_12((ObservableEmitter) emitter, (ObservableEmitter<ShelfCardInfo>) 686));
                                    }
                                }));
                                AConsumerS99S0100000_12 aConsumerS99S0100000_12 = new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((List) arrayList, (List<String>) 687), 79);
                                AConsumerS99S0100000_12 aConsumerS99S0100000_122 = new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((CompletionBlock) completionBlock2, (CompletionBlock<Object>) 688), 79);
                                final CompletionBlock<C0K5P> completionBlock4 = completionBlock2;
                                observableMerge.subscribe(aConsumerS99S0100000_12, aConsumerS99S0100000_122, new Action() { // from class: X.0JeT
                                    @Override // io.reactivex.functions.Action
                                    public final void run() {
                                        CompletionBlock<C0K5P> completionBlock5 = completionBlock4;
                                        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0K5P.class);
                                        C0K5P c0k5p2 = (C0K5P) xBaseModelCreateXModel2;
                                        c0k5p2.setMaterials(arrayList);
                                        c0k5p2.setContentSource("album");
                                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock5, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                                    }
                                });
                            }
                            if (flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, "EditorCompileAndClosePageFlowControl") && (iFlowResult instanceof EditorCompileFlowResult)) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("imgPath List = ");
                                EditorCompileFlowResult editorCompileFlowResult = (EditorCompileFlowResult) iFlowResult;
                                Pair<List<String>, List<String>> result = editorCompileFlowResult.getResult();
                                if (result != null && (first2 = result.getFirst()) != null) {
                                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(first2, null, null, null, 0, null, (XPoiCreateFileMethod$handle$1$1$onLoad$1$onResult$8) new Function1<String, CharSequence>() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreateFileMethod$handle$1$1$onLoad$1$onResult$8
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ CharSequence invoke(String str4) {
                                            String it = str4;
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(it);
                                            sb2.append(',');
                                            return StringBuilderCache.release(sb2);
                                        }
                                    }, 31, null);
                                } else {
                                    strJoinToString$default = null;
                                }
                                sb.append(strJoinToString$default);
                                StringBuilderCache.release(sb);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("video List = ");
                                Pair<List<String>, List<String>> result2 = editorCompileFlowResult.getResult();
                                if (result2 != null && (second2 = result2.getSecond()) != null) {
                                    strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(second2, null, null, null, 0, null, (XPoiCreateFileMethod$handle$1$1$onLoad$1$onResult$9) new Function1<String, CharSequence>() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreateFileMethod$handle$1$1$onLoad$1$onResult$9
                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ CharSequence invoke(String str4) {
                                            String it = str4;
                                            Intrinsics.checkNotNullParameter(it, "it");
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(it);
                                            sb3.append(',');
                                            return StringBuilderCache.release(sb3);
                                        }
                                    }, 31, null);
                                } else {
                                    strJoinToString$default2 = null;
                                }
                                sb2.append(strJoinToString$default2);
                                StringBuilderCache.release(sb2);
                                Pair<List<String>, List<String>> result3 = editorCompileFlowResult.getResult();
                                if (result3 != null && (second = result3.getSecond()) != null) {
                                    str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) second);
                                } else {
                                    str2 = null;
                                }
                                Pair<List<String>, List<String>> result4 = editorCompileFlowResult.getResult();
                                if (result4 != null && (first = result4.getFirst()) != null) {
                                    str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) first);
                                }
                                if (!TextUtils.isEmpty(str2) && str2 != null) {
                                    int i2 = XPoiCreateFileMethod.d;
                                    XPoiCreateFileMethod.Companion.LIZJ(str2, interfaceC516270K6k2.getVideoToken(), new ALambdaS843S0100000_12(completionBlock2, (CompletionBlock<C0K9S>) 280), new ALambdaS949S0100000_12(completionBlock2, (CompletionBlock<C0K5P>) 40));
                                } else if (str3 != null && !TextUtils.isEmpty(str3)) {
                                    int i3 = XPoiCreateFileMethod.d;
                                    XPoiCreateFileMethod.Companion.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(str3), new ALambdaS843S0100000_12(completionBlock2, (CompletionBlock<C0K9S>) 281), new ALambdaS896S0100000_12((CompletionBlock) completionBlock2, (CompletionBlock<Object>) 685));
                                } else {
                                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, -4, null, null, 6, null);
                                }
                            }
                        }
                    }
                });
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    Creation creation2 = creation;
                    IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, currentActivity, new CameraComposer(null, null, null, null, null, null, null, null), new EditComposerCompat(), creation2.getPublish(), creation2.getBizData(), creation2.getFeatureConfig(), creation2.getFlowConfig(), null, null, 384, null);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS90S0400000_12.l0;
        final Creation creation = (Creation) aLambdaS90S0400000_12.l2;
        final CompletionBlock completionBlock = (CompletionBlock) aLambdaS90S0400000_12.l1;
        final XPoiCreationEditMethod xPoiCreationEditMethod = (XPoiCreationEditMethod) aLambdaS90S0400000_12.l3;
        execute.asyncService(activity, "creationEdit", new SimpleServiceLoadCallback() { // from class: X.0JcF
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                final CompletionBlock<C0K5R> completionBlock2 = completionBlock;
                final XPoiCreationEditMethod xPoiCreationEditMethod2 = xPoiCreationEditMethod;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0JgB
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "life.creationEdit";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                        List<String> first;
                        ArrayList arrayList;
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        if (z) {
                            if (flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, "EditorCompileAndClosePageFlowControl") && (iFlowResult instanceof EditorCompileFlowResult)) {
                                CompletionBlock<C0K5R> completionBlock3 = completionBlock2;
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C0K5R.class);
                                XPoiCreationEditMethod xPoiCreationEditMethod3 = xPoiCreationEditMethod2;
                                C0K5R c0k5r = (C0K5R) xBaseModelCreateXModel;
                                c0k5r.setErrorCode(0);
                                EditorCompileFlowResult editorCompileFlowResult = (EditorCompileFlowResult) iFlowResult;
                                c0k5r.setMusicId(editorCompileFlowResult.getMusicId());
                                Pair<List<String>, List<String>> result = editorCompileFlowResult.getResult();
                                if (result != null) {
                                    first = result.getFirst();
                                } else {
                                    first = null;
                                }
                                xPoiCreationEditMethod3.getClass();
                                if (first != null) {
                                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(first, 10));
                                    for (String str2 : first) {
                                        C0K5X c0k5x = (C0K5X) XBridgeKTXKt.createXModel(C0K5X.class);
                                        C0K5U c0k5u = (C0K5U) XBridgeKTXKt.createXModel(C0K5U.class);
                                        c0k5u.setUrl(str2);
                                        c0k5u.setLocal(Boolean.TRUE);
                                        c0k5u.setFileType(1);
                                        c0k5x.setRespResource(c0k5u);
                                        arrayList.add(c0k5x);
                                    }
                                } else {
                                    arrayList = null;
                                }
                                c0k5r.setRespInstances(arrayList);
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                xPoiCreationEditMethod2.LIZLLL(0, 0, null);
                            }
                            if (flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, "POICommentEditorBackWithNoDialogFlowControl") && (iFlowResult instanceof EditorCompileFlowResult)) {
                                XPoiCreationEditMethod.LJ(xPoiCreationEditMethod2, completionBlock2, 999, "用户取消", 56);
                            }
                        }
                    }
                });
                Activity activity2 = activity;
                EditorComposer infiniEditor = creation.getInfiniEditor();
                Intrinsics.checkNotNull(infiniEditor);
                IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity2, infiniEditor, creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), null, null, 384, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setEditor((EditComposerCompat) aLambdaS90S0400000_12.l2);
        creation.setPublish((PublishComposer) aLambdaS90S0400000_12.l3);
        creation.setBizData((BizData) aLambdaS90S0400000_12.l0);
        creation.setCallback((Callback) aLambdaS90S0400000_12.l1);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(712)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setEditor((EditComposerCompat) aLambdaS90S0400000_12.l2);
        creation.setPublish((PublishComposer) aLambdaS90S0400000_12.l3);
        creation.setBizData((BizData) aLambdaS90S0400000_12.l0);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(713)));
        creation.setCallback((Callback) aLambdaS90S0400000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor((EditorComposer) aLambdaS90S0400000_12.l2);
        creation.setPublish((PublishComposer) aLambdaS90S0400000_12.l3);
        creation.setBizData((BizData) aLambdaS90S0400000_12.l0);
        creation.setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(714)));
        creation.setCallback((Callback) aLambdaS90S0400000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setOldEditor((VideoComposer) aLambdaS90S0400000_12.l2);
        creation.setPublish((PublishComposer) aLambdaS90S0400000_12.l3);
        creation.setBizData((BizData) aLambdaS90S0400000_12.l0);
        creation.setCallback((Callback) aLambdaS90S0400000_12.l1);
        creation.setStartPage(CreationDslKt.startPage(new ALambdaS896S0100000_12((VideoComposer) aLambdaS90S0400000_12.l2, 832)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        final List stickerConfig = (List) obj;
        Intrinsics.checkNotNullParameter(stickerConfig, "stickerConfig");
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS90S0400000_12.l0;
        final WeakReference weakReference = (WeakReference) aLambdaS90S0400000_12.l1;
        final VideoEditGenerateInfo videoEditGenerateInfo = (VideoEditGenerateInfo) aLambdaS90S0400000_12.l2;
        final Pair pair = (Pair) aLambdaS90S0400000_12.l3;
        return Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.social.adapter.GenerateChallengeAdapter$getDirectPublishChallenge$1$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<List<StickerItemModel>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final FragmentActivity fragmentActivity2 = fragmentActivity;
                Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.social.adapter.GenerateChallengeAdapter$getDirectPublishChallenge$1$1.1
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Effect> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        C0LLN.LJFF(fragmentActivity2, "1230236", new ALambdaS890S0100000_6(it, (ObservableEmitter<Unit>) 715), new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 584));
                    }
                }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS25S0500000_12((WeakReference) weakReference, (WeakReference<FragmentActivity>) emitter, (ObservableEmitter<List<StickerItemModel>>) videoEditGenerateInfo, (VideoEditGenerateInfo) stickerConfig, (List<GenerateStickerConfig>) pair, (Pair<Integer, Integer>) 11), 93), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(743), 93));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Context context = ((View) aLambdaS90S0400000_12.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final VideoItemParams videoItemParams = (VideoItemParams) aLambdaS90S0400000_12.l3;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS90S0400000_12.l2;
        final Function0 function0 = (Function0) aLambdaS90S0400000_12.l1;
        execute.asyncService(context, "smart_video_anchor", new IExternalService.ServiceLoadCallback() { // from class: X.0Jd9
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                FragmentActivity activity;
                Intrinsics.checkNotNullParameter(service, "service");
                ISmartVideoAnchorService iSmartVideoAnchorServiceSmartVideoAnchorService = execute.smartVideoAnchorService();
                Fragment fragment = videoItemParams.fragment;
                if (fragment != null) {
                    activity = fragment.getActivity();
                } else {
                    activity = null;
                }
                Aweme aweme = videoItemParams.getAweme();
                String str = objectRef.element;
                String eventType = videoItemParams.getEventType();
                if (eventType == null) {
                    eventType = "";
                }
                iSmartVideoAnchorServiceSmartVideoAnchorService.clickAnchor(activity, aweme, str, eventType, function0);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        ((INPPreprocessCustomInfoCallback) aLambdaS90S0400000_12.l2).onProgress(((NPCustomRequestInfo) aLambdaS90S0400000_12.l3).getTemplateID(), ((AtomicInteger) aLambdaS90S0400000_12.l1).incrementAndGet() / ((ArrayList) aLambdaS90S0400000_12.l0).size());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final WeakReference weakReference = (WeakReference) aLambdaS90S0400000_12.l1;
        final ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS90S0400000_12.l2;
        final MusicModel musicModel = (MusicModel) aLambdaS90S0400000_12.l3;
        final Bundle bundle = (Bundle) aLambdaS90S0400000_12.l0;
        execute.asyncService("mini_share", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.minilunaplayer.views.infos.share.LunaShareDailyViewModel$composeMusicVideo$1$1$1
            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                observableEmitter.onError(new Throwable("external service not found"));
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                FragmentActivity fragmentActivity = weakReference.get();
                if (fragmentActivity == null) {
                    observableEmitter.onNext(Boolean.FALSE);
                    observableEmitter.onComplete();
                    return;
                }
                IStoryService iStoryServiceStoryService = service.uiService().storyService();
                MusicModel musicModel2 = musicModel;
                Bundle bundle2 = bundle;
                AFLambdaS365S0000000_12 aFLambdaS365S0000000_12 = AFLambdaS365S0000000_12.get$arr$(527);
                final ObservableEmitter<Boolean> observableEmitter2 = observableEmitter;
                iStoryServiceStoryService.startMusicStareCompose(fragmentActivity, musicModel2, "mini_share", bundle2, true, aFLambdaS365S0000000_12, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.minilunaplayer.views.infos.share.LunaShareDailyViewModel$composeMusicVideo$1$1$1$onLoad$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        bool.booleanValue();
                        observableEmitter2.onNext(Boolean.TRUE);
                        observableEmitter2.onComplete();
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        ((Ref.BooleanRef) aLambdaS90S0400000_12.l2).element = true;
        LifeCreationAssetMethod lifeCreationAssetMethod = (LifeCreationAssetMethod) aLambdaS90S0400000_12.l3;
        List list = (List) aLambdaS90S0400000_12.l1;
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS90S0400000_12.l0;
        lifeCreationAssetMethod.getClass();
        LifeCreationAssetMethod.LJFF(list, "shoot", completionBlock, "add");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            ((Function1) aLambdaS90S0400000_12.l2).invoke(new ALambdaS22S0010000_12(zBooleanValue, 4));
            ((Function1) aLambdaS90S0400000_12.l3).invoke(AFLambdaS365S0000000_12.get$arr$(111));
            InterfaceC499850JcC interfaceC499850JcC = (InterfaceC499850JcC) ((Ref.ObjectRef) aLambdaS90S0400000_12.l0).element;
            if (interfaceC499850JcC != null) {
                interfaceC499850JcC.LIZJ(AFLambdaS365S0000000_12.get$arr$(112));
            }
            C947380aeT c947380aeT = (C947380aeT) aLambdaS90S0400000_12.l1;
            InterfaceC947270aeI interfaceC947270aeI = c947380aeT.LJI;
            if (interfaceC947270aeI != null) {
                interfaceC947270aeI.LJII(c947380aeT.LJII);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        String str;
        AVMusic music;
        String musicId;
        AVMusic music2;
        List<? extends C0KNK> imageList = (List) obj;
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        com.bytedance.ies.xbridge.model.idl.XBaseModel xBaseModelCreateXModel = com.bytedance.ies.xbridge.utils.XBridgeKTXKt.createXModel((Class<com.bytedance.ies.xbridge.model.idl.XBaseModel>) C0KNJ.class);
        AVPublishInfo aVPublishInfo = (AVPublishInfo) aLambdaS90S0400000_12.l0;
        C0KNJ c0knj = (C0KNJ) xBaseModelCreateXModel;
        c0knj.setImageList(imageList);
        c0knj.setSize(Integer.valueOf(imageList.size()));
        String str2 = "";
        if (imageList.isEmpty() || (music2 = aVPublishInfo.getMusic()) == null || (str = music2.musicName) == null) {
            str = "";
        }
        c0knj.setMusic(str);
        if (!imageList.isEmpty() && (music = aVPublishInfo.getMusic()) != null && (musicId = music.getMusicId()) != null) {
            str2 = musicId;
        }
        c0knj.setMusicId(str2);
        C520400KMh.LJIIJJI(((XPoiGetPresetDataMethod) aLambdaS90S0400000_12.l3).d, (InterfaceC520550KMw) aLambdaS90S0400000_12.l2, c0knj, null, 24);
        CompletionBlock.DefaultImpls.onSuccess$default((com.bytedance.ies.xbridge.model.idl.CompletionBlock) aLambdaS90S0400000_12.l1, c0knj, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        List list = (List) aLambdaS90S0400000_12.l0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((C520490KMq) it.next()).LIZLLL;
            if (str == null) {
                str = "";
            }
            arrayList.add(str);
        }
        execute.localLifeService().createNewDraft(((XPoiGetPresetDataMethod) aLambdaS90S0400000_12.l3).getContext(), arrayList, ((AVPublishInfo) aLambdaS90S0400000_12.l2).getCreationId(), new ALambdaS485S0200000_12((XPoiGetPresetDataMethod) aLambdaS90S0400000_12.l3, (C02S6) aLambdaS90S0400000_12.l1, 248));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        String str;
        List<C520480KMp> albumAssertList = (List) obj;
        Intrinsics.checkNotNullParameter(albumAssertList, "albumAssertList");
        Iterator it = albumAssertList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual((Object) ((C520480KMp) next).LIZLLL, (Object) 2)) {
                if (next != null) {
                    str = "record";
                }
            }
        }
        str = "shoot";
        ((XPoiSelectAssetMethod) aLambdaS90S0400000_12.l3).LIZJ((IBDXBridgeContext) aLambdaS90S0400000_12.l0, (C0KMP) aLambdaS90S0400000_12.l2, albumAssertList, (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock) aLambdaS90S0400000_12.l1, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [X.0LAK] */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        boolean z;
        C0L83 c0l83;
        C0L82 result = (C0L82) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        String postscript = result.LIZ;
        if ((result instanceof C0L83) && (c0l83 = (C0L83) result) != null) {
            z = c0l83.LIZLLL;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publish forward comment with content: ");
        sb.append(postscript);
        sb.append(", editted: ");
        sb.append(z);
        CrashlyticsWrapper.log(4, "ForwardCommentAsStoryHelper", StringBuilderCache.release(sb));
        Lazy lazy = ForwardCommentAsStoryHelper.LIZ;
        C0LAL c0lal = (C0LAL) ForwardCommentAsStoryHelper.LIZ.getValue();
        Context context = (Context) aLambdaS90S0400000_12.l2;
        Aweme aweme = (Aweme) aLambdaS90S0400000_12.l0;
        Comment comment = (Comment) aLambdaS90S0400000_12.l1;
        Map map = (Map) aLambdaS90S0400000_12.l3;
        c0lal.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(postscript, "postscript");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new ForwardCommentPresentV2$silentPublish$1(c0lal, context, aweme, comment, postscript, map, new VideoShareToDailyListener() { // from class: X.0LAK
            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final boolean onAllReady() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final void onAnyFail() {
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final void onProgress(int i) {
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final void onStart() {
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final void onBeforeCompose(Object obj2) {
                VideoShareToDailyListener.DefaultImpls.onBeforeCompose(this, obj2);
            }
        }, null), 3, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        boolean z;
        Message message;
        Pair firstResult = (Pair) obj;
        Intrinsics.checkNotNullParameter(firstResult, "firstResult");
        C2354161Gyp c2354161Gyp = (C2354161Gyp) firstResult.getFirst();
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveStoryPicToAlbumInner firstResult config.urlSizeTag ");
        sb.append(((C2344021GiT) aLambdaS90S0400000_12.l0).LJ);
        sb.append(" ret ");
        sb.append(firstResult);
        sb.append(" isHeifTransCodeError ");
        if (c2354161Gyp.LIZJ == -6) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!c2354161Gyp.LIZ && c2354161Gyp.LIZJ == -6 && (message = (Message) aLambdaS90S0400000_12.l1) != null) {
            C2344021GiT c2344021GiT = (C2344021GiT) aLambdaS90S0400000_12.l0;
            c2344021GiT.LJ = "large";
            MediaProcessor.LJI(c2344021GiT, message, (UrlModel) aLambdaS90S0400000_12.l3, new ALambdaS485S0200000_12(c2344021GiT, (C2344021GiT) aLambdaS90S0400000_12.l2, (Function1<? super Pair<C2354121Gyl, ? extends Map<String, String>>, Unit>) 131));
        } else {
            ((Function1) aLambdaS90S0400000_12.l2).invoke(firstResult);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        SessionListState setState = (SessionListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List<SessionInteract> readSortedSessionList = ((LabelTabSessionListLogic) aLambdaS90S0400000_12.l3).getReadSortedSessionList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(readSortedSessionList, 10));
        Iterator<T> it = readSortedSessionList.iterator();
        while (it.hasNext()) {
            arrayList.add(((SessionInteract) it.next()).LJIIJ());
        }
        return SessionListState.LIZ(setState, arrayList, (SessionListState.LoadMoreStatus) aLambdaS90S0400000_12.l0, null, ((Ref.BooleanRef) aLambdaS90S0400000_12.l1).element, null, null, null, (TraceLog) aLambdaS90S0400000_12.l2, 116);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        C0K3X it = (C0K3X) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            IVideoLegalCheckerAndToastServiceImpl iVideoLegalCheckerAndToastServiceImpl = (IVideoLegalCheckerAndToastServiceImpl) aLambdaS90S0400000_12.l3;
            ALambdaS286S0300000_12 aLambdaS286S0300000_12 = new ALambdaS286S0300000_12((Function3) aLambdaS90S0400000_12.l2, (Function3<? super String, ? super Long, ? super Boolean, Unit>) it, (C0K3X) aLambdaS90S0400000_12.l0, (MediaModel) 20);
            iVideoLegalCheckerAndToastServiceImpl.getClass();
            Task.call(new ACallableS392S0100000_4(aLambdaS286S0300000_12, 25), Task.UI_THREAD_EXECUTOR);
        } else {
            IVideoLegalCheckerAndToastServiceImpl iVideoLegalCheckerAndToastServiceImpl2 = (IVideoLegalCheckerAndToastServiceImpl) aLambdaS90S0400000_12.l3;
            ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12((Function4) aLambdaS90S0400000_12.l1, (Function4<? super String, ? super Long, ? super Integer, ? super String, Unit>) it, (C0K3X) 51);
            iVideoLegalCheckerAndToastServiceImpl2.getClass();
            Task.call(new ACallableS392S0100000_4(aLambdaS537S0200000_12, 25), Task.UI_THREAD_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        C528980Ki5 info = (C528980Ki5) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        MediaCheckHelper mediaCheckHelper = (MediaCheckHelper) aLambdaS90S0400000_12.l3;
        MyMediaModel myMediaModel = (MyMediaModel) aLambdaS90S0400000_12.l1;
        AvAlbumMobUtilsKt.LJJI(info, mediaCheckHelper.LIZIZ.i);
        CreativeMonitorExperiment.LJII("aweme_image_import_error_rate", new ALambdaS485S0200000_12(info, myMediaModel, 29));
        if (info.LIZ) {
            MapModeKtxKt.runOnUiThread((MediaCheckHelper) aLambdaS90S0400000_12.l3, 0L, new ALambdaS843S0100000_12((InterfaceC528970Ki4) aLambdaS90S0400000_12.l0, 46));
            C1868270ybm.LIZJ.LJIIIIZZ(C0RLG.LIZJ((C0RLH) aLambdaS90S0400000_12.l2));
        } else {
            MapModeKtxKt.runOnUiThread((MediaCheckHelper) aLambdaS90S0400000_12.l3, 0L, new ALambdaS843S0100000_12((InterfaceC528970Ki4) aLambdaS90S0400000_12.l0, 47));
            C0RLH c0rlhLIZIZ = C0RLG.LIZIZ((C0RLH) aLambdaS90S0400000_12.l2, info.LJFF);
            c0rlhLIZIZ.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("album_media_model", ((MyMediaModel) aLambdaS90S0400000_12.l1).toString()), TuplesKt.to("error_code", Integer.valueOf(info.LJ)), TuplesKt.to("file_suffix", info.LIZLLL)));
            C1868270ybm.LIZJ.LJIIIIZZ(c0rlhLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        String str;
        String musicId;
        FragmentActivity fragmentActivity;
        AVMusic music;
        String musicId2;
        AVMusic music2;
        List<? extends C0KN7> imageList = (List) obj;
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        com.bytedance.ies.xbridge.model.idl.XBaseModel xBaseModelCreateXModel = com.bytedance.ies.xbridge.utils.XBridgeKTXKt.createXModel((Class<com.bytedance.ies.xbridge.model.idl.XBaseModel>) C0KNJ.class);
        AVPublishInfo aVPublishInfo = (AVPublishInfo) aLambdaS90S0400000_12.l0;
        C0KNJ c0knj = (C0KNJ) xBaseModelCreateXModel;
        c0knj.setSize(Integer.valueOf(imageList.size()));
        c0knj.setMaterials(imageList);
        c0knj.setImageList(new ArrayList());
        String str2 = "";
        if (imageList.isEmpty() || (music2 = aVPublishInfo.getMusic()) == null || (str = music2.musicName) == null) {
            str = "";
        }
        c0knj.setMusic(str);
        if (!imageList.isEmpty() && (music = aVPublishInfo.getMusic()) != null && (musicId2 = music.getMusicId()) != null) {
            str2 = musicId2;
        }
        c0knj.setMusicId(str2);
        XPoiGetPresetDataMethod xPoiGetPresetDataMethod = (XPoiGetPresetDataMethod) aLambdaS90S0400000_12.l3;
        AVPublishInfo aVPublishInfo2 = (AVPublishInfo) aLambdaS90S0400000_12.l0;
        xPoiGetPresetDataMethod.getClass();
        AVMusic music3 = aVPublishInfo2.getMusic();
        if (music3 != null) {
            musicId = music3.getMusicId();
        } else {
            musicId = null;
        }
        if (!C041T.LIZ(musicId) && PoiAvMusicHolder.INSTANCE.getAvMusic() == null) {
            Context context = xPoiGetPresetDataMethod.getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                IExternalService.Companion.asyncSpi(null).execute(new ALambdaS485S0200000_12(fragmentActivity, aVPublishInfo2, 247));
            }
        }
        C520400KMh.LJIIJJI(((XPoiGetPresetDataMethod) aLambdaS90S0400000_12.l3).d, (InterfaceC520550KMw) aLambdaS90S0400000_12.l2, c0knj, null, 24);
        CompletionBlock.DefaultImpls.onSuccess$default((com.bytedance.ies.xbridge.model.idl.CompletionBlock) aLambdaS90S0400000_12.l1, c0knj, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        String creationId;
        String creationId2;
        if (((Boolean) obj).booleanValue()) {
            ((Intent) aLambdaS90S0400000_12.l2).putExtra("key.poicomment.image.edited.result", (ArrayList) aLambdaS90S0400000_12.l3);
            Intent intent = (Intent) aLambdaS90S0400000_12.l2;
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS90S0400000_12.l1;
            Intrinsics.checkNotNull(videoPublishEditModel, "null cannot be cast to non-null type java.io.Serializable");
            intent.putExtra("key.poicomment.video.result", (Serializable) videoPublishEditModel);
            Intent intent2 = (Intent) aLambdaS90S0400000_12.l2;
            EditContextModel editContextModel = ((VideoPublishEditModel) aLambdaS90S0400000_12.l1).getEditContextModel();
            if (editContextModel != null) {
                creationId = editContextModel.getCreationId();
            } else {
                creationId = null;
            }
            intent2.putExtra("creation_id", creationId);
            ((Intent) aLambdaS90S0400000_12.l2).putExtra("key.poi.comment.save.edit.start.time", System.currentTimeMillis());
            ((Intent) aLambdaS90S0400000_12.l2).putExtra("enter_from", ((VideoPublishEditModel) aLambdaS90S0400000_12.l1).getEditReportModel().getEnterFrom());
            String strLIZ = C505110Jkg.LIZ((Intent) aLambdaS90S0400000_12.l2);
            Intent intent3 = new Intent();
            intent3.putExtra("key.poicomment.uuid", strLIZ);
            EditContextModel editContextModel2 = ((VideoPublishEditModel) aLambdaS90S0400000_12.l1).getEditContextModel();
            if (editContextModel2 != null && (creationId2 = editContextModel2.getCreationId()) != null) {
                Keva.getRepo("poi_repo").storeString(creationId2, strLIZ);
            }
            ((Activity) aLambdaS90S0400000_12.l0).setResult(-1, intent3);
        } else {
            ((Activity) aLambdaS90S0400000_12.l0).setResult(0, (Intent) aLambdaS90S0400000_12.l2);
        }
        ((Activity) aLambdaS90S0400000_12.l0).finish();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        boolean z;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue && !ActivityCompat.shouldShowRequestPermissionRationale((FragmentActivity) aLambdaS90S0400000_12.l0, "android.permission.READ_CONTACTS")) {
            RequestSystemContactPermissionMethod requestSystemContactPermissionMethod = (RequestSystemContactPermissionMethod) aLambdaS90S0400000_12.l3;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS90S0400000_12.l0;
            XReadableMap xReadableMap = (XReadableMap) aLambdaS90S0400000_12.l2;
            requestSystemContactPermissionMethod.getClass();
            String string = xReadableMap.getString("denyNotAskToast");
            if (StringUtilsKt.isNonNullOrEmpty(string)) {
                UIUtils.displayToast(fragmentActivity, string);
            }
            String string2 = xReadableMap.getString("denyNotAskDialogTitle");
            if (StringUtilsKt.isNonNullOrEmpty(string2)) {
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
                duxAlertDialogBuilder.title(string2);
                String string3 = fragmentActivity.getString(R.string.__res_0x7f117582);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, string3, (DialogInterface.OnClickListener) null, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                String string4 = fragmentActivity.getString(R.string.__res_0x7f117599);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                duxAlertDialogBuilder.positiveButton(string4, new ALambdaS949S0100000_12(fragmentActivity, 19));
                duxAlertDialogBuilder.show();
            }
            z = true;
        } else {
            z = false;
        }
        ((RequestSystemContactPermissionMethod) aLambdaS90S0400000_12.l3).LIZ((XBridgeMethod.Callback) aLambdaS90S0400000_12.l1, zBooleanValue, z);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS90S0400000_12 aLambdaS90S0400000_12, Object obj) {
        Boolean bool = (Boolean) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showEnterFamiliarTabObdIfNeeded: blockPageState changed to ");
        sb.append(bool);
        RelationLog.i("Social_Friends_MateObdServiceImpl", StringBuilderCache.release(sb));
        if (bool.booleanValue()) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity fragmentActivityRequireActivity = ((Fragment) aLambdaS90S0400000_12.l2).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            c788130Up6.getClass();
            InterfaceC1658930tA8 interfaceC1658930tA8 = (InterfaceC1658930tA8) C788130Up6.LJFF(InterfaceC1658930tA8.class, fragmentActivityRequireActivity);
            if (interfaceC1658930tA8 != null) {
                interfaceC1658930tA8.fu(4, Integer.MIN_VALUE);
            }
        } else {
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            FragmentActivity fragmentActivityRequireActivity2 = ((Fragment) aLambdaS90S0400000_12.l2).requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            c788130Up62.getClass();
            InterfaceC1658930tA8 interfaceC1658930tA82 = (InterfaceC1658930tA8) C788130Up6.LJFF(InterfaceC1658930tA8.class, fragmentActivityRequireActivity2);
            if (interfaceC1658930tA82 != null) {
                interfaceC1658930tA82.fu(0, Integer.MIN_VALUE);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = ((Fragment) aLambdaS90S0400000_12.l2).getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove((Fragment) aLambdaS90S0400000_12.l3);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            ((ViewGroup) aLambdaS90S0400000_12.l0).setVisibility(8);
            ((Function0) aLambdaS90S0400000_12.l1).invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0056 A[PHI: r0
      0x0056: PHI (r0v99 java.lang.Float) = (r0v24 java.lang.Float), (r0v102 java.lang.Float) binds: [B:53:0x01bf, B:11:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073 A[PHI: r0
      0x0073: PHI (r0v95 java.lang.Float) = (r0v31 java.lang.Float), (r0v98 java.lang.Float) binds: [B:47:0x01ac, B:17:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$25(kotlin.jvm.internal.ALambdaS90S0400000_12 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS90S0400000_12.invoke$25(kotlin.jvm.internal.ALambdaS90S0400000_12, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(List list, List<C520490KMq> list2, XPoiGetPresetDataMethod xPoiGetPresetDataMethod, AVPublishInfo aVPublishInfo, C02S6 c02s6) {
        super(1);
        this.$t = c02s6;
        this.l0 = list;
        this.l3 = list2;
        this.l2 = xPoiGetPresetDataMethod;
        this.l1 = aVPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(View view, View view2, VideoItemParams videoItemParams, Ref.ObjectRef<String> objectRef, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l0 = view;
        this.l3 = view2;
        this.l2 = videoItemParams;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0400000_12(FragmentActivity fragmentActivity, RequestSystemContactPermissionMethod requestSystemContactPermissionMethod, XReadableMap xReadableMap, XBridgeMethod.Callback callback, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l3 = requestSystemContactPermissionMethod;
        this.l2 = xReadableMap;
        this.l1 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0400000_12(MediaCheckHelper mediaCheckHelper, MyMediaModel myMediaModel, C0RLH c0rlh, InterfaceC528970Ki4 interfaceC528970Ki4, int i) {
        super(1);
        this.$t = i;
        this.l3 = mediaCheckHelper;
        this.l1 = myMediaModel;
        this.l2 = c0rlh;
        this.l0 = interfaceC528970Ki4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(Context context, Context context2, Aweme aweme, Comment comment, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = context;
        this.l0 = context2;
        this.l1 = aweme;
        this.l3 = comment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S0400000_12(ShareVideoToStoryModel shareVideoToStoryModel, BlackAreaDetectResultWrapper blackAreaDetectResultWrapper, CanvasNewStyleConfig canvasNewStyleConfig, C0L8H c0l8h, int i) {
        super(1);
        this.$t = i;
        this.l2 = shareVideoToStoryModel;
        this.l0 = blackAreaDetectResultWrapper;
        this.l1 = canvasNewStyleConfig;
        this.l3 = c0l8h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback, INPPreprocessCustomInfoCallback iNPPreprocessCustomInfoCallback2, NPCustomRequestInfo nPCustomRequestInfo, AtomicInteger atomicInteger, ArrayList<NPCustomSlotInfo> arrayList) {
        super(1);
        this.$t = arrayList;
        this.l2 = iNPPreprocessCustomInfoCallback;
        this.l3 = iNPPreprocessCustomInfoCallback2;
        this.l1 = nPCustomRequestInfo;
        this.l0 = atomicInteger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS90S0400000_12(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, LifeCreationAssetMethod lifeCreationAssetMethod, List<C0KL4> list, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<C0KL7> completionBlock) {
        super(1);
        this.$t = completionBlock;
        this.l2 = booleanRef;
        this.l3 = booleanRef2;
        this.l1 = lifeCreationAssetMethod;
        this.l0 = list;
    }
}
