package com.ss.android.ugc.aweme.bullet.business;

import X.C1549160qJ5;
import X.C444230HNi;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PassBackWebInfoBusiness extends BulletBusinessService.Business {
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public String LJII;
    public final Lazy LJIIIIZZ;

    public final Map<String, String> LJIIJ() {
        return (Map) this.LIZJ.getValue();
    }

    public final boolean LJIIIZ() {
        C1549160qJ5 c1549160qJ5;
        ISchemaModel kitModel = this.LIZ.getKitModel();
        if (kitModel instanceof C1549160qJ5) {
            c1549160qJ5 = (C1549160qJ5) kitModel;
        } else {
            c1549160qJ5 = null;
        }
        if (c1549160qJ5 == null || !Intrinsics.areEqual(c1549160qJ5.LJJL.getValue(), Boolean.TRUE)) {
            return false;
        }
        if (this.LJ && NetworkUtils.getNetworkType(AppContextManager.INSTANCE.getApplicationContext()) != NetworkUtils.NetworkType.WIFI) {
            return false;
        }
        if (this.LJI > 0 && C444230HNi.LIZ.get() >= this.LJI) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PassBackWebInfoBusiness(IBulletBusiness bulletBusiness) {
        super(bulletBusiness);
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(BalanceExecutionNormalLow.ID));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(138));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((PassBackWebInfoBusiness$headerMap$2) new Function0<ConcurrentHashMap<String, Map<String, ? extends String>>>() { // from class: com.ss.android.ugc.aweme.bullet.business.PassBackWebInfoBusiness$headerMap$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ ConcurrentHashMap<String, Map<String, ? extends String>> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        this.LJ = true;
        this.LJII = "https://i.snssdk.com/inspect/aegis/client/page/";
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(139));
    }
}
