package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1208;
import X.AnonymousClass1258;
import X.C12CK;
import X.C197524129v;
import Y.AConsumerS126S0100000_39;
import Y.AFunctionS471S0100000_39;
import com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GamePackageScriptHelper extends AbstractC197420125v {
    public final String c;
    public CompositeDisposable d;
    public BehaviorSubject<List<C197524129v>> e;
    public final BehaviorSubject<Boolean> f;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        this.d.dispose();
        this.e.onComplete();
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        this.d.dispose();
        this.e.onComplete();
        this.d = new CompositeDisposable();
        BehaviorSubject<List<C197524129v>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.e = behaviorSubjectCreate;
        this.f.onNext(Boolean.FALSE);
        LJIIJ(this.a.LJJII);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamePackageScriptHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = "GamePackageScriptHelper";
        this.d = new CompositeDisposable();
        BehaviorSubject<List<C197524129v>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.e = behaviorSubjectCreate;
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.f = behaviorSubjectCreateDefault;
    }

    public final void LJIIJ(String str) {
        AnonymousClass1208.LIZ(((LiveCloudGameApi) C12CK.LIZ().LIZIZ(LiveCloudGameApi.class)).getGamePackageScript("https://cgp.snssdk.com/game_query/game_script/query", str).subscribeOn(Schedulers.io()).map(new AFunctionS471S0100000_39((Function1) new ALambdaS164S1100000_39(this, str, 17), 17)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 410), 110), new AConsumerS126S0100000_39((Function1) new ALambdaS164S1100000_39(this, str, 18), 110)), this.d);
    }
}
