package kotlin.jvm.internal;

import X.C0RME;
import X.C0U10;
import X.C0U11;
import X.C0U17;
import X.C1120920fAN;
import X.C1289670jYY;
import X.C1898770zOy;
import X.C2268221DjV;
import X.C289190BFa;
import X.C738060SqX;
import X.C760480Tlb;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.FirstFrameUltraBmpData;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.pick.manager.AutoCutManager;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.ImShareContactStruct;
import com.ss.android.ugc.aweme.shortvideo.model.SingleImShareContactStruct;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.aweme.videoquality.publish.da.VideoQualityBaseMobUtils;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityMaterialType;
import com.ss.ugc.aweme.canvas.CanvasBackground;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS100S1200000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS100S1200000_18 aLambdaS100S1200000_18, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS100S1200000_18.l1;
            NLEImage nLEImage = (NLEImage) aLambdaS100S1200000_18.l2;
            String str = aLambdaS100S1200000_18.s0;
            Intrinsics.checkNotNull(str);
            observableEmitter.onNext(new C0U10(nLEImage, str, false));
        } else {
            ((ObservableEmitter) aLambdaS100S1200000_18.l1).onNext(C0U17.LIZ);
        }
        ((ObservableEmitter) aLambdaS100S1200000_18.l1).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS100S1200000_18 aLambdaS100S1200000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((VideoPublishEditModel) aLambdaS100S1200000_18.l2).getEditContextModel().getCreationId());
        creativeMobEvent.appendParam("publish_id", aLambdaS100S1200000_18.s0);
        List<C289190BFa> list = ((SynthetiseResult) aLambdaS100S1200000_18.l1).smartCompileSettings;
        Intrinsics.checkNotNull(list);
        list.get(0).getClass();
        creativeMobEvent.appendParam("compile_label", (String) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS100S1200000_18 aLambdaS100S1200000_18, Object obj) {
        PackComposer pack = (PackComposer) obj;
        Intrinsics.checkNotNullParameter(pack, "$this$pack");
        pack.clip(new ALambdaS100S1200000_18(aLambdaS100S1200000_18.s0, (TEImageFactory.ImageInfo) aLambdaS100S1200000_18.l2, (C760480Tlb) aLambdaS100S1200000_18.l1, 3));
        pack.text(new ALambdaS902S0100000_18((C760480Tlb) aLambdaS100S1200000_18.l1, 423));
        pack.setType(InfiniPackMode.SINGLE_IMAGE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS100S1200000_18 aLambdaS100S1200000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS100S1200000_18.l1).getExtraData());
        if (((NLEImagePreviewView.LayerType) aLambdaS100S1200000_18.l2) == NLEImagePreviewView.LayerType.TEXT) {
            str = "text";
        } else {
            str = "info_sticker";
        }
        creativeMobEvent.appendParam("material_type", str);
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS100S1200000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS100S1200000_18 aLambdaS100S1200000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS100S1200000_18.l1).getExtraData());
        if (((NLEImagePreviewView.LayerType) aLambdaS100S1200000_18.l2) == NLEImagePreviewView.LayerType.TEXT) {
            str = "text";
        } else {
            str = "info_sticker";
        }
        creativeMobEvent.appendParam("material_type", str);
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS100S1200000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS100S1200000_18 aLambdaS100S1200000_18, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobHelper.LIZ(creativeMobEvent, ((ImageTemplateParams) aLambdaS100S1200000_18.l1).getExtraData());
        if (((NLEImagePreviewView.LayerType) aLambdaS100S1200000_18.l2) == NLEImagePreviewView.LayerType.TEXT) {
            str = "text";
        } else {
            str = "info_sticker";
        }
        creativeMobEvent.appendParam("material_type", str);
        creativeMobEvent.appendParam("photo_mv_id", aLambdaS100S1200000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS100S1200000_18 aLambdaS100S1200000_18, Object obj) {
        String uid;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("platform", "chat_publish");
        creativeMobEvent.appendParam("enter_from", aLambdaS100S1200000_18.s0);
        creativeMobEvent.appendParam("enter_method", "publish_share");
        creativeMobEvent.appendParam("conversation_id", ((ImShareContactStruct) aLambdaS100S1200000_18.l2).getConversationId());
        ImShareContactStruct imShareContactStruct = (ImShareContactStruct) aLambdaS100S1200000_18.l2;
        if (imShareContactStruct instanceof SingleImShareContactStruct) {
            uid = ((SingleImShareContactStruct) imShareContactStruct).getUid();
        } else {
            uid = "";
        }
        creativeMobEvent.appendParam("to_user_id", uid);
        if (((ImShareContactStruct) aLambdaS100S1200000_18.l2) instanceof SingleImShareContactStruct) {
            str = "private";
        } else {
            str = "group";
        }
        creativeMobEvent.appendParam("chat_type", str);
        creativeMobEvent.appendParam("from_group_id", C1289670jYY.LIZIZ());
        ((Function1) aLambdaS100S1200000_18.l1).invoke(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS100S1200000_18 aLambdaS100S1200000_18, Object obj) {
        ClipComposer clip = (ClipComposer) obj;
        Intrinsics.checkNotNullParameter(clip, "$this$clip");
        clip.setFileUrl(aLambdaS100S1200000_18.s0);
        clip.setFileUri(aLambdaS100S1200000_18.s0);
        clip.setOriginWidth(((TEImageFactory.ImageInfo) aLambdaS100S1200000_18.l2).getWidth());
        clip.setOriginHeight(((TEImageFactory.ImageInfo) aLambdaS100S1200000_18.l2).getHeight());
        clip.setOriginMimeType(((TEImageFactory.ImageInfo) aLambdaS100S1200000_18.l2).getMimeType());
        clip.setOriginOrientation(((TEImageFactory.ImageInfo) aLambdaS100S1200000_18.l2).getRotation());
        clip.setFastImport(true);
        clip.setFrom(InfiniResourceFrom.UPLOAD);
        clip.setType(InfiniResourceMode.IMAGE);
        if (((C760480Tlb) aLambdaS100S1200000_18.l1).LIZJ == null) {
            clip.setBackground(new CanvasBackground(null, String.valueOf(new C738060SqX().LIZ.getInt("native_text_edit_bg_color", -15395563)), null));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS100S1200000_18 aLambdaS100S1200000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniWindowsPreviewComponent) aLambdaS100S1200000_18.l2).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniWindowsPreviewComponent) aLambdaS100S1200000_18.l2).getCreationData()));
        creativeMobEvent.appendParam("shoot_way", ((InfiniWindowsPreviewComponent) aLambdaS100S1200000_18.l2).getCreationData().getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("fake_frame_use_state", aLambdaS100S1200000_18.s0);
        creativeMobEvent.appendParam("fake_frame_last_action", ((FirstFrameUltraBmpData) aLambdaS100S1200000_18.l1).getLastAction().getAction());
        creativeMobEvent.appendParam("fake_frame_last_scene", ((FirstFrameUltraBmpData) aLambdaS100S1200000_18.l1).getLastAction().getScene());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS100S1200000_18 aLambdaS100S1200000_18, Object obj) {
        RectF it = (RectF) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        float f = it.bottom;
        if (f > 0.0f) {
            RectF rectF = AutoCutManager.LJIIIZ;
            float f2 = it.left;
            float f3 = it.top;
            rectF.set(f2, f3, it.right + f2, f + f3);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((Bitmap) aLambdaS100S1200000_18.l1, (int) (it.left * r5.getWidth()), (int) (it.top * ((Bitmap) aLambdaS100S1200000_18.l1).getHeight()), (int) (it.right * ((Bitmap) aLambdaS100S1200000_18.l1).getWidth()), (int) (it.bottom * ((Bitmap) aLambdaS100S1200000_18.l1).getHeight()));
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            C1120920fAN.LIZJ((Bitmap) aLambdaS100S1200000_18.l1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C2268221DjV.LIZ().LJJIIJ().LJIIL(aLambdaS100S1200000_18.s0));
            sb.append(UUID.randomUUID());
            String strRelease = StringBuilderCache.release(sb);
            C1120920fAN.LIZLLL(60, Bitmap.CompressFormat.PNG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, C1898770zOy.LIZ(strRelease, false));
            ((Function1) aLambdaS100S1200000_18.l2).invoke(strRelease);
            C1120920fAN.LIZJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS100S1200000_18 aLambdaS100S1200000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("material_type", VideoQualityMaterialType.VIDEO.getLabel());
        C0RME.LIZ((CreationData) aLambdaS100S1200000_18.l1, creativeMobEvent);
        creativeMobEvent.appendParam("enter_from", ((CreationData) aLambdaS100S1200000_18.l1).getEditReportModel().getShootEnterFrom());
        creativeMobEvent.appendParam("is_infini", 1);
        VideoQualityBaseMobUtils.LIZ(creativeMobEvent, (CreationData) aLambdaS100S1200000_18.l1, (List) aLambdaS100S1200000_18.l2, true, aLambdaS100S1200000_18.s0, null);
        List list = (List) aLambdaS100S1200000_18.l2;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((InfiniPackData) it.next()).getOriginDataList());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((InfiniClipOriginalData) it2.next()).getOriginColorSpace());
        }
        creativeMobEvent.appendParam("origin_color_space", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        creativeMobEvent.appendParam("base_scene", aLambdaS100S1200000_18.s0);
        if (((CreationData) aLambdaS100S1200000_18.l1).getShootModel().getHDPhotoISO() != null) {
            creativeMobEvent.appendParam("te_preview_iso_when_take_picture", ((CreationData) aLambdaS100S1200000_18.l1).getShootModel().getHDPhotoISO());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S1200000_18(VideoPublishEditModel videoPublishEditModel, String str, SynthetiseResult synthetiseResult, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoPublishEditModel;
        this.s0 = str;
        this.l1 = synthetiseResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S1200000_18(ObservableEmitter observableEmitter, ObservableEmitter<C0U11> observableEmitter2, NLEImage nLEImage, String str) {
        super(1);
        this.$t = str;
        this.l1 = observableEmitter;
        this.l2 = observableEmitter2;
        this.s0 = nLEImage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S1200000_18(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, String str, FirstFrameUltraBmpData firstFrameUltraBmpData, int i) {
        super(1);
        this.$t = i;
        this.l2 = infiniWindowsPreviewComponent;
        this.s0 = str;
        this.l1 = firstFrameUltraBmpData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S1200000_18(String str, String str2, ImShareContactStruct imShareContactStruct, Function1<? super EventMapBuilder, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = imShareContactStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S1200000_18(String str, TEImageFactory.ImageInfo imageInfo, C760480Tlb c760480Tlb, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = imageInfo;
        this.l1 = c760480Tlb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S1200000_18(CreationData creationData, CreationData creationData2, List<InfiniPackData> list, String str) {
        super(1);
        this.$t = str;
        this.l1 = creationData;
        this.l2 = creationData2;
        this.s0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS100S1200000_18(Bitmap bitmap, Bitmap bitmap2, String str, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = bitmap;
        this.s0 = bitmap2;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S1200000_18(ImageTemplateParams imageTemplateParams, NLEImagePreviewView.LayerType layerType, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = imageTemplateParams;
        this.l2 = layerType;
        this.s0 = str;
    }
}
