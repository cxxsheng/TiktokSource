package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import X.C503960Jip;
import X.C504800JkB;
import X.InterfaceC19388710mY;
import Y.AConsumerS99S0100000_12;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectPanelData;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.NetworkApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS0S0010100_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EffectListStore {
    public static final MutableLiveData<EffectPanelData> LIZ = new MutableLiveData<>();
    public static final Map<Boolean, Pair<EffectPanelData, Long>> LIZIZ = new LinkedHashMap();

    static {
        PlatformAbility.LIZIZ.getAccount().LIZLLL(new InterfaceC19388710mY() { // from class: X.0Jih
            @Override // X.InterfaceC19388710mY
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                IMLog.i("mango/vm, switch account");
                ((LinkedHashMap) EffectListStore.LIZIZ).clear();
                EffectListStore.LIZ.setValue(new EffectPanelData(null, null, null, null));
            }
        });
    }

    public static void LIZJ() {
        EffectPanelData value;
        List<C503960Jip> effectList;
        if (IMMangoNewYearGreetingExp.LIZ() && (value = LIZ.getValue()) != null && (effectList = value.getEffectList()) != null) {
            effectList.isEmpty();
        }
    }

    public static boolean LIZIZ(String str) {
        List<C503960Jip> effectList;
        EffectPanelData value = LIZ.getValue();
        if (value != null && (effectList = value.getEffectList()) != null) {
            for (Object obj : effectList) {
                if (Intrinsics.areEqual(((C503960Jip) obj).LIZLLL(), str)) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public static void LIZ(boolean z) {
        IMLog.i("mango/vm, start fetch list by net");
        long jCurrentTimeMillis = System.currentTimeMillis();
        NetworkApi.LIZ.getClass();
        NetworkApi.Companion.LIZ().queryList().doOnNext(new AConsumerS99S0100000_12((Function1) new ALambdaS0S0010100_12(jCurrentTimeMillis, z, 0), 48)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(393), 48), new AConsumerS99S0100000_12(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore$fetchListByNetwork$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mango/vm, fetch list by net return error = ");
                sb.append(th);
                IMLog.i(StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        }, 48));
    }

    public static void LIZLLL(Integer num, String str, String str2, String str3, final Function2 function2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportTaskStatus, scene=");
        sb.append(num);
        sb.append(", effectId=");
        sb.append(str);
        sb.append(", taskId=");
        sb.append(str2);
        sb.append(", bizType=");
        sb.append(str3);
        IMLog.i("mango/net", StringBuilderCache.release(sb));
        NetworkApi.LIZ.getClass();
        NetworkApi.Companion.LIZ().imAiTaskReport(new C504800JkB(num, str, str2, str3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new Function1<IMAigcTaskResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore$reportTaskStatus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IMAigcTaskResponse iMAigcTaskResponse) {
                IMAigcTaskResponse iMAigcTaskResponse2 = iMAigcTaskResponse;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("report status response = ");
                sb2.append(iMAigcTaskResponse2);
                IMLog.i("mango/net", StringBuilderCache.release(sb2));
                Function2<Boolean, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.TRUE, iMAigcTaskResponse2.getSchema());
                }
                return Unit.INSTANCE;
            }
        }, 48), new AConsumerS99S0100000_12((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore$reportTaskStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("report status response error = ");
                sb2.append(th);
                IMLog.i("mango/net", StringBuilderCache.release(sb2));
                Function2<Boolean, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.FALSE, null);
                }
                return Unit.INSTANCE;
            }
        }, 48));
    }
}
