package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C426490GhA;
import X.C429090GlM;
import X.InterfaceC426510GhC;
import android.content.Context;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.viewSticker.ViewStickerRestoreMgr;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ViewStickerRestoreHandler implements InterfaceC426510GhC {
    public final ViewStickerRestoreMgr LIZ;
    public Disposable LIZIZ;

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
        LJ();
    }

    public final void LJ() {
        Disposable disposable;
        Disposable disposable2 = this.LIZIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZIZ) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public ViewStickerRestoreHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new ViewStickerRestoreMgr();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016e  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    @Override // X.InterfaceC426510GhC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C429090GlM LIZ(X.C426490GhA r10) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.ViewStickerRestoreHandler.LIZ(X.0GhA):X.0GlM");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(C426490GhA params, Function1<? super Integer, Unit> progressCallback) {
        List arrayList;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        Object obj = params.LJ.get("view_sticker_restore_list");
        if (!(obj instanceof List) || (arrayList = (List) obj) == null) {
            arrayList = new ArrayList();
        }
        DraftMobUtils.LJIILIIL(params.LIZ, false, "ViewSticker", null);
        C429090GlM c429090GlM = (C429090GlM) Single.create(new ViewStickerRestoreHandler$downloadResource$result$1(this, progressCallback, params, arrayList)).blockingGet();
        DraftMobUtils.LJIILIIL(params.LIZ, true, "ViewSticker", null);
        Intrinsics.checkNotNull(c429090GlM);
        return c429090GlM;
    }
}
