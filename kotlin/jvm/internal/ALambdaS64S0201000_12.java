package kotlin.jvm.internal;

import X.C0JX0;
import X.C0L46;
import X.C0L47;
import X.C1041510d6I;
import X.C1465310o7q;
import X.C520870KOc;
import X.C536610KuO;
import X.C536640KuR;
import X.InterfaceC1476330oPc;
import X.InterfaceC520520KMt;
import X.InterfaceC534120KqN;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.CommentImageLiveVideoStruct;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiGetPresetDataMethod;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditorInstanceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.EditorResourceDSL;
import com.ss.android.ugc.aweme.services.composer.edit.TextStickerConfigDsl;
import com.ss.android.ugc.aweme.services.external.ecom.IShareCommodityService;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Canvas;
import com.ss.ugc.aweme.EditorResourceFileType;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS64S0201000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0201000_12(int i, Message message, SendMsgMetrics sendMsgMetrics, int i2) {
        super(1);
        this.$t = i2;
        this.i2 = i;
        this.l0 = message;
        this.l1 = sendMsgMetrics;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS64S0201000_12(int i, int i2, Function1<? super InterfaceC1476330oPc, Unit> function1, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.i2 = i;
        this.l0 = i2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0201000_12(Activity activity, Bundle bundle, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = activity;
        this.l1 = bundle;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0201000_12(Context context, Bundle bundle, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = context;
        this.l1 = bundle;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0201000_12(Intent intent, int i, XPoiGetPresetDataMethod xPoiGetPresetDataMethod, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = intent;
        this.i2 = i;
        this.l1 = xPoiGetPresetDataMethod;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onGetFirstStrangerMessage((List) aLambdaS64S0201000_12.l1, aLambdaS64S0201000_12.i2, (ReceiveMsgExtra) aLambdaS64S0201000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onGetMessage((List) aLambdaS64S0201000_12.l1, aLambdaS64S0201000_12.i2, (ReceiveMsgExtra) aLambdaS64S0201000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onSendMessage(aLambdaS64S0201000_12.i2, (Message) aLambdaS64S0201000_12.l0, (SendMsgMetrics) aLambdaS64S0201000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        EditorInstanceDSL instance = (EditorInstanceDSL) obj;
        Intrinsics.checkNotNullParameter(instance, "$this$instance");
        instance.resource(new ALambdaS64S0201000_12((C1041510d6I) aLambdaS64S0201000_12.l1, aLambdaS64S0201000_12.i2, (CommentImageStruct) aLambdaS64S0201000_12.l0, 4));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        IExternalService call = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(call, "$this$call");
        call.shareCommodityService().getVideoPublishModelByPreview((Activity) aLambdaS64S0201000_12.l0, (Bundle) aLambdaS64S0201000_12.l1, aLambdaS64S0201000_12.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        C520870KOc.LJ(aLambdaS64S0201000_12.i2, (Intent) aLambdaS64S0201000_12.l0);
        XPoiGetPresetDataMethod xPoiGetPresetDataMethod = (XPoiGetPresetDataMethod) aLambdaS64S0201000_12.l1;
        int i = aLambdaS64S0201000_12.i2;
        XPoiGetPresetDataMethod.LJIIIIZZ(i, iIntValue, i - iIntValue, ((ArrayList) xPoiGetPresetDataMethod.e).size());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (((C536640KuR) aLambdaS64S0201000_12.l1).LIZIZ != null) {
            execute.albumService().startChooseMediaActivityForResult(((C536640KuR) aLambdaS64S0201000_12.l1).LIZIZ, (Bundle) aLambdaS64S0201000_12.l0, aLambdaS64S0201000_12.i2);
        } else {
            execute.albumService().startChooseMediaActivityForResult(((C536640KuR) aLambdaS64S0201000_12.l1).LIZ, (Bundle) aLambdaS64S0201000_12.l0, aLambdaS64S0201000_12.i2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        TextStickerConfigDsl textSticker = (TextStickerConfigDsl) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        String str = (String) CollectionsKt___CollectionsKt.getOrNull((List) aLambdaS64S0201000_12.l1, aLambdaS64S0201000_12.i2);
        if (str == null) {
            str = "";
        }
        textSticker.setText(str);
        textSticker.basicConfig(new ALambdaS896S0100000_12((StickerItemModel) aLambdaS64S0201000_12.l0, 1061));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        TextStickerConfigDsl textSticker = (TextStickerConfigDsl) obj;
        Intrinsics.checkNotNullParameter(textSticker, "$this$textSticker");
        String str = (String) CollectionsKt___CollectionsKt.getOrNull((List) aLambdaS64S0201000_12.l1, aLambdaS64S0201000_12.i2);
        if (str == null) {
            str = "";
        }
        textSticker.setText(str);
        textSticker.basicConfig(new ALambdaS896S0100000_12((StickerItemModel) aLambdaS64S0201000_12.l0, 1064));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        IExternalService call = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(call, "$this$call");
        IShareCommodityService iShareCommodityServiceShareCommodityService = call.shareCommodityService();
        Activity activity = PluginHelper.getActivity((Context) aLambdaS64S0201000_12.l0);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        iShareCommodityServiceShareCommodityService.getVideoPublishModelByPreview(activity, (Bundle) aLambdaS64S0201000_12.l1, aLambdaS64S0201000_12.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        if (((C536610KuO) aLambdaS64S0201000_12.l1).LIZIZ != null) {
            C0JX0 c0jx0AlbumService = execute.albumService();
            Fragment fragment = ((C536610KuO) aLambdaS64S0201000_12.l1).LIZIZ;
            Intrinsics.checkNotNull(fragment);
            c0jx0AlbumService.startChooseMediaActivityForResult(fragment, (Bundle) aLambdaS64S0201000_12.l0, aLambdaS64S0201000_12.i2);
            return null;
        }
        execute.albumService().startChooseMediaActivityForResult(((C536610KuO) aLambdaS64S0201000_12.l1).LIZ, (Bundle) aLambdaS64S0201000_12.l0, aLambdaS64S0201000_12.i2);
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        Pair pair = (Pair) obj;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        Object second = pair.getSecond();
        if (aLambdaS64S0201000_12.i2 == iIntValue) {
            ((Function1) aLambdaS64S0201000_12.l0).invoke(second);
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS64S0201000_12.l1).element;
            if (disposable != null) {
                disposable.dispose();
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attach want:");
            sb.append(aLambdaS64S0201000_12.i2);
            sb.append(" create：");
            sb.append(iIntValue);
            C1465310o7q.LJI(StringBuilderCache.release(sb), "FullScreenOpenPanel");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS116S0101000_12((AVPublishInfo) aLambdaS64S0201000_12.l1, aLambdaS64S0201000_12.i2, 16)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS896S0100000_12((InterfaceC520520KMt) aLambdaS64S0201000_12.l0, 704)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS365S0000000_12.get$arr$(582)));
        creation.setFlowConfig(CreationDslKt.flowConfig(AFLambdaS365S0000000_12.get$arr$(586)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        String str;
        List<String> urlList;
        EditorResourceDSL resource = (EditorResourceDSL) obj;
        Intrinsics.checkNotNullParameter(resource, "$this$resource");
        resource.setLocal(Boolean.TRUE);
        resource.setUrl((String) ((LinkedHashMap) ((C1041510d6I) aLambdaS64S0201000_12.l1).LJFF).get(Integer.valueOf(aLambdaS64S0201000_12.i2)));
        CommentImageLiveVideoStruct liveVideo = ((CommentImageStruct) aLambdaS64S0201000_12.l0).getLiveVideo();
        if (liveVideo != null && (urlList = liveVideo.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
        } else {
            str = null;
        }
        resource.setLivePhotoVideoUrl(str);
        resource.setFileType(EditorResourceFileType.EDITORRESOURCEFILETYPE_PIC);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS64S0201000_12 aLambdaS64S0201000_12, Object obj) {
        Canvas canvas = (Canvas) obj;
        Intrinsics.checkNotNullParameter(canvas, "$this$canvas");
        canvas.setSize(((C0L47) aLambdaS64S0201000_12.l0).LIZJ);
        canvas.setScale(Float.valueOf(0.68f));
        canvas.setBorderColor(-1);
        canvas.setBorderSize(0);
        canvas.setBias(((C0L46) aLambdaS64S0201000_12.l1).LJIIJJI);
        canvas.setDuration(aLambdaS64S0201000_12.i2);
        canvas.segment(new ALambdaS896S0100000_12((C0L46) aLambdaS64S0201000_12.l1, 291));
        canvas.background(new ALambdaS896S0100000_12((C0L46) aLambdaS64S0201000_12.l1, 292));
        canvas.gesture(AFLambdaS365S0000000_12.get$arr$(256));
        C0L47 c0l47 = (C0L47) aLambdaS64S0201000_12.l0;
        if (c0l47 != null) {
            canvas.setLeftTopPoint(c0l47.LIZ);
            canvas.setRightBottomPoint(c0l47.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.ALambdaS64S0201000_12 r8, java.lang.Object r9) {
        /*
            com.ss.android.ugc.aweme.services.social.composer.slabs.CustomSticker r9 = (com.ss.android.ugc.aweme.services.social.composer.slabs.CustomSticker) r9
            java.lang.String r0 = "$this$customSticker"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker r0 = (com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker) r0
            java.lang.String r0 = r0.LJ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r9.setPath(r0)
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker r0 = (com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker) r0
            int r0 = r0.LJFF
            r9.setStartTime(r0)
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker r0 = (com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker) r0
            int r1 = r0.LJI
            r0 = 2147483646(0x7ffffffe, float:NaN)
            if (r1 != r0) goto L29
            int r1 = r8.i2
        L29:
            r9.setEndTime(r1)
            r7 = 1056964608(0x3f000000, float:0.5)
            java.lang.Float r5 = java.lang.Float.valueOf(r7)
            com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoComposerHelper r0 = com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoComposerHelper.LIZ
            java.lang.String r4 = r9.getPath()
            r0.getClass()
            android.graphics.BitmapFactory$Options r3 = new android.graphics.BitmapFactory$Options
            r3.<init>()
            r0 = 1
            r3.inJustDecodeBounds = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r4, r3)
            int r0 = r3.outHeight
            r6 = 1065353216(0x3f800000, float:1.0)
            r1 = -1
            if (r0 == r1) goto L51
            int r0 = r3.outWidth
            if (r0 != r1) goto L76
        L51:
            android.media.ExifInterface r2 = new android.media.ExifInterface     // Catch: java.lang.Exception -> L67
            r2.<init>(r4)     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "ImageLength"
            int r1 = com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoComposerHelper.LIZIZ(r2, r0)     // Catch: java.lang.Exception -> L67
            java.lang.String r0 = "ImageWidth"
            int r0 = com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoComposerHelper.LIZIZ(r2, r0)     // Catch: java.lang.Exception -> L67
            r3.outWidth = r0     // Catch: java.lang.Exception -> L67
            r3.outHeight = r1     // Catch: java.lang.Exception -> L67
            goto L76
        L67:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.m.bd.se.vi.vid21"
            java.lang.String r0 = "gimhewid1rat"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L73:
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L82
        L76:
            int r1 = r3.outHeight
            if (r1 == 0) goto L73
            int r0 = r3.outWidth
            if (r0 == 0) goto L73
            float r3 = (float) r1
            float r3 = r3 * r6
            float r0 = (float) r0
            float r3 = r3 / r0
        L82:
            float r3 = r3 * r7
            com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoComposerHelper r0 = com.ss.android.ugc.aweme.miniapp.bdp.service.video.VideoComposerHelper.LIZ
            java.lang.Object r1 = r8.l0
            android.app.Activity r1 = (android.app.Activity) r1
            r0.getClass()
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r2 = com.bytedance.bdp.bdpbase.util.DevicesUtil.getScreenHeight(r1)
            int r0 = com.bytedance.bdp.bdpbase.util.DevicesUtil.getScreenWidth(r1)
            if (r2 == 0) goto La2
            if (r0 == 0) goto La2
            float r1 = (float) r0
            float r1 = r1 * r6
            float r0 = (float) r2
            float r6 = r1 / r0
        La2:
            float r3 = r3 * r6
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r0)
            r9.setNormalizedSize(r0)
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker r0 = (com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker) r0
            float r0 = r0.LIZ
            r9.setScale(r0)
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker r0 = (com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker) r0
            float r0 = r0.LIZIZ
            r9.setRotate(r0)
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker r0 = (com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker) r0
            float r0 = r0.LIZJ
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r8.l1
            com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker r0 = (com.ss.android.ugc.aweme.miniapp.share.entity.CustomSticker) r0
            float r0 = r0.LIZLLL
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r9.setOffset(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS64S0201000_12.invoke$10(kotlin.jvm.internal.ALambdaS64S0201000_12, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0201000_12(C1041510d6I c1041510d6I, int i, CommentImageStruct commentImageStruct, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c1041510d6I;
        this.i2 = i;
        this.l0 = commentImageStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0201000_12(CustomSticker customSticker, int i, Activity activity, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = customSticker;
        this.i2 = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS64S0201000_12(List list, List<Message> list2, int i, ReceiveMsgExtra receiveMsgExtra) {
        super(1);
        this.$t = receiveMsgExtra;
        this.l1 = list;
        this.i2 = list2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS64S0201000_12(List list, List<String> list2, int i, StickerItemModel stickerItemModel) {
        super(1);
        this.$t = stickerItemModel;
        this.l1 = list;
        this.i2 = list2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0201000_12(AVPublishInfo aVPublishInfo, int i, InterfaceC520520KMt interfaceC520520KMt, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = aVPublishInfo;
        this.i2 = i;
        this.l0 = interfaceC520520KMt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0201000_12(C536640KuR c536640KuR, Bundle bundle, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c536640KuR;
        this.l0 = bundle;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0201000_12(C536610KuO c536610KuO, Bundle bundle, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c536610KuO;
        this.l0 = bundle;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0201000_12(C0L47 c0l47, C0L46 c0l46, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c0l47;
        this.l1 = c0l46;
        this.i2 = i;
    }
}
