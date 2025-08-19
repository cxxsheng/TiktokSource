package com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry;

import X.C1003980c7l;
import X.C1004600c8l;
import X.C1004730c8y;
import X.C1004750c90;
import X.C1004930c9I;
import X.C1005180c9h;
import X.C112J;
import X.C2401111IsM;
import X.C547560LSt;
import X.C788130Up6;
import X.C972480bIx;
import X.C979750bUg;
import X.C983070ba2;
import X.InterfaceC1676770tcu;
import android.content.Context;
import android.os.BaseBundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.struct.BubbleAutoRefreshFeedInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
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
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes17.dex */
public final class NearbyRecommendBubbleTask extends NearbyBubbleStructBaseTask {
    public int f;
    public String g;
    public Aweme h;
    public String i = "";

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask
    public final int LJIILL() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask
    public final void LJIILIIL() {
        Integer numValueOf;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        NearbyBubbleStruct nearbyBubbleStruct = this.d;
        if (nearbyBubbleStruct != null && (nearbyGeneralBubbleStruct = nearbyBubbleStruct.nearbyGeneralBubbleStruct) != null) {
            numValueOf = Integer.valueOf(nearbyGeneralBubbleStruct.getPageType());
        } else {
            numValueOf = null;
        }
        NearbyPageType nearbyPageTypeLIZJ = C979750bUg.LIZJ(Integer.valueOf(C547560LSt.LIZIZ(0, numValueOf)));
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageTypeLIZJ);
        if (newNearbyUndertakeManagerLIZ != null) {
            newNearbyUndertakeManagerLIZ.addPoiInfo(this.h);
        }
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask, com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask
    public final void LJIIL(C112J context) {
        Integer numValueOf;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LJIIL(context);
        C972480bIx c972480bIx = NewNearbyUndertakeManager.Companion;
        NearbyBubbleStruct nearbyBubbleStruct = this.d;
        if (nearbyBubbleStruct != null && (nearbyGeneralBubbleStruct = nearbyBubbleStruct.nearbyGeneralBubbleStruct) != null) {
            numValueOf = Integer.valueOf(nearbyGeneralBubbleStruct.getPageType());
        } else {
            numValueOf = null;
        }
        NearbyPageType nearbyPageTypeLIZJ = C979750bUg.LIZJ(Integer.valueOf(C547560LSt.LIZIZ(0, numValueOf)));
        c972480bIx.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(nearbyPageTypeLIZJ);
        if (newNearbyUndertakeManagerLIZ != null) {
            newNearbyUndertakeManagerLIZ.addPoiInfo(this.h);
        }
        C2401111IsM.LIZIZ.LJJ(LJIIIZ(), LJII(), new BubbleAutoRefreshFeedInfo(LJII(), false, -1L));
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask
    public final boolean LJIJ(final FragmentActivity activity) {
        Aweme currentAweme;
        String string;
        int i;
        String string2;
        String aid;
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f = 0;
        String str2 = null;
        this.d = null;
        this.h = null;
        this.g = null;
        C788130Up6.LIZ.getClass();
        InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, activity);
        BaseBundle baseBundle = (BaseBundle) PopViewManager.LIZLLL("NearbyRecommendBubbleTask");
        if (interfaceC1676770tcu == null || (currentAweme = interfaceC1676770tcu.getCurrentAweme()) == null) {
            return false;
        }
        this.h = currentAweme;
        NearbyBubbleStruct nearbyBubbleStruct = currentAweme.nearbyTabBubble;
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJIILIIL = NearbyGeneralBubbleManager.LJIILIIL(1);
        if (nearbyGeneralBubbleStructLJIILIIL != null && Intrinsics.areEqual(nearbyGeneralBubbleStructLJIILIIL.getBubbleId(), currentAweme.getAid())) {
            nearbyBubbleStruct = new NearbyBubbleStruct();
            nearbyBubbleStruct.nearbyGeneralBubbleStruct = nearbyGeneralBubbleStructLJIILIIL;
        } else if (nearbyBubbleStruct == null) {
            return false;
        }
        this.d = nearbyBubbleStruct;
        if (baseBundle != null) {
            string = baseBundle.getString("HANDLE_AID");
        } else {
            string = null;
        }
        this.g = string;
        if (baseBundle != null) {
            i = baseBundle.getInt("SCENE");
        } else {
            i = 0;
        }
        this.f = i;
        if (baseBundle == null || (string2 = baseBundle.getString("TRIGGER_ACTION")) == null) {
            string2 = "";
        }
        this.i = string2;
        PopViewManager.LJIIIIZZ(activity, new String[]{"NearbyRecommendBubbleTask"}, AFLambdaS321S0000000_23.get$arr$(386));
        if (C2401111IsM.LIZIZ.LLLLJ() && this.f != 9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot show because of strategy with(");
            sb.append(this.g);
            sb.append(' ');
            sb.append(this.f);
            sb.append(' ');
            sb.append(this.i);
            sb.append(')');
            CrashlyticsWrapper.log(4, "NearbyBubbleTag", StringBuilderCache.release(sb));
            return false;
        }
        Keva keva = C1003980c7l.LIZ;
        String str3 = this.g;
        if (str3 == null) {
            if (this.d != null) {
                LJIIJ("reason_data_is_invalid", false);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cannot show because of null aid(");
            sb2.append(this.g);
            sb2.append(' ');
            sb2.append(this.f);
            sb2.append(' ');
            sb2.append(this.i);
            sb2.append(')');
            CrashlyticsWrapper.log(4, "NearbyBubbleTag", StringBuilderCache.release(sb2));
            return false;
        }
        Aweme aweme = this.h;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(str3, aid)) {
            if (this.d != null) {
                LJIIJ("reason_data_is_invalid", false);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cannot show because of not current Aweme(");
            sb3.append(this.g);
            sb3.append(' ');
            sb3.append(this.f);
            sb3.append(' ');
            sb3.append(this.i);
            sb3.append(')');
            CrashlyticsWrapper.log(4, "NearbyBubbleTag", StringBuilderCache.release(sb3));
            return false;
        }
        NearbyBubbleStruct nearbyBubbleStruct2 = this.d;
        if (nearbyBubbleStruct2 != null) {
            str = nearbyBubbleStruct2.guideDsl;
        } else {
            str = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            NearbyBubbleStruct nearbyBubbleStruct3 = this.d;
            if (nearbyBubbleStruct3 != null) {
                str2 = nearbyBubbleStruct3.guideDsl;
            }
            final NearbyGeneralBubbleStruct nearbyGeneralBubbleStructLJ = C1004730c8y.LJ(str2);
            if (nearbyGeneralBubbleStructLJ == null) {
                return false;
            }
            nearbyGeneralBubbleStructLJ.setSource("video_guide");
            nearbyGeneralBubbleStructLJ.setBlockStage(0);
            nearbyGeneralBubbleStructLJ.setCanShowInAid(this.g);
            Integer bubbleAction = nearbyGeneralBubbleStructLJ.getBubbleAction();
            int value = NearbyGeneralBubbleAction.ACTION_SHOW_DOT.getValue();
            if (bubbleAction != null && bubbleAction.intValue() == value) {
                if (C1004730c8y.LIZ(nearbyGeneralBubbleStructLJ)) {
                    AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbyRecommendBubbleTask$preCheck$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(activity, nearbyGeneralBubbleStructLJ, null), 2, null);
                        }

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbyRecommendBubbleTask$preCheck$1$1", f = "NearbyRecommendBubbleRegistry.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbyRecommendBubbleTask$preCheck$1$1, reason: invalid class name */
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
                                    C1005180c9h c1005180c9h = C1005180c9h.LIZIZ;
                                    this.label = 1;
                                    obj = nearbyGeneralDotManager.LJFF(nearbyGeneralBubbleStruct, false, c1005180c9h, this);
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
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0c9U
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NearbyGeneralBubbleManager nearbyGeneralBubbleManager2 = NearbyGeneralBubbleManager.LIZ;
                        NearbyGeneralBubbleManager.LJ(nearbyGeneralBubbleStructLJ);
                    }
                });
                return false;
            }
            NearbyBubbleStruct nearbyBubbleStruct4 = this.d;
            if (nearbyBubbleStruct4 != null) {
                nearbyBubbleStruct4.nearbyGeneralBubbleStruct = nearbyGeneralBubbleStructLJ;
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
        c1004930c9I.LIZLLL = Integer.valueOf(this.f);
        c1004930c9I.LJ = this.i;
        c1004930c9I.LJFF = Integer.valueOf(LJFF());
        c1004930c9I.LJIIIZ = LJIIIIZZ();
        C1004750c90.LIZIZ(c1004930c9I.LIZ());
    }
}
