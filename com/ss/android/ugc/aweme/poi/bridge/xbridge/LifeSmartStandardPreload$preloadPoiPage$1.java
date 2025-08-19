package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C1002310c54;
import X.C13IO;
import X.C1903680zWt;
import X.C982180bYb;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload$preloadPoiPage$1", f = "LifeSmartStandardPreload.kt", i = {0, 0, 0}, l = {255}, m = "invokeSuspend", n = {"pitayaResult", "poiIdListArray", "listType"}, s = {"L$3", "L$4", "L$5"})
/* loaded from: classes36.dex */
public final class LifeSmartStandardPreload$preloadPoiPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $businessName;
    public final /* synthetic */ PTYTaskData $outputDataPTY;
    public final /* synthetic */ PitayaLifeSmartPreloadViewModel $pitayaVM;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ LifeSmartStandardPreload this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeSmartStandardPreload$preloadPoiPage$1(PTYTaskData pTYTaskData, PitayaLifeSmartPreloadViewModel pitayaLifeSmartPreloadViewModel, LifeSmartStandardPreload lifeSmartStandardPreload, String str, Continuation<? super LifeSmartStandardPreload$preloadPoiPage$1> continuation) {
        super(2, continuation);
        this.$outputDataPTY = pTYTaskData;
        this.$pitayaVM = pitayaLifeSmartPreloadViewModel;
        this.this$0 = lifeSmartStandardPreload;
        this.$businessName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeSmartStandardPreload$preloadPoiPage$1(this.$outputDataPTY, this.$pitayaVM, this.this$0, this.$businessName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        JSONObject params;
        PitayaLifeSmartPreloadViewModel pitayaLifeSmartPreloadViewModel;
        LifeSmartStandardPreload lifeSmartStandardPreload;
        Object obj2;
        JSONArray jSONArrayOptJSONArray;
        String string;
        Type type;
        String string2;
        boolean z;
        boolean z2;
        PreloadConfig.Switch r0;
        String str;
        Object next;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str2 = null;
        if (i != 0) {
            if (i == 1) {
                type = (Type) this.L$5;
                jSONArrayOptJSONArray = (JSONArray) this.L$4;
                params = (JSONObject) this.L$3;
                obj2 = this.L$2;
                lifeSmartStandardPreload = (LifeSmartStandardPreload) this.L$1;
                pitayaLifeSmartPreloadViewModel = (PitayaLifeSmartPreloadViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            PTYTaskData pTYTaskData = this.$outputDataPTY;
            if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                pitayaLifeSmartPreloadViewModel = this.$pitayaVM;
                lifeSmartStandardPreload = this.this$0;
                obj2 = this.$businessName;
                if (params.optBoolean("need_preload")) {
                    long jOptLong = params.optLong("delay_time");
                    jSONArrayOptJSONArray = params.optJSONArray("target_id_list");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pitaya返回结果idlist:");
                    if (jSONArrayOptJSONArray != null) {
                        string = jSONArrayOptJSONArray.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                    StringBuilderCache.release(sb);
                    type = new TypeToken<List<? extends String>>() { // from class: X.01oQ
                    }.getType();
                    if (jOptLong > 0) {
                        this.L$0 = pitayaLifeSmartPreloadViewModel;
                        this.L$1 = lifeSmartStandardPreload;
                        this.L$2 = obj2;
                        this.L$3 = params;
                        this.L$4 = jSONArrayOptJSONArray;
                        this.L$5 = type;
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.LifeSmartStandardPreload$preloadPoiPage$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Object objFromJson = GsonUtil.fromJson(string2, type);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        List list = (List) objFromJson;
        Set<C13IO> set = pitayaLifeSmartPreloadViewModel.c;
        Intrinsics.checkNotNullExpressionValue(set, "<get-storePoiDetailPreloadInfos>(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = set.iterator();
        while (true) {
            boolean z3 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            C13IO c13io = (C13IO) next2;
            if (list != null) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(c13io.LIZ, (String) next)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                str = (String) next;
            } else {
                str = null;
            }
            if (str == null) {
                LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode = LifePitayaPitayaErrorCode.PITAYA_CALLBACK_NOT_MATCH;
                String code = lifePitayaPitayaErrorCode.getCode();
                String message = lifePitayaPitayaErrorCode.getMessage();
                int i2 = LifeSmartStandardPreload.f11672t;
                lifeSmartStandardPreload.getClass();
                C1002310c54.LIZJ("life_smart_preload_action", lifeSmartStandardPreload.LIZ(code, message, null));
            }
            if (str != null) {
                z3 = true;
            }
            if (z3) {
                arrayList.add(next2);
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            C13IO c13io2 = (C13IO) it3.next();
            synchronized (c13io2) {
                z = c13io2.LIZLLL;
            }
            if (z) {
                LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode2 = LifePitayaPitayaErrorCode.TARGET_HAS_PRELOAD;
                String code2 = lifePitayaPitayaErrorCode2.getCode();
                String message2 = lifePitayaPitayaErrorCode2.getMessage();
                int i3 = LifeSmartStandardPreload.f11672t;
                lifeSmartStandardPreload.getClass();
                C1002310c54.LIZJ("life_smart_preload_action", lifeSmartStandardPreload.LIZ(code2, message2, str2));
                int i4 = C1903680zWt.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("poiId[");
                sb2.append(c13io2.LIZ);
                sb2.append("]已经预加载过了");
                C1903680zWt.LIZLLL(StringBuilderCache.release(sb2));
            } else {
                c13io2.LIZ();
                List<String> list2 = pitayaLifeSmartPreloadViewModel.d;
                int i5 = C1903680zWt.LIZ;
                FragmentActivity fragmentActivity = lifeSmartStandardPreload.i;
                C982180bYb c982180bYb = new C982180bYb();
                PreloadConfig.Switch[] switchArrValues = PreloadConfig.Switch.values();
                int i6 = lifeSmartStandardPreload.g;
                if (i6 >= 0 && i6 < switchArrValues.length) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    r0 = switchArrValues[i6];
                } else {
                    r0 = PreloadConfig.Switch.ONLY_PRE_REQUEST;
                }
                c982180bYb.LIZJ(r0);
                c982180bYb.LIZLLL = lifeSmartStandardPreload.f;
                c982180bYb.LIZIZ(lifeSmartStandardPreload.d, lifeSmartStandardPreload.e);
                PreloadConfig preloadConfigLIZ = c982180bYb.LIZ();
                String str3 = c13io2.LIZIZ;
                try {
                    params.put("source", "pitaya");
                    Result.m1866constructorimpl(params.put("business", obj2));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.br.xb.LifeSmartStandardPreload$preloadPoiPage$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                boolean zEquals = TextUtils.equals((CharSequence) ((LinkedHashMap) lifeSmartStandardPreload.LIZIZ(c13io2.LIZIZ)).get("modal_view_style"), ProfileManager.VERSION);
                Map<String, ? extends Object> map = lifeSmartStandardPreload.l;
                String str4 = (String) ((LinkedHashMap) lifeSmartStandardPreload.LIZIZ(c13io2.LIZIZ)).get("biz_code");
                if (str4 == null) {
                    str4 = "";
                }
                list2.add(C1903680zWt.LIZIZ(fragmentActivity, preloadConfigLIZ, str3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, zEquals, map, lifeSmartStandardPreload.LIZ("0", "success", str4)));
                str2 = null;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return Unit.INSTANCE;
    }
}
