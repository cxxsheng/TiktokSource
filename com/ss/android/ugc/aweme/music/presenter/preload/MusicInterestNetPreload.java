package com.ss.android.ugc.aweme.music.presenter.preload;

import X.C0M1M;
import X.C1233480i5v;
import X.C1336470km2;
import X.C1337570kno;
import X.InterfaceC1882210yyG;
import Y.AConsumerS115S0100000_28;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.music.api.MusicInterestRequestUtil;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentDataProxy;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class MusicInterestNetPreload implements InterfaceC1882210yyG<Object, Unit> {
    public static final C1336470km2 Companion = new Object() { // from class: X.0km2
    };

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
        MusicDetailFragmentData musicDetailFragmentDataLIZIZ;
        String musicId;
        String string;
        Intrinsics.checkNotNullParameter(create, "create");
        try {
            MusicDetailFragmentDataProxy.Companion.getClass();
            musicDetailFragmentDataLIZIZ = C1337570kno.LIZIZ(bundle);
            musicId = musicDetailFragmentDataLIZIZ.getMusicId();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.pre.pre1.mus58", "pre", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (musicId != null && (string = StringsKt__StringsKt.trim((CharSequence) musicId).toString()) != null && string.length() != 0) {
            objCreateFailure = MusicInterestRequestUtil.LIZ(musicDetailFragmentDataLIZIZ, string).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(92), 67), new AConsumerS115S0100000_28((Function1) AFLambdaS377S0000000_19.get$arr$(403), 67));
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "MusicInterestNetPreload preload error");
            }
        }
    }
}
