package kotlin.jvm.internal;

import X.AnonymousClass1561;
import X.AnonymousClass1567;
import X.C155P;
import X.C21223317um;
import X.InterfaceC20437614rL;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterPriseChangeKeva;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* loaded from: classes37.dex */
public class ALambdaS92S1000000_41 extends Lambda implements Function1 {
    public final int $t;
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S1000000_41(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS92S1000000_41 aLambdaS92S1000000_41, Object obj) {
        InterfaceC20437614rL it = (InterfaceC20437614rL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZLLL(aLambdaS92S1000000_41.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS92S1000000_41 aLambdaS92S1000000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        ActionTaskManager.INSTANCE.LJJIIJ(aLambdaS92S1000000_41.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS92S1000000_41 aLambdaS92S1000000_41, Object obj) {
        List<AnonymousClass1561> listLJJLIIIJLJLI = ((MultiNoticeResponse) obj).LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI != null) {
            AnonymousClass1567.LIZ(aLambdaS92S1000000_41.s0, listLJJLIIIJLJLI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS92S1000000_41 aLambdaS92S1000000_41, Object obj) {
        C155P.LIZIZ(aLambdaS92S1000000_41.s0, null, null, false);
        AddressSDK.LJ("fetch address list error", (Throwable) obj, 4);
        AddressSDK.LJIIIIZZ = Boolean.TRUE;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS92S1000000_41 aLambdaS92S1000000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
        if (ActionTaskManager.e.get()) {
            actionTaskManager.LJJIJ(aLambdaS92S1000000_41.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS92S1000000_41 aLambdaS92S1000000_41, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchExhibitionData uid=");
        sb.append(aLambdaS92S1000000_41.s0);
        sb.append(" failed ");
        sb.append((Throwable) obj);
        C21223317um.LIZ("ttlive_gift_wall", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS92S1000000_41 aLambdaS92S1000000_41, Object obj) {
        Activity activity;
        Context context = (Context) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = aLambdaS92S1000000_41.s0;
        if (str != null && !TextUtils.isEmpty(str) && (context instanceof Activity) && (activity = (Activity) context) != null) {
            PlatformAbility.LIZIZ.getLegacy().LJJIL(activity, aLambdaS92S1000000_41.s0);
        }
        Keva keva = EnterPriseChangeKeva.LIZ;
        EnterPriseChangeKeva.LIZIZ(EnterPriseChangeKeva.ExitMethod.CLICK);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS92S1000000_41 aLambdaS92S1000000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        KProperty[] kPropertyArr = ActionTaskManager.a;
        LuckyDogLogger.i(ActionTaskManager.b, "发生unique冲突, 停止taskType相同的正在执行的老任务");
        Iterator<Map.Entry<String, BaseActionTaskExecutor>> it = ActionTaskManager.i.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, BaseActionTaskExecutor> next = it.next();
            Intrinsics.checkExpressionValueIsNotNull(next, "entryIterator.next()");
            Map.Entry<String, BaseActionTaskExecutor> entry = next;
            BaseActionTaskExecutor value = entry.getValue();
            Intrinsics.checkExpressionValueIsNotNull(value, "entry.value");
            BaseActionTaskExecutor baseActionTaskExecutor = value;
            String key = entry.getKey();
            Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
            String str = key;
            if (Intrinsics.areEqual(baseActionTaskExecutor.getSelfActionModel().LJIILIIL, aLambdaS92S1000000_41.s0)) {
                baseActionTaskExecutor.stop();
                it.remove();
                ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
                ActionTaskManager.j.remove(str);
                actionTaskManager.LJJIIJ(str);
            }
        }
        return Unit.INSTANCE;
    }
}
