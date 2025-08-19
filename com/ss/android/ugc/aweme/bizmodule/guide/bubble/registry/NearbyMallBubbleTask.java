package com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry;

import X.C1004420c8T;
import X.C1004600c8l;
import X.C1004730c8y;
import X.C1004750c90;
import X.C1004930c9I;
import X.C1005170c9g;
import X.C112J;
import X.C2401111IsM;
import X.C547560LSt;
import X.C983070ba2;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager;
import com.ss.android.ugc.aweme.feed.struct.BubbleAutoRefreshFeedInfo;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleAction;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.GuideSceneInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes17.dex */
public final class NearbyMallBubbleTask extends NearbyBubbleStructBaseTask {
    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask
    public final String LJIILJJIL() {
        return "life_offline";
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask
    public final int LJIILL() {
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask, com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask
    public final void LJIIL(C112J context) {
        String str;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LJIIL(context);
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        c2401111IsM.LJJ(LJIIIZ(), LJII(), new BubbleAutoRefreshFeedInfo(LJII(), false, -1L));
        Context contextLIZLLL = context.LIZLLL();
        NearbyBubbleStruct nearbyBubbleStruct = this.d;
        String str2 = null;
        if (nearbyBubbleStruct != null) {
            str = nearbyBubbleStruct.mallBubbleImpressionMessage;
            numValueOf = Integer.valueOf(nearbyBubbleStruct.getTypeSafety());
        } else {
            str = null;
            numValueOf = null;
        }
        int iLIZIZ = C547560LSt.LIZIZ(0, numValueOf);
        NearbyBubbleStruct nearbyBubbleStruct2 = this.d;
        if (nearbyBubbleStruct2 != null) {
            str2 = nearbyBubbleStruct2.logId;
        }
        c2401111IsM.LLLF(contextLIZLLL, iLIZIZ, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask
    public final boolean LJIJ(final FragmentActivity activity) {
        NearbyBubbleStruct first;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Pair<NearbyBubbleStruct, ? extends Map<String, String>> pair = ((C1004420c8T) ViewModelProviders.of(activity).get(C1004420c8T.class)).c;
        String str2 = null;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        this.d = first;
        if (first != null) {
            str = first.guideDsl;
        } else {
            str = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            NearbyBubbleStruct nearbyBubbleStruct = this.d;
            if (nearbyBubbleStruct != null) {
                str2 = nearbyBubbleStruct.guideDsl;
            }
            final NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJ = C1004730c8y.LJ(str2);
            if (nearbyGeneralBubbleStructLJ != null) {
                nearbyGeneralBubbleStructLJ.setSource("shop_card_sync");
            }
            if (nearbyGeneralBubbleStructLJ == null) {
                return false;
            }
            nearbyGeneralBubbleStructLJ.setBlockStage(0);
            Integer bubbleAction = nearbyGeneralBubbleStructLJ.getBubbleAction();
            int value = NearbyGeneralBubbleAction.ACTION_SHOW_DOT.getValue();
            if (bubbleAction != null && bubbleAction.intValue() == value) {
                if (C1004730c8y.LIZ(nearbyGeneralBubbleStructLJ)) {
                    AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbyMallBubbleTask$preCheck$2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(activity, nearbyGeneralBubbleStructLJ, null), 2, null);
                        }

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbyMallBubbleTask$preCheck$2$1", f = "NearbyMallBubbleRegistry.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbyMallBubbleTask$preCheck$2$1, reason: invalid class name */
                        /* loaded from: classes17.dex */
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            public final /* synthetic */ FragmentActivity $activity;
                            public final /* synthetic */ NearbyGeneralBubbleStruct $generalBubbleStruct;
                            public int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(FragmentActivity fragmentActivity, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$activity = fragmentActivity;
                                this.$generalBubbleStruct = nearbyGeneralBubbleStruct;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$activity, this.$generalBubbleStruct, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) throws Exception {
                                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                if (i != 0) {
                                    if (i == 1) {
                                        ResultKt.throwOnFailure(obj);
                                    } else {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                } else {
                                    ResultKt.throwOnFailure(obj);
                                    NearbyGeneralDotManager nearbyGeneralDotManager = NearbyGeneralDotManager.a;
                                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = this.$generalBubbleStruct;
                                    C1005170c9g c1005170c9g = C1005170c9g.LIZIZ;
                                    this.label = 1;
                                    obj = nearbyGeneralDotManager.LJFF(nearbyGeneralBubbleStruct, false, c1005170c9g, this);
                                    if (obj == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                                if (((Boolean) obj).booleanValue()) {
                                    Object obj2 = C983070ba2.LIZ;
                                    C983070ba2.LIZ(this.$generalBubbleStruct.getFreqKeyArray());
                                    NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
                                    PopViewManager.LIZ.getClass();
                                    Context contextLIZJ = PopViewManager.LIZJ();
                                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2 = this.$generalBubbleStruct;
                                    NearbyGeneralBubbleManager.LJJI(contextLIZJ, nearbyGeneralBubbleStruct2, nearbyGeneralBubbleStruct2.getExposeUploadType());
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    });
                }
                return false;
            }
            Integer bubbleAction2 = nearbyGeneralBubbleStructLJ.getBubbleAction();
            int value2 = NearbyGeneralBubbleAction.ACTION_HIDE_BUBBLE.getValue();
            if (bubbleAction2 != null && bubbleAction2.intValue() == value2) {
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0c9T
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
                        NearbyGeneralBubbleManager.LJ(nearbyGeneralBubbleStructLJ);
                    }
                });
                return false;
            }
            NearbyBubbleStruct nearbyBubbleStruct2 = this.d;
            if (nearbyBubbleStruct2 != null) {
                nearbyBubbleStruct2.nearbyGeneralBubbleStruct = nearbyGeneralBubbleStructLJ;
            }
            if (C1004600c8l.LJIIIIZZ(nearbyGeneralBubbleStructLJ, "NearbyBubbleHelper") == null) {
                return false;
            }
            if (!C1004730c8y.LIZIZ(nearbyGeneralBubbleStructLJ)) {
                LJIIJ("reason_expired_bubble_msg", false);
                return false;
            }
            if (!C1004730c8y.LIZ(nearbyGeneralBubbleStructLJ)) {
                return false;
            }
            new GuideSceneInfo();
            nearbyGeneralBubbleStructLJ.getFeedGidInfo();
            nearbyGeneralBubbleStructLJ.getDiamondTransInfo();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask
    public final void LJIIJ(String str, boolean z) {
        C1004930c9I c1004930c9I = new C1004930c9I();
        c1004930c9I.LIZ = LJII();
        c1004930c9I.LIZIZ = z;
        c1004930c9I.LIZJ = str;
        c1004930c9I.LJFF = Integer.valueOf(LJFF());
        c1004930c9I.LJIIIZ = LJIIIIZZ();
        C1004750c90.LIZIZ(c1004930c9I.LIZ());
    }
}
