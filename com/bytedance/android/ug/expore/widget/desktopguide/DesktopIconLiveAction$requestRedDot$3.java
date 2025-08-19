package com.bytedance.android.ug.expore.widget.desktopguide;

import X.C1920750zyQ;
import X.C20992084d;
import X.C20993084e;
import android.net.Uri;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconLiveAction$requestRedDot$3", f = "DesktopIconLiveProvider.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DesktopIconLiveAction$requestRedDot$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $redBadgeStr;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DesktopIconLiveAction$requestRedDot$3(Ref.ObjectRef<String> objectRef, Continuation<? super DesktopIconLiveAction$requestRedDot$3> continuation) {
        super(2, continuation);
        this.$redBadgeStr = objectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DesktopIconLiveAction$requestRedDot$3 desktopIconLiveAction$requestRedDot$3 = new DesktopIconLiveAction$requestRedDot$3(this.$redBadgeStr, continuation);
        desktopIconLiveAction$requestRedDot$3.L$0 = obj;
        return desktopIconLiveAction$requestRedDot$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C20992084d c20992084dLIZ;
        String strLIZ;
        boolean z;
        boolean z2;
        Object objAwait = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objAwait);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwait);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new DesktopIconLiveAction$requestRedDot$3$response$1(null), 3, null);
            this.label = 1;
            objAwait = deferredAsync$default.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C20993084e c20993084e = (C20993084e) objAwait;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        if (c20993084e != null && (c20992084dLIZ = c20993084e.LIZ()) != null) {
            Ref.ObjectRef<String> objectRef2 = this.$redBadgeStr;
            String strLIZIZ = c20992084dLIZ.LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0 && (strLIZ = c20992084dLIZ.LIZ()) != null && strLIZ.length() != 0) {
                String queryParameter = Uri.parse(c20992084dLIZ.LIZ()).getQueryParameter("desktop_app_red_badge_show_type");
                ?? r8 = str;
                if (queryParameter != null) {
                    r8 = queryParameter;
                }
                objectRef.element = r8;
                DesktopIconLiveAction desktopIconLiveAction = DesktopIconLiveAction.g;
                C1920750zyQ c1920750zyQ = DesktopIconLiveAction.j;
                if (c1920750zyQ != null && !c1920750zyQ.LIZIZ) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z3 = !z;
                C1920750zyQ c1920750zyQ2 = DesktopIconLiveAction.k;
                if (c1920750zyQ2 != null && !c1920750zyQ2.LIZIZ) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z4 = !z2;
                desktopIconLiveAction.getClass();
                if (StringsKt__StringsKt.contains$default((CharSequence) r8, (CharSequence) "booking", false, 2, (Object) null) && z3) {
                    C1920750zyQ c1920750zyQ3 = DesktopIconLiveAction.j;
                    if (c1920750zyQ3 != null) {
                        c1920750zyQ3.onShow();
                    }
                } else if (StringsKt__StringsKt.contains$default((CharSequence) r8, (CharSequence) "often", false, 2, (Object) null) && z4) {
                    C1920750zyQ c1920750zyQ4 = DesktopIconLiveAction.k;
                    if (c1920750zyQ4 != null) {
                        c1920750zyQ4.onShow();
                    }
                }
                DesktopIconLiveAction.h = c20992084dLIZ.LIZ();
                objectRef2.element = c20992084dLIZ.LIZIZ();
            }
        }
        DesktopIconLiveAction.i.storeString("desktop_app_red_badge_show_type", (String) objectRef.element);
        DesktopIconLiveAction desktopIconLiveAction2 = DesktopIconLiveAction.g;
        String str2 = this.$redBadgeStr.element;
        T t2 = objectRef.element;
        desktopIconLiveAction2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("desktop_app_red_badge", str2);
        linkedHashMap.put("desktop_app_red_badge_type", t2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_widge_push_red_badge", linkedHashMap, "com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconLiveAction", "com.bytedance.android.ug.expore.widget.desktopguide.DesktopIconLiveAction", "logPullRedDot", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        return Unit.INSTANCE;
    }
}
