package com.ss.android.ugc.aweme.music.presenter.preload;

import X.C0M1M;
import X.C1233480i5v;
import X.C1304150jvu;
import X.C1336510km6;
import X.C1337570kno;
import X.C1338880kpv;
import X.InterfaceC1882210yyG;
import Y.AConsumerS115S0100000_28;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.music.api.MusicDetailApi;
import com.ss.android.ugc.aweme.music.api.MusicDetailApiCacheHelper;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.MusicDetailModel;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentDataProxy;
import com.ss.android.ugc.aweme.music.utils.MusicPageReqUtils;
import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicDetailNetPreload implements InterfaceC1882210yyG<Object, Unit> {
    public static final C1336510km6 Companion = new Object() { // from class: X.0km6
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
        Intrinsics.checkNotNullParameter(create, "create");
        try {
            MusicDetailFragmentDataProxy.Companion.getClass();
            musicDetailFragmentDataLIZIZ = C1337570kno.LIZIZ(bundle);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.pre.pre1.mus53", "pre", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (TextUtils.isEmpty(musicDetailFragmentDataLIZIZ.getMusicId()) && !TextUtils.isEmpty(musicDetailFragmentDataLIZIZ.getPartnerMusicId())) {
            MusicDetail musicDetailLJIIJJI = MusicDetailModel.LJIIJJI(musicDetailFragmentDataLIZIZ.getPartnerMusicId(), musicDetailFragmentDataLIZIZ.getPartnerName(), 1);
            Intrinsics.checkNotNullExpressionValue(musicDetailLJIIJJI, "sendMusicDetailRequest(...)");
            C1304150jvu.LIZ(musicDetailLJIIJJI);
            return;
        }
        if (musicDetailFragmentDataLIZIZ.isMultiDetail()) {
            C1338880kpv c1338880kpvLIZJ = MusicPageReqUtils.LIZJ(musicDetailFragmentDataLIZIZ, null);
            Object value = MusicDetailApiCacheHelper.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((MusicDetailApi.DetailApi) value).queryMusicMultiDetail(c1338880kpvLIZJ.LJ()).subscribe(new AConsumerS115S0100000_28((Function1) AFLambdaS386S0000000_28.get$arr$(91), 66), new AConsumerS115S0100000_28((Function1) AFLambdaS377S0000000_19.get$arr$(402), 66));
            return;
        }
        MusicDetail musicDetailLJIIJJI2 = MusicDetailModel.LJIIJJI(MusicPageReqUtils.LIZJ(musicDetailFragmentDataLIZIZ, null));
        Intrinsics.checkNotNullExpressionValue(musicDetailLJIIJJI2, "sendMusicDetailRequest(...)");
        C1304150jvu.LIZ(musicDetailLJIIJJI2);
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "MusicDetailNetPreload preload error");
        }
    }
}
