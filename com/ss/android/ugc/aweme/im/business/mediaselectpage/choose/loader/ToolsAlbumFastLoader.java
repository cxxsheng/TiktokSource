package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader;

import X.C0M7E;
import X.C0M7H;
import X.C0M7T;
import X.C0M7U;
import X.C0M7V;
import X.C0M7W;
import X.C1748690vUu;
import X.C459910Hty;
import X.C566920M5f;
import X.C567150M6c;
import X.C567170M6e;
import X.InterfaceC1728130uxk;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.abtest.QueryMediaType;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum.AlbumQuickSendLogic;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ToolsAlbumFastLoader implements InterfaceC1728130uxk {
    public final Fragment LIZ;
    public final MediaChooseViewModel2 LIZIZ;
    public boolean LIZJ;
    public final String LIZLLL;
    public Uri LJ;
    public C0M7E LJFF;
    public Disposable LJI;

    @Override // X.InterfaceC1728130uxk
    public final void onCreate() {
    }

    @Override // X.InterfaceC1728130uxk
    public final void onResume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append(" onResume ");
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        if (this.LIZJ) {
            this.LIZJ = false;
            LIZIZ();
        }
    }

    @Override // X.InterfaceC1728130uxk
    public final void tg() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append(" onMultiPanelClose: do nothing ");
        C566920M5f.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1728130uxk
    public final void vg() {
        this.LJFF = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append(" setCallback ");
        C566920M5f.LIZ(StringBuilderCache.release(sb));
    }

    public final void LIZIZ() {
        NextLiveData<Boolean> nextLiveData;
        boolean zBooleanValue;
        if (!ImAlbumRefactorExp.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL);
            sb.append(" updateChangeData !enable");
            C566920M5f.LIZ(StringBuilderCache.release(sb));
            return;
        }
        IMExtKt.LJIJJLI(new ALambdaS844S0100000_13(this, 462), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e = exc;
                Intrinsics.checkNotNullParameter(e, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return Unit.INSTANCE;
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZLLL);
        sb2.append(" updateChangeData start");
        C566920M5f.LIZ(StringBuilderCache.release(sb2));
        if (ImMediaDataSetting.LIZIZ().LJ()) {
            C0M7W c0m7w = C0M7T.LIZ;
            C0M7T.LIZ("onMediaDataChange-fast");
        } else {
            C0M7W c0m7w2 = C0M7T.LIZ;
            C0M7T.LJ();
        }
        LIZ("im_fast_album_media_change");
        MediaChooseViewModel2 mediaChooseViewModel2 = this.LIZIZ;
        if (mediaChooseViewModel2 != null && (nextLiveData = mediaChooseViewModel2.q) != null) {
            Boolean value = nextLiveData.getValue();
            if (value != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = false;
            }
            nextLiveData.setValue(Boolean.valueOf(!zBooleanValue));
        }
    }

    @Override // X.InterfaceC1728130uxk
    public final void onDestroy() {
        this.LJFF = null;
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        C0M7W c0m7w = C0M7T.LIZ;
        if (ImAlbumRefactorExp.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImMediaDataManager");
            sb.append(" clearCacheDataWhenExitChat");
            C566920M5f.LIZ(StringBuilderCache.release(sb));
            C567170M6e c567170M6e = C0M7T.LIZ.LIZ;
            c567170M6e.getClass();
            C566920M5f.LIZ("clearCacheDataWhenExitChat start");
            c567170M6e.LIZIZ.LIZJ();
            synchronized (C0M7H.LIZ) {
                ((ArrayList) C0M7H.LIZIZ).clear();
            }
            C567150M6c c567150M6c = c567170M6e.LIZ;
            c567150M6c.getClass();
            List<MediaModel> listLJFF = c567150M6c.LJFF(QueryMediaType.All);
            c567150M6c.LIZJ();
            if (C1748690vUu.LIZIZ(listLJFF)) {
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.take(listLJFF, ImMediaDataSetting.LIZ().LIZIZ()));
                c567150M6c.LIZ(QueryMediaType.All, c567150M6c.LIZIZ, mutableList);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("clearCacheDataWhenExitChat allAlbumList ");
                sb2.append(listLJFF.size());
                sb2.append(" leftMediaModelList ");
                sb2.append(mutableList.size());
                C566920M5f.LIZ(StringBuilderCache.release(sb2));
            }
        }
    }

    public final void LIZ(final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMediaData start ");
        sb.append(str);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0M7W c0m7w = C0M7T.LIZ;
        this.LJI = C0M7T.LIZLLL(this.LIZ, new Function1<C567150M6c, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.ToolsAlbumFastLoader$loadMediaData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C567150M6c c567150M6c) {
                C567150M6c it = c567150M6c;
                Intrinsics.checkNotNullParameter(it, "it");
                List<MediaModel> listLJFF = it.LJFF(QueryMediaType.All);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.this$0.LIZLLL);
                sb2.append(" loadMediaData end, cost ");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                sb2.append(" media size: ");
                sb2.append(listLJFF.size());
                sb2.append(' ');
                C566920M5f.LIZ(StringBuilderCache.release(sb2));
                C0M7E c0m7e = this.this$0.LJFF;
                if (c0m7e != null) {
                    c0m7e.LIZ(listLJFF);
                }
                ToolsAlbumFastLoader toolsAlbumFastLoader = this.this$0;
                String str2 = str;
                toolsAlbumFastLoader.getClass();
                PhotoPermissionChecker.newInstance().getClass();
                PhotoPermissionChecker.LIZLLL();
                C0M7V c0m7v = it.LIZLLL;
                if (c0m7v != null) {
                    boolean z = c0m7v.LIZ;
                    if (c0m7v.LJIIJ) {
                        c0m7v.LJIIJ = !z;
                        c0m7v.LJIILJJIL = c0m7v.LJIILJJIL;
                        C0M7U.LIZIZ(c0m7v, str2);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC1728130uxk
    public final void sg(Uri uri) {
        this.LJ = uri;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append(" onAlbumChanged ");
        sb.append(uri);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        if (C459910Hty.LIZ()) {
            LIZIZ();
        } else {
            this.LIZJ = true;
        }
    }

    public ToolsAlbumFastLoader(Fragment fragment, MediaChooseViewModel2 mediaChooseViewModel2) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = mediaChooseViewModel2;
        this.LIZLLL = "ToolsLoader-fast";
    }

    @Override // X.InterfaceC1728130uxk
    public final void ug(AlbumQuickSendLogic.AnonymousClass1 anonymousClass1, AlbumQuickSendLogic.AnonymousClass2 anonymousClass2, boolean z) {
        this.LJFF = anonymousClass2;
        LIZ("im_fast_album");
    }
}
