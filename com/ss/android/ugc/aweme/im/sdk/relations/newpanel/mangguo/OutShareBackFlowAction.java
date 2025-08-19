package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.C1740710vI2;
import X.C560460Lrl;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.route.IRouteAction;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABMangoOutShareInfoSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class OutShareBackFlowAction implements IRouteAction {
    public static final C560460Lrl Companion = new Object() { // from class: X.0Lrl
    };

    private final boolean checkSchemaValid(String str) {
        if (str != null && str.length() != 0) {
            List<String> schemaList = ABMangoOutShareInfoSetting.LIZJ().getSchemaList();
            if (schemaList != null && !schemaList.isEmpty()) {
                Iterator<T> it = schemaList.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str, (String) it.next(), false, 2, null)) {
                        return true;
                    }
                }
                return false;
            }
            IMLog2.LIZJ(IMModuleTag.MANGO_CONTACT, "OutShareBackFlowAction schemaCheckList empty");
            return false;
        }
        IMLog2.LIZJ(IMModuleTag.MANGO_CONTACT, "OutShareBackFlowAction schema empty");
        return false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.OutShareBackFlowAction$open$1", f = "MangoOutShareBackFlowAction.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.OutShareBackFlowAction$open$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ Bundle $extra;
        public final /* synthetic */ String $shareSecUid;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Activity activity, Bundle bundle, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$activity = activity;
            this.$extra = bundle;
            this.$shareSecUid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$activity, this.$extra, this.$shareSecUid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instructions count: 261
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.OutShareBackFlowAction.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        Activity validTopActivity;
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_CONTACT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OutShareBackFlowAction open url = ");
        sb.append(str);
        sb.append(" extra = ");
        sb.append(bundle);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getLive().inLivingRoom() && !platformAbility.getAvTools().LJJJI()) {
            if (bundle == null || (validTopActivity = ActivityStack.getValidTopActivity()) == null) {
                return null;
            }
            String string = bundle.getString("schema");
            if (string == null || !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "://", false, 2, (Object) null)) {
                string = URLDecoder.decode(string);
            }
            if (!checkSchemaValid(string)) {
                IMLog2.LIZJ(iMModuleTag, "OutShareBackFlowAction check schema error");
                return null;
            }
            String string2 = bundle.getString("share_sec_uid");
            if (string2 == null) {
                string2 = "";
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(context, validTopActivity, bundle, string2, null), 3, null);
            return null;
        }
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Context applicationContext = C1740710vI2.LIZJ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, "口令不支持该场景", null, null, 0, false, null, false, 252, null);
        return null;
    }
}
