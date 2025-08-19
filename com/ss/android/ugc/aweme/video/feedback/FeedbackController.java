package com.ss.android.ugc.aweme.video.feedback;

import X.C0KUX;
import X.C659570PnE;
import X.InterfaceC373150EdK;
import Y.AConsumerS122S0100000_35;
import android.net.Uri;
import android.widget.ImageView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.playerkit.feedback.IFeedbackController;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class FeedbackController implements IFeedbackController {
    public final String TAG = "FeedbackController";
    public final Lazy compositeDisposable$delegate;
    public final Lazy feedbackApi$delegate;

    @Override // com.ss.android.ugc.playerkit.feedback.IFeedbackController
    public void release() {
        getCompositeDisposable().clear();
    }

    private final CompositeDisposable getCompositeDisposable() {
        return (CompositeDisposable) this.compositeDisposable$delegate.getValue();
    }

    public final FeedbackApi getFeedbackApi() {
        return (FeedbackApi) this.feedbackApi$delegate.getValue();
    }

    public FeedbackController() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.compositeDisposable$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS333S0000000_35.get$arr$(251));
        this.feedbackApi$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 310));
    }

    public final <T> T generatorAPI(Class<T> service, String host) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(host, "host");
        return (T) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(host).build().create(service);
    }

    @Override // com.ss.android.ugc.playerkit.feedback.IFeedbackController
    public void loadImageInto(String url, ImageView imageView) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.intoImageView(imageView);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // com.ss.android.ugc.playerkit.feedback.IFeedbackController
    public void loadImageInto(Uri uri, ImageView imageView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
        lightenImageRequestBuilderLIZJ.actualImageScaleType(ScaleType.CENTER_CROP);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(UnitUtils.dp2px(4.0d));
        lightenImageRequestBuilderLIZJ.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLIZJ.intoImageView(imageView);
        lightenImageRequestBuilderLIZJ.display();
    }

    @Override // com.ss.android.ugc.playerkit.feedback.IFeedbackController
    public void loadPlayHistories(int i, InterfaceC373150EdK<List<C659570PnE>> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        getCompositeDisposable().add(((RecentlyHistoryApi) generatorAPI(RecentlyHistoryApi.class, API_URL_PREFIX_SI)).getPadHistories(i, 0L, 0L).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS122S0100000_35(new ALambdaS909S0100000_25(callback, (InterfaceC373150EdK<List<C659570PnE>>) 223), 22), new AConsumerS122S0100000_35(new ALambdaS892S0100000_8(callback, (InterfaceC373150EdK<List<C659570PnE>>) 409), 22)));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f9  */
    @Override // com.ss.android.ugc.playerkit.feedback.IFeedbackController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void uploadImage(android.net.Uri r20, X.InterfaceC373150EdK<X.C0KUX> r21) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.video.feedback.FeedbackController.uploadImage(android.net.Uri, X.0EdK):void");
    }

    @Override // com.ss.android.ugc.playerkit.feedback.IFeedbackController
    public void submit(String str, String str2, String str3, List<C0KUX> list, InterfaceC373150EdK<Integer> interfaceC373150EdK) {
        String json;
        if (list == null) {
            json = null;
        } else {
            json = GsonProtectorUtils.toJson(new Gson(), list);
        }
        CompositeDisposable compositeDisposable = getCompositeDisposable();
        FeedbackApi feedbackApi = getFeedbackApi();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append('(');
        sb.append(str3);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        compositeDisposable.add(feedbackApi.submit(appContextManager.getAppId(), TeaAgent.getServerDeviceId(), TeaAgent.getInstallId(), appContextManager.getAppName(), appContextManager.getFeedbackAppKey(), appContextManager.getChannel(), "sim_radar_feedback", str, strRelease, 1, json).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS122S0100000_35(new ALambdaS481S0200000_8((List) list, (List<C0KUX>) interfaceC373150EdK, (InterfaceC373150EdK<Integer>) 111), 22), new AConsumerS122S0100000_35(new ALambdaS892S0100000_8(interfaceC373150EdK, (InterfaceC373150EdK<List<C659570PnE>>) 410), 22)));
    }
}
