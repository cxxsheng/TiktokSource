package com.ss.android.ugc.aweme.sticker.download;

import X.C0RV1;
import X.C0RVP;
import X.C431760Gpf;
import X.C431770Gpg;
import X.C700680RTr;
import X.InterfaceC1358110lKw;
import X.InterfaceC699930RQu;
import Y.ACallableS107S0200000_9;
import Y.ACallableS2S1000000_9;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.ugc.aweme.sticker.download.DownloadStickerAndHintIconCombiner;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerDownloader;
import com.ss.android.ugc.aweme.sticker.repository.internals.downloader.StickerDownloaderExtensionKt;
import com.ss.android.ugc.aweme.sticker.utils.StickerTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public final class DownloadStickerAndHintIconCombiner {
    public final boolean LIZ;
    public final IStickerDownloader LIZIZ;
    public final C700680RTr LIZJ;
    public final PropInfoData LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final int LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public final CompositeDisposable LJIIJJI;

    public final void setCheckHintIconOnMain(boolean z) {
        this.LJIIIZ = z;
    }

    public final void setOptiCheckHintIcon(int i) {
        this.LJIIJ = i;
    }

    public static String LIZLLL(Effect effect) {
        List<String> urlList;
        UrlModel hintIcon = effect.getHintIcon();
        if (hintIcon == null || (urlList = hintIcon.getUrlList()) == null || urlList.isEmpty()) {
            return null;
        }
        return urlList.get(0);
    }

    public final void LJ(Effect effect, C0RVP c0rvp) {
        Disposable disposableSubscribe = StickerDownloaderExtensionKt.LIZ(this.LIZIZ, effect, false, true, this.LIZJ).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS252S0300000_29(c0rvp, effect, this, 24), 112), new AConsumerS116S0100000_29((Function1) new ALambdaS252S0300000_29(this, c0rvp, effect, 25), 112));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LJIIJJI.add(disposableSubscribe);
    }

    public final void LIZJ(final Effect effect, final C0RVP c0rvp) {
        PropInfoData propInfoData = this.LIZLLL;
        if (propInfoData != null) {
            propInfoData.setHitIconEndTime(System.currentTimeMillis());
        }
        if (StickerTools.LIZ.isDownLoadIgnored(effect, this.LIZ, this.LIZIZ, this.LJ)) {
            this.LJII = true;
        }
        if (LIZ(effect, c0rvp, true)) {
            return;
        }
        if (!this.LJII) {
            if (this.LJFF <= 0) {
                LJ(effect, c0rvp);
            } else {
                c0rvp.onProgress(effect, 0, null);
                Disposable disposableSubscribe = Single.timer(this.LJFF, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS252S0300000_29(effect, this, c0rvp, 23), 112));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.LJIIJJI.add(disposableSubscribe);
            }
        }
        if (!this.LJIIIIZZ) {
            AVFrescoHelper.requestImage(C0RV1.LIZ(effect.getHintIcon()), new InterfaceC1358110lKw() { // from class: X.0lKu
                @Override // X.InterfaceC1358110lKw
                public final void onFailure(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    DownloadStickerAndHintIconCombiner downloadStickerAndHintIconCombiner = this.LIZ;
                    downloadStickerAndHintIconCombiner.LJIIIIZZ = true;
                    downloadStickerAndHintIconCombiner.LIZ(effect, c0rvp, false);
                }

                @Override // X.InterfaceC1358110lKw
                public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    Intrinsics.checkNotNullParameter(dataSource, "dataSource");
                    DownloadStickerAndHintIconCombiner downloadStickerAndHintIconCombiner = this.LIZ;
                    downloadStickerAndHintIconCombiner.LJIIIIZZ = true;
                    downloadStickerAndHintIconCombiner.LIZ(effect, c0rvp, false);
                }
            });
        } else {
            if (this.LJIIJ != 3) {
                return;
            }
            AVFrescoHelper.requestImage(C0RV1.LIZ(effect.getHintIcon()), new InterfaceC1358110lKw() { // from class: X.0lKv
                @Override // X.InterfaceC1358110lKw
                public final void onFailure(Exception exc) {
                }

                @Override // X.InterfaceC1358110lKw
                public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
                }
            });
        }
    }

    public final CompositeDisposable LIZIZ(final Effect effect, final C431760Gpf onStickerDownloadListener) {
        boolean z;
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onStickerDownloadListener, "onStickerDownloadListener");
        PropInfoData propInfoData = this.LIZLLL;
        if (propInfoData != null) {
            propInfoData.setHitIconStartTime(System.currentTimeMillis());
        }
        if (this.LJIIJ > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("effect:");
            sb.append(effect.getName());
            sb.append(" hasIcon:");
            String strLIZLLL2 = LIZLLL(effect);
            if (strLIZLLL2 != null && strLIZLLL2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            sb.append(z);
            StringBuilderCache.release(sb);
            int i = this.LJIIJ;
            if (i == 2 || i == 3 || (strLIZLLL = LIZLLL(effect)) == null || strLIZLLL.length() == 0) {
                this.LJIIIIZZ = true;
                LIZJ(effect, onStickerDownloadListener);
                return null;
            }
        }
        if (this.LJIIIZ) {
            Runnable runnable = new Runnable() { // from class: X.0lKt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(effect, onStickerDownloadListener);
                }
            };
            String strLIZ = C431770Gpg.LIZ(effect);
            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[DownloadStickerAndHintIconCombiner:download] hintIconUrl: ");
            sb2.append(strLIZ);
            interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb2));
            if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                Disposable disposableSubscribe = Observable.fromCallable(new ACallableS2S1000000_9(strLIZ, 6)).onErrorReturn(new AFunctionS462S0100000_29((Function1) AFLambdaS356S0000000_4.get$arr$(580), 17)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(this, runnable, 87), 112));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.LJIIJJI.add(disposableSubscribe);
                return this.LJIIJJI;
            }
            this.LJIIIIZZ = true;
            runnable.run();
            return null;
        }
        Disposable disposableSubscribe2 = Observable.fromCallable(new ACallableS107S0200000_9(this, effect, 3)).onErrorReturn(new AFunctionS462S0100000_29((Function1) AFLambdaS356S0000000_4.get$arr$(581), 17)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS252S0300000_29(this, effect, onStickerDownloadListener, 22), 112));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.LJIIJJI.add(disposableSubscribe2);
        return this.LJIIJJI;
    }

    public final boolean LIZ(Effect effect, C0RVP c0rvp, boolean z) {
        int i;
        if (this.LJII && this.LJIIIIZZ) {
            if (z && (i = this.LJI) > 0) {
                Disposable disposableSubscribe = Single.timer(i, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(effect, c0rvp, 86), 112));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.LJIIJJI.add(disposableSubscribe);
                return true;
            }
            c0rvp.onSuccess(effect, null);
            return true;
        }
        return false;
    }

    public DownloadStickerAndHintIconCombiner(boolean z, IStickerDownloader actualDownloader, C700680RTr c700680RTr, PropInfoData propInfoData, boolean z2, int i, int i2) {
        Intrinsics.checkNotNullParameter(actualDownloader, "actualDownloader");
        this.LIZ = z;
        this.LIZIZ = actualDownloader;
        this.LIZJ = c700680RTr;
        this.LIZLLL = propInfoData;
        this.LJ = z2;
        this.LJFF = i;
        this.LJI = i2;
        this.LJIIJ = -1;
        this.LJIIJJI = new CompositeDisposable();
    }
}
