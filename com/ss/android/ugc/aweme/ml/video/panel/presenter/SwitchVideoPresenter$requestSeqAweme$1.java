package com.ss.android.ugc.aweme.ml.video.panel.presenter;

import X.C1695730u7U;
import X.C850510XHy;
import X.InterfaceC850420XHp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.AwemeListResp;
import com.ss.android.ugc.aweme.ml.video.panel.LongVideoPlusApi;
import com.ss.android.ugc.aweme.ml.video.panel.LvEpisodeApi;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.panel.presenter.SwitchVideoPresenter$requestSeqAweme$1", f = "SwitchVideoPresenter.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class SwitchVideoPresenter$requestSeqAweme$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC850420XHp $cacheVM;
    public final /* synthetic */ C850510XHy $req;
    public int label;
    public final /* synthetic */ SwitchVideoPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchVideoPresenter$requestSeqAweme$1(C850510XHy c850510XHy, SwitchVideoPresenter switchVideoPresenter, InterfaceC850420XHp interfaceC850420XHp, Continuation<? super SwitchVideoPresenter$requestSeqAweme$1> continuation) {
        super(2, continuation);
        this.$req = c850510XHy;
        this.this$0 = switchVideoPresenter;
        this.$cacheVM = interfaceC850420XHp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SwitchVideoPresenter$requestSeqAweme$1(this.$req, this.this$0, this.$cacheVM, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Aweme aweme;
        Object next;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                LongVideoPlusApi longVideoPlusApiLIZ = LvEpisodeApi.LIZ();
                C850510XHy c850510XHy = this.$req;
                String str = c850510XHy.LIZ;
                int i2 = c850510XHy.LIZJ;
                this.label = 1;
                obj = longVideoPlusApiLIZ.queryAwemeList(str, "", i2, 1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            List<Aweme> awemeList = ((AwemeListResp) obj).getAwemeList();
            if (awemeList != null) {
                C850510XHy c850510XHy2 = this.$req;
                Iterator<T> it = awemeList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(C1695730u7U.LJIJJ((Aweme) next), c850510XHy2.LIZIZ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                aweme = (Aweme) next;
            } else {
                aweme = null;
            }
            if (aweme != null) {
                this.this$0.LLJJL().b = aweme;
                this.this$0.LLJJL().d.postValue(Boxing.boxInt(1));
                this.this$0.LLJJL().g.postValue("click_selection");
                this.$cacheVM.WP(aweme, this.$req.LIZIZ);
            } else {
                SwitchVideoPresenter switchVideoPresenter = this.this$0;
                switchVideoPresenter.LLJJL().d.postValue(-2);
                switchVideoPresenter.LLJJL().b = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.pa.pre.SwitchVideoPresenter$requestSeqAweme$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            SwitchVideoPresenter switchVideoPresenter2 = this.this$0;
            switchVideoPresenter2.LLJJL().d.postValue(-2);
            switchVideoPresenter2.LLJJL().b = null;
        }
        return Unit.INSTANCE;
    }
}
