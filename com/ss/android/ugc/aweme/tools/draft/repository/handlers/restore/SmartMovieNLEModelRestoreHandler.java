package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C426490GhA;
import X.C429090GlM;
import X.InterfaceC426510GhC;
import Y.AOSubscribeS48S0201000_18;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.smartmovie.SmartMovieHelper;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.ugc.android.davinciresource.jni.DAVLogLevel;
import com.ss.ugc.android.davinciresource.jni.DAVLogger;
import com.ss.ugc.android.davinciresource.jni.DAVLoggerFunc;
import com.ss.ugc.android.davinciresource.jni.DAVNetworkClientDelegateWrapper;
import com.ss.ugc.android.davinciresource.jni.DAVUnZipFunc;
import com.ss.ugc.android.davinciresource.jni.DAVUnZipper;
import com.ss.ugc.android.davinciresource.jni.IDAVHTTPClientDelegateWrapper;
import io.reactivex.Observable;
import java.io.FileReader;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class SmartMovieNLEModelRestoreHandler implements InterfaceC426510GhC {
    public final Context LIZ;

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public SmartMovieNLEModelRestoreHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Ref.IntRef intRef = new Ref.IntRef();
        try {
            Lazy lazy = SmartMovieHelper.LIZ;
            Observable observableCreate = Observable.create(new AOSubscribeS48S0201000_18(LJ(params), 0, new ALambdaS888S0100000_4(intRef, 750), 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Result.m1866constructorimpl((Pair) observableCreate.blockingFirst());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.res3.sma31", "chres2val3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (intRef.element == 0) {
            return C429090GlM.LJI;
        }
        return C429090GlM.LJII;
    }

    public final NLEModel LJ(C426490GhA c426490GhA) throws Throwable {
        FileReader fileReader;
        String text;
        Lazy lazy = SmartMovieHelper.LIZ;
        Context context = this.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("NLEEditorJni");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("DavinciResourceJni");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("NLEResourcesDAVJni");
        DAVNetworkClientDelegateWrapper.setHttpClientWrapper((IDAVHTTPClientDelegateWrapper) SmartMovieHelper.LIZ.getValue());
        DAVLogger.obtain().setDelegate((DAVLoggerFunc) SmartMovieHelper.LIZIZ.getValue());
        DAVUnZipper.setUnZipper((DAVUnZipFunc) SmartMovieHelper.LIZJ.getValue());
        DAVLogger.obtain().setLogLevel(DAVLogLevel.LEVEL_VERBOSE);
        String strLJLILLLLZI = c426490GhA.LIZ.LJLILLLLZI();
        if (strLJLILLLLZI != null && strLJLILLLLZI.length() > 0) {
            text = c426490GhA.LIZ.LJLILLLLZI();
        } else {
            String strLJLIIIL = c426490GhA.LIZ.LJLIIIL();
            Intrinsics.checkNotNullExpressionValue(strLJLIIIL, "getNLEDraftPath(...)");
            FileReader fileReader2 = null;
            try {
                try {
                    fileReader = new FileReader(strLJLIIIL);
                } catch (IOException e) {
                    e = e;
                }
            } finally {
                th = th;
                if (fileReader == null) {
                }
                fileReader.close();
                throw th;
            }
            try {
                text = TextStreamsKt.readText(fileReader);
                fileReader.close();
            } catch (IOException e2) {
                e = e2;
                fileReader2 = fileReader;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.ut.FileUtils", "reaffi", "java/io/IOException", ProfileManager.VERSION);
                throw e;
            } catch (Throwable th) {
                th = th;
                fileReader.close();
                throw th;
            }
        }
        NLEEditor nLEEditor = new NLEEditor();
        nLEEditor.LJIILIIL(text);
        NLEModel nLEModelLJIIIZ = nLEEditor.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        return nLEModelLJIIIZ;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(C426490GhA params, Function1<? super Integer, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        DraftMobUtils.LJIILIIL(params.LIZ, false, "SmartMovieNLEModel", null);
        try {
            Lazy lazy = SmartMovieHelper.LIZ;
            Observable observableCreate = Observable.create(new AOSubscribeS48S0201000_18(LJ(params), 3, null, 1));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Result.m1866constructorimpl((Pair) observableCreate.blockingFirst());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.rep.han1.res3.sma31", "dowres2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        DraftMobUtils.LJIILIIL(params.LIZ, true, "SmartMovieNLEModel", null);
        return C429090GlM.LJI;
    }
}
