package kotlin.jvm.internal;

import X.C11PW;
import X.C11R4;
import X.C19527511Li;
import X.C19547411Sz;
import X.C19820912a4;
import X.C19821212a7;
import X.InterfaceC19820312Zy;
import X.InterfaceC19821612aB;
import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.business.gamedetail.component.minigameplay.MiniGamePlayLauncher;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.service.depend.GameDownloadInfo;
import com.bytedance.ies.popviewmanager.CPopViewManagerTask;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.popviewmanager.debug.PopViewRegistryInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS127S0201000_39 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS127S0201000_39 aLambdaS127S0201000_39) {
        if (MiniGamePlayLauncher.LIZIZ((Context) aLambdaS127S0201000_39.l1, aLambdaS127S0201000_39.i2 - 1, (Function0) aLambdaS127S0201000_39.l0)) {
            ((Function0) aLambdaS127S0201000_39.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS127S0201000_39 aLambdaS127S0201000_39) {
        UtilityKotlinExtentionsKt.LJI(60L, false, false, new ALambdaS127S0201000_39((Context) aLambdaS127S0201000_39.l1, (Context) aLambdaS127S0201000_39.i2, (int) aLambdaS127S0201000_39.l0, (Function0<Unit>) 3));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS127S0201000_39 aLambdaS127S0201000_39) {
        ((C11R4) aLambdaS127S0201000_39.l1).LJIJJ(1);
        C11R4 c11r4 = (C11R4) aLambdaS127S0201000_39.l1;
        int i = aLambdaS127S0201000_39.i2;
        Boolean bool = (Boolean) aLambdaS127S0201000_39.l0;
        Intrinsics.checkNotNull(bool);
        c11r4.LJJLIIIJJI(new ProgressData(i, "0Kb/s", 0, "0Kb/s", 0, 0L, 0L, 0.0f, "", "0", bool.booleanValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS127S0201000_39 aLambdaS127S0201000_39) {
        ((C11R4) aLambdaS127S0201000_39.l1).LJIJJ(1);
        C11R4 c11r4 = (C11R4) aLambdaS127S0201000_39.l1;
        int i = aLambdaS127S0201000_39.i2;
        Boolean bool = (Boolean) aLambdaS127S0201000_39.l0;
        Intrinsics.checkNotNull(bool);
        c11r4.LJJLIIIJJI(new ProgressData(i, "0Kb/s", 0, "0Kb/s", 0, 0L, 0L, 0.0f, "", "0", bool.booleanValue()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS127S0201000_39 aLambdaS127S0201000_39) {
        long j;
        long j2;
        long j3;
        long j4;
        int i;
        String str;
        boolean z;
        String str2;
        int i2;
        JSONObject jSONObject;
        C11PW c11pw = (C11PW) aLambdaS127S0201000_39.l0;
        long j5 = -1;
        if (c11pw != null) {
            j = c11pw.LIZLLL;
            j2 = c11pw.LJIIIZ;
            j3 = c11pw.LJII;
            j4 = c11pw.LIZJ;
        } else {
            j = -1;
            j2 = -1;
            j3 = -1;
            j4 = -1;
        }
        if (c11pw != null) {
            i = c11pw.LJFF;
        } else {
            i = 0;
        }
        if (c11pw != null) {
            str = c11pw.LJ;
            z = c11pw.LJI;
            j5 = c11pw.LIZ;
        } else {
            str = null;
            z = false;
        }
        if (c11pw == null || (str2 = c11pw.LJIIL) == null) {
            str2 = "";
        }
        if (c11pw != null) {
            i2 = c11pw.LJIIJ;
            jSONObject = c11pw.LJIIJJI;
        } else {
            i2 = 0;
            jSONObject = null;
        }
        long j6 = j2;
        long j7 = j;
        long j8 = j4;
        C19547411Sz.LJIILIIL(new GameDownloadInfo(12, j8, j7, j6, j3, str, i, z, null, null, j5, str2, i2, 0, jSONObject));
        ((IGameDownloadListener) aLambdaS127S0201000_39.l1).LLJJ(aLambdaS127S0201000_39.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS127S0201000_39 aLambdaS127S0201000_39) {
        InterfaceC19820312Zy interfaceC19820312Zy;
        AtomicBoolean atomicBooleanIsOnShowedOverCheckTime;
        Object obj = ((C19820912a4) aLambdaS127S0201000_39.l0).LJI;
        if (obj instanceof InterfaceC19820312Zy) {
            interfaceC19820312Zy = (InterfaceC19820312Zy) obj;
        } else {
            interfaceC19820312Zy = null;
        }
        if (interfaceC19820312Zy != null && (atomicBooleanIsOnShowedOverCheckTime = interfaceC19820312Zy.isOnShowedOverCheckTime()) != null) {
            atomicBooleanIsOnShowedOverCheckTime.set(true);
        }
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        C19820912a4 c19820912a4 = (C19820912a4) aLambdaS127S0201000_39.l0;
        String id = c19820912a4.LIZIZ;
        InterfaceC19821612aB registry = c19820912a4.LIZ;
        Context context = ((CPopViewManagerTask) aLambdaS127S0201000_39.l1).a.LIZ;
        int i = aLambdaS127S0201000_39.i2;
        popViewManagerDelegate.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(context, "context");
        PopViewRegistryInfo registryInfo = C19821212a7.LIZ(registry);
        Intrinsics.checkNotNullParameter(registryInfo, "registryInfo");
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(id);
        sb2.append(" 进入展示状态后已经超过 ");
        sb2.append(i);
        sb2.append(" 秒没有调用消失回调了([PopViewStateWrapper.onDismissed] 或 [PopViewStateWrapper.onFailed]),这会导致后续所有弹窗无法展示.");
        sb.append(StringBuilderCache.release(sb2));
        String owner = registryInfo.getOwner();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("如果当前页面实际上没有弹窗正在展示,请截图后联系弹窗 owner (");
        sb3.append(owner);
        sb3.append(") 或 PopView onCall.\n");
        sb.append(StringBuilderCache.release(sb3));
        sb.append("\n弹窗详细信息:\n");
        sb.append(registryInfo);
        PopViewManagerDelegate.LJIILLIIL(context, StringBuilderCache.release(sb), id, true);
        PopViewManager.LIZ.getClass();
        PopViewManager.LIZIZ().getClass();
        C19527511Li.LIZ(new ALambdaS183S0101000_39((C19820912a4) aLambdaS127S0201000_39.l0, aLambdaS127S0201000_39.i2, 11));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S0201000_39(C11PW c11pw, IGameDownloadListener iGameDownloadListener, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c11pw;
        this.l1 = iGameDownloadListener;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS127S0201000_39(Context context, Context context2, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = context;
        this.i2 = context2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S0201000_39(C11R4 c11r4, int i, Boolean bool, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = c11r4;
        this.i2 = i;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS127S0201000_39(C19820912a4 c19820912a4, CPopViewManagerTask cPopViewManagerTask, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = c19820912a4;
        this.l1 = cPopViewManagerTask;
        this.i2 = i;
    }
}
