package com.ss.android.ugc.aweme.dsp.common.arch;

import X.C21712719rW;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;

/* loaded from: classes35.dex */
public abstract class BaseFrequencyControl implements IAccountUserService.IAccountUserChangeListener {
    public static final Lazy<Keva> g = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(454));
    public final boolean a = true;
    public final long b;
    public final long c;
    public boolean d;
    public final Lazy e;
    public Pair<String, Long> f;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "MiniLunaProfileCardGuideFC";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    public final long LIZ() {
        return g.getValue().getLong(LIZLLL(), 0L);
    }

    public final String LIZJ() {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniLunaProfileCardGuideFC");
        sb.append("_nature_daily");
        if (this.a) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('_');
            sb2.append(AccountProxyService.userService().getCurUserId());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }

    public final String LIZLLL() {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniLunaProfileCardGuideFC");
        sb.append("_total");
        if (this.a) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('_');
            sb2.append(AccountProxyService.userService().getCurUserId());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }

    public final Pair<String, Long> LJ() {
        long jLongValue;
        String[] stringArray = g.getValue().getStringArray(LIZJ(), new String[]{"no_record_day", "no_record"});
        String str = stringArray[0];
        String str2 = stringArray[1];
        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        return TuplesKt.to(str, Long.valueOf(jLongValue));
    }

    public final long LIZIZ() throws JSONException {
        if (this.d) {
            this.f = LJ();
            this.d = false;
        }
        if (Intrinsics.areEqual(this.f.getFirst(), String.valueOf(((System.currentTimeMillis() / 1000) / 3600) / 24))) {
            if (this.d) {
                this.f = LJ();
                this.d = false;
            }
            return this.f.getSecond().longValue();
        }
        ((C21712719rW) this.e.getValue()).LIZJ("a new day, frequency count reset to 0", null);
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        if (this.a) {
            this.d = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (this.a) {
            this.d = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        if (this.a) {
            this.d = true;
        }
    }

    public BaseFrequencyControl(long j, long j2) {
        this.b = j;
        this.c = j2;
        AccountProxyService.userService().addUserChangeListener(this);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 487));
        this.f = LJ();
    }
}
