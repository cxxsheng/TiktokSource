package com.ss.android.ugc.aweme.tools.mvtemplate.cutsame;

import X.C1097270eYE;
import X.C1098780eaf;
import X.C1099170ebI;
import X.C1099180ebJ;
import X.C1099210ebM;
import X.C1101160eeV;
import X.C2317371Fga;
import X.C765500Tth;
import android.content.Context;
import android.net.Uri;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS103S0400000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameGamePlayEffectHelper$waitForGamePlay$2$2$job$1", f = "CutSameGamePlayEffectHelper.kt", i = {0, 1}, l = {108, 114}, m = "invokeSuspend", n = {"savePath", "savePath"}, s = {"L$0", "L$0"})
/* loaded from: classes19.dex */
public final class CutSameGamePlayEffectHelper$waitForGamePlay$2$2$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.ObjectRef<String> $errorMsg;
    public final /* synthetic */ Ref.IntRef $failCount;
    public final /* synthetic */ Ref.FloatRef $finishCount;
    public final /* synthetic */ C1097270eYE $gamePlayConfig;
    public final /* synthetic */ List<MediaItem> $gamePlayItemData;
    public final /* synthetic */ MediaItem $mediaItem;
    public final /* synthetic */ Function1<Integer, Unit> $onProgress;
    public final /* synthetic */ Ref.BooleanRef $successAll;
    public final /* synthetic */ String $templateID;
    public Object L$0;
    public int label;
    public final /* synthetic */ CutSameGamePlayEffectHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CutSameGamePlayEffectHelper$waitForGamePlay$2$2$job$1(MediaItem mediaItem, CutSameGamePlayEffectHelper cutSameGamePlayEffectHelper, C1097270eYE c1097270eYE, String str, Ref.FloatRef floatRef, List<MediaItem> list, Function1<? super Integer, Unit> function1, Ref.ObjectRef<String> objectRef, Ref.IntRef intRef, Ref.BooleanRef booleanRef, Continuation<? super CutSameGamePlayEffectHelper$waitForGamePlay$2$2$job$1> continuation) {
        super(2, continuation);
        this.$mediaItem = mediaItem;
        this.this$0 = cutSameGamePlayEffectHelper;
        this.$gamePlayConfig = c1097270eYE;
        this.$templateID = str;
        this.$finishCount = floatRef;
        this.$gamePlayItemData = list;
        this.$onProgress = function1;
        this.$errorMsg = objectRef;
        this.$failCount = intRef;
        this.$successAll = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CutSameGamePlayEffectHelper$waitForGamePlay$2$2$job$1(this.$mediaItem, this.this$0, this.$gamePlayConfig, this.$templateID, this.$finishCount, this.$gamePlayItemData, this.$onProgress, this.$errorMsg, this.$failCount, this.$successAll, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String strConvertUriToPath;
        Object next;
        String strLIZ;
        String str;
        C1099170ebI c1099170ebI;
        String str2;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    strLIZ = this.L$0;
                    ResultKt.throwOnFailure(objWithContext);
                    c1099170ebI = (C1099170ebI) objWithContext;
                    str2 = strLIZ;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                Object obj2 = this.L$0;
                ResultKt.throwOnFailure(objWithContext);
                str = obj2;
                c1099170ebI = (C1099170ebI) objWithContext;
                str2 = str;
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            if (FileAdapterUtils.LJIJJLI(this.$mediaItem.l)) {
                CutSameGamePlayEffectHelper cutSameGamePlayEffectHelper = this.this$0;
                String str3 = this.$mediaItem.l;
                cutSameGamePlayEffectHelper.getClass();
                strConvertUriToPath = BdFileUtils.convertUriToPath(C2317371Fga.LIZ, Uri.parse(str3));
                if (!FileUtils.LIZJ(strConvertUriToPath)) {
                    FileAdapterUtils.LIZJ(str3, strConvertUriToPath);
                }
                Intrinsics.checkNotNull(strConvertUriToPath);
            } else {
                strConvertUriToPath = this.$mediaItem.l;
            }
            List<C1099210ebM> listLIZIZ = this.$gamePlayConfig.LIZIZ();
            MediaItem mediaItem = this.$mediaItem;
            Iterator<T> it = listLIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1099210ebM) next).LIZ(), mediaItem.h)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1099210ebM c1099210ebM = (C1099210ebM) next;
            if (c1099210ebM == null) {
                c1099210ebM = new C1099210ebM("", "", new ArrayList(), this.$mediaItem.h, "", "", true, false, false, "");
            }
            boolean zLIZ = C1099180ebJ.LIZ(this.$mediaItem.h);
            if (zLIZ) {
                String algorithm = this.$mediaItem.h;
                Intrinsics.checkNotNullParameter(algorithm, "algorithm");
                boolean zAreEqual = Intrinsics.areEqual(UGCMonitor.TYPE_VIDEO, UGCMonitor.TYPE_VIDEO);
                C1101160eeV c1101160eeV = C1101160eeV.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.$mediaItem.h);
                sb.append(this.$mediaItem.a);
                String strRelease = StringBuilderCache.release(sb);
                c1101160eeV.getClass();
                strLIZ = C1101160eeV.LIZ(strConvertUriToPath, strRelease, zAreEqual);
            } else {
                boolean zAreEqual2 = Intrinsics.areEqual(c1099210ebM.LIZJ(), UGCMonitor.TYPE_VIDEO);
                C1101160eeV c1101160eeV2 = C1101160eeV.LIZ;
                String str4 = this.$mediaItem.h;
                c1101160eeV2.getClass();
                strLIZ = C1101160eeV.LIZ(strConvertUriToPath, str4, zAreEqual2);
            }
            if (zLIZ) {
                MediaItem mediaItem2 = this.$mediaItem;
                Context contextLIZIZ = C765500Tth.LIZIZ();
                ALambdaS103S0400000_25 aLambdaS103S0400000_25 = new ALambdaS103S0400000_25((List) this.$gamePlayItemData, (List<MediaItem>) this.this$0, (CutSameGamePlayEffectHelper) this.$finishCount, (Ref.FloatRef) this.$onProgress, (Function1<? super Integer, Unit>) 8);
                this.L$0 = strLIZ;
                this.label = 1;
                objWithContext = C1098780eaf.LIZ(mediaItem2, strLIZ, contextLIZIZ, aLambdaS103S0400000_25, this);
                str = strLIZ;
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c1099170ebI = (C1099170ebI) objWithContext;
                str2 = str;
            } else {
                CutSameServerProcessHelper cutSameServerProcessHelper = (CutSameServerProcessHelper) this.this$0.LIZ.getValue();
                String str5 = this.$templateID;
                this.L$0 = strLIZ;
                this.label = 2;
                cutSameServerProcessHelper.getClass();
                if (Intrinsics.areEqual(c1099210ebM.LIZJ(), UGCMonitor.TYPE_VIDEO)) {
                    objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new CutSameServerProcessHelper$toVideo$2(cutSameServerProcessHelper, str5, strLIZ, strConvertUriToPath, c1099210ebM, null), this);
                } else {
                    objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new CutSameServerProcessHelper$toPicture$2(cutSameServerProcessHelper, str5, strLIZ, strConvertUriToPath, c1099210ebM, null), this);
                }
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c1099170ebI = (C1099170ebI) objWithContext;
                str2 = strLIZ;
            }
        }
        CutSameGamePlayEffectHelper cutSameGamePlayEffectHelper2 = this.this$0;
        MediaItem mediaItem3 = this.$mediaItem;
        Ref.ObjectRef<String> objectRef = this.$errorMsg;
        Ref.IntRef intRef = this.$failCount;
        Ref.BooleanRef booleanRef = this.$successAll;
        if (c1099170ebI.LIZ) {
            cutSameGamePlayEffectHelper2.LJFF.put(mediaItem3.a, str2);
        } else {
            objectRef.element = c1099170ebI.LIZIZ;
            intRef.element++;
            booleanRef.element = false;
        }
        Ref.FloatRef floatRef = this.$finishCount;
        float f = floatRef.element + 1.0f;
        floatRef.element = f;
        this.this$0.LIZLLL = (int) ((f / this.$gamePlayItemData.size()) * 100);
        this.$onProgress.invoke(Boxing.boxInt(this.this$0.LIZ()));
        return Unit.INSTANCE;
    }
}
