package kotlin.jvm.internal;

import X.InterfaceC1147480frD;
import android.content.Context;
import com.bytedance.android.ug.legacy.shortcut.UgShortCutHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.share.utils.ShareAppJumpUtils;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.disposables.Disposable;
import java.io.InputStream;
import java.util.concurrent.CountDownLatch;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public class ALambdaS483S0200000_10 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS483S0200000_10 aLambdaS483S0200000_10, Object obj) {
        ((Ref.ObjectRef) aLambdaS483S0200000_10.l1).element = ((Function0) aLambdaS483S0200000_10.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS483S0200000_10 aLambdaS483S0200000_10, Object obj) {
        ((Runnable) aLambdaS483S0200000_10.l1).run();
        ((CountDownLatch) aLambdaS483S0200000_10.l0).countDown();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS483S0200000_10 aLambdaS483S0200000_10, Object obj) {
        Context context = (Context) aLambdaS483S0200000_10.l0;
        if (context != null) {
            String packageName = ((InterfaceC1147480frD) aLambdaS483S0200000_10.l1).getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            ShareAppJumpUtils.LIZLLL(context, packageName);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS483S0200000_10 aLambdaS483S0200000_10, Object obj) {
        Context context = (Context) aLambdaS483S0200000_10.l0;
        if (context != null) {
            String packageName = ((InterfaceC1147480frD) aLambdaS483S0200000_10.l1).getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            ShareAppJumpUtils.LIZLLL(context, packageName);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS483S0200000_10 aLambdaS483S0200000_10, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ALog.d("UgShortCutHelper", "getAppEnterBackgroundOb");
        } else {
            ALog.d("UgShortCutHelper", "hot lunch");
            ((Function0) aLambdaS483S0200000_10.l0).invoke();
            Disposable disposable = ((UgShortCutHelper) aLambdaS483S0200000_10.l1).LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS483S0200000_10 aLambdaS483S0200000_10, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("使用InputStream");
        sb.append((InputStream) aLambdaS483S0200000_10.l1);
        sb.append("时，发生异常, 直接尝试播放正常素材");
        campaignLogger.e("newpendant", StringBuilderCache.release(sb));
        ((Runnable) aLambdaS483S0200000_10.l0).run();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS483S0200000_10(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, Function0<String> function0) {
        super(1);
        this.$t = function0;
        this.l1 = objectRef;
        this.l0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS483S0200000_10(InputStream inputStream, Runnable runnable, int i) {
        super(1);
        this.$t = i;
        this.l1 = inputStream;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS483S0200000_10(Function0 function0, Function0<Unit> function02, UgShortCutHelper ugShortCutHelper) {
        super(1);
        this.$t = ugShortCutHelper;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS483S0200000_10(Context context, InterfaceC1147480frD interfaceC1147480frD, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = interfaceC1147480frD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS483S0200000_10(Runnable runnable, CountDownLatch countDownLatch, int i) {
        super(1);
        this.$t = i;
        this.l1 = runnable;
        this.l0 = countDownLatch;
    }
}
