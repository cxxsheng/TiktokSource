package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C13IL;
import X.C1499300p0f;
import X.C1903680zWt;
import X.C407930FsK;
import X.C982180bYb;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.poi.bean.PreloadConfig;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.json.JSONArray;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.BatchPreloadPoiDetailMethod$handle$1$2$onResult$1", f = "BatchPreloadPoiDetailMethod.kt", i = {0, 0, 0}, l = {173}, m = "invokeSuspend", n = {"pitayaResult", "poiIdListArray", "listType"}, s = {"L$5", "L$6", "L$7"})
/* loaded from: classes36.dex */
public final class BatchPreloadPoiDetailMethod$handle$1$2$onResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $businessName;
    public final /* synthetic */ Activity $it;
    public final /* synthetic */ String $method;
    public final /* synthetic */ PTYTaskData $outputDataPTY;
    public final /* synthetic */ PitayaBatchViewModel $pitayaVM;
    public final /* synthetic */ String $scene;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BatchPreloadPoiDetailMethod$handle$1$2$onResult$1(PTYTaskData pTYTaskData, PitayaBatchViewModel pitayaBatchViewModel, Activity activity, String str, String str2, String str3, Continuation<? super BatchPreloadPoiDetailMethod$handle$1$2$onResult$1> continuation) {
        super(2, continuation);
        this.$outputDataPTY = pTYTaskData;
        this.$pitayaVM = pitayaBatchViewModel;
        this.$it = activity;
        this.$scene = str;
        this.$method = str2;
        this.$businessName = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BatchPreloadPoiDetailMethod$handle$1$2$onResult$1(this.$outputDataPTY, this.$pitayaVM, this.$it, this.$scene, this.$method, this.$businessName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        JSONObject params;
        PitayaBatchViewModel pitayaBatchViewModel;
        Activity activity;
        String str;
        String str2;
        Object obj2;
        JSONArray jSONArrayOptJSONArray;
        String string;
        Type type;
        String string2;
        boolean z;
        long jLIZLLL;
        String str3;
        boolean z2;
        Object next;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                type = (Type) this.L$7;
                jSONArrayOptJSONArray = (JSONArray) this.L$6;
                params = (JSONObject) this.L$5;
                obj2 = this.L$4;
                str2 = (String) this.L$3;
                str = (String) this.L$2;
                activity = (Activity) this.L$1;
                pitayaBatchViewModel = (PitayaBatchViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            PTYTaskData pTYTaskData = this.$outputDataPTY;
            if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                pitayaBatchViewModel = this.$pitayaVM;
                activity = this.$it;
                str = this.$scene;
                str2 = this.$method;
                obj2 = this.$businessName;
                if (params.optBoolean("need_preload")) {
                    long jOptLong = params.optLong("delay_time");
                    jSONArrayOptJSONArray = params.optJSONArray("poi_id_list");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pitaya返回结果idlist:");
                    if (jSONArrayOptJSONArray != null) {
                        string = jSONArrayOptJSONArray.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                    StringBuilderCache.release(sb);
                    type = new TypeToken<List<? extends String>>() { // from class: X.01oO
                    }.getType();
                    if (jOptLong > 0) {
                        this.L$0 = pitayaBatchViewModel;
                        this.L$1 = activity;
                        this.L$2 = str;
                        this.L$3 = str2;
                        this.L$4 = obj2;
                        this.L$5 = params;
                        this.L$6 = jSONArrayOptJSONArray;
                        this.L$7 = type;
                        this.label = 1;
                        if (DelayKt.delay(jOptLong, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (jSONArrayOptJSONArray == null) {
            string2 = null;
        } else {
            try {
                string2 = jSONArrayOptJSONArray.toString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.BatchPreloadPoiDetailMethod$handle$1$2$onResult$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Object objFromJson = GsonUtil.fromJson(string2, type);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        List list = (List) objFromJson;
        Set<C13IL> set = pitayaBatchViewModel.b;
        Intrinsics.checkNotNullExpressionValue(set, "<get-storePreloadInfos>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : set) {
            C13IL c13il = (C13IL) obj3;
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(c13il.LIZ, (String) next)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                str3 = (String) next;
            } else {
                str3 = null;
            }
            if (str3 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                arrayList.add(obj3);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C13IL c13il2 = (C13IL) it2.next();
            synchronized (c13il2) {
                z = c13il2.LJ;
            }
            if (z) {
                int i2 = C1903680zWt.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("poiId[");
                sb2.append(c13il2.LIZ);
                sb2.append("]已经预加载过了");
                C1903680zWt.LIZLLL(StringBuilderCache.release(sb2));
            } else {
                c13il2.LIZ();
                List<String> list2 = pitayaBatchViewModel.c;
                int i3 = C1903680zWt.LIZ;
                C982180bYb c982180bYb = new C982180bYb();
                c982180bYb.LIZJ(C1499300p0f.LIZ());
                C407930FsK c407930FsK = C1499300p0f.LIZ;
                if (c407930FsK != null) {
                    jLIZLLL = c407930FsK.LIZLLL();
                } else {
                    jLIZLLL = 0;
                }
                c982180bYb.LIZLLL = jLIZLLL;
                c982180bYb.LIZIZ(str, str2);
                PreloadConfig preloadConfigLIZ = c982180bYb.LIZ();
                String str4 = c13il2.LIZIZ;
                try {
                    params.put("source", "pitaya");
                    Result.m1866constructorimpl(params.put("business", obj2));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.br.xb.BatchPreloadPoiDetailMethod$handle$1$2$onResult$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                list2.add(C1903680zWt.LIZIZ(activity, preloadConfigLIZ, str4, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, false, null, null));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return Unit.INSTANCE;
    }
}
