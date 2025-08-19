package com.ss.android.ugc.aweme.tools.draftui.draftbox.utils;

import X.C2268221DjV;
import X.C2317371Fga;
import X.C545340LKf;
import X.C545480LKt;
import X.C701690RXo;
import X.InterfaceC679930Qey;
import Y.AActionS582S0100000_18;
import Y.ACListenerS46S0100000_9;
import Y.AConsumerS105S0100000_18;
import Y.AFunctionS451S0100000_18;
import Y.AOSubscribeS85S1100000_18;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMusicHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.AFLambdaS430S0000000_17;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes11.dex */
public final class ReopenRecordNavigator {
    public final Activity LIZ;
    public final VideoPublishEditModel LIZIZ;
    public final int LIZJ;
    public final AVMusic LIZLLL;
    public final Integer LJ;
    public final String LJFF;
    public Disposable LJI;

    public final void LIZ() {
        Intent intent = new Intent();
        intent.addFlags(335544320);
        Activity activity = this.LIZ;
        C2268221DjV.LIZ().getApplicationService().getClass();
        intent.setClass(activity, MainActivity.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.LIZ, intent);
    }

    public final void LIZIZ() {
        Observable<C545340LKf> observableJust;
        String str;
        Observable observableOnErrorReturn;
        List listSplit$default;
        if (!((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().checkIsAlreadyPublished(this.LIZ)) {
            LIZ();
            return;
        }
        if (ActivityStack.isAppBackGround()) {
            ToolsLogUtil.LIZLLL("app is running background, go to mainActivity.");
            LIZ();
            return;
        }
        if (this.LIZJ == 1) {
            if (!C2268221DjV.LIZ().LJIILLIIL().closeVideoRecordPage()) {
                ToolsLogUtil.LIZLLL("go to record failed, due to record page is recycled by system.");
                LIZ();
                return;
            } else {
                Class<? extends FragmentActivity> clsLIZJ = C2268221DjV.LIZ().LJLJJLL().LIZJ();
                if (clsLIZJ != null) {
                    C2317371Fga.LJJIJ.LIZ(clsLIZJ);
                }
            }
        }
        Activity activity = this.LIZ;
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ.LIZJ = this.LIZ.getString(R.string.__res_0x7f11854f);
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS46S0100000_9(this, 47);
        InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1011, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        C701690RXo.LJ().LJI(this.LIZLLL, false);
        AVMusic aVMusic = this.LIZLLL;
        if (aVMusic != null) {
            Activity activity2 = this.LIZ;
            Intrinsics.checkNotNull(aVMusic);
            observableJust = DraftMusicHelper.LIZ(activity2, aVMusic, interfaceC679930QeyLIZ);
        } else {
            observableJust = Observable.just(new C545340LKf(null, null, null, null));
            Intrinsics.checkNotNull(observableJust);
        }
        String str2 = this.LJFF;
        if (str2 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && !listSplit$default.isEmpty()) {
            str = (String) CollectionsKt___CollectionsKt.last(listSplit$default);
        } else {
            str = "";
        }
        if (str.length() == 0) {
            observableOnErrorReturn = Observable.just(new C545480LKt(null, null));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "just(...)");
        } else {
            observableOnErrorReturn = Observable.create(new AOSubscribeS85S1100000_18(this, str, 0)).onErrorReturn(new AFunctionS451S0100000_18(AFLambdaS375S0000000_18.get$arr$(183), 10));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
        }
        final AFLambdaS430S0000000_17 aFLambdaS430S0000000_17 = AFLambdaS430S0000000_17.get$arr$(9);
        this.LJI = Observable.zip(observableJust, observableOnErrorReturn, new BiFunction(aFLambdaS430S0000000_17) { // from class: X.0ThW
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS430S0000000_17, "function");
                this.LIZ = aFLambdaS430S0000000_17;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                return this.LIZ.invoke(obj, obj2);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS582S0100000_18(interfaceC679930QeyLIZ, 1)).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS901S0100000_17(this, 272), 38), new AConsumerS105S0100000_18((Function1) new ALambdaS893S0100000_9(this, 757), 38));
    }

    public ReopenRecordNavigator(Activity context, AwemeDraft draft, VideoPublishEditModel model, int i) {
        AVMusic aVMusicM967clone;
        int iLJJZZIII;
        Pair pair;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = context;
        this.LIZIZ = model;
        this.LIZJ = i;
        if (draft.LLJJIII()) {
            pair = new Pair(null, 0);
        } else {
            AVMusic aVMusicLJJZ = draft.LJJZ();
            if (aVMusicLJJZ != null) {
                aVMusicM967clone = aVMusicLJJZ.m967clone();
                if (aVMusicM967clone != null) {
                    aVMusicM967clone.setMusicPriority(99);
                    aVMusicM967clone.musicType = 1;
                    C701690RXo.LJ().LJI(aVMusicM967clone, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("toVideoRecord() called with: path = [");
                    sb.append(aVMusicM967clone.getPath());
                    sb.append("], context = [], musicModel = [");
                    sb.append(aVMusicM967clone);
                    sb.append("], start = [");
                    sb.append(draft.LJJZZIII());
                    sb.append(']');
                    CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
                    iLJJZZIII = draft.LJJZZIII();
                }
                pair = new Pair(aVMusicM967clone, Integer.valueOf(iLJJZZIII));
            } else {
                aVMusicM967clone = null;
            }
            iLJJZZIII = 0;
            pair = new Pair(aVMusicM967clone, Integer.valueOf(iLJJZZIII));
        }
        this.LIZLLL = (AVMusic) pair.getFirst();
        this.LJ = (Integer) pair.getSecond();
        String strLLFFF = draft.LLFFF();
        this.LJFF = (strLLFFF == null || StringsKt__StringsKt.isBlank(strLLFFF) || TextUtils.equals(strLLFFF, "0")) ? "" : strLLFFF;
    }
}
