package kotlin.jvm.internal;

import X.C0K3V;
import X.C0KKS;
import X.C0L8I;
import X.C0MDO;
import X.InterfaceC528970Ki4;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.alog.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.album.check.MediaCheckHelper;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.performance.AlbumExecutors;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateSettings;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl;
import com.ss.android.ugc.aweme.im.sdk.iescore.client.ReadSwitchPresenter;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcPublishComponent;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcPublishComponent$checkMediaLegalWithAlert$2$2$1;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.share_story.IShareStoryService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt$composerStartSharePhotos$presenter$1$1$1;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosShareSingleImageComposerKt$composerStartSharePhotosNew$presenter$1$1$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes5.dex */
public class ALambdaS21S0310000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS21S0310000_12 aLambdaS21S0310000_12, Object obj) {
        IExternalService service = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        service.imService().startEmojiEdit((Activity) aLambdaS21S0310000_12.l0, aLambdaS21S0310000_12.z3, (List) aLambdaS21S0310000_12.l1, (Map) aLambdaS21S0310000_12.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0310000_12 aLambdaS21S0310000_12, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            MediaCheckHelper mediaCheckHelper = (MediaCheckHelper) aLambdaS21S0310000_12.l2;
            boolean z = aLambdaS21S0310000_12.z3;
            ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(mediaCheckHelper, 48);
            mediaCheckHelper.getClass();
            MediaCheckHelper.LJII(aLambdaS843S0100000_12, z);
            ((InterfaceC528970Ki4) aLambdaS21S0310000_12.l0).onFailure();
        } else {
            ExecutorService executorServiceLIZ = AlbumExecutors.LIZ();
            final MediaCheckHelper mediaCheckHelper2 = (MediaCheckHelper) aLambdaS21S0310000_12.l2;
            final MyMediaModel myMediaModel = (MyMediaModel) aLambdaS21S0310000_12.l1;
            final InterfaceC528970Ki4 interfaceC528970Ki4 = (InterfaceC528970Ki4) aLambdaS21S0310000_12.l0;
            final boolean z2 = aLambdaS21S0310000_12.z3;
            executorServiceLIZ.execute(new Runnable() { // from class: X.0Ki3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MediaCheckHelper mediaCheckHelper3 = mediaCheckHelper2;
                    MyMediaModel myMediaModel2 = myMediaModel;
                    InterfaceC528970Ki4 interfaceC528970Ki42 = interfaceC528970Ki4;
                    boolean z3 = z2;
                    mediaCheckHelper3.getClass();
                    String str = mediaCheckHelper3.LIZIZ.i;
                    if (str == null) {
                        str = "";
                    }
                    C0RLH c0rlhLIZ = C0RLG.LIZ("action_check_image", str);
                    c0rlhLIZ.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("album_media_model", myMediaModel2.toString())));
                    C1868270ybm.LIZJ.LJIIIIZZ(c0rlhLIZ);
                    mediaCheckHelper3.LIZIZ(myMediaModel2, null, z3, new ALambdaS90S0400000_12(mediaCheckHelper3, myMediaModel2, c0rlhLIZ, interfaceC528970Ki42, 1));
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS21S0310000_12 aLambdaS21S0310000_12, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("batchMsgReadSwitch success ");
        sb.append(zBooleanValue);
        IMLog.i(StringBuilderCache.release(sb));
        if (zBooleanValue) {
            ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
            ClientBridgeImpl.LJJJI((Map) aLambdaS21S0310000_12.l2, (Map) aLambdaS21S0310000_12.l0, (Function2) aLambdaS21S0310000_12.l1, aLambdaS21S0310000_12.z3);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS21S0310000_12 aLambdaS21S0310000_12, Object obj) {
        C0K3V it = (C0K3V) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EcPublishComponent ecPublishComponent = (EcPublishComponent) aLambdaS21S0310000_12.l2;
        BuildersKt__Builders_commonKt.launch$default(ecPublishComponent, C0MDO.LIZ, null, new EcPublishComponent$checkMediaLegalWithAlert$2$2$1(aLambdaS21S0310000_12.z3, ecPublishComponent, it, (MyMediaModel) aLambdaS21S0310000_12.l0, (CancellableContinuation) aLambdaS21S0310000_12.l1, null), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS21S0310000_12 aLambdaS21S0310000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.editor(new ALambdaS41S0210000_12((XPoiCreationEditMethod) aLambdaS21S0310000_12.l2, (C0KKS) aLambdaS21S0310000_12.l0, aLambdaS21S0310000_12.z3, 10));
        ((Creation) aLambdaS21S0310000_12.l1).setFlowConfig(CreationDslKt.flowConfig(new ALambdaS896S0100000_12((C0KKS) aLambdaS21S0310000_12.l0, 694)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS21S0310000_12 aLambdaS21S0310000_12, Object obj) {
        IShareStoryService iShareStoryServiceShareStoryService;
        C0L8I photoInfo = (C0L8I) obj;
        Intrinsics.checkNotNullParameter(photoInfo, "photoInfo");
        if (((ShareImageToStoryModel) aLambdaS21S0310000_12.l2).getContentModel() != null) {
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
            if (iExternalService != null && (iShareStoryServiceShareStoryService = iExternalService.shareStoryService()) != null) {
                ShareImageToStoryModel shareImageToStoryModel = (ShareImageToStoryModel) aLambdaS21S0310000_12.l2;
                Context context = (Context) aLambdaS21S0310000_12.l0;
                Function1 function1 = (Function1) aLambdaS21S0310000_12.l1;
                boolean z = aLambdaS21S0310000_12.z3;
                Float width = shareImageToStoryModel.getWidth();
                if (width != null) {
                    Float fValueOf = Float.valueOf(width.floatValue());
                    Float height = shareImageToStoryModel.getHeight();
                    if (height != null) {
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PhotosShareSingleImageComposerKt$composerStartSharePhotosNew$presenter$1$1$1(shareImageToStoryModel, iShareStoryServiceShareStoryService, context, TuplesKt.to(fValueOf, Float.valueOf(height.floatValue())), "", function1, photoInfo, z, null), 3, null);
                    }
                }
            }
        } else {
            ((Function1) aLambdaS21S0310000_12.l1).invoke(PhotosShareSingleImageComposerKt.LJI((ShareImageToStoryModel) aLambdaS21S0310000_12.l2, photoInfo, aLambdaS21S0310000_12.z3));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0310000_12 aLambdaS21S0310000_12, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS21S0310000_12.z3) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        creativeMobEvent.appendParam("status", str);
        creativeMobEvent.appendParam("mediaId", ((MediaModel) aLambdaS21S0310000_12.l1).getId());
        if (((MediaModel) aLambdaS21S0310000_12.l1).getType() == 4) {
            str2 = UGCMonitor.TYPE_VIDEO;
        } else {
            str2 = UGCMonitor.TYPE_PHOTO;
        }
        creativeMobEvent.appendParam("mediaType", str2);
        creativeMobEvent.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, ((MediaModel) aLambdaS21S0310000_12.l1).getFileLocalUriPath());
        creativeMobEvent.appendParam("relativePath", ((MediaModel) aLambdaS21S0310000_12.l1).getRelativePath());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((MediaModel) aLambdaS21S0310000_12.l1).getWidth());
        sb.append('*');
        sb.append(((MediaModel) aLambdaS21S0310000_12.l1).getHeight());
        creativeMobEvent.appendParam("size", StringBuilderCache.release(sb));
        creativeMobEvent.appendParam("mimeType", (String) ((Ref.ObjectRef) aLambdaS21S0310000_12.l0).element);
        creativeMobEvent.appendParam("message", (String) ((Ref.ObjectRef) aLambdaS21S0310000_12.l2).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS21S0310000_12 aLambdaS21S0310000_12, Object obj) {
        String conversationId;
        Map map = (Map) obj;
        Intrinsics.checkNotNullParameter(map, "map");
        ClientBridgeImpl clientBridgeImpl = ClientBridgeImpl.LIZ;
        Disposable disposable = ReadSwitchPresenter.LIZ;
        Map unsafeReaderListMap = (Map) aLambdaS21S0310000_12.l2;
        Intrinsics.checkNotNullParameter(unsafeReaderListMap, "unsafeReaderListMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : unsafeReaderListMap.entrySet()) {
            if (map.containsKey(Long.valueOf(((Message) entry.getKey()).getMsgId()))) {
                Long lValueOf = Long.valueOf(((Message) entry.getKey()).getMsgId());
                Object objEmptyList = map.get(Long.valueOf(((Message) entry.getKey()).getMsgId()));
                if (objEmptyList == null) {
                    objEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                linkedHashMap.put(lValueOf, objEmptyList);
            } else {
                linkedHashMap.put(Long.valueOf(((Message) entry.getKey()).getMsgId()), CollectionsKt__CollectionsKt.emptyList());
            }
            if (IMSetReadStateSettings.LIZJ() == -1) {
                linkedHashMap.put(Long.valueOf(((Message) entry.getKey()).getMsgId()), CollectionsKt__CollectionsKt.emptyList());
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("merge resmap ");
        sb.append(map);
        sb.append(' ');
        Disposable disposable2 = ReadSwitchPresenter.LIZ;
        sb.append(ReadSwitchPresenter.LIZIZ((Map) aLambdaS21S0310000_12.l0, map));
        sb.append(' ');
        sb.append(linkedHashMap);
        IMLog.i(StringBuilderCache.release(sb));
        if (aLambdaS21S0310000_12.z3) {
            ClientBridgeImpl clientBridgeImpl2 = ClientBridgeImpl.LIZ;
            Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull(((Map) aLambdaS21S0310000_12.l2).keySet());
            if (message != null) {
                conversationId = message.getConversationId();
            } else {
                conversationId = null;
            }
            ClientBridgeImpl.LJJIZ(conversationId, linkedHashMap, (Map) aLambdaS21S0310000_12.l2);
        }
        ((Function2) aLambdaS21S0310000_12.l1).invoke(linkedHashMap, ReadSwitchPresenter.LIZIZ((Map) aLambdaS21S0310000_12.l0, map));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS21S0310000_12 aLambdaS21S0310000_12, Object obj) {
        IShareStoryService iShareStoryServiceShareStoryService;
        C0L8I photoInfo = (C0L8I) obj;
        Intrinsics.checkNotNullParameter(photoInfo, "photoInfo");
        if (((ShareImageToStoryModel) aLambdaS21S0310000_12.l2).getContentModel() != null) {
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
            if (iExternalService != null && (iShareStoryServiceShareStoryService = iExternalService.shareStoryService()) != null) {
                ShareImageToStoryModel shareImageToStoryModel = (ShareImageToStoryModel) aLambdaS21S0310000_12.l2;
                Context context = (Context) aLambdaS21S0310000_12.l0;
                Function1 function1 = (Function1) aLambdaS21S0310000_12.l1;
                boolean z = aLambdaS21S0310000_12.z3;
                Float width = shareImageToStoryModel.getWidth();
                if (width != null) {
                    Float fValueOf = Float.valueOf(width.floatValue());
                    Float height = shareImageToStoryModel.getHeight();
                    if (height != null) {
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PhotosShareSingleImageComposerKt$composerStartSharePhotos$presenter$1$1$1(shareImageToStoryModel, iShareStoryServiceShareStoryService, context, TuplesKt.to(fValueOf, Float.valueOf(height.floatValue())), shareImageToStoryModel.getPublishTitle(), function1, photoInfo, z, null), 3, null);
                    }
                }
            }
        } else {
            Function1 function12 = (Function1) aLambdaS21S0310000_12.l1;
            ShareImageToStoryModel shareImageToStoryModel2 = (ShareImageToStoryModel) aLambdaS21S0310000_12.l2;
            boolean z2 = aLambdaS21S0310000_12.z3;
            Log.i("SharePhotos", "SharePhotos-> invoke getPhotosShareViewComposer");
            function12.invoke(VideoComposerDslKt.videoComposer(new ALambdaS41S0210000_12(shareImageToStoryModel2, photoInfo, z2, 18)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S0310000_12(ShareImageToStoryModel shareImageToStoryModel, ShareImageToStoryModel shareImageToStoryModel2, Function1<? super VideoComposer, Unit> function1, Context context, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l2 = shareImageToStoryModel;
        this.l1 = shareImageToStoryModel2;
        this.l0 = function1;
        this.z3 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0310000_12(MediaCheckHelper mediaCheckHelper, boolean z, InterfaceC528970Ki4 interfaceC528970Ki4, MyMediaModel myMediaModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = mediaCheckHelper;
        this.z3 = z;
        this.l0 = interfaceC528970Ki4;
        this.l1 = myMediaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S0310000_12(Map map, Map<Message, List<Long>> map2, Map<Long, List<Long>> map3, Function2<? super Map<Long, ? extends List<Long>>, ? super List<Long>, Unit> function2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l2 = map;
        this.l0 = map2;
        this.l1 = map3;
        this.z3 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S0310000_12(EcPublishComponent ecPublishComponent, EcPublishComponent ecPublishComponent2, boolean z, MyMediaModel myMediaModel, CancellableContinuation<? super Boolean> cancellableContinuation) {
        super(1);
        this.$t = cancellableContinuation;
        this.l2 = ecPublishComponent;
        this.z3 = ecPublishComponent2;
        this.l0 = z;
        this.l1 = myMediaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S0310000_12(Map map, Map<Message, List<Long>> map2, Map<Long, List<Long>> map3, boolean z, Function2<? super Map<Long, ? extends List<Long>>, ? super List<Long>, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = map;
        this.l0 = map2;
        this.z3 = map3;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S0310000_12(Activity activity, Activity activity2, boolean z, List<MediaModel> list, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = activity;
        this.z3 = activity2;
        this.l1 = z;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0310000_12(Creation creation, XPoiCreationEditMethod xPoiCreationEditMethod, C0KKS c0kks, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = creation;
        this.l2 = xPoiCreationEditMethod;
        this.l0 = c0kks;
        this.z3 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS21S0310000_12(boolean z, boolean z2, MediaModel mediaModel, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.z3 = z;
        this.l1 = z2;
        this.l0 = mediaModel;
        this.l2 = objectRef;
    }
}
