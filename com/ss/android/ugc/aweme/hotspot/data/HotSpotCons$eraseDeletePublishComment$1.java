package com.ss.android.ugc.aweme.hotspot.data;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hunter.jsb.IntAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.data.HotSpotCons$eraseDeletePublishComment$1", f = "HotSpotCons.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class HotSpotCons$eraseDeletePublishComment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $hotspotId;
    public final /* synthetic */ Comment $item;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotCons$eraseDeletePublishComment$1(String str, Comment comment, Continuation<? super HotSpotCons$eraseDeletePublishComment$1> continuation) {
        super(2, continuation);
        this.$hotspotId = str;
        this.$item = comment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSpotCons$eraseDeletePublishComment$1(this.$hotspotId, this.$item, continuation);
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
            String[] stringArray = HotSpotCons.LIZIZ().getStringArray(O.C("hotspot_search_publish_comments_", this.$hotspotId), new String[0]);
            Keva kevaLIZIZ = HotSpotCons.LIZIZ();
            String strC = O.C("hotspot_search_publish_comments_", this.$hotspotId);
            Intrinsics.checkNotNull(stringArray);
            Comment comment = this.$item;
            ArrayList arrayList = new ArrayList();
            for (String str : stringArray) {
                try {
                    new GsonBuilder().registerTypeAdapter(Integer.TYPE, new IntAdapter());
                    if (!Intrinsics.areEqual(((Comment) r3.create().fromJson(str, Comment.class)).getCid(), comment.getCid())) {
                        arrayList.add(str);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.dat.HotSpotCons$eraseDeletePublishComment$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            kevaLIZIZ.storeStringArray(strC, (String[]) arrayList.toArray(new String[0]));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
