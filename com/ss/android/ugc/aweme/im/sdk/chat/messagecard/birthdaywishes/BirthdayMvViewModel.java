package com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes;

import X.C413690G3w;
import Y.AConsumerS123S0100000_36;
import Y.ADListenerS436S0200000_36;
import Y.AOSubscribeS30S1300000_12;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.birthdaywishes.DownloadProgressDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthdayMvViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService;
import com.ss.android.ugc.aweme.services.mvtheme.OnProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS113S0400000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class BirthdayMvViewModel extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public Disposable b;
    public DownloadProgressDialog e;
    public int f;
    public int g;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(244));
    public final MutableLiveData<List<C413690G3w>> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable;
        super.onCleared();
        Disposable disposable2 = this.b;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
            disposable.dispose();
        }
        this.f = 0;
        this.g = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.birthdaywishes.DownloadProgressDialog r0 = r4.e
            if (r0 == 0) goto L2d
            r3 = 0
            boolean r0 = r0.isShowing()
            if (r0 == 0) goto L2d
            int r0 = r4.f
            float r2 = (float) r0
            r0 = 1036831949(0x3dcccccd, float:0.1)
            float r2 = r2 * r0
            int r0 = r4.g
            float r1 = (float) r0
            r0 = 1063675494(0x3f666666, float:0.9)
            float r1 = r1 * r0
            float r2 = r2 + r1
            int r1 = (int) r2
            r0 = 100
            if (r1 <= r0) goto L2e
            r1 = 100
        L21:
            r3 = r1
        L22:
            com.ss.android.ugc.aweme.im.business.chat.feature.happybirthday.card.birthdaywishes.DownloadProgressDialog r2 = r4.e
            if (r2 == 0) goto L2d
            float r1 = (float) r3
            r0 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r0
            r2.setProgress(r1)
        L2d:
            return
        L2e:
            if (r1 >= 0) goto L21
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthdayMvViewModel.Zk1():void");
    }

    public final void Yk1(Context context, String effectId, SingleSessionInfo sessionInfo, List<? extends Effect> templateList) {
        UrlModel avatarThumb;
        String str;
        List<String> urlList;
        List<String> urlList2;
        Disposable disposable;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(templateList, "templateList");
        IMUser fromUser = sessionInfo.getFromUser();
        if (fromUser != null && (context instanceof Activity)) {
            Disposable disposable2 = this.b;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
                disposable.dispose();
            }
            IMvThemeService iMvThemeService = (IMvThemeService) this.a.getValue();
            if (iMvThemeService != null) {
                this.f = 0;
                this.g = 0;
                OnProgressListener onProgressListener = new OnProgressListener() { // from class: X.0yFp
                    @Override // com.ss.android.ugc.aweme.services.mvtheme.OnProgressListener
                    public final void onProgress(int i) {
                        BirthdayMvViewModel birthdayMvViewModel = this.LIZ;
                        birthdayMvViewModel.f = i;
                        birthdayMvViewModel.Zk1();
                    }
                };
                OnProgressListener onProgressListener2 = new OnProgressListener() { // from class: X.0yFq
                    @Override // com.ss.android.ugc.aweme.services.mvtheme.OnProgressListener
                    public final void onProgress(int i) {
                        BirthdayMvViewModel birthdayMvViewModel = this.LIZ;
                        birthdayMvViewModel.g = i;
                        birthdayMvViewModel.Zk1();
                    }
                };
                this.e = new DownloadProgressDialog(context);
                WeakReference<OnProgressListener> weakReference = new WeakReference<>(onProgressListener2);
                WeakReference weakReference2 = new WeakReference(onProgressListener);
                UrlModel avatarLarger = fromUser.getAvatarLarger();
                if ((avatarLarger == null || (urlList2 = avatarLarger.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) == null) && ((avatarThumb = fromUser.getAvatarThumb()) == null || (urlList = avatarThumb.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null)) {
                    str = "";
                }
                Observable observableCreate = Observable.create(new AOSubscribeS30S1300000_12(str, context, iMvThemeService, weakReference2, 0));
                Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                Observable observableObserveOn = Observable.zip(observableCreate, iMvThemeService.downloadEffect(context, effectId, weakReference), new BiFunction() { // from class: X.06t7
                    @Override // io.reactivex.functions.BiFunction
                    public final Object apply(Object t1, Object t2) {
                        Intrinsics.checkNotNullParameter(t1, "t1");
                        Intrinsics.checkNotNullParameter(t2, "t2");
                        return TuplesKt.to(t1, t2);
                    }
                }).observeOn(AndroidSchedulers.mainThread());
                Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                Disposable disposableSubscribe = observableObserveOn.doOnSubscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 227), 39)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS113S0400000_36(this, (BirthdayMvViewModel) context, (Context) templateList, (List<? extends Effect>) sessionInfo, (SingleSessionInfo) 2), 39), new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 228), 39));
                if (disposableSubscribe != null) {
                    DownloadProgressDialog downloadProgressDialog = this.e;
                    if (downloadProgressDialog != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(downloadProgressDialog, new ADListenerS436S0200000_36(this, disposableSubscribe, 1));
                    }
                    this.b = disposableSubscribe;
                }
            }
        }
    }
}
