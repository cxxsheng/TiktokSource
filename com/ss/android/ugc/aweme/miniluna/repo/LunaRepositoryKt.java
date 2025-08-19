package com.ss.android.ugc.aweme.miniluna.repo;

import X.C2194861AoT;
import X.C2198121Atj;
import Y.AConsumerS133S0100000_46;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;

/* loaded from: classes42.dex */
public final class LunaRepositoryKt {
    public static final Disposable LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LUNA_REGISTER_KEY_");
        sb.append(AccountProxyService.get().userService().getCurSecUserId());
        final String strRelease = StringBuilderCache.release(sb);
        Lazy lazy = MusicKVUtils.LIZ;
        boolean zBooleanValue = ((Boolean) MusicKVUtils.LIZLLL(strRelease, Boolean.FALSE)).booleanValue();
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        if (!zBooleanValue && zIsLogin) {
            C2194861AoT c2194861AoT = LunaRepository.LIZ;
            return RxExtKt.io2main(C2198121Atj.LIZ.registerLunaUser()).subscribe(new AConsumerS133S0100000_46((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.miniluna.repo.LunaRepositoryKt$maybeRegisterLunaUser$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                    Lazy lazy2 = MusicKVUtils.LIZ;
                    MusicKVUtils.LJI(Boolean.TRUE, strRelease);
                    return Unit.INSTANCE;
                }
            }, 91), new AConsumerS133S0100000_46((Function1) AFLambdaS382S0000000_24.get$arr$(101), 91));
        }
        return null;
    }
}
