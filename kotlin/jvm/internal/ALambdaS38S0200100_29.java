package kotlin.jvm.internal;

import X.C1370250leW;
import X.C1370260leX;
import X.C1375890lnc;
import X.C1376420loT;
import X.C2274291DtI;
import X.InterfaceC768840Tz5;
import android.text.TextUtils;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.effect.download.MobEventFetchEffectListener;
import com.ss.android.ugc.aweme.effectplatform.MobEventFavoriteStickerListener;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchCategoryListener;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchEffectListListener;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchEffectProgressListener;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchPanelInfoListener;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.MemoriesThemeVideoServerInfo;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmResult;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.aienhance.logic.AIEnhanceDataManager;
import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootComponent;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS38S0200100_29 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0200100_29(NewCoverTextRootComponent newCoverTextRootComponent, Effect effect, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = newCoverTextRootComponent;
        this.l0 = effect;
        this.j2 = j;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S0200100_29 aLambdaS38S0200100_29, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", C1370250leW.LIZ(((MobEventFetchEffectListener) aLambdaS38S0200100_29.l1).LIZ));
        creativeMobEvent.appendParam("duration", aLambdaS38S0200100_29.j2);
        creativeMobEvent.appendParam("status", 0);
        Effect effect = (Effect) aLambdaS38S0200100_29.l0;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("resource_id", effectId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS38S0200100_29 aLambdaS38S0200100_29, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((NewCoverTextRootComponent) aLambdaS38S0200100_29.l1).O0(-1, aLambdaS38S0200100_29.j2, ((Effect) aLambdaS38S0200100_29.l0).getEffect_id(), msg);
        CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF((NewCoverTextRootComponent) aLambdaS38S0200100_29.l1), "AI生成贴纸加载失败");
        ((NewCoverTextRootComponent) aLambdaS38S0200100_29.l1).s0((Effect) aLambdaS38S0200100_29.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS38S0200100_29 aLambdaS38S0200100_29, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((NewCoverTextRootComponent) aLambdaS38S0200100_29.l1).O0(-1, aLambdaS38S0200100_29.j2, ((Effect) aLambdaS38S0200100_29.l0).getEffect_id(), msg);
        ((NewCoverTextRootComponent) aLambdaS38S0200100_29.l1).s0((Effect) aLambdaS38S0200100_29.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S0200100_29 aLambdaS38S0200100_29, Object obj) {
        int errorCode;
        String msg;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str2 = ((MobEventFavoriteStickerListener) aLambdaS38S0200100_29.l1).LIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("api_type", C1370260leX.LIZ(str2));
        creativeMobEvent.appendParam("duration", aLambdaS38S0200100_29.j2);
        creativeMobEvent.appendParam("status", 1);
        List<String> list = ((MobEventFavoriteStickerListener) aLambdaS38S0200100_29.l1).LIZJ;
        if (list != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            str3 = str;
        }
        creativeMobEvent.appendParam("prop_Id", str3);
        creativeMobEvent.appendParam("is_favorite", ((MobEventFavoriteStickerListener) aLambdaS38S0200100_29.l1).LIZLLL ? 1 : 0);
        ExceptionResult exceptionResult = (ExceptionResult) aLambdaS38S0200100_29.l0;
        if (exceptionResult != null) {
            errorCode = exceptionResult.getErrorCode();
        } else {
            errorCode = 10080824;
        }
        creativeMobEvent.appendParam("error_code", errorCode);
        ExceptionResult exceptionResult2 = (ExceptionResult) aLambdaS38S0200100_29.l0;
        if (exceptionResult2 == null || (msg = exceptionResult2.getMsg()) == null) {
            msg = "default error msg";
        }
        creativeMobEvent.appendParam("error_msg", msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS38S0200100_29 aLambdaS38S0200100_29, Object obj) {
        int errorCode;
        String msg;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("api_type", C1370260leX.LIZ(((MobEventFetchEffectListListener) aLambdaS38S0200100_29.l1).LIZ));
        creativeMobEvent.appendParam("duration", aLambdaS38S0200100_29.j2);
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
        ExceptionResult exceptionResult = (ExceptionResult) aLambdaS38S0200100_29.l0;
        if (exceptionResult != null) {
            errorCode = exceptionResult.getErrorCode();
        } else {
            errorCode = 10080824;
        }
        creativeMobEvent.appendParam("error_code", errorCode);
        ExceptionResult exceptionResult2 = (ExceptionResult) aLambdaS38S0200100_29.l0;
        if (exceptionResult2 == null || (msg = exceptionResult2.getMsg()) == null) {
            msg = "default error msg";
        }
        creativeMobEvent.appendParam("error_msg", msg);
        creativeMobEvent.appendParam("hit_cache", Boolean.valueOf(((MobEventFetchEffectListListener) aLambdaS38S0200100_29.l1).LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS38S0200100_29 aLambdaS38S0200100_29, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", C1370250leW.LIZ(((MobEventFetchEffectProgressListener) aLambdaS38S0200100_29.l1).LIZ));
        creativeMobEvent.appendParam("duration", aLambdaS38S0200100_29.j2);
        creativeMobEvent.appendParam("status", 0);
        Effect effect = (Effect) aLambdaS38S0200100_29.l0;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("resource_id", effectId);
        creativeMobEvent.appendParam("is_auto_download", Boolean.valueOf(((MobEventFetchEffectProgressListener) aLambdaS38S0200100_29.l1).LIZJ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S0200100_29 aLambdaS38S0200100_29, Object obj) {
        int errorCode;
        String msg;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("api_type", C1370260leX.LIZ(((MobEventFetchCategoryListener) aLambdaS38S0200100_29.l1).LIZ));
        creativeMobEvent.appendParam("duration", aLambdaS38S0200100_29.j2);
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
        ExceptionResult exceptionResult = (ExceptionResult) aLambdaS38S0200100_29.l0;
        if (exceptionResult != null) {
            errorCode = exceptionResult.getErrorCode();
        } else {
            errorCode = 10080824;
        }
        creativeMobEvent.appendParam("error_code", errorCode);
        ExceptionResult exceptionResult2 = (ExceptionResult) aLambdaS38S0200100_29.l0;
        if (exceptionResult2 == null || (msg = exceptionResult2.getMsg()) == null) {
            msg = "default error msg";
        }
        creativeMobEvent.appendParam("error_msg", msg);
        creativeMobEvent.appendParam("page_fetch", Boolean.valueOf(((MobEventFetchCategoryListener) aLambdaS38S0200100_29.l1).LJII));
        creativeMobEvent.appendParam("category_key", ((MobEventFetchCategoryListener) aLambdaS38S0200100_29.l1).LIZIZ);
        creativeMobEvent.appendParam("already_load_cursor", ((MobEventFetchCategoryListener) aLambdaS38S0200100_29.l1).LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS38S0200100_29 aLambdaS38S0200100_29, Object obj) {
        String strLIZ;
        int errorCode;
        String msg;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MobEventFetchPanelInfoListener mobEventFetchPanelInfoListener = (MobEventFetchPanelInfoListener) aLambdaS38S0200100_29.l1;
        if (TextUtils.equals(mobEventFetchPanelInfoListener.LIZ, "default")) {
            strLIZ = "effect_panel_info";
        } else {
            strLIZ = C1370260leX.LIZ(mobEventFetchPanelInfoListener.LIZ);
        }
        creativeMobEvent.appendParam("api_type", strLIZ);
        creativeMobEvent.appendParam("duration", aLambdaS38S0200100_29.j2);
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
        ExceptionResult exceptionResult = (ExceptionResult) aLambdaS38S0200100_29.l0;
        if (exceptionResult != null) {
            errorCode = exceptionResult.getErrorCode();
        } else {
            errorCode = 10080824;
        }
        creativeMobEvent.appendParam("error_code", errorCode);
        ExceptionResult exceptionResult2 = (ExceptionResult) aLambdaS38S0200100_29.l0;
        if (exceptionResult2 == null || (msg = exceptionResult2.getMsg()) == null) {
            msg = "default error msg";
        }
        creativeMobEvent.appendParam("error_msg", msg);
        creativeMobEvent.appendParam("hit_cache", Boolean.valueOf(((MobEventFetchPanelInfoListener) aLambdaS38S0200100_29.l1).LIZJ));
        creativeMobEvent.appendParam("with_category_effects", Boolean.valueOf(((MobEventFetchPanelInfoListener) aLambdaS38S0200100_29.l1).LIZLLL));
        creativeMobEvent.appendParam("request_merge", Boolean.valueOf(((MobEventFetchPanelInfoListener) aLambdaS38S0200100_29.l1).LJ));
        creativeMobEvent.appendParam("paging_request", Boolean.valueOf(((MobEventFetchPanelInfoListener) aLambdaS38S0200100_29.l1).LJFF));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS38S0200100_29 aLambdaS38S0200100_29, Object obj) {
        int i;
        String title;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("duration", aLambdaS38S0200100_29.j2);
        creativeMobEvent.appendParam("pic_cnt", ((List) aLambdaS38S0200100_29.l0).size());
        creativeMobEvent.appendParam("is_success", !((List) aLambdaS38S0200100_29.l0).isEmpty() ? 1 : 0);
        List list = (List) aLambdaS38S0200100_29.l0;
        int i2 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (((Asset) it.next()).getMedia_type_() == AssetMediaType.kAssetTypeImage && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        creativeMobEvent.appendParam("img_count", i);
        List list2 = (List) aLambdaS38S0200100_29.l0;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            i2 = 0;
            while (it2.hasNext()) {
                if (((Asset) it2.next()).getMedia_type_() == AssetMediaType.kAssetTypeVideo && (i2 = i2 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        creativeMobEvent.appendParam("video_cnt", i2);
        MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo = (MemoriesThemeVideoServerInfo) aLambdaS38S0200100_29.l1;
        String id = null;
        if (memoriesThemeVideoServerInfo != null) {
            title = memoriesThemeVideoServerInfo.getTitle();
        } else {
            title = null;
        }
        creativeMobEvent.appendParam("theme", title);
        MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo2 = (MemoriesThemeVideoServerInfo) aLambdaS38S0200100_29.l1;
        if (memoriesThemeVideoServerInfo2 != null) {
            id = memoriesThemeVideoServerInfo2.getId();
        }
        creativeMobEvent.appendParam("past_memory_topic_id", id);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS38S0200100_29 aLambdaS38S0200100_29, Object obj) {
        AigcEnhanceAlgorithmResult aigcEnhanceAlgorithmResult = (AigcEnhanceAlgorithmResult) obj;
        List<String> list = ((C1376420loT) aLambdaS38S0200100_29.l0).LIZIZ;
        AIEnhanceDataManager aIEnhanceDataManager = (AIEnhanceDataManager) aLambdaS38S0200100_29.l1;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((HashMap) aIEnhanceDataManager.LIZJ.getValue()).remove(it.next());
        }
        C1375890lnc.LIZIZ(((C1376420loT) aLambdaS38S0200100_29.l0).LIZJ);
        List<AigcEnhanceAlgorithmModel> models = aigcEnhanceAlgorithmResult.getModels();
        AIEnhanceDataManager aIEnhanceDataManager2 = (AIEnhanceDataManager) aLambdaS38S0200100_29.l1;
        for (AigcEnhanceAlgorithmModel aigcEnhanceAlgorithmModel : models) {
            if (aigcEnhanceAlgorithmModel.getFilePath().length() > 0) {
                ((Map) aIEnhanceDataManager2.LIZIZ.getValue()).put(aigcEnhanceAlgorithmModel.getFilePath(), aigcEnhanceAlgorithmModel);
            }
            String filePath = aigcEnhanceAlgorithmModel.getFilePath();
            ArrayList<InterfaceC768840Tz5<AigcEnhanceAlgorithmModel>> arrayList = aIEnhanceDataManager2.LJI().get(filePath);
            if (arrayList != null) {
                Iterator<InterfaceC768840Tz5<AigcEnhanceAlgorithmModel>> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    it2.next().onSuccess(aigcEnhanceAlgorithmModel, filePath);
                }
            }
            aIEnhanceDataManager2.LJI().remove(filePath);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[extractFeature] filePath: ");
            sb.append(aigcEnhanceAlgorithmModel.getFilePath());
            AIEnhancePerfHelper.LIZ(StringBuilderCache.release(sb), null);
        }
        String creationId = ((C1376420loT) aLambdaS38S0200100_29.l0).LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS38S0200100_29.j2;
        HashMap<String, Object> extra = ((C1376420loT) aLambdaS38S0200100_29.l0).LIZJ;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        AIEnhancePerfHelper.LIZIZ(creationId, jCurrentTimeMillis, "success", "ai_enhance_preload", extra);
        AIEnhancePerfHelper.LIZ("[extractFeature]", ((C1376420loT) aLambdaS38S0200100_29.l0).LIZJ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0200100_29(C1376420loT c1376420loT, long j, AIEnhanceDataManager aIEnhanceDataManager, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1376420loT;
        this.j2 = j;
        this.l1 = aIEnhanceDataManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0200100_29(MobEventFetchEffectListListener mobEventFetchEffectListListener, long j, ExceptionResult exceptionResult, int i) {
        super(1);
        this.$t = i;
        this.l1 = mobEventFetchEffectListListener;
        this.j2 = j;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0200100_29(MobEventFetchEffectProgressListener mobEventFetchEffectProgressListener, long j, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.l1 = mobEventFetchEffectProgressListener;
        this.j2 = j;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0200100_29(MobEventFetchCategoryListener mobEventFetchCategoryListener, long j, ExceptionResult exceptionResult, int i) {
        super(1);
        this.$t = i;
        this.l1 = mobEventFetchCategoryListener;
        this.j2 = j;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0200100_29(MobEventFavoriteStickerListener mobEventFavoriteStickerListener, long j, ExceptionResult exceptionResult, int i) {
        super(1);
        this.$t = i;
        this.l1 = mobEventFavoriteStickerListener;
        this.j2 = j;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0200100_29(MobEventFetchEffectListener mobEventFetchEffectListener, long j, Effect effect, int i) {
        super(1);
        this.$t = i;
        this.l1 = mobEventFetchEffectListener;
        this.j2 = j;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S0200100_29(MobEventFetchPanelInfoListener mobEventFetchPanelInfoListener, long j, ExceptionResult exceptionResult, int i) {
        super(1);
        this.$t = i;
        this.l1 = mobEventFetchPanelInfoListener;
        this.j2 = j;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS38S0200100_29) (LINE:67698691) kotlin.jvm.internal.ALambdaS38S0200100_29.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS38S0200100_29) (LINE:67698693) kotlin.jvm.internal.ALambdaS38S0200100_29.l0 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS38S0200100_29, kotlin.jvm.internal.Lambda] */
    public ALambdaS38S0200100_29(long j, long j2, List<? extends Asset> list, MemoriesThemeVideoServerInfo memoriesThemeVideoServerInfo) {
        long j3;
        Object obj;
        lambda.$t = memoriesThemeVideoServerInfo;
        lambda.j2 = j3;
        lambda.l0 = obj;
        lambda.l1 = list;
        ?? lambda = new Lambda(1);
    }
}
