package com.ss.android.ugc.aweme.openplatform.share.handler.from;

import X.C0LDA;
import X.C0LFE;
import X.C0LFF;
import X.C0LG0;
import X.C0LG1;
import X.C0LG2;
import X.C0LG6;
import X.C0LG8;
import X.C0LGA;
import X.C0LIC;
import X.C535900KtF;
import X.C543730LEa;
import X.C543980LEz;
import X.C544220LFx;
import X.C544230LFy;
import X.C544240LFz;
import X.InterfaceC544500LGz;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.openplatform.listener.LOADINGTYPE;
import com.ss.android.ugc.aweme.openplatform.network.ShareApi;
import com.ss.android.ugc.aweme.openplatform.settings.H5Share;
import com.ss.android.ugc.aweme.openplatform.settings.OpenConfigBean;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareException;
import com.ss.android.ugc.aweme.openplatform.share.ShareStage;
import com.ss.android.ugc.aweme.openplatform.share.handler.from.ShareFromH5Handler;
import com.ss.android.ugc.aweme.openplatform.utils.MediaContentHelper;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public final class ShareFromH5Handler implements C0LDA {
    public final C0LDA LIZ;
    public String LIZIZ;
    public int LIZJ;
    public final Lazy LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public C543980LEz LJII;

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LIZIZ(ShareDataWrapService wrap, InterfaceC544500LGz interfaceC544500LGz) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LIZIZ(wrap, interfaceC544500LGz);
    }

    @Override // X.C0LDA
    public final void LIZLLL(FragmentActivity activity, ShareDataWrapService wrap, ShareContext shareModel, String creationId, AsyncAVService service, InterfaceC544500LGz interfaceC544500LGz, Function1 next, Function1 failedCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Intrinsics.checkNotNullParameter(shareModel, "shareModel");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(next, "next");
        Intrinsics.checkNotNullParameter(failedCallback, "failedCallback");
        this.LIZ.LIZLLL(activity, wrap, shareModel, creationId, service, interfaceC544500LGz, next, failedCallback);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJ(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LJ(wrap);
    }

    @Override // X.C0LDA
    public final boolean LJFF() {
        return true;
    }

    @Override // X.C0LDA
    public final boolean LJII(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJII(shareData);
    }

    @Override // X.C0LDA
    public final void LJIIIZ(int i, VideoComposer videoComposer, ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        this.LIZ.LJIIIZ(i, videoComposer, wrap);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJIIL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LJIIL(wrap);
    }

    @Override // X.C0LDA
    public final void LJIILJJIL(int i, Creation creation, ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        this.LIZ.LJIILJJIL(i, creation, wrap);
    }

    @Override // X.C0LDA
    public final boolean LJIILL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LJIILL(wrap);
    }

    @Override // X.C0LDA
    public final C0LG1 LJIILLIIL(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        return this.LIZ.LJIILLIIL(shareData);
    }

    @Override // X.C0LDA
    public final Single<ShareDataWrapService> LJIIZILJ(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        return this.LIZ.LJIIZILJ(wrap);
    }

    @Override // X.C0LDA
    public final boolean LJIIJ() {
        OpenConfigBean openConfigBean = (OpenConfigBean) SettingsManager.getInstance().getValueSafely("openplatform_config", OpenConfigBean.class, null);
        if (openConfigBean == null) {
            openConfigBean = new OpenConfigBean(new int[]{10, 13005}, new C0LG0());
        }
        C0LG0 h5ShareConfig = openConfigBean.getH5ShareConfig();
        if (h5ShareConfig != null && h5ShareConfig.LIZ() == 1) {
            return true;
        }
        C535900KtF.LIZ("SHARE_ShareFromH5Handler", "setting close this feature");
        return false;
    }

    @Override // X.C0LDA
    public final void LIZJ(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        C543980LEz c543980LEz = this.LJII;
        if (c543980LEz != null) {
            c543980LEz.LIZ();
        }
    }

    @Override // X.C0LDA
    public final Single<Boolean> LIZ(final ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Single<Boolean> singleObserveOn = Single.create(new SingleOnSubscribe() { // from class: X.0LEg
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<Boolean> emitter) {
                final boolean z;
                LOADINGTYPE loadingtype;
                int iIntValue;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C0LFF c0lff = wrap.LIZIZ;
                int i = c0lff.LJFF & 255;
                if (i != 1 && i != 2 && i != 3) {
                    InterfaceC543840LEl interfaceC543840LEl = c0lff.LJJLIIIIJ;
                    if (interfaceC543840LEl != null) {
                        interfaceC543840LEl.onStart(LOADINGTYPE.DOUBLE_BALL.ordinal());
                    }
                    SingleEmitter singleEmitterLIZIZ = C0LF4.LIZIZ(emitter);
                    if (singleEmitterLIZIZ != null) {
                        singleEmitterLIZIZ.onSuccess(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                if (!c0lff.LJJIFFI) {
                    SingleEmitter singleEmitterLIZIZ2 = C0LF4.LIZIZ(emitter);
                    if (singleEmitterLIZIZ2 != null) {
                        singleEmitterLIZIZ2.onSuccess(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                if (i == 1) {
                    z = true;
                } else {
                    z = false;
                }
                final ArrayList arrayList = new ArrayList(wrap.LIZIZ.LJIIIIZZ);
                if (!arrayList.isEmpty() && (z ? arrayList.size() <= ((H5Share) this.LIZLLL.getValue()).getMaxImageCount() : arrayList.size() <= ((H5Share) this.LIZLLL.getValue()).getMaxVideoCount())) {
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
                        C535900KtF.LJ("SHARE_ShareFromH5Handler", "isNetworkAvailable false");
                        C0LFF c0lff2 = wrap.LIZIZ;
                        c0lff2.LJJIL = 20006;
                        c0lff2.LJJIZ = "网络错误";
                        SingleEmitter singleEmitterLIZIZ3 = C0LF4.LIZIZ(emitter);
                        if (singleEmitterLIZIZ3 != null) {
                            singleEmitterLIZIZ3.onError(new ShareException(7, wrap.LIZIZ));
                            return;
                        }
                        return;
                    }
                    ShareFromH5Handler shareFromH5Handler = this;
                    Context applicationContext = appContextManager.getApplicationContext();
                    shareFromH5Handler.getClass();
                    if (FileHelper.LJIILLIIL()) {
                        if (FileHelper.LJIILJJIL() < 20971520) {
                            MainThreadExecutor.INSTANCE.LIZ(1000L, new Runnable() { // from class: X.0LEi
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    IStorageManagerService iStorageManagerServiceLIZ = StorageManagerService.LIZ();
                                    Intrinsics.checkNotNull(iStorageManagerServiceLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.IStorageManagerService");
                                    iStorageManagerServiceLIZ.showStorageFullDialog();
                                }
                            });
                            DmtToast.makeNegativeToast(applicationContext, R.string.__res_0x7f1177cf).show();
                        } else {
                            final HashMap map = new HashMap();
                            Iterator it = arrayList.iterator();
                            int i2 = 0;
                            while (it.hasNext()) {
                                Object next = it.next();
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                Uri uri = (Uri) next;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("index=");
                                sb.append(i2);
                                sb.append(" uri=");
                                sb.append(uri);
                                C535900KtF.LIZ("SHARE_ShareFromH5Handler", StringBuilderCache.release(sb));
                                map.put(uri.toString(), new C543770LEe(uri));
                                i2 = i3;
                            }
                            Set<String> setKeySet = map.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                            ShareDataWrapService shareDataWrapService = wrap;
                            ShareFromH5Handler shareFromH5Handler2 = this;
                            int i4 = 0;
                            for (String str : setKeySet) {
                                Lazy<MediaContentHelper> lazy = MediaContentHelper.LIZJ;
                                MediaContentHelper mediaContentHelperLIZ = C543820LEj.LIZ();
                                FragmentActivity context = shareDataWrapService.LIZIZ.LIZ;
                                Uri uri2 = Uri.parse(str);
                                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                                mediaContentHelperLIZ.getClass();
                                Intrinsics.checkNotNullParameter(context, "context");
                                Integer num = mediaContentHelperLIZ.LIZ(context, uri2).LIZIZ;
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                if ((!z || iIntValue <= shareFromH5Handler2.LJFF) && iIntValue <= shareFromH5Handler2.LJI) {
                                    i4 += iIntValue;
                                } else {
                                    C0LFF c0lff3 = shareDataWrapService.LIZIZ;
                                    c0lff3.LJJIL = 20032;
                                    c0lff3.LJJIZ = "文件大小超过限制";
                                    SingleEmitter singleEmitterLIZIZ4 = C0LF4.LIZIZ(emitter);
                                    if (singleEmitterLIZIZ4 != null) {
                                        singleEmitterLIZIZ4.onError(new ShareException(5, shareDataWrapService.LIZIZ));
                                        return;
                                    }
                                    return;
                                }
                            }
                            ((ArrayList) wrap.LIZIZ.LJIIIIZZ).clear();
                            InterfaceC543840LEl interfaceC543840LEl2 = wrap.LIZIZ.LJJLIIIIJ;
                            if (interfaceC543840LEl2 != null) {
                                if (i4 >= this.LJ) {
                                    loadingtype = LOADINGTYPE.SPINNER_PROGRESS;
                                } else {
                                    loadingtype = LOADINGTYPE.DOUBLE_BALL;
                                }
                                interfaceC543840LEl2.onStart(loadingtype.ordinal());
                            }
                            this.LJII = new C543980LEz();
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.element = (T) new AtomicInteger(0);
                            final ShareFromH5Handler shareFromH5Handler3 = this;
                            final ShareDataWrapService shareDataWrapService2 = wrap;
                            C0LF1 c0lf1 = new C0LF1() { // from class: X.0LEd
                                @Override // X.C0LF1
                                public final void onCancel() {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("onCancel uri=");
                                    sb2.append(arrayList);
                                    C535900KtF.LJ("SHARE_ShareFromH5Handler", StringBuilderCache.release(sb2));
                                }

                                @Override // X.C0LF1
                                public final void onProgress(int i5) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("download progress:");
                                    sb2.append(i5);
                                    C535900KtF.LIZ("SHARE_ShareFromH5Handler", StringBuilderCache.release(sb2));
                                    shareDataWrapService2.LIZIZ.LJIILLIIL(ShareStage.CHECKOUT_URI, i5);
                                    if (emitter.isDisposed()) {
                                        ShareFromH5Handler shareFromH5Handler4 = shareFromH5Handler3;
                                        if (shareFromH5Handler4.LIZJ == 0) {
                                            shareFromH5Handler4.LIZJ = 3;
                                        }
                                    }
                                }

                                @Override // X.C0LF1
                                public final void onError(String errorMsg) {
                                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("download file fail:");
                                    sb2.append(errorMsg);
                                    C535900KtF.LJ("SHARE_ShareFromH5Handler", StringBuilderCache.release(sb2));
                                    shareFromH5Handler3.LIZJ = 4;
                                    C0LFF c0lff4 = shareDataWrapService2.LIZIZ;
                                    c0lff4.LJJIL = 20026;
                                    c0lff4.LJJIZ = "文件下载失败";
                                    SingleEmitter<Boolean> singleEmitter = emitter;
                                    Intrinsics.checkNotNull(singleEmitter);
                                    SingleEmitter singleEmitterLIZIZ5 = C0LF4.LIZIZ(singleEmitter);
                                    if (singleEmitterLIZIZ5 != null) {
                                        singleEmitterLIZIZ5.onError(new ShareException(5, shareDataWrapService2.LIZIZ));
                                    }
                                    C543980LEz c543980LEz = shareFromH5Handler3.LJII;
                                    if (c543980LEz != null) {
                                        c543980LEz.LIZ();
                                    }
                                }

                                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                                java.lang.NullPointerException
                                 */
                                /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
                                @Override // X.C0LF1
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void onSuccess(java.lang.String r13, java.lang.String r14) {
                                    /*
                                        Method dump skipped, instructions count: 380
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C543760LEd.onSuccess(java.lang.String, java.lang.String):void");
                                }
                            };
                            C543980LEz c543980LEz = shareFromH5Handler3.LJII;
                            if (c543980LEz != null) {
                                Set setKeySet2 = map.keySet();
                                Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
                                c543980LEz.LIZIZ(CollectionsKt___CollectionsKt.toList(setKeySet2), i4, c0lf1);
                                return;
                            }
                            return;
                        }
                    }
                    C535900KtF.LJ("SHARE_ShareFromH5Handler", "checkSdCardAvailable false");
                    C0LFF c0lff4 = wrap.LIZIZ;
                    c0lff4.LJJIL = 20024;
                    c0lff4.LJJIZ = "SD卡不可用";
                    SingleEmitter singleEmitterLIZIZ5 = C0LF4.LIZIZ(emitter);
                    if (singleEmitterLIZIZ5 != null) {
                        singleEmitterLIZIZ5.onError(new ShareException(17, wrap.LIZIZ));
                        return;
                    }
                    return;
                }
                C535900KtF.LJ("SHARE_ShareFromH5Handler", "h5 only support one video and limited images");
                C0LFF c0lff5 = wrap.LIZIZ;
                c0lff5.LJJIL = 20002;
                c0lff5.LJJIZ = "文件数量不符合要求，分享失败";
                SingleEmitter singleEmitterLIZIZ6 = C0LF4.LIZIZ(emitter);
                if (singleEmitterLIZIZ6 != null) {
                    singleEmitterLIZIZ6.onError(new ShareException(2, wrap.LIZIZ));
                }
            }
        }).observeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        return singleObserveOn;
    }

    @Override // X.C0LDA
    public final Single<Boolean> LJIILIIL(ShareDataWrapService wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        Single<Boolean> singleJust = Single.just(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
        return singleJust;
    }

    public ShareFromH5Handler(C0LDA delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = delegate;
        this.LIZIZ = "aweme.share";
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(346));
        this.LIZLLL = lazy;
        this.LJ = ((H5Share) lazy.getValue()).getProgressLoadingSize() * 1024 * 1024;
        this.LJFF = ((H5Share) lazy.getValue()).getMaxImageFileSizeM() * 1024 * 1024;
        this.LJI = ((H5Share) lazy.getValue()).getMaxVideoFileSizeM() * 1024 * 1024;
    }

    @Override // X.C0LDA
    public final Single<C543730LEa> LJI(C0LFF shareData) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        this.LIZIZ = C0LFE.LIZ(shareData);
        C0LG1 c0lg1LJIILLIIL = this.LIZ.LJIILLIIL(shareData);
        C544220LFx c544220LFx = new C544220LFx();
        c544220LFx.LIZ(shareData.LJ);
        c544220LFx.LIZIZ(shareData.LJJII);
        c544220LFx.LJ(shareData.LJJIII);
        c544220LFx.LIZLLL(shareData.LJJIIJ);
        c544220LFx.LIZJ("h5.share");
        c0lg1LJIILLIIL.LJIIIIZZ(c544220LFx);
        C0LG8 c0lg8 = new C0LG8();
        c0lg8.LIZIZ(shareData.LJ);
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(this.LIZIZ);
        if (shareData.LJJJLZIJ) {
            listMutableListOf.add("aweme.publish.itemid");
        }
        c0lg8.LIZJ(listMutableListOf);
        c0lg1LJIILLIIL.LJII(c0lg8);
        ShareApi.LIZ.getClass();
        Single<C543730LEa> singleSubscribeOn = C0LIC.LIZ().checkPermission(c0lg1LJIILLIIL).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    @Override // X.C0LDA
    public final boolean LJIIIIZZ(C0LFF shareData) {
        boolean z;
        C0LG2 c0lg2LJ;
        C0LGA c0lgaLJI;
        C0LG6 c0lg6LJ;
        Map<String, Boolean> mapLIZ;
        C0LG2 c0lg2LJ2;
        Integer numLIZ;
        int iIntValue;
        String strLIZIZ;
        Integer numLIZ2;
        C544240LFz c544240LFzLJ;
        C544240LFz c544240LFzLJ2;
        C544240LFz c544240LFzLJ3;
        Integer numLIZ3;
        String strLIZIZ2;
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        C543730LEa c543730LEa = shareData.LJJIJLIJ;
        String strLIZIZ3 = null;
        if (c543730LEa == null) {
            C535900KtF.LIZJ("SHARE_ShareFromH5Handler", "checkShareScopeResponse fail checkPermissionResponse == null", null);
            shareData.LJJIL = 20006;
            shareData.LJJIZ = "Network error";
            return false;
        }
        Integer numLIZ4 = c543730LEa.LIZ();
        if (numLIZ4 != null && numLIZ4.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            shareData.LJJIL = 20003;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("server_err_code:");
            C543730LEa c543730LEa2 = shareData.LJJIJLIJ;
            if (c543730LEa2 != null) {
                numLIZ3 = c543730LEa2.LIZ();
            } else {
                numLIZ3 = null;
            }
            sb.append(numLIZ3);
            sb.append("server_err_msg:");
            C543730LEa c543730LEa3 = shareData.LJJIJLIJ;
            if (c543730LEa3 != null) {
                strLIZIZ2 = c543730LEa3.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            sb.append(strLIZIZ2);
            shareData.LJJIZ = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkShareScopeResponse fail;errCode=");
            sb2.append(shareData.LJJIL);
            sb2.append(";errMsg=");
            sb2.append(shareData.LJJIZ);
            C535900KtF.LIZJ("SHARE_ShareFromH5Handler", StringBuilderCache.release(sb2), null);
            return false;
        }
        C543730LEa c543730LEa4 = shareData.LJJIJLIJ;
        if (c543730LEa4 != null && (c0lg2LJ = c543730LEa4.LJ()) != null && (c0lgaLJI = c0lg2LJ.LJI()) != null && (c0lg6LJ = c0lgaLJI.LJ()) != null && (mapLIZ = c0lg6LJ.LIZ()) != null && Intrinsics.areEqual(mapLIZ.get(this.LIZIZ), Boolean.TRUE)) {
            C543730LEa c543730LEa5 = shareData.LJJIJLIJ;
            if (c543730LEa5 != null && (c0lg2LJ2 = c543730LEa5.LJ()) != null) {
                C544230LFy c544230LFyLJII = c0lg2LJ2.LJII();
                if (c544230LFyLJII != null && (c544240LFzLJ3 = c544230LFyLJII.LJ()) != null && Intrinsics.areEqual(c544240LFzLJ3.LJ(), Boolean.TRUE)) {
                    return true;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("verify signature fail=");
                C544230LFy c544230LFyLJII2 = c0lg2LJ2.LJII();
                if (c544230LFyLJII2 != null && (c544240LFzLJ2 = c544230LFyLJII2.LJ()) != null) {
                    numLIZ = c544240LFzLJ2.LIZ();
                } else {
                    numLIZ = null;
                }
                sb3.append(numLIZ);
                sb3.append(" msg=");
                C544230LFy c544230LFyLJII3 = c0lg2LJ2.LJII();
                if (c544230LFyLJII3 != null && (c544240LFzLJ = c544230LFyLJII3.LJ()) != null) {
                    strLIZIZ3 = c544240LFzLJ.LIZIZ();
                }
                sb3.append(strLIZIZ3);
                C535900KtF.LJ("SHARE_ShareFromH5Handler", StringBuilderCache.release(sb3));
                C544230LFy c544230LFyLJII4 = c0lg2LJ2.LJII();
                if (c544230LFyLJII4 != null && (numLIZ2 = c544230LFyLJII4.LIZ()) != null) {
                    iIntValue = numLIZ2.intValue();
                } else {
                    iIntValue = 20027;
                }
                shareData.LJJIL = iIntValue;
                C544230LFy c544230LFyLJII5 = c0lg2LJ2.LJII();
                if (c544230LFyLJII5 == null || (strLIZIZ = c544230LFyLJII5.LIZIZ()) == null) {
                    strLIZIZ = "verify signature fail";
                }
                shareData.LJJIZ = strLIZIZ;
            }
            return false;
        }
        shareData.LJJIL = 20003;
        shareData.LJJIZ = "Not enough permissions to operation.";
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("checkShareScopeResponse fail;errCode=");
        sb4.append(shareData.LJJIL);
        sb4.append(";errMsg=");
        sb4.append(shareData.LJJIZ);
        sb4.append(" checkScope=");
        sb4.append(this.LIZIZ);
        C535900KtF.LIZJ("SHARE_ShareFromH5Handler", StringBuilderCache.release(sb4), null);
        return false;
    }

    @Override // X.C0LDA
    public final void LJIIJJI(Bundle extra, C0LFF shareData) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        ShareContext shareContextLJII = shareData.LJII();
        if (shareContextLJII != null) {
            extra.putSerializable("open_platform_share_context", shareContextLJII);
        }
    }
}
