package com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble;

import X.C0XTY;
import X.C1002310c54;
import X.C1003980c7l;
import X.C1004600c8l;
import X.C1004750c90;
import X.C1004930c9I;
import X.C1005160c9f;
import X.C1021840caZ;
import X.C853410XTc;
import X.C983070ba2;
import X.InterfaceC1021830caY;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.constants.NearbyDotRemoveEvent;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleAction;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes17.dex */
public final class NearbyGeneralDotManager implements IAccountService.ILoginOrLogoutListener, C0XTY {
    public static final NearbyGeneralDotManager a;

    @Override // X.C0XTY
    public final boolean LIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "NearbyGeneralDotManager";
    }

    static {
        NearbyGeneralDotManager nearbyGeneralDotManager = new NearbyGeneralDotManager();
        a = nearbyGeneralDotManager;
        AccountProxyService.get().addLoginOrLogoutListener(nearbyGeneralDotManager);
    }

    @Override // X.C0XTY
    public final void LIZIZ(String tabId) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            LJII(fragmentActivity);
        }
    }

    @Override // X.C0XTY
    public final void LIZJ(C853410XTc tabVisibilityParam) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(tabVisibilityParam, "tabVisibilityParam");
        if (tabVisibilityParam.LIZ) {
            Activity mainActivity = ActivityStack.getMainActivity();
            if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
                LJII(fragmentActivity);
            }
        }
    }

    public static void LJII(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = NearbyDotCacheManager.LIZ;
        if (nearbyGeneralBubbleStruct == null) {
            return;
        }
        nearbyGeneralBubbleStruct.setBlockStage(0);
        NearbyDotCacheManager.LIZ = null;
        Integer bubbleAction = nearbyGeneralBubbleStruct.getBubbleAction();
        int value = NearbyGeneralBubbleAction.ACTION_UPDATE_DOT.getValue();
        if (bubbleAction != null && bubbleAction.intValue() == value) {
            NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
            NearbyGeneralBubbleManager.LJIL(nearbyGeneralBubbleStruct);
        } else {
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager$tryShowMemoryCacheDot$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(activity, nearbyGeneralBubbleStruct, null), 2, null);
                }

                @DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager$tryShowMemoryCacheDot$1$1", f = "NearbyGeneralDotManager.kt", i = {}, l = {340}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager$tryShowMemoryCacheDot$1$1, reason: invalid class name */
                /* loaded from: classes17.dex */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public final /* synthetic */ FragmentActivity $activity;
                    public final /* synthetic */ NearbyGeneralBubbleStruct $cacheRedDot;
                    public int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(FragmentActivity fragmentActivity, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$activity = fragmentActivity;
                        this.$cacheRedDot = nearbyGeneralBubbleStruct;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$activity, this.$cacheRedDot, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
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
                            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2 = this.$cacheRedDot;
                            C1005160c9f c1005160c9f = C1005160c9f.LIZIZ;
                            this.label = 1;
                            obj = nearbyGeneralDotManager.LJFF(nearbyGeneralBubbleStruct2, true, c1005160c9f, this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        if (((Boolean) obj).booleanValue() && (nearbyGeneralBubbleStruct = this.$cacheRedDot) != null) {
                            Integer bubbleAction = nearbyGeneralBubbleStruct.getBubbleAction();
                            int value = NearbyGeneralBubbleAction.ACTION_SHOW_DOT.getValue();
                            if (bubbleAction != null && bubbleAction.intValue() == value) {
                                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct3 = this.$cacheRedDot;
                                if (nearbyGeneralBubbleStruct3 != null && nearbyGeneralBubbleStruct3.isRebootDot()) {
                                    return Unit.INSTANCE;
                                }
                                Object obj2 = C983070ba2.LIZ;
                                C983070ba2.LIZ(this.$cacheRedDot.getFreqKeyArray());
                                NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
                                Context applicationContext = this.$activity.getApplicationContext();
                                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct4 = this.$cacheRedDot;
                                NearbyGeneralBubbleManager.LJJI(applicationContext, nearbyGeneralBubbleStruct4, nearbyGeneralBubbleStruct4.getExposeUploadType());
                                return Unit.INSTANCE;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }
            });
        }
    }

    public static void LIZLLL(int i, NearbyPageType pageType, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("dot_remove_type", i);
        eventMapBuilderNewBuilder.appendParam("page_type", pageType.getServerCode());
        if (nearbyGeneralBubbleStruct != null) {
            eventMapBuilderNewBuilder.appendParam("bubble_type", nearbyGeneralBubbleStruct.getBubbleText());
            eventMapBuilderNewBuilder.appendParam("bubble_type_category", nearbyGeneralBubbleStruct.getBubbleTypeCategory());
            if (nearbyGeneralBubbleStruct.isRebootDot()) {
                eventMapBuilderNewBuilder.appendParam("is_reboot_recover", 1);
            } else {
                eventMapBuilderNewBuilder.appendParam("is_reboot_recover", 0);
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1004600c8l.LIZ(eventMapBuilderNewBuilder, nearbyGeneralBubbleStruct);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("homepage_fresh_notice_remove", mapBuilder);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        NearbyTabDotInfo nearbyTabDotInfoLJIIIZ;
        String bubbleId;
        NearbyTabDotInfo nearbyTabDotInfoLJIIIZ2;
        NearbyGeneralBubbleStruct nearbyGeneralBubble;
        String bubbleId2;
        Keva keva = C1003980c7l.LIZ;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        NearbyGeneralBubbleStruct nearbyGeneralBubble2 = null;
        if (C1003980c7l.LJIIIZ(nearbyPageType) != null && (nearbyTabDotInfoLJIIIZ2 = C1003980c7l.LJIIIZ(nearbyPageType)) != null && nearbyTabDotInfoLJIIIZ2.getNeedClearWhenUserChange()) {
            NearbyTabDotInfo nearbyTabDotInfoLJIIIZ3 = C1003980c7l.LJIIIZ(nearbyPageType);
            if (nearbyTabDotInfoLJIIIZ3 != null) {
                NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
                NearbyGeneralBubbleStruct nearbyGeneralBubble3 = nearbyTabDotInfoLJIIIZ3.getNearbyGeneralBubble();
                if (nearbyGeneralBubble3 != null) {
                    bubbleId2 = nearbyGeneralBubble3.getBubbleId();
                } else {
                    bubbleId2 = null;
                }
                NearbyGeneralBubbleManager.LIZIZ(bubbleId2);
                NearbyGeneralBubbleManager.LIZ(nearbyPageType, "account_change");
            }
            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
            if (nearbyTabDotInfoLJIIIZ3 != null) {
                nearbyGeneralBubble = nearbyTabDotInfoLJIIIZ3.getNearbyGeneralBubble();
            } else {
                nearbyGeneralBubble = null;
            }
            C1021840caZ.LIZJ(nearbyPageType, nearbyGeneralBubble, false, NearbyDotRemoveEvent.UNKNOWN.getValue());
            C1003980c7l.LJIILJJIL(nearbyPageType);
        }
        NearbyPageType nearbyPageType2 = NearbyPageType.TAB_GROUP_BUY;
        if (C1003980c7l.LJIIIZ(nearbyPageType2) != null && (nearbyTabDotInfoLJIIIZ = C1003980c7l.LJIIIZ(nearbyPageType2)) != null && nearbyTabDotInfoLJIIIZ.getNeedClearWhenUserChange()) {
            NearbyTabDotInfo nearbyTabDotInfoLJIIIZ4 = C1003980c7l.LJIIIZ(nearbyPageType2);
            if (nearbyTabDotInfoLJIIIZ4 != null) {
                NearbyGeneralBubbleManager nearbyGeneralBubbleManager2 = NearbyGeneralBubbleManager.LIZ;
                NearbyGeneralBubbleStruct nearbyGeneralBubble4 = nearbyTabDotInfoLJIIIZ4.getNearbyGeneralBubble();
                if (nearbyGeneralBubble4 != null) {
                    bubbleId = nearbyGeneralBubble4.getBubbleId();
                } else {
                    bubbleId = null;
                }
                NearbyGeneralBubbleManager.LIZIZ(bubbleId);
                NearbyGeneralBubbleManager.LIZ(nearbyPageType2, "account_change");
            }
            InterfaceC1021830caY interfaceC1021830caY2 = C1021840caZ.LIZ;
            if (nearbyTabDotInfoLJIIIZ4 != null) {
                nearbyGeneralBubble2 = nearbyTabDotInfoLJIIIZ4.getNearbyGeneralBubble();
            }
            C1021840caZ.LIZJ(nearbyPageType2, nearbyGeneralBubble2, false, NearbyDotRemoveEvent.UNKNOWN.getValue());
            C1003980c7l.LJIILJJIL(nearbyPageType2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct r24, boolean r25, X.AbstractC1004940c9J r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralDotManager.LJFF(com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct, boolean, X.0c9J, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJ(int i, boolean z, String str, boolean z2, int i2, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        C1004930c9I c1004930c9I = new C1004930c9I();
        c1004930c9I.LIZ = i;
        c1004930c9I.LIZIZ = z;
        c1004930c9I.LIZJ = str;
        c1004930c9I.LJFF = Integer.valueOf(i2);
        c1004930c9I.LJI = true;
        c1004930c9I.LJII = 1;
        c1004930c9I.LJIIIIZZ = z2;
        c1004930c9I.LJIIIZ = nearbyGeneralBubbleStruct;
        C1004750c90.LIZIZ(c1004930c9I.LIZ());
    }
}
