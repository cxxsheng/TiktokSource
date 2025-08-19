package com.ss.android.ugc.aweme.bigcard.mate.provider;

import X.C783910UiI;
import X.InterfaceC1019840cXL;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.text.DateFormat;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FamiliarFeedMateInsertFrequency implements InterfaceC1019840cXL {
    public static final FamiliarFeedMateInsertFrequency LIZ = new FamiliarFeedMateInsertFrequency();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS336S0000000_38.get$arr$(62));

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.105G
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FamilyFeedMateInsertFrequency";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 3 && i != 5) {
                    return;
                }
                RelationLog.i("MateInsertFrequency", "检测到切换账号或登出，展示次数清零");
            }
        });
    }

    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("familiar_feed_mate_card@");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LIZJ() {
        RelationLog.i("MateInsertFrequency", "更新展示次数");
        String string = LIZIZ().getString("mate_card_shown_day", "");
        String str = ((DateFormat) LIZIZ.getValue()).format(new Date(System.currentTimeMillis()));
        if (Intrinsics.areEqual(string, str)) {
            int i = LIZIZ().getInt("mate_card_shown_count", 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当天展现次数 ");
            sb.append(i);
            sb.append(" → ");
            int i2 = i + 1;
            sb.append(i2);
            RelationLog.i("MateInsertFrequency", StringBuilderCache.release(sb));
            LIZIZ().storeInt("mate_card_shown_count", i2);
            return;
        }
        RelationLog.i("MateInsertFrequency", "新的一天，展现次数 1");
        LIZIZ().storeString("mate_card_shown_day", str);
        LIZIZ().storeInt("mate_card_shown_count", 1);
    }

    @Override // X.InterfaceC1019840cXL
    public final boolean LIZ() {
        RelationLog.i("MateInsertFrequency", "canInsert: start");
        if (ABManager.getInstance().getBooleanValue(true, "insert_familiar_feed_mate_debug", 31744, false)) {
            RelationLog.i("MateInsertFrequency", "测试模式，无视天级别频控");
            return true;
        }
        String string = LIZIZ().getString("mate_card_shown_day", "");
        String str = ((DateFormat) LIZIZ.getValue()).format(new Date(System.currentTimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当天次数是否满足，上一次 = ");
        sb.append(string);
        sb.append("，今天 = ");
        sb.append(str);
        RelationLog.i("MateInsertFrequency", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(string, str)) {
            int i = LIZIZ().getInt("mate_card_shown_count", 0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("已记录的次数 = ");
            sb2.append(i);
            sb2.append("，最大次数 = ");
            sb2.append(C783910UiI.LIZ().LIZLLL());
            RelationLog.i("MateInsertFrequency", StringBuilderCache.release(sb2));
            if (i >= C783910UiI.LIZ().LIZLLL()) {
                RelationLog.i("MateInsertFrequency", "一天展示次数不满足");
                return false;
            }
        }
        RelationLog.i("MateInsertFrequency", "canInsert: end, 可以插");
        return true;
    }
}
