package com.ss.android.ugc.aweme.closefriends.moment.utils;

import X.C1401310mSc;
import X.C1402430mUQ;
import X.C21629519e6;
import X.C521000KOp;
import X.C521030KOs;
import android.app.Activity;
import android.app.Dialog;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes5.dex */
public final class MomentMemoryManager {
    public final String LIZ;
    public Dialog LIZIZ;
    public long LIZJ;
    public final Map<String, List<Integer>> LIZLLL;
    public final C521000KOp LJ;

    public final void LJFF() {
        C521000KOp c521000KOp = this.LJ;
        if (c521000KOp != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("moment_memory_fetch_models_consume", c521000KOp.LIZJ - c521000KOp.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("moment_memory_download_images_consume", c521000KOp.LJ - c521000KOp.LIZLLL);
            eventMapBuilderNewBuilder.appendParam("moment_memory_generate_cover_consume", c521000KOp.LJI - c521000KOp.LJFF);
            eventMapBuilderNewBuilder.appendParam("moment_memory_jump_edit_consume", c521000KOp.LJIIIIZZ - c521000KOp.LJII);
            eventMapBuilderNewBuilder.appendParam("moment_memory_total_consume", c521000KOp.LJIIIZ - c521000KOp.LIZ);
            eventMapBuilderNewBuilder.appendParam("state", c521000KOp.LJIIJ);
            eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, c521000KOp.LJIIJJI);
            eventMapBuilderNewBuilder.appendParam("shoot_way", c521000KOp.LJIIL);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("moment_memory_time_consume", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager", "com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager", "mobMomentMemoryStatus", "()V", "0");
        }
        C521000KOp c521000KOp2 = this.LJ;
        if (c521000KOp2 != null) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("state", c521000KOp2.LJIIJ);
            eventMapBuilderNewBuilder2.appendParam(PushMessageHelper.ERROR_MESSAGE, c521000KOp2.LJIIJJI);
            eventMapBuilderNewBuilder2.appendParam("shoot_way", c521000KOp2.LJIIL);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("moment_memory_task_status", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager", "com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager", "mobMomentMemoryStatus", "()V", "0");
        }
    }

    public MomentMemoryManager(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = creationId;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new C521000KOp();
    }

    public static boolean LIZIZ(C1402430mUQ c1402430mUQ) {
        if (c1402430mUQ.LJIILIIL()) {
            return true;
        }
        IMomentPublishModel iMomentPublishModel = c1402430mUQ.LIZJ;
        if ((iMomentPublishModel != null && iMomentPublishModel.isPublishRunning()) || (c1402430mUQ instanceof C1401310mSc) || LIZJ(c1402430mUQ.LIZ) == null) {
            return true;
        }
        return false;
    }

    public final void LJII(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS537S0200000_12(this, activity, 23));
    }

    public static int LIZLLL(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Iterator it2 = ((Iterable) ((Map.Entry) it.next()).getValue()).iterator();
            while (it2.hasNext()) {
                ((Number) it2.next()).intValue();
                i++;
            }
        }
        return i;
    }

    public static String LIZJ(Aweme aweme) {
        Video video;
        UrlModel originCover;
        List<String> urlList;
        Video video2;
        UrlModel cover;
        List<String> urlList2;
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        List<String> list2;
        if (C21629519e6.LJIL(aweme)) {
            if (aweme != null && (list = aweme.images) != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (list2 = imageUrlStruct.urlList) != null) {
                return (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
            }
            return null;
        }
        if (C21629519e6.LJIJ(aweme)) {
            if (aweme != null && (video2 = aweme.getVideo()) != null && (cover = video2.getCover()) != null && (urlList2 = cover.getUrlList()) != null) {
                return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
            }
            return null;
        }
        if (aweme != null && (video = aweme.getVideo()) != null && (originCover = video.getOriginCover()) != null && (urlList = originCover.getUrlList()) != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        return null;
    }

    public final Map<String, String> LIZ(List<? extends C1402430mUQ> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C1402430mUQ) obj).LJIIIZ()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!LIZIZ((C1402430mUQ) next)) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int i = 0;
            if (arrayList2.size() < 6) {
                arrayList3.addAll(arrayList2);
            } else {
                int size = arrayList2.size();
                if (6 <= size && size < 12) {
                    arrayList3.addAll(arrayList2.subList(0, 6));
                } else {
                    int size2 = arrayList2.size();
                    if (12 <= size2 && size2 < 18) {
                        arrayList3.addAll(arrayList2.subList(0, 12));
                    } else {
                        int size3 = arrayList2.size();
                        if (18 <= size3 && size3 < 28) {
                            arrayList3.addAll(arrayList2.subList(0, 18));
                        } else {
                            arrayList3.addAll(arrayList2.subList(0, 28));
                        }
                    }
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String strLIZJ = LIZJ(((C1402430mUQ) next2).LIZ);
                if (strLIZJ != null) {
                    if (linkedHashMap.containsKey(strLIZJ)) {
                        List<Integer> arrayList4 = (List) ((LinkedHashMap) this.LIZLLL).get(strLIZJ);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList<>();
                        }
                        if (!arrayList4.contains(Integer.valueOf(i))) {
                            arrayList4.add(Integer.valueOf(i));
                        }
                        this.LIZLLL.put(strLIZJ, arrayList4);
                    } else {
                        linkedHashMap.put(strLIZJ, "");
                    }
                }
                i = i2;
            }
            return linkedHashMap;
        }
        return new LinkedHashMap();
    }

    public final void LJI(final int i, final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Dialog dialog = this.LIZIZ;
        if (dialog != null) {
            MapModeKtxKt.runOnUiThread(dialog, 0L, new ALambdaS843S0100000_12(this, 62));
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager$showErrorToast$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().avUtilsService().showToast(activity, i, this.LIZJ, PageSessionHandleDelay.DEFAULT)) {
                    this.LIZJ = System.currentTimeMillis();
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final Unit LJ(final Activity activity, List list, final String str, final String str2) {
        Integer numBoxInt;
        String str3;
        if (activity == null) {
            return Unit.INSTANCE;
        }
        C521000KOp c521000KOp = this.LJ;
        if (c521000KOp != null) {
            c521000KOp.LIZ = System.currentTimeMillis();
        }
        C521000KOp c521000KOp2 = this.LJ;
        if (c521000KOp2 != null) {
            if (str2 == null) {
                str3 = str;
            } else {
                str3 = str2;
            }
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c521000KOp2.LJIIL = str3;
        }
        final Map<String, String> mapLIZ = LIZ(list);
        final int size = mapLIZ.size() + LIZLLL(this.LIZLLL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gotoImageEditPublish response size = ");
        if (list != null) {
            numBoxInt = Boxing.boxInt(list.size());
        } else {
            numBoxInt = null;
        }
        sb.append(numBoxInt);
        sb.append(", filter size = ");
        sb.append(mapLIZ.size());
        sb.append(" + ");
        sb.append(LIZLLL(this.LIZLLL));
        StringBuilderCache.release(sb);
        if (!NetworkUtils.isNetworkAvailable(activity) && mapLIZ.isEmpty()) {
            LJI(R.string.__res_0x7f112d30, activity);
            ToolsLogUtil.e(C521030KOs.LIZIZ, "closefriends.memories", "gotoImageEditPublish network error");
            C521000KOp c521000KOp3 = this.LJ;
            if (c521000KOp3 != null) {
                c521000KOp3.LJIIIZ = System.currentTimeMillis();
            }
            C521000KOp c521000KOp4 = this.LJ;
            if (c521000KOp4 != null) {
                c521000KOp4.LJIIJ = 0;
                c521000KOp4.LJIIJJI = "network available";
            }
            LJFF();
            return Unit.INSTANCE;
        }
        if (mapLIZ.isEmpty()) {
            LJI(R.string.__res_0x7f112d87, activity);
            ToolsLogUtil.e(C521030KOs.LIZIZ, "closefriends.memories", "gotoImageEditPublish filter empty list");
            C521000KOp c521000KOp5 = this.LJ;
            if (c521000KOp5 != null) {
                c521000KOp5.LJIIIZ = System.currentTimeMillis();
            }
            C521000KOp c521000KOp6 = this.LJ;
            if (c521000KOp6 != null) {
                c521000KOp6.LJIIJ = 0;
                c521000KOp6.LJIIJJI = "have no data";
            }
            LJFF();
            return Unit.INSTANCE;
        }
        Function1<AsyncAVService, Unit> function1 = new Function1<AsyncAVService, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager$gotoImageEditPublish$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AsyncAVService asyncAVService) {
                AsyncAVService it = asyncAVService;
                Intrinsics.checkNotNullParameter(it, "it");
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(this.this$0, activity, mapLIZ, size, str, str2, null), 3, null);
                return Unit.INSTANCE;
            }

            @DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager$gotoImageEditPublish$2$1", f = "MomentMemoryManager.kt", i = {0, 0, 1, 1}, l = {BuildConfig.VERSION_CODE, 212}, m = "invokeSuspend", n = {"$this$launch", "startTime", "canvasList", "modelPath"}, s = {"L$0", "J$0", "L$0", "L$1"})
            /* renamed from: com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager$gotoImageEditPublish$2$1, reason: invalid class name */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                public final /* synthetic */ Activity $activity;
                public final /* synthetic */ String $clickFrom;
                public final /* synthetic */ Map<String, String> $momentMap;
                public final /* synthetic */ String $shootWay;
                public final /* synthetic */ int $size;
                public long J$0;
                public /* synthetic */ Object L$0;
                public Object L$1;
                public int label;
                public final /* synthetic */ MomentMemoryManager this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(MomentMemoryManager momentMemoryManager, Activity activity, Map<String, String> map, int i, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = momentMemoryManager;
                    this.$activity = activity;
                    this.$momentMap = map;
                    this.$size = i;
                    this.$clickFrom = str;
                    this.$shootWay = str2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$activity, this.$momentMap, this.$size, this.$clickFrom, this.$shootWay, continuation);
                    anonymousClass1.L$0 = obj;
                    return anonymousClass1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:65:0x0201  */
                /* JADX WARN: Removed duplicated region for block: B:68:0x021c  */
                /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
                /* JADX WARN: Type inference failed for: r0v62, types: [T, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r14v4, types: [java.util.List] */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r22) {
                    /*
                        Method dump skipped, instructions count: 700
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager$gotoImageEditPublish$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }
        };
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(activity, (Activity) function1, (Function1<? super AsyncAVService, Unit>) 54));
        return Unit.INSTANCE;
    }
}
