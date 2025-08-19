package kotlin.jvm.internal;

import X.C0JRY;
import Y.AConsumerS122S0100000_35;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.ad.manager.ProtectNewUserForAd;
import com.minigame.merge.miniapp.ad.manager.ProtectNewUserForAd$mLifecycleObserver$1;
import com.ss.android.ugc.aweme.services.camera.IMomentCamera;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS68S0200100_35 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS68S0200100_35 aLambdaS68S0200100_35) {
        ((CloseFriendsCameraController) aLambdaS68S0200100_35.l1).LJIIIIZZ();
        Disposable disposable = ((CloseFriendsCameraController) aLambdaS68S0200100_35.l1).e;
        if (disposable != null) {
            disposable.dispose();
        }
        CloseFriendsCameraController closeFriendsCameraController = (CloseFriendsCameraController) aLambdaS68S0200100_35.l1;
        Observable<Unit> observableTake = ((IMomentCamera) aLambdaS68S0200100_35.l0).observeFirstFrameRender().take(1L);
        long j = aLambdaS68S0200100_35.j2;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        closeFriendsCameraController.e = observableTake.delay(j, timeUnit).timeout(1000L, timeUnit).onErrorReturnItem(Unit.INSTANCE).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35((CloseFriendsCameraController) aLambdaS68S0200100_35.l1, 168), 24), new AConsumerS122S0100000_35(AFLambdaS356S0000000_4.get$arr$(632), 24));
        CloseFriendsCameraController closeFriendsCameraController2 = (CloseFriendsCameraController) aLambdaS68S0200100_35.l1;
        Disposable disposable2 = closeFriendsCameraController2.e;
        if (disposable2 != null) {
            closeFriendsCameraController2.d.add(disposable2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS68S0200100_35 aLambdaS68S0200100_35) {
        SharedPreferences sharedPreferencesLIZ = C0JRY.LIZ();
        ProtectNewUserForAd protectNewUserForAd = (ProtectNewUserForAd) aLambdaS68S0200100_35.l0;
        String str = ((ProtectNewUserForAd$mLifecycleObserver$1) aLambdaS68S0200100_35.l1).a;
        protectNewUserForAd.getClass();
        int i = sharedPreferencesLIZ.getInt(ProtectNewUserForAd.LIZIZ(str), 0);
        if (i > 0) {
            int iMax = (int) Math.max(0L, i - aLambdaS68S0200100_35.j2);
            if (iMax == 0) {
                ((ProtectNewUserForAd$mLifecycleObserver$1) aLambdaS68S0200100_35.l1).d.run();
            } else {
                String str2 = ((ProtectNewUserForAd) aLambdaS68S0200100_35.l0).LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lifecycle hide appId:");
                sb.append(((ProtectNewUserForAd$mLifecycleObserver$1) aLambdaS68S0200100_35.l1).a);
                sb.append(" protect time surplus:");
                sb.append(iMax);
                BdpLogger.d(str2, StringBuilderCache.release(sb));
                SharedPreferences.Editor editorEdit = C0JRY.LIZ().edit();
                ProtectNewUserForAd protectNewUserForAd2 = (ProtectNewUserForAd) aLambdaS68S0200100_35.l0;
                String str3 = ((ProtectNewUserForAd$mLifecycleObserver$1) aLambdaS68S0200100_35.l1).a;
                protectNewUserForAd2.getClass();
                editorEdit.putInt(ProtectNewUserForAd.LIZIZ(str3), iMax).apply();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0200100_35(CloseFriendsCameraController closeFriendsCameraController, IMomentCamera iMomentCamera, long j, int i) {
        super(0);
        this.$t = i;
        this.l1 = closeFriendsCameraController;
        this.l0 = iMomentCamera;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS68S0200100_35(ProtectNewUserForAd protectNewUserForAd, ProtectNewUserForAd$mLifecycleObserver$1 protectNewUserForAd$mLifecycleObserver$1, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = protectNewUserForAd;
        this.l1 = protectNewUserForAd$mLifecycleObserver$1;
        this.j2 = j;
    }
}
