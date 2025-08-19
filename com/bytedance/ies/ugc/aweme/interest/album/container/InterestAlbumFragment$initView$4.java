package com.bytedance.ies.ugc.aweme.interest.album.container;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.interest.album.container.InterestAlbumFragment;
import com.bytedance.ies.ugc.aweme.interest.api.ActivityAnchorInfo;
import com.bytedance.ies.ugc.aweme.interest.api.GetAlbumMediaListResponse;
import com.bytedance.ies.ugc.aweme.interest.utils.ImageDownloadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.interest.album.container.InterestAlbumFragment$initView$4", f = "InterestAlbumFragment.kt", i = {}, l = {196}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class InterestAlbumFragment$initView$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ InterestAlbumFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterestAlbumFragment$initView$4(InterestAlbumFragment interestAlbumFragment, Continuation<? super InterestAlbumFragment$initView$4> continuation) {
        super(2, continuation);
        this.this$0 = interestAlbumFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InterestAlbumFragment$initView$4 interestAlbumFragment$initView$4 = new InterestAlbumFragment$initView$4(this.this$0, continuation);
        interestAlbumFragment$initView$4.L$0 = obj;
        return interestAlbumFragment$initView$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            MutableStateFlow<GetAlbumMediaListResponse> mutableStateFlow = this.this$0.xV().d;
            final InterestAlbumFragment interestAlbumFragment = this.this$0;
            FlowCollector<? super GetAlbumMediaListResponse> flowCollector = new FlowCollector() { // from class: X.0Lzm
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Object objCreateFailure;
                    String id;
                    ActivityAnchorInfo activityAnchor;
                    GetAlbumMediaListResponse getAlbumMediaListResponse = (GetAlbumMediaListResponse) obj2;
                    if (getAlbumMediaListResponse == null) {
                        return Unit.INSTANCE;
                    }
                    try {
                        String reportParams = getAlbumMediaListResponse.getReportParams();
                        if (reportParams == null) {
                            reportParams = "";
                        }
                        objCreateFailure = C399901aE.LIZ(new JSONObject(reportParams));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.int27.al.con.InterestAlbumFragment$initView$4$1", "emit", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    HashMap map = (HashMap) objCreateFailure;
                    if (map != null) {
                        ((Map) interestAlbumFragment.f.getValue()).putAll(map);
                    }
                    interestAlbumFragment.BV();
                    ImageDownloadUtil imageDownloadUtil = ImageDownloadUtil.LIZ;
                    String id2 = interestAlbumFragment.getActivityId();
                    String title = interestAlbumFragment.uV();
                    Intrinsics.checkNotNullParameter(id2, "id");
                    Intrinsics.checkNotNullParameter(title, "title");
                    ImageDownloadUtil.LIZIZ = title;
                    ImageDownloadUtil.LIZJ = id2;
                    InterestAlbumFragment interestAlbumFragment2 = interestAlbumFragment;
                    GetAlbumMediaListResponse value = interestAlbumFragment2.xV().d.getValue();
                    if (value == null || (activityAnchor = value.getActivityAnchor()) == null || (id = activityAnchor.getAnchorId()) == null) {
                        id = interestAlbumFragment2.getActivityId();
                    }
                    String name = interestAlbumFragment.uV();
                    Map params = (Map) interestAlbumFragment.f.getValue();
                    Intrinsics.checkNotNullParameter(id, "id");
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(params, "params");
                    C527930KgO.LIZ = id;
                    C527930KgO.LIZIZ = name;
                    Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(params);
                    C527930KgO.LIZJ = mutableMap;
                    mutableMap.put("enter_method", "click_activity_publish");
                    Map<? extends String, ? extends String> map2 = (Map) interestAlbumFragment.f.getValue();
                    Intrinsics.checkNotNullParameter(map2, "map");
                    Map<String, String> map3 = C1360905Ee.LIZ;
                    ((LinkedHashMap) map3).clear();
                    map3.putAll(map2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_enter_activity_album_page", map3, "com.bytedance.ies.ugc.aweme.interest.mob.InterestMobUtils", "com.bytedance.ies.ugc.aweme.interest.mob.InterestMobUtils", "mobEnterAlbumPage", "()V", "0");
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
