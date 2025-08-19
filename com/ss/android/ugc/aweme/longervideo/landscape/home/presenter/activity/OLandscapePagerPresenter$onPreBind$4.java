package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C16EO;
import X.C1972707hK;
import X.C23668099b;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.aweme.longervideo.service.ILandscapeDataSource;
import com.ss.android.ugc.aweme.longervideo.service.LandscapeListData;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.OLandscapePagerPresenter$onPreBind$4", f = "OLandscapePagerPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class OLandscapePagerPresenter$onPreBind$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ OLandscapePagerPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OLandscapePagerPresenter$onPreBind$4(OLandscapePagerPresenter oLandscapePagerPresenter, Continuation<? super OLandscapePagerPresenter$onPreBind$4> continuation) {
        super(2, continuation);
        this.this$0 = oLandscapePagerPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OLandscapePagerPresenter$onPreBind$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String aid;
        String str;
        Aweme awemeById;
        String aid2;
        String authorUid;
        String string;
        String str2;
        ILandscapeDataSource iLandscapeDataSource;
        LandscapeListData inputListData;
        Aweme awemeLIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str3 = this.this$0.V().g1;
            QListDataSource qListDataSource = this.this$0.V().jl1().LIZJ;
            String string2 = null;
            if ((qListDataSource instanceof ILandscapeDataSource) && (iLandscapeDataSource = (ILandscapeDataSource) qListDataSource) != null && (inputListData = iLandscapeDataSource.getInputListData()) != null && (awemeLIZ = inputListData.LIZ()) != null) {
                aid = awemeLIZ.getAid();
            } else {
                aid = null;
            }
            String str4 = this.this$0.V().T1;
            String str5 = this.this$0.V().C1;
            boolean z = this.this$0.V().T2;
            boolean zLIZIZ = this.this$0.j.LIZIZ();
            boolean zLIZ = this.this$0.j.LIZ();
            int i = ConstantsKt.LIZ().getInt("enable_auto_rotate", 0);
            if (i != 1) {
                if (i != 2) {
                    str = "default";
                } else {
                    str = "sys_open";
                }
            } else {
                str = "user_bhv";
            }
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if (iAwemeServiceLJIJI != null) {
                awemeById = iAwemeServiceLJIJI.getAwemeById(aid);
            } else {
                awemeById = null;
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            if (str3 == null) {
                str3 = "";
            }
            eventMapBuilder.appendParam("enter_from", str3);
            if (awemeById == null || (aid2 = awemeById.getAid()) == null) {
                aid2 = "";
            }
            eventMapBuilder.appendParam("group_id", aid2);
            if (awemeById == null || (authorUid = awemeById.getAuthorUid()) == null) {
                authorUid = "";
            }
            eventMapBuilder.appendParam("author_id", authorUid);
            eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(awemeById)));
            if (str4 == null) {
                str4 = "";
            }
            eventMapBuilder.appendParam("enter_method", str4);
            if (str5 == null) {
                str5 = "";
            }
            eventMapBuilder.appendParam("enter_landscape_method", str5);
            Integer num = C23668099b.LIZIZ;
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            eventMapBuilder.appendParamIfNotNull("rotate_angle_xy", string);
            Integer num2 = C23668099b.LIZLLL;
            if (num2 != null) {
                string2 = num2.toString();
            }
            eventMapBuilder.appendParamIfNotNull("rotate_angle_z", string2);
            eventMapBuilder.appendParam("is_fake_landscape", LongerVideoSizeUtils.LIZ(awemeById) ? 1 : 0);
            eventMapBuilder.appendParam("is_from_pinchview", z ? 1 : 0);
            String str6 = "on";
            if (zLIZIZ) {
                str2 = "on";
            } else {
                str2 = "off";
            }
            eventMapBuilder.appendParam("phone_rotate_status", str2);
            if (!zLIZ) {
                str6 = "off";
            }
            eventMapBuilder.appendParam("app_rotate_status", str6);
            eventMapBuilder.appendParam("app_rotate_status_source", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("landscape_mode_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logEnterLandscapeMode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;)V", "0");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
