package com.ss.android.ugc.aweme.openplatform.manager;

import X.C1288300jWL;
import X.C528120Kgh;
import X.C535900KtF;
import X.C545210LJs;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.manager.db.OpenPlatformDbHelper;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.manager.OpenIdToUidManager$getUidByOpenId$2", f = "OpenIdToUidManager.kt", i = {0, 0, 0}, l = {57}, m = "invokeSuspend", n = {"$this$withContext", "result", "needNetOpenIds"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes5.dex */
public final class OpenIdToUidManager$getUidByOpenId$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HashMap<String, C528120Kgh>>, Object> {
    public final /* synthetic */ String $clientKey;
    public final /* synthetic */ List<String> $openIds;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ OpenIdToUidManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenIdToUidManager$getUidByOpenId$2(List<String> list, OpenIdToUidManager openIdToUidManager, String str, Continuation<? super OpenIdToUidManager$getUidByOpenId$2> continuation) {
        super(2, continuation);
        this.$openIds = list;
        this.this$0 = openIdToUidManager;
        this.$clientKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OpenIdToUidManager$getUidByOpenId$2 openIdToUidManager$getUidByOpenId$2 = new OpenIdToUidManager$getUidByOpenId$2(this.$openIds, this.this$0, this.$clientKey, continuation);
        openIdToUidManager$getUidByOpenId$2.L$0 = obj;
        return openIdToUidManager$getUidByOpenId$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HashMap<String, C528120Kgh>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        CoroutineScope coroutineScope;
        HashMap map;
        String strLIZ;
        String str;
        String str2;
        Collection<String> collection;
        C528120Kgh c528120Kgh;
        Object objLIZ = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                Collection collection2 = (Set) this.L$2;
                map = (HashMap) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(objLIZ);
                collection = collection2;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objLIZ);
            coroutineScope = (CoroutineScope) this.L$0;
            map = new HashMap();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            List<String> list = this.$openIds;
            OpenIdToUidManager openIdToUidManager = this.this$0;
            String clientKey = this.$clientKey;
            for (String openId : list) {
                openIdToUidManager.getClass();
                try {
                    OpenPlatformDbHelper value = OpenPlatformDbHelper.LIZIZ.getValue();
                    value.getClass();
                    Intrinsics.checkNotNullParameter(clientKey, "clientKey");
                    Intrinsics.checkNotNullParameter(openId, "openId");
                    C545210LJs c545210LJsLIZLLL = value.LIZ.LIZJ().LIZLLL(clientKey, openId);
                    if (c545210LJsLIZLLL != null) {
                        str = c545210LJsLIZLLL.LIZLLL;
                    } else {
                        str = null;
                    }
                    if (c545210LJsLIZLLL != null) {
                        str2 = c545210LJsLIZLLL.LIZJ;
                    } else {
                        str2 = null;
                    }
                    strLIZ = C1288300jWL.LIZ(str, "OpenId2Uid000000", str2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.man.ope16", "guidfdb", "java/lang/Exception", ProfileManager.VERSION);
                    C535900KtF.LIZLLL("OpenIdToUidManager", e);
                    strLIZ = null;
                }
                if (!TextUtils.isEmpty(strLIZ)) {
                    map.put(openId, new C528120Kgh(0, strLIZ));
                } else {
                    Boxing.boxBoolean(linkedHashSet.add(openId));
                }
            }
            if (!linkedHashSet.isEmpty()) {
                OpenIdToUidManager openIdToUidManager2 = this.this$0;
                String str3 = this.$clientKey;
                this.L$0 = coroutineScope;
                this.L$1 = map;
                this.L$2 = linkedHashSet;
                this.label = 1;
                objLIZ = openIdToUidManager2.LIZ(str3, linkedHashSet, this);
                collection = linkedHashSet;
                if (objLIZ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return map;
        }
        Map map2 = (Map) objLIZ;
        OpenIdToUidManager openIdToUidManager3 = this.this$0;
        String str4 = this.$clientKey;
        for (String str5 : collection) {
            if (map2 != null) {
                c528120Kgh = (C528120Kgh) map2.get(str5);
            } else {
                c528120Kgh = null;
            }
            if (c528120Kgh != null) {
                map.put(str5, c528120Kgh);
                BuildersKt__Builders_commonKt.async$default(coroutineScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new OpenIdToUidManager$getUidByOpenId$2$2$1(c528120Kgh, openIdToUidManager3, str4, str5, null), 2, null);
            } else {
                map.put(str5, new C528120Kgh(-4, null));
            }
        }
        return map;
    }
}
