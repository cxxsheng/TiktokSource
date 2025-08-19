package kotlin.jvm.internal;

import X.C1540990q5u;
import X.C1541600q6t;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.sif.container.SifContainerFragment;
import com.bytedance.ies.android.rifle.container.RifleContainerFragment;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes26.dex */
public class ALambdaS179S0400000_31 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS179S0400000_31 aLambdaS179S0400000_31, Object obj, Object obj2) {
        CacheType cacheType = (CacheType) obj2;
        ((RifleContainerFragment) aLambdaS179S0400000_31.l3).h = (BulletContainerView) obj;
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) aLambdaS179S0400000_31.l1;
        if (contextProviderFactory != null) {
            contextProviderFactory.registerWeakHolder(CacheType.class, cacheType);
        }
        C1540990q5u.LIZIZ(((RifleContainerFragment) aLambdaS179S0400000_31.l3).f, new ALambdaS862S0100000_31(aLambdaS179S0400000_31, 146));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS179S0400000_31 aLambdaS179S0400000_31, Object obj, Object obj2) {
        BulletContainerView view = (BulletContainerView) obj;
        CacheType type = (CacheType) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(type, "type");
        ((SifContainerFragment) aLambdaS179S0400000_31.l3).g = view;
        ContextProviderFactory contextProviderFactory = (ContextProviderFactory) aLambdaS179S0400000_31.l1;
        if (contextProviderFactory != null) {
            contextProviderFactory.registerWeakHolder(CacheType.class, type);
        }
        BulletContainerView bulletContainerView = ((SifContainerFragment) aLambdaS179S0400000_31.l3).g;
        C1541600q6t c1541600q6t = null;
        if (bulletContainerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bulletContainerView");
            bulletContainerView = null;
        }
        Uri uri = (Uri) aLambdaS179S0400000_31.l2;
        Bundle bundle = (Bundle) aLambdaS179S0400000_31.l0;
        ContextProviderFactory contextProviderFactory2 = (ContextProviderFactory) aLambdaS179S0400000_31.l1;
        if (!((SifContainerFragment) aLambdaS179S0400000_31.l3).vV()) {
            c1541600q6t = ((SifContainerFragment) aLambdaS179S0400000_31.l3).p;
        }
        bulletContainerView.loadUri(uri, bundle, contextProviderFactory2, c1541600q6t);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS179S0400000_31(RifleContainerFragment rifleContainerFragment, ContextProviderFactory contextProviderFactory, Uri uri, Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l3 = rifleContainerFragment;
        this.l1 = contextProviderFactory;
        this.l2 = uri;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS179S0400000_31(SifContainerFragment sifContainerFragment, ContextProviderFactory contextProviderFactory, Uri uri, Bundle bundle, int i) {
        super(2);
        this.$t = i;
        this.l3 = sifContainerFragment;
        this.l1 = contextProviderFactory;
        this.l2 = uri;
        this.l0 = bundle;
    }
}
