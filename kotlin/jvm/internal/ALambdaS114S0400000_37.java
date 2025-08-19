package kotlin.jvm.internal;

import O.O;
import X.C1876530yp6;
import X.C1876970ypo;
import X.C1876980ypp;
import X.C1879630yu6;
import X.C1895020zIv;
import X.C1905320zZX;
import X.C1905390zZe;
import X.C1905420zZh;
import X.C1916670zrq;
import X.C421990GZu;
import X.C545170LJo;
import X.InterfaceC1876590ypC;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.net.Uri;
import cn.everphoto.onekey.OneKeySchedulerImpl;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprErrorInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.utils.EPointF;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.IInteractEmojiAnim;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.aweme.cube.CubeContainerView;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ilasdk.jni.DoubleVector;
import com.bytedance.ilasdk.jni.PastMemoryResult;
import com.bytedance.ilasdk.jni.PastMemoryResultVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.memories.settings.PastMemoryThemeVideoConfig;
import com.ss.android.ugc.aweme.property.TemplateFollowSupportCropWaitResultTime;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.social.creationrouter.InfiniMvDataRouter;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.launch.PixelPlasticPackComposer2NLEModelKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticMob;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import io.noties.markwon.ext.tables.TableRowSpan2;
import io.reactivex.ObservableEmitter;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes32.dex */
public class ALambdaS114S0400000_37 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0400000_37(PastMemoryResultVector pastMemoryResultVector, PastMemoryResultVector pastMemoryResultVector2, Throwable th, Set<String> set, Set<String> set2) {
        super(1);
        this.$t = set2;
        this.l2 = pastMemoryResultVector;
        this.l0 = pastMemoryResultVector2;
        this.l1 = th;
        this.l3 = set;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0400000_37(PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl, PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl2, ArrayList<MediaModel> arrayList, List<PixelRequireMaterial> list, CKGenericTemplateModel cKGenericTemplateModel) {
        super(1);
        this.$t = cKGenericTemplateModel;
        this.l3 = pixelPlasticAlbumChosenImpl;
        this.l2 = pixelPlasticAlbumChosenImpl2;
        this.l1 = arrayList;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0400000_37(Function1 function1, Function1<? super Map<String, Object>, Unit> function12, CubeContainerView cubeContainerView, Function1<? super LynxLoadConfig, Unit> function13, CubeInternalSchemaModel cubeInternalSchemaModel) {
        super(1);
        this.$t = cubeInternalSchemaModel;
        this.l2 = function1;
        this.l3 = function12;
        this.l0 = cubeContainerView;
        this.l1 = function13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0400000_37(Function1 function1, Function1<? super Map<String, Object>, Unit> function12, com.bytedance.locallife.cube.view.CubeContainerView cubeContainerView, Function1<? super com.bytedance.locallife.cube.api.config.LynxLoadConfig, Unit> function13, com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel) {
        super(1);
        this.$t = cubeInternalSchemaModel;
        this.l2 = function1;
        this.l3 = function12;
        this.l0 = cubeContainerView;
        this.l1 = function13;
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
            default:
                return null;
        }
    }

    public final void invoke$0(boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        if (z) {
            f = ((TableRowSpan2) this.l3).f.getBounds().left;
        } else {
            f = ((TableRowSpan2) this.l3).f.getBounds().right - ((TableRowSpan2) this.l3).k.LJIIL;
        }
        float f11 = ((TableRowSpan2) this.l3).f.getBounds().top;
        if (z) {
            f2 = ((TableRowSpan2) this.l3).f.getBounds().left + ((TableRowSpan2) this.l3).k.LJIIL;
        } else {
            f2 = ((TableRowSpan2) this.l3).f.getBounds().right;
        }
        RectF rectF = new RectF(f, f11, f2, ((TableRowSpan2) this.l3).f.getBounds().bottom);
        Paint paint = ((TableRowSpan2) this.l3).g;
        if (z) {
            f3 = rectF.left;
        } else {
            f3 = rectF.right;
        }
        float f12 = 0.0f;
        if (z) {
            f4 = rectF.right;
        } else {
            f4 = rectF.left;
        }
        paint.setShader(new LinearGradient(f3, 0.0f, f4, 0.0f, new int[]{((TableRowSpan2) this.l3).k.LJIIJ, 0}, (float[]) null, Shader.TileMode.CLAMP));
        Path path = new Path();
        float[] fArr = new float[8];
        float f13 = 0.0f;
        if (z) {
            f12 = ((Ref.FloatRef) this.l2).element;
        }
        fArr[0] = f12;
        if (z) {
            f5 = ((Ref.FloatRef) this.l2).element;
        } else {
            f5 = 0.0f;
        }
        fArr[1] = f5;
        if (z) {
            f6 = 0.0f;
        } else {
            f6 = ((Ref.FloatRef) this.l2).element;
        }
        fArr[2] = f6;
        if (z) {
            f7 = 0.0f;
        } else {
            f7 = ((Ref.FloatRef) this.l2).element;
        }
        fArr[3] = f7;
        if (z) {
            f8 = 0.0f;
        } else {
            f8 = ((Ref.FloatRef) this.l0).element;
        }
        fArr[4] = f8;
        if (z) {
            f9 = 0.0f;
        } else {
            f9 = ((Ref.FloatRef) this.l0).element;
        }
        fArr[5] = f9;
        if (z) {
            f10 = ((Ref.FloatRef) this.l0).element;
        } else {
            f10 = 0.0f;
        }
        fArr[6] = f10;
        if (z) {
            f13 = ((Ref.FloatRef) this.l0).element;
        }
        fArr[7] = f13;
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        ((Canvas) this.l1).drawPath(path, ((TableRowSpan2) this.l3).g);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS114S0400000_37 aLambdaS114S0400000_37, Object obj) {
        aLambdaS114S0400000_37.invoke$0(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Integer] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS114S0400000_37 aLambdaS114S0400000_37, Object obj) {
        SlcExprErrorInfo slcExprErrorInfo = (SlcExprErrorInfo) obj;
        ((Ref.ObjectRef) aLambdaS114S0400000_37.l1).element = slcExprErrorInfo.getExpr();
        ((Ref.ObjectRef) aLambdaS114S0400000_37.l3).element = slcExprErrorInfo.getThrowable();
        ((Ref.ObjectRef) aLambdaS114S0400000_37.l0).element = slcExprErrorInfo.getCode();
        ((Ref.BooleanRef) aLambdaS114S0400000_37.l2).element = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS114S0400000_37 aLambdaS114S0400000_37, Object obj) {
        CubeInternalSchemaModel resultSchemaModel = (CubeInternalSchemaModel) obj;
        Intrinsics.checkNotNullParameter(resultSchemaModel, "resultSchemaModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Function1 function1 = (Function1) aLambdaS114S0400000_37.l2;
        if (function1 != null) {
            function1.invoke(linkedHashMap);
        }
        CubeContainerView cubeContainerView = (CubeContainerView) aLambdaS114S0400000_37.l3;
        cubeContainerView.LIZJ(resultSchemaModel, (Function1) aLambdaS114S0400000_37.l0, new ALambdaS260S0300000_37(cubeContainerView, (CubeContainerView) resultSchemaModel, (CubeInternalSchemaModel) linkedHashMap, (Map<String, Object>) 2), new ALambdaS63S0500000_37((CubeContainerView) aLambdaS114S0400000_37.l3, (CubeContainerView) linkedHashMap, (Map<String, Object>) aLambdaS114S0400000_37.l1, resultSchemaModel, (CubeInternalSchemaModel) aLambdaS114S0400000_37.l0, (Function1<? super LynxLoadConfig, Unit>) 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS114S0400000_37 aLambdaS114S0400000_37, Object obj) {
        com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel resultSchemaModel = (com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) obj;
        Intrinsics.checkNotNullParameter(resultSchemaModel, "resultSchemaModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Function1 function1 = (Function1) aLambdaS114S0400000_37.l2;
        if (function1 != null) {
            function1.invoke(linkedHashMap);
        }
        com.bytedance.locallife.cube.view.CubeContainerView cubeContainerView = (com.bytedance.locallife.cube.view.CubeContainerView) aLambdaS114S0400000_37.l3;
        cubeContainerView.LIZJ(resultSchemaModel, (Function1) aLambdaS114S0400000_37.l0, new ALambdaS260S0300000_37(cubeContainerView, (com.bytedance.locallife.cube.view.CubeContainerView) resultSchemaModel, (com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) linkedHashMap, (Map<String, Object>) 14), new ALambdaS63S0500000_37((com.bytedance.locallife.cube.view.CubeContainerView) aLambdaS114S0400000_37.l3, (com.bytedance.locallife.cube.view.CubeContainerView) linkedHashMap, (Map<String, Object>) aLambdaS114S0400000_37.l1, resultSchemaModel, (com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) aLambdaS114S0400000_37.l0, (Function1<? super com.bytedance.locallife.cube.api.config.LynxLoadConfig, Unit>) 2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS114S0400000_37 aLambdaS114S0400000_37, Object obj) {
        List list = (List) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTemplateObtained ");
        sb.append(list.size());
        sb.append(' ');
        sb.append((String) ((Ref.ObjectRef) aLambdaS114S0400000_37.l0).element);
        C1876530yp6.LIZ("OneKey", StringBuilderCache.release(sb));
        InterfaceC1876590ypC interfaceC1876590ypC = ((OneKeySchedulerImpl.OneKeyTemplateTaskImpl) aLambdaS114S0400000_37.l3).LIZJ;
        Intrinsics.checkNotNull(list);
        interfaceC1876590ypC.LJ(((Ref.IntRef) aLambdaS114S0400000_37.l1).element, (String) ((Ref.ObjectRef) aLambdaS114S0400000_37.l2).element, (String) ((Ref.ObjectRef) aLambdaS114S0400000_37.l0).element, list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS114S0400000_37 aLambdaS114S0400000_37, Object obj) throws IllegalAccessException, IllegalArgumentException {
        String dst = (String) obj;
        Intrinsics.checkNotNullParameter(dst, "dst");
        Object obj2 = ((Field) aLambdaS114S0400000_37.l1).get(aLambdaS114S0400000_37.l0);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.util.Map<kotlin.Any, kotlin.String>");
        ((Map) obj2).put(aLambdaS114S0400000_37.l2, dst);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleStringMark javaMapFields this[key]  = ");
        sb.append(((Map) aLambdaS114S0400000_37.l3).get(aLambdaS114S0400000_37.l2));
        sb.append(" set ");
        sb.append(dst);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS114S0400000_37 aLambdaS114S0400000_37, Object obj) {
        ITalkRoomInteractEmoji iTalkRoomInteractEmojiInteractEmoji;
        IInteractEmojiAnim pathEmoji;
        C1895020zIv c1895020zIv = (C1895020zIv) aLambdaS114S0400000_37.l3;
        if (c1895020zIv.LJIILJJIL == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InteractAnimation.InteractRewardEmojiAnimationTask");
            sb.append(((C1895020zIv) aLambdaS114S0400000_37.l3).LIZ);
            ALogger.i(StringBuilderCache.release(sb), "sender anim stopped, currentAnimation is cleared");
        } else {
            ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex = c1895020zIv.LJIIJJI;
            if (iTalkRoomDynamicEmojiFlex != null && (iTalkRoomInteractEmojiInteractEmoji = iTalkRoomDynamicEmojiFlex.interactEmoji()) != null && (pathEmoji = iTalkRoomInteractEmojiInteractEmoji.getPathEmoji()) != null) {
                C1895020zIv c1895020zIv2 = (C1895020zIv) aLambdaS114S0400000_37.l3;
                Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS114S0400000_37.l2;
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS114S0400000_37.l1;
                EPointF ePointF = (EPointF) aLambdaS114S0400000_37.l0;
                EPointF ePointF2 = (EPointF) objectRef.element;
                EPointF ePointF3 = (EPointF) objectRef2.element;
                ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex2 = c1895020zIv2.LJIIJJI;
                Intrinsics.checkNotNull(iTalkRoomDynamicEmojiFlex2);
                c1895020zIv2.LJIILLIIL(pathEmoji, ePointF2, ePointF3, ePointF, iTalkRoomDynamicEmojiFlex2.getEmojiCategory());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS114S0400000_37 aLambdaS114S0400000_37, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("chunked_size", PastMemoryThemeVideoConfig.LIZ().LIZIZ());
        creativeMobEvent.appendParam("all_asset_size", ((PastMemoryResultVector) aLambdaS114S0400000_37.l2).size());
        creativeMobEvent.appendParam("status_code", -1001);
        creativeMobEvent.appendParam("error_code", -1001);
        creativeMobEvent.appendParam("message", ((Throwable) aLambdaS114S0400000_37.l0).getMessage());
        creativeMobEvent.appendParam("status_msg", ((Throwable) aLambdaS114S0400000_37.l0).getMessage());
        PastMemoryResultVector pastMemoryResultVector = (PastMemoryResultVector) aLambdaS114S0400000_37.l2;
        int i = 0;
        if (!(pastMemoryResultVector instanceof Collection) || !pastMemoryResultVector.isEmpty()) {
            Iterator<PastMemoryResult> it = pastMemoryResultVector.iterator();
            i = 0;
            while (it.hasNext()) {
                DoubleVector clip128_normal_ = it.next().getClip128_normal_();
                if (clip128_normal_ != null && !clip128_normal_.isEmpty() && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        creativeMobEvent.appendParam("clip_info_asset_size", i);
        creativeMobEvent.appendParam("is_success", Boolean.FALSE);
        creativeMobEvent.appendParam("uploaded_asset_count", ((Set) aLambdaS114S0400000_37.l1).size() + ((Set) aLambdaS114S0400000_37.l3).size());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS114S0400000_37 aLambdaS114S0400000_37, Object obj) throws InterruptedException {
        CancellableContinuation it = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InfiniMvDataRouter infiniMvDataRouter = (InfiniMvDataRouter) aLambdaS114S0400000_37.l3;
        CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) aLambdaS114S0400000_37.l0;
        List list = (List) aLambdaS114S0400000_37.l2;
        List list2 = (List) aLambdaS114S0400000_37.l1;
        infiniMvDataRouter.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        ArrayList<NPFollowShootParam> arrayListLIZ = PixelPlasticPackComposer2NLEModelKt.LIZ(list2);
        C1876980ypp c1876980yppLJFF = null;
        if (arrayList.size() == list.size()) {
            if (!ExtensionKt.LJI(cKGenericTemplateModel)) {
                c1876980yppLJFF = infiniMvDataRouter.LJFF(cKGenericTemplateModel, arrayList, arrayListLIZ);
            }
            C1876970ypo c1876970ypo = new C1876970ypo(true, 1, PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_SUCCESS, arrayList, 100, "", 0, System.currentTimeMillis() - jCurrentTimeMillis, c1876980yppLJFF, Long.valueOf(jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis()), 0L, 4608);
            Result.m1866constructorimpl(c1876970ypo);
            it.resumeWith(c1876970ypo);
        } else {
            ArrayList arrayList2 = new ArrayList();
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1879630yu6 c1879630yu6 = (C1879630yu6) obj2;
                if (list2.size() > i) {
                    arrayList2.add(InfiniMvDataRouter.LJ(c1879630yu6, (PixelRequireMaterial) list2.get(i)));
                }
                i = i2;
            }
            if (!ExtensionKt.LJI(cKGenericTemplateModel)) {
                c1876980yppLJFF = infiniMvDataRouter.LJFF(cKGenericTemplateModel, arrayList2, arrayListLIZ);
            }
            C1876970ypo c1876970ypo2 = new C1876970ypo(false, 1, PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_FAIL, arrayList2, 100, "", 0, System.currentTimeMillis() - jCurrentTimeMillis, c1876980yppLJFF, Long.valueOf(jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis()), 0L, 4608);
            Result.m1866constructorimpl(c1876970ypo2);
            it.resumeWith(c1876970ypo2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, io.reactivex.Scheduler] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS114S0400000_37 aLambdaS114S0400000_37, final Object obj) {
        String pageKey;
        boolean zContains;
        Object obj2;
        Map<String, Object> data;
        Integer numLIZ;
        Object obj3;
        Map<String, Object> data2;
        T tMainThread;
        Object obj4;
        Map<String, Object> data3;
        Object obj5;
        Map<String, Object> data4;
        String[] strArrLIZJ;
        DitoPage ditoPage;
        DitoPageInfo pageInfo;
        C1905320zZX c1905320zZX = (C1905320zZX) aLambdaS114S0400000_37.l0;
        boolean z = obj instanceof DitoPage;
        Object obj6 = null;
        if (z && (ditoPage = (DitoPage) obj) != null && (pageInfo = ditoPage.getPageInfo()) != null) {
            pageKey = pageInfo.getPageKey();
        } else {
            pageKey = null;
        }
        if (c1905320zZX != null && pageKey != null && pageKey.length() != 0 && (strArrLIZJ = c1905320zZX.LIZJ()) != null && strArrLIZJ.length != 0) {
            zContains = ArraysKt___ArraysKt.contains(c1905320zZX.LIZJ(), pageKey);
        } else {
            zContains = false;
        }
        if (z && zContains) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS114S0400000_37.l3;
            if (((Ref.BooleanRef) aLambdaS114S0400000_37.l2).element) {
                C1916670zrq c1916670zrq = C1916670zrq.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("---优先插入到主线程 ");
                DitoPageInfo pageInfo2 = ((DitoPage) obj).getPageInfo();
                if (pageInfo2 != null && (data4 = pageInfo2.getData()) != null) {
                    obj5 = data4.get("chunk_name");
                } else {
                    obj5 = null;
                }
                sb.append(obj5);
                c1916670zrq.d("DitoChunkFrontExp", StringBuilderCache.release(sb));
                tMainThread = C1905390zZe.a;
            } else {
                C1905320zZX c1905320zZX2 = (C1905320zZX) aLambdaS114S0400000_37.l0;
                if (c1905320zZX2 != null && (numLIZ = c1905320zZX2.LIZ()) != null && numLIZ.intValue() == 1) {
                    C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("***POST两次主线程再执行 ");
                    DitoPageInfo pageInfo3 = ((DitoPage) obj).getPageInfo();
                    if (pageInfo3 != null && (data2 = pageInfo3.getData()) != null) {
                        obj3 = data2.get("chunk_name");
                    } else {
                        obj3 = null;
                    }
                    sb2.append(obj3);
                    c1916670zrq2.d("DitoChunkFrontExp", StringBuilderCache.release(sb2));
                    tMainThread = C1905420zZh.a;
                } else {
                    C1916670zrq c1916670zrq3 = C1916670zrq.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("***正常主线程执行 ");
                    DitoPageInfo pageInfo4 = ((DitoPage) obj).getPageInfo();
                    if (pageInfo4 != null && (data = pageInfo4.getData()) != null) {
                        obj2 = data.get("chunk_name");
                    } else {
                        obj2 = null;
                    }
                    sb3.append(obj2);
                    c1916670zrq3.d("DitoChunkFrontExp", StringBuilderCache.release(sb3));
                    tMainThread = AndroidSchedulers.mainThread();
                }
            }
            objectRef.element = tMainThread;
            DitoPageInfo pageInfo5 = ((DitoPage) obj).getPageInfo();
            if (pageInfo5 != null && (data3 = pageInfo5.getData()) != null) {
                obj4 = data3.get("end_chunk_for_FMP");
            } else {
                obj4 = null;
            }
            if (obj4 instanceof Boolean) {
                obj6 = obj4;
            }
            if (Intrinsics.areEqual(obj6, Boolean.TRUE)) {
                ((Ref.BooleanRef) aLambdaS114S0400000_37.l2).element = false;
            }
        } else {
            C1916670zrq c1916670zrq4 = C1916670zrq.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("***正常主线程执行 canUseChunkDispatch:");
            sb4.append(zContains);
            c1916670zrq4.d("DitoChunkFrontExp", StringBuilderCache.release(sb4));
            ((Ref.ObjectRef) aLambdaS114S0400000_37.l3).element = AndroidSchedulers.mainThread();
        }
        Scheduler scheduler = (Scheduler) ((Ref.ObjectRef) aLambdaS114S0400000_37.l3).element;
        final ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS114S0400000_37.l1;
        scheduler.scheduleDirect(new Runnable() { // from class: X.024g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                T t2 = obj;
                if (t2 != 0) {
                    observableEmitter.onNext(t2);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS114S0400000_37 aLambdaS114S0400000_37, Object obj) {
        List<C1879630yu6> arrayList;
        C1879630yu6 next;
        int i;
        CancellableContinuation it = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl = (PixelPlasticAlbumChosenImpl) aLambdaS114S0400000_37.l3;
        ArrayList arrayList2 = (ArrayList) aLambdaS114S0400000_37.l2;
        List list = (List) aLambdaS114S0400000_37.l1;
        CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) aLambdaS114S0400000_37.l0;
        pixelPlasticAlbumChosenImpl.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            MediaModel mediaModel = (MediaModel) it2.next();
            Tarot tarot = pixelPlasticAlbumChosenImpl.h;
            int i2 = 2;
            if (tarot != null) {
                Uri uri = Uri.parse(mediaModel.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                if (mediaModel.isVideoType()) {
                    i = 2;
                } else {
                    i = 1;
                }
                tarot.LIZ(i, uri);
            }
            TarotV2 tarotV2 = pixelPlasticAlbumChosenImpl.i;
            if (tarotV2 != null) {
                Uri uri2 = Uri.parse(mediaModel.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                if (!mediaModel.isVideoType()) {
                    i2 = 1;
                }
                tarotV2.LIZ(i2, uri2);
            }
        }
        Tarot tarot2 = pixelPlasticAlbumChosenImpl.h;
        if (tarot2 != null) {
            arrayList = tarot2.LJII();
        } else {
            TarotV2 tarotV22 = pixelPlasticAlbumChosenImpl.i;
            if (tarotV22 != null) {
                arrayList = tarotV22.LJIIIZ();
            } else {
                arrayList = new ArrayList<>();
            }
        }
        if (arrayList.size() >= arrayList2.size() || PixelPlasticAlbumChosenImpl.LJIIIZ(arrayList2)) {
            Iterator it3 = arrayList2.iterator();
            int i3 = 0;
            while (it3.hasNext()) {
                Object next2 = it3.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MediaModel mediaModel2 = (MediaModel) next2;
                Iterator<C1879630yu6> it4 = arrayList.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (Intrinsics.areEqual(mediaModel2.getFileLocalUriPath(), C421990GZu.LIZ(next.LIZ.LIZ))) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1879630yu6 c1879630yu6 = next;
                if (c1879630yu6 != null && StringExtKt.isNotNullOrEmpty(c1879630yu6.LJI().LIZ)) {
                    arrayList3.add(PixelPlasticAlbumChosenImpl.LJ(c1879630yu6, (PixelRequireMaterial) list.get(i3), cKGenericTemplateModel));
                }
                i3 = i4;
            }
        }
        if (arrayList2.size() == arrayList3.size()) {
            C1876970ypo c1876970ypo = new C1876970ypo(true, 1, PixelPlasticAlbumChosenImpl.DownloadResult.COPY_SUCCESS, arrayList3, 100, "", 0, System.currentTimeMillis() - jCurrentTimeMillis, null, Long.valueOf(jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis()), 0L, 4864);
            Result.m1866constructorimpl(c1876970ypo);
            it.resumeWith(c1876970ypo);
        } else {
            C1876970ypo c1876970ypo2 = new C1876970ypo(false, 1, PixelPlasticAlbumChosenImpl.DownloadResult.COPY_FAIL, arrayList3, 100, "", 0, System.currentTimeMillis() - jCurrentTimeMillis, null, null, null, 0L, 7936);
            Result.m1866constructorimpl(c1876970ypo2);
            it.resumeWith(c1876970ypo2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS114S0400000_37 aLambdaS114S0400000_37, Object obj) throws InterruptedException {
        List<C1879630yu6> arrayList;
        C1879630yu6 next;
        boolean z;
        int i;
        CancellableContinuation it = (CancellableContinuation) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl = (PixelPlasticAlbumChosenImpl) aLambdaS114S0400000_37.l3;
        CKGenericTemplateModel cKGenericTemplateModel = (CKGenericTemplateModel) aLambdaS114S0400000_37.l0;
        List list = (List) aLambdaS114S0400000_37.l2;
        List list2 = (List) aLambdaS114S0400000_37.l1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (true) {
            int i2 = 2;
            if (!it2.hasNext()) {
                break;
            }
            MediaModel mediaModel = (MediaModel) it2.next();
            Tarot tarot = pixelPlasticAlbumChosenImpl.h;
            if (tarot != null) {
                Uri uri = Uri.parse(mediaModel.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                if (mediaModel.isVideoType()) {
                    i = 2;
                } else {
                    i = 1;
                }
                tarot.LIZ(i, uri);
            }
            TarotV2 tarotV2 = pixelPlasticAlbumChosenImpl.i;
            if (tarotV2 != null) {
                Uri uri2 = Uri.parse(mediaModel.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                if (!mediaModel.isVideoType()) {
                    i2 = 1;
                }
                tarotV2.LIZ(i2, uri2);
            }
        }
        C1876980ypp c1876980yppLJIIL = null;
        try {
            if (((Number) TemplateFollowSupportCropWaitResultTime.LIZ.getValue()).intValue() > 0) {
                Tarot tarot2 = pixelPlasticAlbumChosenImpl.h;
                if (tarot2 != null) {
                    arrayList = tarot2.LJIIIZ(32, ((Number) r1.getValue()).intValue());
                } else {
                    TarotV2 tarotV22 = pixelPlasticAlbumChosenImpl.i;
                    if (tarotV22 != null) {
                        arrayList = tarotV22.LJIIIIZZ(TarotProcessorScene.VideoExtractFeatureProcessorScene, TarotProcessorScene.ImageExtractFeatureProcessorScene);
                    } else {
                        arrayList = new ArrayList<>();
                    }
                }
            } else {
                Tarot tarot3 = pixelPlasticAlbumChosenImpl.h;
                if (tarot3 != null) {
                    arrayList = tarot3.LJII();
                } else {
                    TarotV2 tarotV23 = pixelPlasticAlbumChosenImpl.i;
                    if (tarotV23 != null) {
                        arrayList = tarotV23.LJIIIZ();
                    } else {
                        arrayList = new ArrayList<>();
                    }
                }
            }
            if (arrayList.size() >= list.size() || PixelPlasticAlbumChosenImpl.LJIIIZ(list)) {
                int i3 = 0;
                for (Object obj2 : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    MediaModel mediaModel2 = (MediaModel) obj2;
                    Iterator<C1879630yu6> it3 = arrayList.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (Intrinsics.areEqual(mediaModel2.getFileLocalUriPath(), C421990GZu.LIZ(next.LIZ.LIZ))) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1879630yu6 c1879630yu6 = next;
                    if (c1879630yu6 != null && StringExtKt.isNotNullOrEmpty(c1879630yu6.LJI().LIZ) && (mediaModel2 instanceof MyMediaModel)) {
                        PixelRequireMaterial pixelRequireMaterial = (PixelRequireMaterial) CollectionsKt___CollectionsKt.getOrNull(list2, i3);
                        if (pixelRequireMaterial == null) {
                            pixelRequireMaterial = new PixelRequireMaterial(3000, true, false, false, false, null, null, null, null, null, false, false, false, null, false, false, false, null, null, 0L, new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f), null, false, false, new PixelPlasticMob(false, false, false, false, false));
                        }
                        if (ExtensionKt.LIZIZ(cKGenericTemplateModel)) {
                            if (((MyMediaModel) mediaModel2).y == LivePhotoMode.LIVE) {
                                z = true;
                            } else {
                                z = false;
                            }
                            pixelRequireMaterial.setLiveMode(Boolean.valueOf(z));
                        }
                        arrayList2.add(PixelPlasticAlbumChosenImpl.LJ(c1879630yu6, pixelRequireMaterial, cKGenericTemplateModel));
                    }
                    i3 = i4;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.pix.pix2", "pre2mat1ta", "java/lang/Exception", ProfileManager.VERSION);
            C545170LJo.LIZ(O.C("PixelPlasticAlbumChosenImpl prepareMaterialTask error for tarot ", e.getMessage()));
        }
        ArrayList<NPFollowShootParam> arrayListLIZ = PixelPlasticPackComposer2NLEModelKt.LIZ(list2);
        if (arrayList2.size() == list.size()) {
            if (!ExtensionKt.LJI(cKGenericTemplateModel)) {
                c1876980yppLJIIL = pixelPlasticAlbumChosenImpl.LJIIL(cKGenericTemplateModel, arrayList2, arrayListLIZ);
            }
            C1876970ypo c1876970ypo = new C1876970ypo(true, 1, PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_SUCCESS, arrayList2, 100, "", 0, System.currentTimeMillis() - jCurrentTimeMillis, c1876980yppLJIIL, Long.valueOf(jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis()), 0L, 4608);
            Result.m1866constructorimpl(c1876970ypo);
            it.resumeWith(c1876970ypo);
        } else {
            ArrayList arrayList3 = new ArrayList();
            int i5 = 0;
            for (Object obj3 : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MediaModel mediaModel3 = (MediaModel) obj3;
                if (ExtensionKt.LIZIZ(cKGenericTemplateModel)) {
                    arrayList3.add(ExtensionKt.LJIIL(mediaModel3, null));
                } else {
                    arrayList3.add(ExtensionKt.LJIIL(mediaModel3, (PixelRequireMaterial) list2.get(i5)));
                }
                i5 = i6;
            }
            if (!ExtensionKt.LJI(cKGenericTemplateModel)) {
                c1876980yppLJIIL = pixelPlasticAlbumChosenImpl.LJIIL(cKGenericTemplateModel, arrayList3, arrayListLIZ);
            }
            C1876970ypo c1876970ypo2 = new C1876970ypo(false, 1, PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_FAIL, arrayList3, 100, "", 0, System.currentTimeMillis() - jCurrentTimeMillis, c1876980yppLJIIL, Long.valueOf(jCurrentTimeMillis), Long.valueOf(System.currentTimeMillis()), 0L, 4608);
            Result.m1866constructorimpl(c1876970ypo2);
            it.resumeWith(c1876970ypo2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0400000_37(InfiniMvDataRouter infiniMvDataRouter, InfiniMvDataRouter infiniMvDataRouter2, CKGenericTemplateModel cKGenericTemplateModel, List<? extends C1879630yu6> list, List<PixelRequireMaterial> list2) {
        super(1);
        this.$t = list2;
        this.l3 = infiniMvDataRouter;
        this.l0 = infiniMvDataRouter2;
        this.l2 = cKGenericTemplateModel;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0400000_37(TableRowSpan2 tableRowSpan2, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Canvas canvas, int i) {
        super(1);
        this.$t = i;
        this.l3 = tableRowSpan2;
        this.l2 = floatRef;
        this.l0 = floatRef2;
        this.l1 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0400000_37(PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl, PixelPlasticAlbumChosenImpl pixelPlasticAlbumChosenImpl2, CKGenericTemplateModel cKGenericTemplateModel, List<? extends MediaModel> list, List<PixelRequireMaterial> list2) {
        super(1);
        this.$t = list2;
        this.l3 = pixelPlasticAlbumChosenImpl;
        this.l0 = pixelPlasticAlbumChosenImpl2;
        this.l2 = cKGenericTemplateModel;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0400000_37(C1905320zZX c1905320zZX, C1905320zZX c1905320zZX2, Ref.ObjectRef<Scheduler> objectRef, Ref.BooleanRef booleanRef, ObservableEmitter<T> observableEmitter) {
        super(1);
        this.$t = observableEmitter;
        this.l0 = c1905320zZX;
        this.l3 = c1905320zZX2;
        this.l2 = objectRef;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS114S0400000_37(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Ref.ObjectRef objectRef3, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = objectRef;
        this.l3 = objectRef2;
        this.l0 = objectRef3;
        this.l2 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0400000_37(C1895020zIv c1895020zIv, C1895020zIv c1895020zIv2, Ref.ObjectRef<EPointF> objectRef, Ref.ObjectRef<EPointF> objectRef2, EPointF ePointF) {
        super(1);
        this.$t = ePointF;
        this.l3 = c1895020zIv;
        this.l2 = c1895020zIv2;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0400000_37(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, OneKeySchedulerImpl.OneKeyTemplateTaskImpl oneKeyTemplateTaskImpl, Ref.IntRef intRef, Ref.ObjectRef<String> objectRef3) {
        super(1);
        this.$t = objectRef3;
        this.l0 = objectRef;
        this.l3 = objectRef2;
        this.l1 = oneKeyTemplateTaskImpl;
        this.l2 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS114S0400000_37(Field field, Field field2, Object obj, Object obj2, Map<?, ?> map) {
        super(1);
        this.$t = map;
        this.l1 = field;
        this.l0 = field2;
        this.l2 = obj;
        this.l3 = obj2;
    }
}
