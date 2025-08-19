package com.bytedance.locallife.aweme.groupon.container.impl.model;

import O.O;
import X.C021S;
import X.C021T;
import X.C963700b4n;
import X.C963710b4o;
import X.C972460bIv;
import X.C973380bKP;
import X.C973460bKX;
import X.C973690bKu;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.TabActivityBgStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.model.NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$2", f = "NearbyC2GrouponDataAdapter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C973690bKu $model;
    public final /* synthetic */ C973460bKX $struct;
    public final /* synthetic */ C972460bIv $trace;
    public int label;
    public final /* synthetic */ NearbyC2GrouponDataAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$2(C972460bIv c972460bIv, NearbyC2GrouponDataAdapter nearbyC2GrouponDataAdapter, C973460bKX c973460bKX, C973690bKu c973690bKu, Continuation<? super NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$2> continuation) {
        super(2, continuation);
        this.$trace = c972460bIv;
        this.this$0 = nearbyC2GrouponDataAdapter;
        this.$struct = c973460bKX;
        this.$model = c973690bKu;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2GrouponDataAdapter$buildHomepageStructFromModel$1$1$buildTasks$2(this.$trace, this.this$0, this.$struct, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GrouponNode grouponNode;
        GrouponNode grouponNode2;
        T tLIZ;
        C963710b4o c963710b4oLIZ;
        Object obj2;
        T tLIZ2;
        Object obj3;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C972460bIv c972460bIv = this.$trace;
            if (c972460bIv != null) {
                C972460bIv.LIZ(c972460bIv, "buildStructFromBackground_start");
            }
            C973460bKX c973460bKX = this.$struct;
            C973690bKu c973690bKu = this.$model;
            Map<String, GrouponNode> mapLIZ = c973690bKu.LIZ();
            if (mapLIZ != null && (grouponNode = mapLIZ.get("background")) != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                List<String> listLJ = grouponNode.LJ();
                if (listLJ != null) {
                    for (Object obj4 : listLJ) {
                        Map<String, GrouponNode> mapLIZ2 = c973690bKu.LIZ();
                        if (mapLIZ2 != null && (grouponNode2 = mapLIZ2.get(obj4)) != null && Intrinsics.areEqual(grouponNode2.LJFF(), "groupon_background")) {
                            if (grouponNode2.LJIIIIZZ()) {
                                C963700b4n c963700b4n = (C963700b4n) C973380bKP.LIZIZ(grouponNode2.LIZJ(), C963700b4n.class);
                                if (c963700b4n != null && (c963710b4oLIZ = c963700b4n.LIZ()) != null) {
                                    tLIZ = c963710b4oLIZ.LIZ();
                                } else {
                                    tLIZ = 0;
                                }
                                objectRef.element = tLIZ;
                            } else {
                                Map<String, Object> mapLIZ3 = grouponNode2.LIZ();
                                if (mapLIZ3 != null) {
                                    obj2 = mapLIZ3.get("node_info");
                                } else {
                                    obj2 = null;
                                }
                                if (!(obj2 instanceof Map)) {
                                    obj2 = null;
                                }
                                Map map = (Map) obj2;
                                if (map != null && (obj3 = map.get("tab_bg_img")) != null) {
                                    boolean z = obj3 instanceof TabActivityBgStruct;
                                    tLIZ2 = obj3;
                                    if (!z) {
                                        try {
                                            tLIZ2 = C021T.LIZ(C021S.LJIIIIZZ(obj3), TabActivityBgStruct.class);
                                        } catch (IllegalStateException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.mo.nea1", "buildStructFromBackground", "java/lang/IllegalStateException", ProfileManager.VERSION);
                                            CrashlyticsWrapper.log("GrouponDataParserTask", O.C("obtain raw object error: ", Log.getStackTraceString(e)));
                                        }
                                    }
                                    objectRef.element = tLIZ2;
                                } else {
                                    tLIZ2 = 0;
                                    objectRef.element = tLIZ2;
                                }
                            }
                        }
                    }
                }
                c973460bKX.f = (TabActivityBgStruct) objectRef.element;
            }
            C972460bIv c972460bIv2 = this.$trace;
            if (c972460bIv2 != null) {
                C972460bIv.LIZ(c972460bIv2, "buildStructFromBackground_end");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
