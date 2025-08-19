package com.ss.android.ugc.aweme.social.infini;

import X.C0QZ8;
import X.C0REM;
import X.C0T5T;
import X.C1879630yu6;
import X.C425250GfA;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.ComponentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.infini.InfiniComposerImportBuilder;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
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
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.social.infini.InfiniModelImagesParser$parseImages$2$1$infiniComposer$1", f = "InfiniModelImagesParser.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class InfiniModelImagesParser$parseImages$2$1$infiniComposer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InfiniComposer>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Intent $intent;
    public int label;
    public final /* synthetic */ InfiniModelImagesParser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniModelImagesParser$parseImages$2$1$infiniComposer$1(InfiniModelImagesParser infiniModelImagesParser, Activity activity, Intent intent, Continuation<? super InfiniModelImagesParser$parseImages$2$1$infiniComposer$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniModelImagesParser;
        this.$activity = activity;
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniModelImagesParser$parseImages$2$1$infiniComposer$1(this.this$0, this.$activity, this.$intent, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InfiniComposer> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<C1879630yu6> list;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String strLJIIIZ = "java/lang/Exception";
            if (EnableTarotV2.LIZ()) {
                C0QZ8 c0qz8 = TarotV2.LJIIIZ;
                String str = this.this$0.LIZIZ;
                Activity activity = this.$activity;
                C0REM c0rem = new C0REM();
                c0rem.LIZ();
                c0rem.LIZIZ();
                TarotV2 tarotV2LIZ = c0qz8.LIZ(str, activity, c0rem);
                C425250GfA c425250GfA = this.this$0.LIZ.LJI;
                if (c425250GfA != null) {
                    Iterator it = ((ArrayList) c425250GfA.LIZIZ()).iterator();
                    while (it.hasNext()) {
                        Uri uri = Uri.parse((String) it.next());
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        tarotV2LIZ.LIZ(1, uri);
                    }
                }
                try {
                    strLJIIIZ = tarotV2LIZ.LJIIIZ();
                    tarotV2LIZ.LIZIZ();
                    list = strLJIIIZ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.inf.InfiniModelImagesParser$parseImages$2$1$infiniComposer$1", "invokeSuspend", strLJIIIZ, ProfileManager.VERSION);
                    return null;
                }
            } else {
                Tarot tarotLIZ = Tarot.LJIIIIZZ.LIZ(this.$activity, this.this$0.LIZIZ);
                C425250GfA c425250GfA2 = this.this$0.LIZ.LJI;
                if (c425250GfA2 != null) {
                    Iterator it2 = ((ArrayList) c425250GfA2.LIZIZ()).iterator();
                    while (it2.hasNext()) {
                        Uri uri2 = Uri.parse((String) it2.next());
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                        tarotLIZ.LIZ(1, uri2);
                    }
                }
                try {
                    List<C1879630yu6> listLJII = tarotLIZ.LJII();
                    tarotLIZ.LIZIZ();
                    list = listLJII;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.so.inf.InfiniModelImagesParser$parseImages$2$1$infiniComposer$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
            ArrayList arrayList = new ArrayList();
            C425250GfA c425250GfA3 = this.this$0.LIZ.LJI;
            if (c425250GfA3 != null) {
                Iterator it3 = ((ArrayList) c425250GfA3.LIZIZ()).iterator();
                while (it3.hasNext()) {
                    Object next = it3.next();
                    Iterator<C1879630yu6> it4 = list.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            C1879630yu6 next2 = it4.next();
                            if (Intrinsics.areEqual(next2.LIZ.toString(), next)) {
                                if (next2 != null) {
                                    arrayList.add(next2);
                                }
                            }
                        }
                    }
                }
            }
            Activity activity2 = this.$activity;
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            InfiniComposerImportBuilder infiniComposerImportBuilder = new InfiniComposerImportBuilder(System.currentTimeMillis(), activity2, (ComponentActivity) activity2);
            infiniComposerImportBuilder.LJFF(arrayList, null, false, null, null, null);
            InfiniComposer infiniComposer = infiniComposerImportBuilder.LIZIZ;
            C0T5T.LJ(new ALambdaS292S0300000_18(this.$intent, (Intent) arrayList, (List<C1879630yu6>) infiniComposer, (InfiniComposer) 39));
            return infiniComposer;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
