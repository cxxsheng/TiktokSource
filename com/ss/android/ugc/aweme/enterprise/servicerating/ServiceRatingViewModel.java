package com.ss.android.ugc.aweme.enterprise.servicerating;

import X.C0G9U;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.enterprise.model.RawCommentData;
import com.ss.android.ugc.aweme.enterprise.servicerating.LoadStatus;
import com.ss.android.ugc.aweme.enterprise.servicerating.LoadType;
import com.ss.android.ugc.aweme.enterprise.servicerating.ServiceRatingViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes2.dex */
public final class ServiceRatingViewModel extends ViewModel {
    public static final HashMap<String, Boolean> g = new HashMap<>();
    public int b;
    public boolean c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(208));
    public final MutableLiveData<LoadStatus> d = new MutableLiveData<>(LoadStatus.INITIAL);
    public final MutableLiveData<Long> e = new MutableLiveData<>(0L);
    public List<ServiceRatingCommentInfo> f = CollectionsKt__CollectionsKt.emptyList();

    public final void Yk1(LoadType loadType) {
        int i = C0G9U.LIZ[loadType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.d.setValue(LoadStatus.LOAD_MORE_FAILED);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.d.setValue(LoadStatus.REFRESH_FAILED);
    }

    public final void Zk1(Aweme aweme, final LoadType loadType) {
        String aid;
        String str;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Object obj = null;
        if (aweme != null) {
            aid = aweme.getAid();
            str = aweme.rawCommentData;
        } else {
            aid = null;
            str = null;
        }
        try {
            RawCommentData rawCommentData = (RawCommentData) GsonUtil.getGson().fromJson(str, RawCommentData.class);
            if (rawCommentData != null) {
                objCreateFailure = Long.valueOf(rawCommentData.getComponentId()).toString();
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.ser8.ser26", "locom1i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        String str2 = (String) obj;
        if (aid != null && str != null && str2 != null) {
            if (loadType == LoadType.LOAD_MORE && !this.c) {
                this.d.setValue(LoadStatus.LOAD_MORE_NO_MORE);
                return;
            } else {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), new CoroutineExceptionHandler(this, loadType) { // from class: X.0GGS
                    public final LoadType a;
                    public final /* synthetic */ ServiceRatingViewModel b;

                    @Override // kotlin.coroutines.CoroutineContext.Element
                    public final CoroutineContext.Key<?> getKey() {
                        return CoroutineExceptionHandler.Key;
                    }

                    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
                    public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
                        return (E) CoroutineExceptionHandler.DefaultImpls.get(this, key);
                    }

                    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
                    public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
                        return CoroutineExceptionHandler.DefaultImpls.minusKey(this, key);
                    }

                    @Override // kotlin.coroutines.CoroutineContext
                    public final CoroutineContext plus(CoroutineContext coroutineContext) {
                        return CoroutineExceptionHandler.DefaultImpls.plus(this, coroutineContext);
                    }

                    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
                    public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
                        return (R) CoroutineExceptionHandler.DefaultImpls.fold(this, r, function2);
                    }

                    {
                        Intrinsics.checkNotNullParameter(loadType, "loadType");
                        this.b = this;
                        this.a = loadType;
                    }

                    @Override // kotlinx.coroutines.CoroutineExceptionHandler
                    public final void handleException(CoroutineContext context, Throwable exception) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        int i = C0G9V.LIZ[this.a.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                this.b.d.setValue(LoadStatus.LOAD_MORE_FAILED);
                                return;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        this.b.d.setValue(LoadStatus.REFRESH_FAILED);
                    }
                }, null, new ServiceRatingViewModel$loadCommentInfo$1(this, loadType, aid, str2, null), 2, null);
                return;
            }
        }
        Yk1(loadType);
    }
}
