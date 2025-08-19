package com.ss.android.ugc.aweme.music.presenter.preload;

import X.C0M1M;
import X.C1233480i5v;
import X.C1304150jvu;
import X.C1337570kno;
import X.InterfaceC1882210yyG;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.music.api.MusicAwemeApi;
import com.ss.android.ugc.aweme.music.model.MusicAwemeList;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentDataProxy;
import com.ss.android.ugc.aweme.music.utils.MusicPageReqUtils;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicAwemeListNetPreload implements InterfaceC1882210yyG<Object, Unit> {
    @Override // X.InterfaceC1882230yyI
    public boolean enable(Bundle bundle) {
        return true;
    }

    @Override // X.InterfaceC1882210yyG
    public C1233480i5v getPreloadStrategy() {
        return C0M1M.LIZ();
    }

    @Override // X.InterfaceC1882210yyG
    public boolean handleException(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // X.InterfaceC1882210yyG
    public /* bridge */ /* synthetic */ Unit preload(Bundle bundle, Function1<? super Class<Object>, ? extends Object> function1) {
        preload2(bundle, function1);
        return Unit.INSTANCE;
    }

    /* renamed from: preload, reason: avoid collision after fix types in other method */
    public void preload2(Bundle bundle, Function1<? super Class<Object>, ? extends Object> create) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(create, "create");
        try {
            MusicDetailFragmentDataProxy.Companion.getClass();
            MusicAwemeList musicAwemeListLIZ = MusicAwemeApi.LIZ(MusicPageReqUtils.LIZIZ(C1337570kno.LIZIZ(bundle)));
            Intrinsics.checkNotNullExpressionValue(musicAwemeListLIZ, "queryMusicAwemeList(...)");
            C1304150jvu.LIZ(musicAwemeListLIZ);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.pre.pre1.mus93", "pre", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "MusicAwemeListNetPreload preload error");
        }
    }
}
