package com.ss.android.ugc.aweme.feed.danmaku.utils;

import X.C0X8C;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuRemoteGuideUtil$onFetchGuide$1", f = "DanmakuRemoteGuideUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DanmakuRemoteGuideUtil$onFetchGuide$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C0X8C> $guideList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuRemoteGuideUtil$onFetchGuide$1(List<C0X8C> list, Continuation<? super DanmakuRemoteGuideUtil$onFetchGuide$1> continuation) {
        super(2, continuation);
        this.$guideList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DanmakuRemoteGuideUtil$onFetchGuide$1(this.$guideList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Keva keva = DanmakuRemoteGuideUtil.LIZ;
            DanmakuRemoteGuideUtil.LIZJ(DanmakuRemoteGuideUtil.LIZ(this.$guideList));
            Gson gson = GsonUtil.getGson();
            List<C0X8C> list = this.$guideList;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                try {
                    String json = GsonProtectorUtils.toJson(gson, it.next());
                    if (json != null) {
                        arrayList.add(json);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ut.DanmakuRemoteGuideUtil$onFetchGuide$1", "invokeSuspend", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            DanmakuRemoteGuideUtil.LIZ.storeStringArrayJustDisk("key_guide_list", (String[]) arrayList.toArray(new String[0]));
            DanmakuRemoteGuideUtil.LJII = null;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
