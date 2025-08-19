package com.ss.android.ugc.aweme.tools.draft.service;

import X.C0GFS;
import X.C0LKZ;
import X.C1G59;
import X.C545340LKf;
import X.C545480LKt;
import X.C701580RXd;
import X.C701690RXo;
import X.InterfaceC679930Qey;
import Y.AActionS576S0100000_12;
import Y.ACListenerS46S0100000_9;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import Y.AOSubscribeS83S1100000_12;
import android.app.Activity;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMusicHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS44S1300000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class DraftToRecordNavigator {
    public final int LIZ;
    public final AVMusic LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final Pair<Music, Music> LJ;
    public final Integer LJFF;
    public Disposable LJI;
    public final String LJII;
    public boolean LJIIIIZZ;

    public static String LIZIZ(String str) {
        List listSplit$default;
        if (str != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && !listSplit$default.isEmpty()) {
            return (String) CollectionsKt___CollectionsKt.last(listSplit$default);
        }
        return "";
    }

    public final void LIZ(Context context, Map<String, String> map) {
        Observable<C545340LKf> observableJust;
        Observable observableOnErrorReturn;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().checkIsAlreadyPublished(context)) {
            return;
        }
        if (ActivityStack.isAppBackGround()) {
            C1G59.LJIILIIL(C0GFS.LIZIZ, "app is running background");
            return;
        }
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS46S0100000_9(this, 42);
        creativeStyleProgressBuilder.LIZ.LIZJ = context.getString(R.string.__res_0x7f11854f);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1011, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        if (map != null) {
            map.get("enter_from");
        }
        C701690RXo.LJ().LJI(this.LIZIZ, false);
        AVMusic aVMusic = this.LIZIZ;
        if (aVMusic != null) {
            observableJust = DraftMusicHelper.LIZ(context, aVMusic, interfaceC679930QeyLIZ);
        } else {
            observableJust = Observable.just(new C545340LKf(null, null, null, null));
            Intrinsics.checkNotNull(observableJust);
        }
        String strLIZIZ = LIZIZ(this.LIZLLL);
        if (strLIZIZ.length() == 0) {
            observableOnErrorReturn = Observable.just(new C545480LKt(null, null));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "just(...)");
        } else {
            observableOnErrorReturn = Observable.create(new AOSubscribeS83S1100000_12(context, strLIZIZ, 4)).onErrorReturn(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(864), 40));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
        }
        this.LJI = Observable.zip(observableJust, observableOnErrorReturn, new BiFunction() { // from class: X.0LKd
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                C545340LKf t2 = (C545340LKf) obj;
                C545480LKt u = (C545480LKt) obj2;
                Intrinsics.checkNotNullParameter(t2, "t");
                Intrinsics.checkNotNullParameter(u, "u");
                return new C0LKZ(t2, u);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS576S0100000_12(interfaceC679930QeyLIZ, 8)).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS235S0300000_12(context, (Context) this, (DraftToRecordNavigator) map, (Map<String, String>) 85), 105), new AConsumerS99S0100000_12((Function1) AFLambdaS356S0000000_4.get$arr$(608), 105));
    }

    public final void LIZJ(final Context context, C0LKZ c0lkz, Map<String, String> map) {
        String str;
        C545340LKf c545340LKf;
        C0GFS c0gfs = C0GFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toVideoActivity() called with: context = [ ], path = [ ");
        if (c0lkz != null && (c545340LKf = c0lkz.LIZ) != null) {
            str = c545340LKf.LIZJ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("], musicStart = [");
        sb.append(this.LIZJ);
        sb.append(']');
        C1G59.LIZJ(c0gfs, StringBuilderCache.release(sb));
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        CreativeMonitorExperiment.LJII("shoot", new ALambdaS44S1300000_12(string, (String) this, (DraftToRecordNavigator) c0lkz, (C0LKZ) map, (Map<String, String>) 25));
        final Creation creation = CreationDslKt.creation(new ALambdaS44S1300000_12(this, (DraftToRecordNavigator) c0lkz, (C0LKZ) string, (String) map, (Map<String, String>) 24));
        C701580RXd.LIZ = null;
        C701690RXo.LJ().LIZLLL = null;
        C701690RXo.LJ().LJFF = null;
        IExternalService iExternalServiceEnsureReady = IExternalService.Companion.ensureReady();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("recordFromType:");
        sb2.append(this.LIZ);
        iExternalServiceEnsureReady.asyncService(StringBuilderCache.release(sb2), new IExternalService.ServiceLoadCallback() { // from class: X.0GbE
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                if (context instanceof Activity) {
                    IComposerService iComposerServiceComposerService = service.uiService().composerService();
                    Context context2 = context;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    CameraComposer camera = creation.getCamera();
                    Intrinsics.checkNotNull(camera);
                    iComposerServiceComposerService.startCamera((Activity) context2, camera, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getAlbum(), creation.getCallback());
                    return;
                }
                service.uiService().recordService().startRecord(context, creation);
            }
        });
    }

    public /* synthetic */ DraftToRecordNavigator(AVMusic aVMusic, Integer num, String str, Pair pair, String str2, int i) {
        this(1, (i & 2) != 0 ? null : aVMusic, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : pair, null, (i & 64) == 0 ? str2 : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DraftToRecordNavigator(int i, AVMusic aVMusic, Integer num, String str, Pair<? extends Music, ? extends Music> pair, Integer num2, String str2) {
        this.LIZ = i;
        this.LIZIZ = aVMusic;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = pair;
        this.LJFF = num2;
        this.LJII = (str2 == null || StringsKt__StringsKt.isBlank(str2)) ? "direct_shoot" : str2;
    }
}
