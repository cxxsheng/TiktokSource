package com.ss.android.ugc.aweme.shortvideo.publish;

import X.C0GHI;
import X.C1G59;
import X.C2317371Fga;
import Y.AConsumerS105S0100000_18;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.CheckTitleSensitivityResult;
import com.ss.android.ugc.aweme.shortvideo.PostPrompts;
import com.ss.android.ugc.aweme.shortvideo.PostTextCheckType;
import com.ss.android.ugc.aweme.shortvideo.UploaderService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TitleSensitivityChecker {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public Boolean LIZ;
    public CheckTitleSensitivityResult LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public Observable<CheckTitleSensitivityResult> LJ;
    public final long LJFF = SettingsManager.getInstance().getIntValue("maximum_delay", LivePhotoEditExperiments.DEFAULT);
    public Disposable LJI;
    public Disposable LJII;

    public final void LIZ() {
        CheckTitleSensitivityResult checkTitleSensitivityResult;
        PostPrompts postPrompts;
        String postAnyway;
        CheckTitleSensitivityResult checkTitleSensitivityResult2;
        PostPrompts postPrompts2;
        String goBack;
        PostPrompts postPrompts3;
        C1G59.LJIILIIL(C0GHI.LIZIZ, "TitleSensitivity checkresult triggered");
        CheckTitleSensitivityResult checkTitleSensitivityResult3 = this.LIZIZ;
        String text = null;
        if (checkTitleSensitivityResult3 != null && (postPrompts3 = checkTitleSensitivityResult3.getPostPrompts()) != null) {
            text = postPrompts3.getText();
        }
        boolean z = false;
        if (text != null && text.length() != 0 && (checkTitleSensitivityResult = this.LIZIZ) != null && (postPrompts = checkTitleSensitivityResult.getPostPrompts()) != null && (postAnyway = postPrompts.getPostAnyway()) != null && postAnyway.length() != 0 && (checkTitleSensitivityResult2 = this.LIZIZ) != null && (postPrompts2 = checkTitleSensitivityResult2.getPostPrompts()) != null && (goBack = postPrompts2.getGoBack()) != null && goBack.length() != 0) {
            z = true;
        }
        this.LIZ = Boolean.valueOf(z);
    }

    public final void LIZIZ() {
        String str = this.LIZJ;
        if (str == null || str.length() == 0 || C2317371Fga.LJIJI.isChildrenMode()) {
            return;
        }
        Observable<CheckTitleSensitivityResult> observableCache = UploaderService.LIZJ(this.LIZJ, PostTextCheckType.TEXT_TYPE_TITLE).timeout(this.LJFF, TimeUnit.MILLISECONDS).cache();
        this.LJI = observableCache.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 171), 21), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 172), 21));
        this.LJ = observableCache;
    }

    public final void LIZJ(String str) {
        this.LIZIZ = null;
        this.LIZ = null;
        this.LIZLLL = false;
        this.LJ = null;
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJII;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LIZJ = str;
    }

    public final void LIZLLL(Function0<Unit> showLoading, Function0<Unit> dismissLoading, Function0<Unit> next) {
        String str;
        Disposable disposableSubscribe;
        Observable<CheckTitleSensitivityResult> observableSubscribeOn;
        Observable<CheckTitleSensitivityResult> observableObserveOn;
        Intrinsics.checkNotNullParameter(showLoading, "showLoading");
        Intrinsics.checkNotNullParameter(dismissLoading, "dismissLoading");
        Intrinsics.checkNotNullParameter(next, "next");
        C0GHI c0ghi = C0GHI.LIZIZ;
        C1G59.LJIILIIL(c0ghi, "TitleSensitivity start synchronize data with 2 different response");
        if (!this.LIZLLL && this.LIZIZ == null && this.LIZ == null && (str = this.LIZJ) != null && str.length() != 0) {
            showLoading.invoke();
            C1G59.LJIILIIL(c0ghi, "TitleSensitivity showloding when sync data");
            Observable<CheckTitleSensitivityResult> observable = this.LJ;
            if (observable != null && (observableSubscribeOn = observable.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = observableObserveOn.subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS241S0300000_18(this, (TitleSensitivityChecker) dismissLoading, next, (Function0<Unit>) 35), 21), new AConsumerS105S0100000_18((Function1) new ALambdaS482S0200000_9(dismissLoading, next, (Function0<Unit>) 101), 21));
            } else {
                disposableSubscribe = null;
            }
            this.LJII = disposableSubscribe;
            return;
        }
        next.invoke();
    }
}
