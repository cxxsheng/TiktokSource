package com.ss.android.ugc.aweme.music.tools.download;

import X.AbstractC1633080sUR;
import X.C1337870koI;
import X.C1343670kxe;
import X.C1343680kxf;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.shortvideo.model.ReuseMobParamModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS1S1600000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicAndEffectDownload__MusicAndEffectDownloadExtensionKt$provideEffectDownloadObservable$1<T> implements ObservableOnSubscribe {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ Effect LIZIZ;
    public final /* synthetic */ ReuseMobParamModel LIZJ;
    public final /* synthetic */ Context LIZLLL;
    public final /* synthetic */ Map<String, String> LJ;
    public final /* synthetic */ AbstractC1633080sUR<C1343670kxe> LJFF;

    public MusicAndEffectDownload__MusicAndEffectDownloadExtensionKt$provideEffectDownloadObservable$1(Context context, ReuseMobParamModel reuseMobParamModel, Effect effect, PublishSubject publishSubject, String str, Map map) {
        this.LIZ = str;
        this.LIZIZ = effect;
        this.LIZJ = reuseMobParamModel;
        this.LIZLLL = context;
        this.LJ = map;
        this.LJFF = publishSubject;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<C1343680kxf> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (TextUtils.isEmpty(this.LIZ)) {
            LIZ(emitter, this.LIZJ, this.LIZIZ, new ExceptionResult(-1));
        } else {
            C1337870koI.LIZ(new ALambdaS1S1600000_28(this.LIZIZ, (Effect) this.LIZLLL, (Context) this.LIZ, (String) this.LJ, (Map<String, String>) this.LJFF, (AbstractC1633080sUR<C1343670kxe>) emitter, (ObservableEmitter<C1343680kxf>) this.LIZJ, (ReuseMobParamModel) 0));
        }
    }

    public static final void LIZIZ(ObservableEmitter<C1343680kxf> observableEmitter, ReuseMobParamModel reuseMobParamModel, Effect effect) {
        observableEmitter.onNext(new C1343680kxf(null, null, null, null, effect, 100, null, 79));
        observableEmitter.onComplete();
        if (reuseMobParamModel != null) {
            reuseMobParamModel.setDownloadEffectDuration(System.currentTimeMillis() - reuseMobParamModel.getStartPreloadTime());
        }
    }

    public static final void LIZ(ObservableEmitter<C1343680kxf> observableEmitter, ReuseMobParamModel reuseMobParamModel, Effect effect, ExceptionResult exceptionResult) {
        observableEmitter.onNext(new C1343680kxf(null, null, null, null, effect, -103, exceptionResult, 15));
        observableEmitter.onComplete();
        if (reuseMobParamModel != null) {
            reuseMobParamModel.setDownloadEffectDuration(-1L);
        }
    }
}
