package com.ss.android.ugc.aweme.live_ad.room.widget;

import X.AbstractC1627750sLq;
import X.AbstractC21550019Ff;
import X.C1544500qBZ;
import X.C1627450sLM;
import X.C19G1;
import X.C21550119Fg;
import X.C21550519Fk;
import X.C21551219Fr;
import X.C21551419Ft;
import X.C21551819Fx;
import X.C2226908hE;
import X.C672070QHq;
import X.C945650abg;
import X.InterfaceC1627490sLQ;
import X.InterfaceC21551719Fw;
import Y.AConsumerS131S0100000_44;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CommerceLotteryIconModel extends AbstractC1627750sLq<AbstractC21550019Ff> implements InterfaceC21551719Fw {
    public final Context f;
    public final BehaviorSubject<IRoomState> g;
    public final Lazy h;

    @Override // X.AbstractC1627750sLq, X.InterfaceC1627770sLs
    public final Context getContext() {
        return this.f;
    }

    @Override // X.AbstractC1627750sLq, com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void onDestroy() {
        Intrinsics.checkNotNullParameter(this, "listener");
        List<InterfaceC21551719Fw> list = C21551419Ft.LJ;
        ((ArrayList) list).remove(this);
        C21551419Ft.LIZ = C21550119Fg.LIZ;
        C21551419Ft.LIZLLL = false;
        C21551419Ft.LIZIZ = null;
        ((ArrayList) list).clear();
    }

    @Override // X.AbstractC1627750sLq
    public final void LJJIIJ() {
        LJII(C21551419Ft.LIZ);
        ((ArrayList) C21551419Ft.LJ).add(this);
        Disposable disposableSubscribe = this.g.hide().subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(this, 154), 60));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        LJIJI(disposableSubscribe);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void onClick() {
        C21550519Fk c21550519Fk;
        C21551219Fr c21551219Fr;
        AbstractC21550019Ff currentState = getCurrentState();
        String strLJIIIIZZ = null;
        if ((currentState instanceof C21550519Fk) && (c21550519Fk = (C21550519Fk) currentState) != null && (c21551219Fr = c21550519Fk.LIZ) != null) {
            strLJIIIIZZ = c21551219Fr.LJIIIIZZ();
        }
        if (!TextUtils.isEmpty(strLJIIIIZZ)) {
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                iAppLogDepend.onEventV3Map("livesdk_click_lottery", C21551419Ft.LIZIZ());
            }
            LiveOuterService.LLLLLLIL().getLive().handleSchema(this.f, Uri.parse(strLJIIIIZZ));
        }
    }

    @Override // X.InterfaceC21551719Fw
    public final void LJJI(AbstractC21550019Ff curState) {
        Intrinsics.checkNotNullParameter(curState, "curState");
        LJII(curState);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final InterfaceC1627490sLQ LJIIIIZZ(Object state) {
        Intrinsics.checkNotNullParameter(state, "state");
        IRoomState value = this.g.getValue();
        if ((value != null && !value.isPortrait()) || !(state instanceof C21550519Fk)) {
            return null;
        }
        return (InterfaceC1627490sLQ) this.h.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommerceLotteryIconModel(Context context, BehaviorSubject<IRoomState> roomStateSubject) {
        super(C21550119Fg.LIZ, 27);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomStateSubject, "roomStateSubject");
        this.f = context;
        this.g = roomStateSubject;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 386));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final C1627450sLM LJIJJ(Object obj, Object obj2) {
        C2226908hE c2226908hE;
        String absolutePath;
        AbstractC21550019Ff state = (AbstractC21550019Ff) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!(state instanceof C21550519Fk)) {
            return null;
        }
        Context context = this.f;
        C21551219Fr c21551219Fr = ((C21550519Fk) state).LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (c21551219Fr != null && c21551219Fr.LIZ() == 2 && !CollectionUtils.isEmpty(c21551219Fr.LJ())) {
            C21551819Fx.LJIIIZ = c21551219Fr;
            C21551819Fx.LJI.clear();
            ArrayList<Integer> arrayList = C21551819Fx.LJIIIIZZ;
            if (!arrayList.isEmpty()) {
                DownloadServiceManager.INSTANCE.getDownloadService().cancelAll(arrayList);
                arrayList.clear();
            }
            C21551819Fx.LIZ = false;
            C21551219Fr c21551219Fr2 = C21551819Fx.LJIIIZ;
            if (c21551219Fr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDownloadComponent");
                c21551219Fr2 = null;
            }
            List<String> listLJ = c21551219Fr2.LJ();
            if (listLJ != null) {
                C21551819Fx.LJFF = listLJ.size();
                Iterator<T> it = listLJ.iterator();
                while (it.hasNext()) {
                    C21551819Fx.LJI.put(it.next(), new C19G1() { // from class: X.19G5
                    });
                }
            }
            C21551819Fx.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, "LotteryResource");
            C21551819Fx.LJ = DigestUtils.md5Hex(c21551219Fr.LJFF());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LotteryResource/");
            sb.append(C21551819Fx.LJ);
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, StringBuilderCache.release(sb)) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LotteryResource/");
                sb2.append(C21551819Fx.LJ);
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, StringBuilderCache.release(sb2));
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
                    absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath();
                } else {
                    absolutePath = null;
                }
                C21551819Fx.LIZLLL = absolutePath;
                C21551219Fr c21551219Fr3 = C21551819Fx.LJIIIZ;
                if (c21551219Fr3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDownloadComponent");
                    c21551219Fr3 = null;
                }
                List<String> listLJ2 = c21551219Fr3.LJ();
                if (listLJ2 != null) {
                    int i = 0;
                    for (String str : listLJ2) {
                        int i2 = i + 1;
                        String str2 = C21551819Fx.LIZLLL;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Picture");
                        sb3.append(i);
                        sb3.append(".jpg");
                        String strRelease = StringBuilderCache.release(sb3);
                        AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.19Fy
                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onProgress(DownloadInfo downloadInfo) {
                                super.onProgress(downloadInfo);
                            }

                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onStart(DownloadInfo downloadInfo) {
                                super.onStart(downloadInfo);
                                C21551819Fx.LIZ = true;
                            }

                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onSuccessed(DownloadInfo downloadInfo) {
                                super.onSuccessed(downloadInfo);
                                if (downloadInfo == null) {
                                    return;
                                }
                                C21551819Fx.LJI.put(downloadInfo.getUrl(), C19G4.LIZ);
                                Iterator<Integer> it2 = C21551819Fx.LJIIIIZZ.iterator();
                                int i3 = 0;
                                while (it2.hasNext()) {
                                    int i4 = i3 + 1;
                                    int iIntValue = it2.next().intValue();
                                    Integer num = (Integer) ((LinkedHashMap) C21551819Fx.LJII).get(downloadInfo.getUrl());
                                    if (num != null && iIntValue == num.intValue()) {
                                        C21551819Fx.LJIIIIZZ.remove(Integer.valueOf(i3));
                                    }
                                    i3 = i4;
                                }
                                if (C21551819Fx.LIZ()) {
                                    Iterator it3 = ((ArrayList) C21551819Fx.LJIIJ).iterator();
                                    while (it3.hasNext()) {
                                        ((C19G2) it3.next()).LIZ();
                                    }
                                    final File file = C21551819Fx.LIZJ;
                                    if (file != null && file.exists() && file.isDirectory() && file.listFiles().length >= 20) {
                                        Task.callInBackground(new Callable() { // from class: X.02Qy
                                            @Override // java.util.concurrent.Callable
                                            public final Object call() {
                                                File file2 = file;
                                                String str3 = C21551819Fx.LJ;
                                                if (file2 != null && str3 != null) {
                                                    Iterator it4 = ArrayIteratorKt.iterator(file2.listFiles());
                                                    while (it4.hasNext()) {
                                                        File file3 = (File) it4.next();
                                                        if (!Intrinsics.areEqual(file3.getName(), str3)) {
                                                            File[] fileArrListFiles = file3.listFiles();
                                                            String name = file3.getName();
                                                            Intrinsics.checkNotNull(fileArrListFiles);
                                                            if (fileArrListFiles.length == 0) {
                                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                                                            } else {
                                                                for (File file4 : fileArrListFiles) {
                                                                    file4.getName();
                                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
                                                                }
                                                                boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                                                                StringBuilder sb4 = StringBuilderCache.get();
                                                                sb4.append("删除文件夹是:");
                                                                sb4.append(name);
                                                                sb4.append(",删除结果为");
                                                                sb4.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                                                                StringBuilderCache.release(sb4);
                                                            }
                                                        }
                                                    }
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        });
                                    }
                                }
                            }

                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                String url;
                                super.onFailed(downloadInfo, baseException);
                                C21551819Fx.LIZIZ = true;
                                ConcurrentHashMap<String, C19G1> concurrentHashMap = C21551819Fx.LJI;
                                if (downloadInfo != null) {
                                    url = downloadInfo.getUrl();
                                } else {
                                    url = null;
                                }
                                concurrentHashMap.put(url, new C19G1() { // from class: X.19G3
                                });
                                Iterator it2 = ((ArrayList) C21551819Fx.LJIIJ).iterator();
                                while (it2.hasNext()) {
                                    ((C19G2) it2.next()).onFailed();
                                }
                            }
                        };
                        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str);
                        absDownloadTaskWith.name(strRelease);
                        absDownloadTaskWith.savePath(str2);
                        absDownloadTaskWith.monitorScene("photographed_together_download");
                        absDownloadTaskWith.retryCount(3);
                        absDownloadTaskWith.mainThreadListener(absDownloadListener);
                        int iDownload = absDownloadTaskWith.download();
                        C21551819Fx.LJII.put(str, Integer.valueOf(iDownload));
                        C21551819Fx.LJIIIIZZ.add(Integer.valueOf(iDownload));
                        i = i2;
                    }
                }
            }
        }
        if (Intrinsics.areEqual(obj2, state)) {
            return null;
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("livesdk_lottery_show", C21551419Ft.LIZIZ());
        }
        SmartImageView smartImageView = new SmartImageView(this.f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams(C672070QHq.LIZ(100), C672070QHq.LIZ(100)));
        smartImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        UrlModel urlModelLIZLLL = ((C21550519Fk) state).LIZ.LIZLLL();
        if (urlModelLIZLLL == null) {
            c2226908hE = new C2226908hE("", CollectionsKt__CollectionsKt.emptyList());
        } else {
            c2226908hE = new C2226908hE(urlModelLIZLLL.getUri(), urlModelLIZLLL.getUrlList());
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
        lightenImageRequestBuilderLoad.with(smartImageView.getContext());
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.autoPlayAnimations(false);
        lightenImageRequestBuilderLoad.intoImageView(smartImageView);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0a0p
            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                if (animatable instanceof AnimatedDrawable2) {
                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    final int frameCount = animatedDrawable2.getFrameCount();
                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0ZsO
                        public int a = -1;

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                            super.onAnimationStart(animatedDrawable22);
                            this.a = -1;
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i3) {
                            if (this.a <= i3 && i3 < frameCount - 1) {
                                this.a = i3;
                            } else {
                                if (animatedDrawable22 == null) {
                                    return;
                                }
                                animatedDrawable22.stop();
                            }
                        }
                    });
                }
                if (animatable != null) {
                    animatable.start();
                }
            }
        });
        return new C1627450sLM(smartImageView, 2400L, 4);
    }

    @Override // com.bytedance.android.livesdkapi.sti.framework.IIconModel
    public final void LJJII(Object obj, Object obj2, InterfaceC1627490sLQ interfaceC1627490sLQ) {
        String roomId;
        AbstractC21550019Ff abstractC21550019Ff = (AbstractC21550019Ff) obj;
        AbstractC21550019Ff curState = (AbstractC21550019Ff) obj2;
        Intrinsics.checkNotNullParameter(curState, "curState");
        if (curState instanceof C21550519Fk) {
            LJIIJ(((C21550519Fk) curState).LIZIZ - System.currentTimeMillis(), null, C21550119Fg.LIZ, null);
            return;
        }
        if (!(abstractC21550019Ff instanceof C21550519Fk) || !(curState instanceof C21550119Fg)) {
            return;
        }
        C21551419Ft.LIZJ(C21550119Fg.LIZ);
        Context context = this.f;
        C21550519Fk c21550519Fk = (C21550519Fk) abstractC21550019Ff;
        String strLJFF = c21550519Fk.LIZ.LJFF();
        IRoomState value = this.g.getValue();
        if (value != null) {
            roomId = value.getRoomId();
        } else {
            roomId = null;
        }
        C945650abg.LIZ(context, 0, c21550519Fk.LIZ.LJIIIZ(), strLJFF, roomId);
    }
}
