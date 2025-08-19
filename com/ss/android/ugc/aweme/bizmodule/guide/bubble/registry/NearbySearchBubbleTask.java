package com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry;

import X.C1004420c8T;
import X.C1004600c8l;
import X.C1004730c8y;
import X.C1005220c9l;
import X.C112J;
import X.C2401111IsM;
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
public final class NearbySearchBubbleTask extends NearbyBubbleStructBaseTask {
    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask
    public final int LJIILL() {
        return 6;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask, com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask
    public final void LJIIL(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LJIIL(context);
        C2401111IsM.LIZIZ.LJJ(LJIIIZ(), LJII(), new BubbleAutoRefreshFeedInfo(LJII(), false, -1L));
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask
    public final boolean LJIJ(final FragmentActivity activity) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.d = ((C1004420c8T) ViewModelProviders.of(activity).get(C1004420c8T.class)).e;
        String str2 = null;
        ((C1004420c8T) ViewModelProviders.of(activity).get(C1004420c8T.class)).e = null;
        ((C1004420c8T) ViewModelProviders.of(activity).get(C1004420c8T.class)).f = null;
        NearbyBubbleStruct nearbyBubbleStruct = this.d;
        if (nearbyBubbleStruct != null) {
            str = nearbyBubbleStruct.guideDsl;
        } else {
            str = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            NearbyBubbleStruct nearbyBubbleStruct2 = this.d;
            if (nearbyBubbleStruct2 != null) {
                str2 = nearbyBubbleStruct2.guideDsl;
            }
            final NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJ = C1004730c8y.LJ(str2);
            if (nearbyGeneralBubbleStructLJ != null) {
                nearbyGeneralBubbleStructLJ.setSource("search_guide");
            }
            if (nearbyGeneralBubbleStructLJ == null) {
                return false;
            }
            nearbyGeneralBubbleStructLJ.setBlockStage(0);
            Integer bubbleAction = nearbyGeneralBubbleStructLJ.getBubbleAction();
            int value = NearbyGeneralBubbleAction.ACTION_SHOW_DOT.getValue();
            if (bubbleAction != null && bubbleAction.intValue() == value) {
                if (C1004730c8y.LIZ(nearbyGeneralBubbleStructLJ)) {
                    AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbySearchBubbleTask$preCheck$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(activity, nearbyGeneralBubbleStructLJ, null), 2, null);
                        }

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbySearchBubbleTask$preCheck$1$1", f = "NearbySearchBubbleRegistry.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbySearchBubbleTask$preCheck$1$1, reason: invalid class name */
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
                                    C1005220c9l c1005220c9l = C1005220c9l.LIZIZ;
                                    this.label = 1;
                                    obj = nearbyGeneralDotManager.LJFF(nearbyGeneralBubbleStruct, false, c1005220c9l, this);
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
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0c9V
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
                        NearbyGeneralBubbleManager.LJ(nearbyGeneralBubbleStructLJ);
                    }
                });
                return false;
            }
            NearbyBubbleStruct nearbyBubbleStruct3 = this.d;
            if (nearbyBubbleStruct3 != null) {
                nearbyBubbleStruct3.nearbyGeneralBubbleStruct = nearbyGeneralBubbleStructLJ;
            }
            if (C1004600c8l.LJIIIIZZ(nearbyGeneralBubbleStructLJ, "NearbyBubbleHelper") == null) {
                return false;
            }
            new GuideSceneInfo();
            nearbyGeneralBubbleStructLJ.getFeedGidInfo();
            nearbyGeneralBubbleStructLJ.getDiamondTransInfo();
        }
        return true;
    }
}
