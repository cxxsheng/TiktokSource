package com.ss.android.ugc.aweme.im.sdk.group.recommend;

import X.C1750490vXo;
import X.C1754050vdY;
import X.C1831510xeU;
import X.C1844970y0C;
import X.C1845650y1I;
import X.C1859830yOA;
import X.C407270FrG;
import X.C515820K4r;
import X.InterfaceC503740JiT;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.bd.im.model.group.join.NormalGroupRecommendUpdateResponse;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFetchNormalRecommendApiSetting;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.experiment.SessionForceInsertPrioritySetting;
import com.ss.android.ugc.aweme.im.service.service.IImMiscService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS143S1000000_36;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.ALambdaS87S1000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class NormalGroupRecommendManager {
    public static final NormalGroupRecommendManager LIZ = new NormalGroupRecommendManager();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(545));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(546));
    public static boolean LIZLLL;

    public static MutableLiveData LIZIZ() {
        return (MutableLiveData) LIZIZ.getValue();
    }

    public static void LIZJ() {
        if (!LIZLLL && LJI()) {
            LIZLLL = true;
            ToolsExtKt.runInUIThread(AFLambdaS334S0000000_36.get$arr$(544));
        }
    }

    public static boolean LJI() {
        if (!PlatformAbility.LIZIZ.getSecurityCompliance().isPersonalRecommendOn() || EnterpriseModeManager.LIZJ()) {
            return false;
        }
        C515820K4r c515820K4r = C515820K4r.LIZ;
        Pair<String, ? extends Set<String>> pair = C515820K4r.LIZIZ;
        if ((pair != null && SessionForceInsertPrioritySetting.LIZ("RecommendGroup") > SessionForceInsertPrioritySetting.LIZ(pair.getFirst())) || ((Number) IMFetchNormalRecommendApiSetting.LIZ.getValue()).intValue() <= 0) {
            return false;
        }
        return true;
    }

    public static void LIZ(String str) {
        if (str == null) {
            return;
        }
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("NormalGroupRecommendManager_deleteRecommendSession", true);
        C1859830yOA.LJIIIIZZ().getClass();
        C1859830yOA.LJFF(str, traceLog);
        ((Set) LIZJ.getValue()).remove(str);
    }

    public static void LIZLLL(GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommendStruct) {
        IImMiscService miscService;
        InterfaceC503740JiT forceInsertSessionManager;
        Intrinsics.checkNotNullParameter(recommendStruct, "recommendStruct");
        String uniqueIdentifier = recommendStruct.getUniqueIdentifier();
        if (uniqueIdentifier == null) {
            return;
        }
        C1844970y0C c1844970y0C = new C1844970y0C(recommendStruct);
        IIMInternalService iIMInternalService = IMInternalProxy.get();
        if (iIMInternalService != null && (miscService = iIMInternalService.getMiscService()) != null && (forceInsertSessionManager = miscService.getForceInsertSessionManager()) != null) {
            forceInsertSessionManager.LIZ(c1844970y0C, "RecommendGroup", new ALambdaS143S1000000_36(uniqueIdentifier, 0));
        }
    }

    public static void LJ(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            IMLog.i("id is empty");
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.RECOMMEND_GROUP_CELL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markComplete with id: ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (z) {
            LJIIIIZZ(3, str);
        }
        LJII(3, str);
    }

    public static void LJFF(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            IMLog.i("id is empty");
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.RECOMMEND_GROUP_CELL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markDelete with id: ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (z) {
            LJIIIIZZ(2, str);
        }
        LJII(2, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJII(int i, String str) {
        List<GetGroupNormalRecommendResponse.RecommendNormalGroupStruct> listLJJLIIIJLJLI;
        if (TextUtils.isEmpty(str)) {
            IMLog.i("id is empty");
            return;
        }
        GetGroupNormalRecommendResponse getGroupNormalRecommendResponse = (GetGroupNormalRecommendResponse) LIZIZ().getValue();
        if (i == 2 || i == 3) {
            LIZ(str);
        }
        if (getGroupNormalRecommendResponse != null && (listLJJLIIIJLJLI = getGroupNormalRecommendResponse.LJJLIIIJLJLI()) != null) {
            ArrayList arrayList = new ArrayList();
            for (GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommendNormalGroupStruct : listLJJLIIIJLJLI) {
                if (Intrinsics.areEqual(recommendNormalGroupStruct.getUniqueIdentifier(), str)) {
                    if (i != 1) {
                        if (i == 2 || i == 3) {
                            LIZ.getClass();
                            LIZ(str);
                        }
                    } else {
                        recommendNormalGroupStruct.setUnReadCount(0);
                        LIZ.getClass();
                        LIZLLL(recommendNormalGroupStruct);
                    }
                }
                arrayList.add(recommendNormalGroupStruct);
            }
            getGroupNormalRecommendResponse.b = false;
            getGroupNormalRecommendResponse.LJJLIIIJLLLLLLLZ(arrayList);
            LIZIZ().setValue(getGroupNormalRecommendResponse);
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return;
                }
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ, "get(...)");
                c1754050vdYLJ.LIZ.storeString("IM_NORMAL_GROUP_RECOMMEND_KEY", "");
                return;
            }
            C1754050vdY c1754050vdYLJ2 = C1754050vdY.LJ();
            Intrinsics.checkNotNullExpressionValue(c1754050vdYLJ2, "get(...)");
            C1845650y1I.LIZ(c1754050vdYLJ2, new ALambdaS87S1000000_36(str, 0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIIIZZ(int i, String str) {
        List<GetGroupNormalRecommendResponse.RecommendNormalGroupStruct> listLJJLIIIJLJLI;
        Object next;
        if (TextUtils.isEmpty(str)) {
            IMLog.i("id is empty");
            return;
        }
        GetGroupNormalRecommendResponse getGroupNormalRecommendResponse = (GetGroupNormalRecommendResponse) LIZIZ().getValue();
        final Function1 function1 = null;
        if (getGroupNormalRecommendResponse != null && (listLJJLIIIJLJLI = getGroupNormalRecommendResponse.LJJLIIIJLJLI()) != null) {
            Iterator<T> it = listLJJLIIIJLJLI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (TextUtils.equals(((GetGroupNormalRecommendResponse.RecommendNormalGroupStruct) next).getUniqueIdentifier(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommendNormalGroupStruct = (GetGroupNormalRecommendResponse.RecommendNormalGroupStruct) next;
            if (recommendNormalGroupStruct != null) {
                C407270FrG c407270FrG = new C407270FrG(recommendNormalGroupStruct.getGroupId(), Integer.valueOf(i), recommendNormalGroupStruct.getRecommendId(), recommendNormalGroupStruct.getRecommendType());
                IMModuleTag iMModuleTag = IMModuleTag.RECOMMEND_GROUP_CELL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call updateRemote with body ");
                sb.append(c407270FrG);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Observable<NormalGroupRecommendUpdateResponse> observableUpdateGroupNormalRecommend = C1750490vXo.LIZ.updateGroupNormalRecommend(c407270FrG);
                Intrinsics.checkNotNullExpressionValue(observableUpdateGroupNormalRecommend, "updateGroupNormalRecommend(...)");
                final ALambdaS161S1100000_36 aLambdaS161S1100000_36 = new ALambdaS161S1100000_36(c407270FrG, str, 14);
                Intrinsics.checkNotNullExpressionValue(C1831510xeU.LIZJ(observableUpdateGroupNormalRecommend, new ApiObserver<Object>() { // from class: X.0UPc
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final void LIZIZ(ApiObserver.ErrorType errorType) {
                        Function1<ApiObserver.ErrorType, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(errorType);
                        }
                    }

                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final void LIZJ(Object obj) {
                        aLambdaS161S1100000_36.invoke(obj);
                    }

                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onError(e);
                        Function1<Throwable, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(e);
                        }
                    }
                }, null), "subscribe(...)");
                return;
            }
        }
        IMLog.i("not find");
    }
}
