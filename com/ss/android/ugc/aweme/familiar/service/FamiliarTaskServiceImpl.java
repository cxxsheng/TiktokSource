package com.ss.android.ugc.aweme.familiar.service;

import Y.AActionS603S0100000_44;
import Y.AConsumerS131S0100000_44;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.FamiliarTaskApi;
import com.ss.android.ugc.aweme.familiar.model.FamiliarTaskResponse;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.ug.CoinStrategyParamsServiceImpl;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS169S1100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FamiliarTaskServiceImpl implements IFamiliarTaskService {
    public static volatile FamiliarTaskServiceImpl LIZLLL;
    public boolean LIZ;
    public long LIZIZ;
    public Disposable LIZJ;

    public static FamiliarTaskServiceImpl LIZJ() {
        if (LIZLLL == null) {
            synchronized (FamiliarTaskServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new FamiliarTaskServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final boolean getTaskStatus() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final boolean LIZ() {
        Intrinsics.checkNotNullExpressionValue(AccountProxyService.userService().getCurUserId(), "getCurUserId(...)");
        return !Intrinsics.areEqual(LJII(r1), "");
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final void LJ(boolean z) {
        this.LIZ = z;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final void LJI(long j) {
        this.LIZIZ = j;
    }

    public static String LJII(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva repo = Keva.getRepo("task_storage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("token_task_share");
        sb.append(uid);
        String string = repo.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static void LJIIIIZZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva repo = Keva.getRepo("task_storage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("token_task_share");
        sb.append(uid);
        repo.erase(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("task_receive_time");
        sb2.append("token_task_share");
        sb2.append(uid);
        repo.erase(StringBuilderCache.release(sb2));
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final boolean LIZLLL(List<IMContact> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        for (IMContact iMContact : list) {
            if (iMContact instanceof IMUser) {
                IMUser iMUser = (IMUser) iMContact;
                if (!Intrinsics.areEqual(iMUser.getUid(), AccountProxyService.userService().getCurUserId()) && ((iMUser.getFollowStatus() == 1 && iMUser.getFollowerStatus() == 1) || iMUser.getFollowStatus() == 2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final void LIZIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        String token = LJII(uid);
        if (Intrinsics.areEqual(token, "")) {
            return;
        }
        long j = this.LIZIZ;
        Keva repo = Keva.getRepo("task_storage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_receive_time");
        sb.append("token_task_share");
        sb.append(uid);
        if (!Intrinsics.areEqual(repo.getString(StringBuilderCache.release(sb), ""), SimpleDateFormat.getDateInstance().format(Long.valueOf(j)))) {
            LJIIIIZZ(uid);
            return;
        }
        Intrinsics.checkNotNullParameter(token, "token");
        FamiliarTaskApi.LIZ.getClass();
        FamiliarTaskApi value = FamiliarTaskApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-api>(...)");
        Observable<FamiliarTaskResponse> observableSubscribeOn = value.fetchFamiliarTaskResponse("client_share_video", token, CoinStrategyParamsServiceImpl.LIZ().getLaunchMode()).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        this.LIZJ = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS169S1100000_44(this, uid, 1), 37), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 97), 37), new AActionS603S0100000_44(this, 3));
    }

    @Override // com.ss.android.ugc.aweme.familiar.service.IFamiliarTaskService
    public final void LJFF(String token, String uid) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(uid, "uid");
        String str = SimpleDateFormat.getDateInstance().format(Long.valueOf(this.LIZIZ));
        Keva repo = Keva.getRepo("task_storage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("token_task_share");
        sb.append(uid);
        repo.storeString(StringBuilderCache.release(sb), token);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("task_receive_time");
        sb2.append("token_task_share");
        sb2.append(uid);
        repo.storeString(StringBuilderCache.release(sb2), str);
    }
}
