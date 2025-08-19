package com.ss.android.ugc.aweme.c2page.api;

import X.C0ME3;
import X.C1BAA;
import X.C20295014Mn;
import X.C2205251BCm;
import X.C2205791BEo;
import X.InterfaceC2204751BAo;
import android.content.Context;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.interactive.user.UserInfoPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.reflect.KClass;

/* loaded from: classes42.dex */
public interface IC2CardService {
    public static final Companion LIZ = Companion.LIZ;

    C2205251BCm LIZ();

    C20295014Mn LIZIZ();

    C2Section LIZJ();

    int LIZLLL(C2CardContext c2CardContext, C0ME3 c0me3);

    List<C2205791BEo> LJ(String str);

    List<C2205791BEo> LJFF();

    KClass<?> LJI(String str);

    C1BAA LJII(InterfaceC2204751BAo interfaceC2204751BAo);

    void LJIIIIZZ(Aweme aweme, String str);

    boolean LJIIIZ();

    UserInfoPresenter LJIIJ();

    void LJIIJJI(Context context, String str, Map<String, ? extends Object> map);

    @Deprecated(message = "待经验推全后删除")
    C2Card LJIIL();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IC2CardService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(105));

        public static IC2CardService LIZ() {
            return LIZIZ.getValue();
        }
    }
}
