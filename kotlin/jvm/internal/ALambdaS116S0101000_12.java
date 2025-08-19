package kotlin.jvm.internal;

import X.C0L46;
import X.C1008460cEz;
import X.C1088560eKB;
import X.C2049807tl;
import X.C520490KMq;
import X.C520900KOf;
import X.C534830KrW;
import X.C536610KuO;
import X.C536640KuR;
import X.C619602Nb;
import X.InterfaceC534120KqN;
import Y.ACallableS1S2000000_12;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.util.SparseArray;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.download.ai.AiPushPredictor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.download.component_api.service.IDownloadService;
import com.ss.android.ugc.aweme.external.ecom.ShareCommodityServiceImpl;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseActivity;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp.share.entity.TextSticker;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependHighlightAnchorInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependHighlightInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.DependHighlightTextInfo;
import com.ss.android.ugc.aweme.poi.ui.upload.PoiUploadImagePreviewActivity;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.clonex.NaviPublishMediaInfo;
import com.ss.android.ugc.aweme.services.composer.camera.CameraComposerDsl;
import com.ss.android.ugc.aweme.services.composer.camera.DuetMovieDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.BasicConfigDsl;
import com.ss.android.ugc.aweme.services.composer.edit.ImageDsl;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.edit.TextStickerConfigDsl;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import com.ss.android.ugc.aweme.services.social.composer.slabs.CustomSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Import;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.VegaCacheManagerImpl;
import com.ss.ugc.aweme.EditorBottomConfig;
import com.ss.ugc.aweme.EditorInstancesShowType;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS116S0101000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(C520900KOf c520900KOf, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c520900KOf;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(C536610KuO c536610KuO, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c536610KuO;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(C536640KuR c536640KuR, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c536640KuR;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(C0L46 c0l46, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0l46;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(C1088560eKB c1088560eKB, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1088560eKB;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(AVPublishInfo aVPublishInfo, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = aVPublishInfo;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(IDownloadService iDownloadService, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = iDownloadService;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(ImageChooseActivity imageChooseActivity, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = imageChooseActivity;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(ImageChooseUploadActivity imageChooseUploadActivity, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = imageChooseUploadActivity;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(TextSticker textSticker, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = textSticker;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(PoiUploadImagePreviewActivity poiUploadImagePreviewActivity, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = poiUploadImagePreviewActivity;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(VegaCacheManagerImpl vegaCacheManagerImpl, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = vegaCacheManagerImpl;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS116S0101000_12(ArrayList arrayList, ArrayList<String> arrayList2, int i) {
        super(1);
        this.$t = i;
        this.l0 = arrayList;
        this.i1 = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS116S0101000_12(List list, List<Message> list2, int i) {
        super(1);
        this.$t = i;
        this.l0 = list;
        this.i1 = list2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        ((IDownloadService) aLambdaS116S0101000_12.l0).cancel(aLambdaS116S0101000_12.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AiPushPredictor.LIZ(aLambdaS116S0101000_12.i1, it, (Function2) aLambdaS116S0101000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onAddMessage(aLambdaS116S0101000_12.i1, (Message) aLambdaS116S0101000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        ImageDsl image = (ImageDsl) obj;
        Intrinsics.checkNotNullParameter(image, "$this$image");
        Object obj2 = ((ArrayList) aLambdaS116S0101000_12.l0).get(aLambdaS116S0101000_12.i1);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        image.setPath((String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) aLambdaS116S0101000_12.l0;
        final int i = aLambdaS116S0101000_12.i1;
        execute.asyncService("delete_image", new SimpleServiceLoadCallback() { // from class: X.0JYu
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                service.uiService().storyService().deleteImageAlbumData(baseShortVideoContext, i);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onSendModifyPropertyMsg(aLambdaS116S0101000_12.i1, (ModifyMsgPropertyMsg) aLambdaS116S0101000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        CameraComposerDsl camera = (CameraComposerDsl) obj;
        Intrinsics.checkNotNullParameter(camera, "$this$camera");
        camera.duetMovie(new ALambdaS116S0101000_12((C1088560eKB) aLambdaS116S0101000_12.l0, aLambdaS116S0101000_12.i1, 20));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        ((Number) obj).intValue();
        ((VegaCacheManagerImpl) aLambdaS116S0101000_12.l0).LJFF.remove(Integer.valueOf(aLambdaS116S0101000_12.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onUpdateMessage((List) aLambdaS116S0101000_12.l0, aLambdaS116S0101000_12.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IInfoService iInfoServiceInfoService = execute.infoService();
        ImageChooseActivity imageChooseActivity = (ImageChooseActivity) aLambdaS116S0101000_12.l0;
        return iInfoServiceInfoService.getMediaLoaderImages(imageChooseActivity, aLambdaS116S0101000_12.i1, imageChooseActivity.k);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IInfoService iInfoServiceInfoService = execute.infoService();
        ImageChooseUploadActivity imageChooseUploadActivity = (ImageChooseUploadActivity) aLambdaS116S0101000_12.l0;
        return iInfoServiceInfoService.getMediaLoaderImages(imageChooseUploadActivity, aLambdaS116S0101000_12.i1, imageChooseUploadActivity.k);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        Import r5 = (Import) obj;
        Intrinsics.checkNotNullParameter(r5, "$this$import");
        int i = 1;
        if (1 <= aLambdaS116S0101000_12.i1) {
            while (true) {
                r5.video(new ALambdaS896S0100000_12((NaviPublishMediaInfo) aLambdaS116S0101000_12.l0, 485));
                if (i == aLambdaS116S0101000_12.i1) {
                    break;
                }
                i++;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        BasicConfigDsl basicConfig = (BasicConfigDsl) obj;
        Intrinsics.checkNotNullParameter(basicConfig, "$this$basicConfig");
        basicConfig.setEndTime(Integer.valueOf(aLambdaS116S0101000_12.i1));
        ((TextStickerConfigDsl) aLambdaS116S0101000_12.l0).basicConfig(AFLambdaS365S0000000_12.get$arr$(787));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.setShowType(EditorInstancesShowType.INSTANCES_TO_SINGLE_VIDEO);
        int i = 1;
        if (1 <= aLambdaS116S0101000_12.i1) {
            while (true) {
                infiniEditor.instance(new ALambdaS896S0100000_12((NaviPublishMediaInfo) aLambdaS116S0101000_12.l0, 491));
                if (i == aLambdaS116S0101000_12.i1) {
                    break;
                }
                i++;
            }
        }
        infiniEditor.music(new ALambdaS896S0100000_12((NaviPublishMediaInfo) aLambdaS116S0101000_12.l0, 492));
        infiniEditor.setBottomConfig(new EditorBottomConfig(Boolean.valueOf(((NaviPublishMediaInfo) aLambdaS116S0101000_12.l0).getHidePublishToDaily())));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker textSticker = (com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        String str = ((TextSticker) aLambdaS116S0101000_12.l0).LJ;
        if (str == null) {
            str = "";
        }
        textSticker.setText(str);
        String str2 = ((TextSticker) aLambdaS116S0101000_12.l0).LJFF;
        if (str2 == null) {
            str2 = "#FFFFFFFF";
        }
        textSticker.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
        textSticker.setFontSize(((TextSticker) aLambdaS116S0101000_12.l0).LJI);
        textSticker.setStartTime(((TextSticker) aLambdaS116S0101000_12.l0).LJII);
        int i = ((TextSticker) aLambdaS116S0101000_12.l0).LJIIIIZZ;
        if (i == 2147483646) {
            i = aLambdaS116S0101000_12.i1;
        }
        textSticker.setEndTime(i);
        textSticker.setScale(((TextSticker) aLambdaS116S0101000_12.l0).LIZ);
        textSticker.setRotate(((TextSticker) aLambdaS116S0101000_12.l0).LIZIZ);
        textSticker.setOffset(TuplesKt.to(Float.valueOf(((TextSticker) aLambdaS116S0101000_12.l0).LIZJ), Float.valueOf(((TextSticker) aLambdaS116S0101000_12.l0).LIZLLL)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        DependHighlightAnchorInfo anchor;
        Integer numLJI;
        DependHighlightTextInfo textInfo;
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        if (aLambdaS116S0101000_12.i1 == 0) {
            publish.landingStrategy(AFLambdaS365S0000000_12.get$arr$(553));
        }
        DependHighlightInfo.Extra extra = ((DependHighlightInfo) aLambdaS116S0101000_12.l0).LIZLLL;
        if (extra != null && (textInfo = extra.getTextInfo()) != null) {
            publish.setText(publish.text(new ALambdaS896S0100000_12(textInfo, 674)));
        }
        DependHighlightInfo.Extra extra2 = ((DependHighlightInfo) aLambdaS116S0101000_12.l0).LIZLLL;
        if (extra2 != null && (anchor = extra2.getAnchor()) != null && (numLJI = anchor.LJI()) != null) {
            publish.setAnchor(publish.anchor(new ALambdaS485S0200000_12(anchor, numLJI, 232)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        C520490KMq c520490KMq = (C520490KMq) CollectionsKt___CollectionsKt.getOrNull(((AVPublishInfo) aLambdaS116S0101000_12.l0).getImageList(), aLambdaS116S0101000_12.i1);
        if (c520490KMq != null && c520490KMq.LIZ) {
            infiniEditor.instance(new ALambdaS896S0100000_12(c520490KMq, 700));
        } else {
            List<C520490KMq> imageList = ((AVPublishInfo) aLambdaS116S0101000_12.l0).getImageList();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : imageList) {
                if (!((C520490KMq) obj2).LIZ) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                infiniEditor.instance(new ALambdaS896S0100000_12((C520490KMq) it.next(), 702));
            }
        }
        infiniEditor.music(new ALambdaS896S0100000_12((AVPublishInfo) aLambdaS116S0101000_12.l0, 703));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) throws Throwable {
        File it = (File) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PoiUploadImagePreviewActivity poiUploadImagePreviewActivity = (PoiUploadImagePreviewActivity) aLambdaS116S0101000_12.l0;
        int i = aLambdaS116S0101000_12.i1;
        poiUploadImagePreviewActivity.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append('_');
        sb.append(i);
        sb.append(".jpg");
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(poiUploadImagePreviewActivity), "poi_image_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, strRelease);
        int screenWidth = UIUtils.getScreenWidth(poiUploadImagePreviewActivity);
        int screenHeight = UIUtils.getScreenHeight(poiUploadImagePreviewActivity);
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        String absolutePath = file2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        C534830KrW.LIZIZ(it, screenWidth, screenHeight, compressFormat, 75, absolutePath);
        String absolutePath2 = file2.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        return absolutePath2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        sb.append("/aweme/v1/upload/image/");
        String strRelease = StringBuilderCache.release(sb);
        C1008460cEz c1008460cEzLIZIZ = C1008460cEz.LIZIZ();
        List<WeakHandler.IHandler> list = ((PoiUploadImagePreviewActivity) aLambdaS116S0101000_12.l0).d;
        Intrinsics.checkNotNull(list);
        WeakHandler weakHandler = new WeakHandler((WeakHandler.IHandler) ((ArrayList) list).get(aLambdaS116S0101000_12.i1));
        QmiHandler.setName2(weakHandler, "PoiUploadImagePreviewActivity$uploadMultiImages$2_invoke");
        c1008460cEzLIZIZ.LIZ(weakHandler, new ACallableS1S2000000_12(strRelease, (String) obj, 0), 111);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        DuetMovieDsl duetMovie = (DuetMovieDsl) obj;
        Intrinsics.checkNotNullParameter(duetMovie, "$this$duetMovie");
        duetMovie.setDuetFromAweme(((C1088560eKB) aLambdaS116S0101000_12.l0).a);
        duetMovie.setDuetGroupId(((C1088560eKB) aLambdaS116S0101000_12.l0).a.getAid());
        duetMovie.setAwemeDuration(((C1088560eKB) aLambdaS116S0101000_12.l0).a.duration);
        duetMovie.setDuetVideoDuration(((C1088560eKB) aLambdaS116S0101000_12.l0).a.duration);
        Aweme aweme = ((C1088560eKB) aLambdaS116S0101000_12.l0).a;
        String aid = aweme.duetOriginItemId;
        if (aid == null) {
            aid = aweme.getAid();
        }
        duetMovie.setDuetOriginalGroupId(aid);
        duetMovie.setStickerId(((C1088560eKB) aLambdaS116S0101000_12.l0).a.getStickerIDs());
        duetMovie.setOriginDuetPhotosCurPos(Integer.valueOf(aLambdaS116S0101000_12.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS120S0101000_16((C536640KuR) aLambdaS116S0101000_12.l0, aLambdaS116S0101000_12.i1, 11)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS896S0100000_12((C536640KuR) aLambdaS116S0101000_12.l0, 970)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS896S0100000_12((C536640KuR) aLambdaS116S0101000_12.l0, 971)));
        creation.setCallback(CreationDslKt.callback(AFLambdaS365S0000000_12.get$arr$(857)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS120S0101000_16((C536610KuO) aLambdaS116S0101000_12.l0, aLambdaS116S0101000_12.i1, 2)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS896S0100000_12((C536610KuO) aLambdaS116S0101000_12.l0, 255)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS896S0100000_12((C536610KuO) aLambdaS116S0101000_12.l0, 256)));
        creation.setCallback(CreationDslKt.callback(AFLambdaS365S0000000_12.get$arr$(245)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        String str;
        Pair<Float, Float> pair;
        CustomSticker customSticker = (CustomSticker) obj;
        Intrinsics.checkNotNullParameter(customSticker, "$this$customSticker");
        C2049807tl c2049807tl = ((C0L46) aLambdaS116S0101000_12.l0).LJIIJ;
        if (c2049807tl == null || (str = c2049807tl.LIZIZ) == null) {
            str = "";
        }
        customSticker.setPath(str);
        customSticker.setOffset(((C0L46) aLambdaS116S0101000_12.l0).LJII);
        C2049807tl c2049807tl2 = ((C0L46) aLambdaS116S0101000_12.l0).LJIIJ;
        if (c2049807tl2 == null || (pair = c2049807tl2.LIZJ) == null) {
            pair = new Pair<>(Float.valueOf(-1.0f), Float.valueOf(-1.0f));
        }
        customSticker.setNormalizedSize(pair);
        customSticker.setDeletable(false);
        customSticker.setInteractive(false);
        customSticker.setEndTime(aLambdaS116S0101000_12.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.putExtra("is_own_video", false);
        intent.putExtra("extra_request_code", aLambdaS116S0101000_12.i1);
        try {
            TerminalMonitor.monitorStatusRate("aweme_commerce_share_order_build_preview_model", 1, new JSONObject());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ext.eco.ShareCommodityServiceImpl$getVideoPublishModelByPreview$1$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        ShareCommodityServiceImpl.LIZIZ((Activity) aLambdaS116S0101000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS116S0101000_12 aLambdaS116S0101000_12, Object obj) {
        int errorCode;
        android.os.Message msg = (android.os.Message) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        SparseArray<AvatarUri> sparseArray = ((C520900KOf) aLambdaS116S0101000_12.l0).LIZJ;
        if (sparseArray != null) {
            Object obj2 = msg.obj;
            if (obj2 instanceof ApiServerException) {
                sparseArray.put(aLambdaS116S0101000_12.i1, new AvatarUri());
                Object obj3 = msg.obj;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                errorCode = ((ApiException) obj3).getErrorCode();
            } else if (obj2 instanceof AvatarUri) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
                AvatarUri avatarUri = (AvatarUri) obj2;
                if (C619602Nb.LIZIZ(avatarUri.getUrlList())) {
                    SparseArray<AvatarUri> sparseArray2 = ((C520900KOf) aLambdaS116S0101000_12.l0).LIZJ;
                    if (sparseArray2 != null) {
                        sparseArray2.put(aLambdaS116S0101000_12.i1, avatarUri);
                    }
                    ((C520900KOf) aLambdaS116S0101000_12.l0).LIZLLL.incrementAndGet();
                    errorCode = 0;
                } else {
                    SparseArray<AvatarUri> sparseArray3 = ((C520900KOf) aLambdaS116S0101000_12.l0).LIZJ;
                    if (sparseArray3 != null) {
                        sparseArray3.put(aLambdaS116S0101000_12.i1, new AvatarUri());
                    }
                    errorCode = 9999;
                }
            } else {
                sparseArray.put(aLambdaS116S0101000_12.i1, new AvatarUri());
                errorCode = 10000;
            }
            Function2<? super Integer, ? super Integer, Unit> function2 = ((C520900KOf) aLambdaS116S0101000_12.l0).LIZ;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(aLambdaS116S0101000_12.i1), Integer.valueOf(errorCode));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(int i, NaviPublishMediaInfo naviPublishMediaInfo, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = naviPublishMediaInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(int i, Message message, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(int i, DependHighlightInfo dependHighlightInfo, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = dependHighlightInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS116S0101000_12(int i, int i2, Function2<? super Boolean, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.i1 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(int i, TextStickerConfigDsl textStickerConfigDsl, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = textStickerConfigDsl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(int i, Activity activity, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = modifyMsgPropertyMsg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS116S0101000_12(BaseShortVideoContext baseShortVideoContext, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = baseShortVideoContext;
        this.i1 = i;
    }
}
