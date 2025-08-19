package com.ss.android.ugc.aweme.poi.anchor.poi.publish;

import X.C16XG;
import X.C16XH;
import X.C16XP;
import X.C16XQ;
import X.C16XT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.experiment.PoiPublishPreloadCpsPageExperiment;
import com.ss.android.ugc.aweme.poi.model.AnchorPostRole;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishViewModel$requestPostPermission$1", f = "PoiPublishViewModel.kt", i = {}, l = {550}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class PoiPublishViewModel$requestPostPermission$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $shootWay;
    public int label;
    public final /* synthetic */ C16XT this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiPublishViewModel$requestPostPermission$1(C16XT c16xt, String str, Continuation<? super PoiPublishViewModel$requestPostPermission$1> continuation) {
        super(2, continuation);
        this.this$0 = c16xt;
        this.$shootWay = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiPublishViewModel$requestPostPermission$1(this.this$0, this.$shootWay, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        int iIntValue2;
        boolean z;
        boolean z2;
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
                C16XT c16xt = this.this$0;
                C16XH c16xh = c16xt.a;
                String str = this.$shootWay;
                String str2 = c16xt.A;
                if (str2 == null) {
                    str2 = "";
                }
                this.label = 1;
                obj = c16xh.LJ(str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C16XG c16xg = (C16XG) obj;
            C16XT c16xt2 = this.this$0;
            C16XQ c16xq = AnchorPostRole.Companion;
            Integer numLIZLLL = c16xg.LIZLLL();
            if (numLIZLLL != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = 0;
            }
            c16xq.getClass();
            c16xt2.b = C16XQ.LIZ(iIntValue);
            IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
            if (iPoiMobServiceLJJIJIL != null) {
                iPoiMobServiceLJJIJIL.setUserType(this.this$0.b.getLabel());
            }
            ExtensionMisc extensionMisc = this.this$0.E;
            if (extensionMisc == null) {
                Intrinsics.throwUninitializedPropertyAccessException("extensionMisc");
                extensionMisc = null;
            }
            extensionMisc.getExtensionDataRepo().getPoiUserType().postValue(C16XT.Zk1(this.this$0).getLabel());
            Integer numLIZLLL2 = c16xg.LIZLLL();
            if (numLIZLLL2 != null) {
                iIntValue2 = numLIZLLL2.intValue();
            } else {
                iIntValue2 = 0;
            }
            C16XP.LIZLLL(iIntValue2);
            this.this$0.s.postValue(c16xg);
            this.this$0.d.LIZ(1, "poi_creation_permission_request", null, null);
            AnchorPostRole anchorPostRole = this.this$0.b;
            if (anchorPostRole != AnchorPostRole.UNKNOWN && anchorPostRole != AnchorPostRole.UGC) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (1 == ((Number) PoiPublishPreloadCpsPageExperiment.LIZ.getValue()).intValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    PreloadV2.LIZ.getClass();
                    PreloadV2.LJI("https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/poi_lynx_cps/template.js", "default_bid", true, true);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.PoiPublishViewModel$requestPostPermission$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("PoiPublishExtension", "fetch poi permission failed", e);
            this.this$0.d.LIZ(0, "poi_creation_permission_request", e.getMessage(), null);
        }
        return Unit.INSTANCE;
    }
}
