package com.ss.android.ugc.aweme.lvideo.videotask.common;

import X.C0UKO;
import X.C1039703vE;
import X.C832390WeI;
import X.InterfaceC1103330ei0;
import android.app.Activity;
import android.net.Uri;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.VideoTaskReason;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate$lynxReferDataObserver$1$2", f = "LVTVideoTaskDelegate.kt", i = {0, 1}, l = {102, 103}, m = "invokeSuspend", n = {"it", "it"}, s = {"L$1", "L$1"})
/* loaded from: classes19.dex */
public final class LVTVideoTaskDelegate$lynxReferDataObserver$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isLVTLynxPage;
    public Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ LVTVideoTaskDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTVideoTaskDelegate$lynxReferDataObserver$1$2(boolean z, LVTVideoTaskDelegate lVTVideoTaskDelegate, Continuation<? super LVTVideoTaskDelegate$lynxReferDataObserver$1$2> continuation) {
        super(2, continuation);
        this.$isLVTLynxPage = z;
        this.this$0 = lVTVideoTaskDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LVTVideoTaskDelegate$lynxReferDataObserver$1$2(this.$isLVTLynxPage, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object resumedActivity;
        LVTVideoTaskDelegate lVTVideoTaskDelegate;
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    resumedActivity = this.L$1;
                    lVTVideoTaskDelegate = (LVTVideoTaskDelegate) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    C832390WeI c832390WeI = lVTVideoTaskDelegate.a.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lynx show window ");
                    sb.append(resumedActivity);
                    sb.append(" emitted");
                    c832390WeI.log(StringBuilderCache.release(sb), null);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            resumedActivity = this.L$1;
            lVTVideoTaskDelegate = (LVTVideoTaskDelegate) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.$isLVTLynxPage) {
                C832390WeI c832390WeI2 = this.this$0.a.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("lvt lynx page, show float window, delegate=");
                sb2.append(this.this$0);
                c832390WeI2.log(StringBuilderCache.release(sb2), null);
                resumedActivity = ActivityStack.getResumedActivity();
                if (resumedActivity != null && (resumedActivity instanceof AbsBulletContainerActivity)) {
                    lVTVideoTaskDelegate = this.this$0;
                    lVTVideoTaskDelegate.a.LIZ.log("lynx match true", null);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C1039703vE.LIZ.getClass();
                    Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(C0UKO.class));
                    if (obj2 == null) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("inject not found: ");
                        sb3.append(Reflection.getOrCreateKotlinClass(C0UKO.class).getQualifiedName());
                        campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                    }
                    if (!(obj2 instanceof C0UKO)) {
                        obj2 = null;
                    }
                    InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj2;
                    String str2 = "";
                    if (interfaceC1103330ei0 == null || (str = (String) interfaceC1103330ei0.getValue()) == null) {
                        str = "";
                    }
                    Uri uri = Uri.parse(str);
                    String queryParameter = uri.getQueryParameter("surl");
                    if (queryParameter != null) {
                        str2 = queryParameter;
                    }
                    Uri uri2 = Uri.parse(str2);
                    String queryParameter2 = uri.getQueryParameter("from_page");
                    if (queryParameter2 != null && (!StringsKt__StringsKt.isBlank(queryParameter2))) {
                        linkedHashMap.put("previous_page", queryParameter2);
                    }
                    String queryParameter3 = uri2.getQueryParameter("from_page");
                    if (queryParameter3 != null && (!StringsKt__StringsKt.isBlank(queryParameter3))) {
                        linkedHashMap.put("previous_page", queryParameter3);
                    }
                    linkedHashMap.put("enter_from", "lvideo_revisit_page");
                    linkedHashMap.put("is_landscape_status", "0");
                    lVTVideoTaskDelegate.d = linkedHashMap;
                    MutableSharedFlow<Pair<Activity, Boolean>> mutableSharedFlow = lVTVideoTaskDelegate.g;
                    Pair<Activity, Boolean> pair = TuplesKt.to(resumedActivity, Boxing.boxBoolean(true));
                    this.L$0 = lVTVideoTaskDelegate;
                    this.L$1 = resumedActivity;
                    this.label = 1;
                    if (mutableSharedFlow.emit(pair, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                this.this$0.a.LIZ.log("lynx match false", null);
            }
            return Unit.INSTANCE;
        }
        MutableStateFlow<Pair<Boolean, VideoTaskReason>> mutableStateFlow = lVTVideoTaskDelegate.i;
        Pair<Boolean, VideoTaskReason> pair2 = TuplesKt.to(Boxing.boxBoolean(false), VideoTaskReason.LYNX);
        this.L$0 = lVTVideoTaskDelegate;
        this.L$1 = resumedActivity;
        this.label = 2;
        if (mutableStateFlow.emit(pair2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        C832390WeI c832390WeI3 = lVTVideoTaskDelegate.a.LIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("lynx show window ");
        sb4.append(resumedActivity);
        sb4.append(" emitted");
        c832390WeI3.log(StringBuilderCache.release(sb4), null);
        return Unit.INSTANCE;
    }
}
