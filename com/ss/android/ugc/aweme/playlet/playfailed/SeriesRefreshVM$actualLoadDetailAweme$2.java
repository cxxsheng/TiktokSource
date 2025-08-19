package com.ss.android.ugc.aweme.playlet.playfailed;

import X.C1680090tiG;
import X.C1691390u0U;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.exp.PlayletPlayFailedRefreshSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS37S0500000_29;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.playfailed.SeriesRefreshVM$actualLoadDetailAweme$2", f = "SeriesRefreshVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class SeriesRefreshVM$actualLoadDetailAweme$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ Map<String, String> $extra;
    public final /* synthetic */ FeedParam $feedParam;
    public final /* synthetic */ Function1<C1680090tiG, Unit> $onResult;
    public int label;
    public final /* synthetic */ SeriesRefreshVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SeriesRefreshVM$actualLoadDetailAweme$2(Aweme aweme, SeriesRefreshVM seriesRefreshVM, Map<String, String> map, Function1<? super C1680090tiG, Unit> function1, FeedParam feedParam, Continuation<? super SeriesRefreshVM$actualLoadDetailAweme$2> continuation) {
        super(2, continuation);
        this.$aweme = aweme;
        this.this$0 = seriesRefreshVM;
        this.$extra = map;
        this.$onResult = function1;
        this.$feedParam = feedParam;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeriesRefreshVM$actualLoadDetailAweme$2(this.$aweme, this.this$0, this.$extra, this.$onResult, this.$feedParam, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String playSlideMethod;
        String playletFromGroupId;
        String longVideoFromGroupId;
        String str = "";
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                if (PlayletPlayFailedUtils.LIZ(this.$aweme) && !PlayletPlayFailedRefreshSettings.LIZ().LIZLLL()) {
                    SeriesRefreshVM seriesRefreshVM = this.this$0;
                    String aid = this.$aweme.getAid();
                    Aweme aweme = this.$aweme;
                    seriesRefreshVM.getClass();
                    Aweme awemeQueryAweme = DetailFeedServiceImpl.LIZ().queryAweme(aid, "", 0, GeckoXAdapter.INVALID_BUCKET_ID);
                    if (awemeQueryAweme != null) {
                        if (aweme == null) {
                            playSlideMethod = null;
                        } else {
                            playSlideMethod = aweme.getPlaySlideMethod();
                        }
                        awemeQueryAweme.setPlaySlideMethod(playSlideMethod);
                        if (aweme == null) {
                            playletFromGroupId = null;
                        } else {
                            playletFromGroupId = aweme.getPlayletFromGroupId();
                        }
                        awemeQueryAweme.setPlayletFromGroupId(playletFromGroupId);
                        if (aweme == null) {
                            longVideoFromGroupId = null;
                        } else {
                            longVideoFromGroupId = aweme.getLongVideoFromGroupId();
                        }
                        awemeQueryAweme.setLongVideoFromGroupId(longVideoFromGroupId);
                    }
                    AwemeService.LJIJI().LLIIIZ(awemeQueryAweme);
                    this.$extra.put("load_type", "aweme_detail");
                    Function1<C1680090tiG, Unit> function1 = this.$onResult;
                    SeriesRefreshVM seriesRefreshVM2 = this.this$0;
                    FeedParam feedParam = this.$feedParam;
                    Map<String, String> map = this.$extra;
                    seriesRefreshVM2.getClass();
                    function1.invoke(SeriesRefreshVM.Yk1(awemeQueryAweme, feedParam, map));
                } else {
                    this.this$0.Zk1(this.$aweme, this.$feedParam.getEventType(), new ALambdaS37S0500000_29((Map) this.$extra, (Map<String, String>) this.$onResult, (Function1<? super C1680090tiG, Unit>) this.this$0, (SeriesRefreshVM) this.$aweme, (Aweme) this.$feedParam, (FeedParam) 0));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.playfailed.SeriesRefreshVM$actualLoadDetailAweme$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queryAweme exception msg: ");
                sb.append(e.getMessage());
                ALog.e("SeriesRefreshVM", StringBuilderCache.release(sb));
                Map<String, String> map2 = this.$extra;
                String aid2 = this.$aweme.getAid();
                if (aid2 != null) {
                    str = aid2;
                }
                map2.put("target_aid", str);
                Map<String, String> map3 = this.$extra;
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown exception";
                }
                map3.put("error_msg", message);
                C1691390u0U.LIZIZ(null, this.$feedParam, this.$extra);
                Function1<C1680090tiG, Unit> function12 = this.$onResult;
                this.this$0.getClass();
                C1680090tiG c1680090tiG = new C1680090tiG();
                c1680090tiG.LIZIZ = null;
                c1680090tiG.LIZ = false;
                c1680090tiG.LIZJ = e;
                function12.invoke(c1680090tiG);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
