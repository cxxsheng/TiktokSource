package kotlin.jvm.internal;

import X.C1869230ydK;
import X.C1895240zJH;
import X.C1895250zJI;
import X.C1G59;
import X.C428640Gkd;
import X.C651402Zh;
import X.InterfaceC1869210ydI;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.INPDynamicTemplateResultCallback;
import com.bytedance.creationkit.jni.NPDynamicResult;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.listener.RequestListener;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ALambdaS28S2200000_37 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS28S2200000_37 aLambdaS28S2200000_37, Object obj) {
        RequestListener withEach = (RequestListener) obj;
        Intrinsics.checkNotNullParameter(withEach, "$this$withEach");
        withEach.onProducerFinishWithFailure(aLambdaS28S2200000_37.s1, aLambdaS28S2200000_37.s0, (Throwable) aLambdaS28S2200000_37.l3, (Map) aLambdaS28S2200000_37.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS28S2200000_37 aLambdaS28S2200000_37, Object obj) {
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        C428640Gkd c428640Gkd = C428640Gkd.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestMusicBeatsInfo downloadMusicInfoWithLocal onSuccess  musicFile:");
        sb.append(path);
        C1G59.LIZJ(c428640Gkd, StringBuilderCache.release(sb));
        ((NPDynamicResult) aLambdaS28S2200000_37.l3).setMusicPath(path);
        ((INPDynamicTemplateResultCallback) aLambdaS28S2200000_37.l2).onSuccess(aLambdaS28S2200000_37.s0, aLambdaS28S2200000_37.s1, (NPDynamicResult) aLambdaS28S2200000_37.l3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS28S2200000_37 aLambdaS28S2200000_37, Object obj) {
        JSONObject combineParams = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(combineParams, "combineParams");
        CopyOnWriteArrayList<InterfaceC1869210ydI> copyOnWriteArrayList = ((LogMonitor) aLambdaS28S2200000_37.l3).iLogs;
        String str = aLambdaS28S2200000_37.s1;
        String str2 = aLambdaS28S2200000_37.s0;
        C1869230ydK c1869230ydK = (C1869230ydK) aLambdaS28S2200000_37.l2;
        Iterator<InterfaceC1869210ydI> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZLLL(str, str2, combineParams, c1869230ydK);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.log.LogMonitor$logError$block$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS28S2200000_37 aLambdaS28S2200000_37, Object obj) {
        JSONObject combineParams = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(combineParams, "combineParams");
        CopyOnWriteArrayList<InterfaceC1869210ydI> copyOnWriteArrayList = ((LogMonitor) aLambdaS28S2200000_37.l3).iLogs;
        String str = aLambdaS28S2200000_37.s1;
        String str2 = aLambdaS28S2200000_37.s0;
        C1869230ydK c1869230ydK = (C1869230ydK) aLambdaS28S2200000_37.l2;
        Iterator<InterfaceC1869210ydI> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZJ(str, str2, combineParams, c1869230ydK);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.log.LogMonitor$logInfo$block$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS28S2200000_37 aLambdaS28S2200000_37, Object obj) {
        JSONObject combineParams = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(combineParams, "combineParams");
        CopyOnWriteArrayList<InterfaceC1869210ydI> copyOnWriteArrayList = ((LogMonitor) aLambdaS28S2200000_37.l3).iLogs;
        String str = aLambdaS28S2200000_37.s1;
        String str2 = aLambdaS28S2200000_37.s0;
        C1869230ydK c1869230ydK = (C1869230ydK) aLambdaS28S2200000_37.l2;
        Iterator<InterfaceC1869210ydI> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJ(str, str2, combineParams, c1869230ydK);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.log.LogMonitor$logWarn$block$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS28S2200000_37 aLambdaS28S2200000_37, Object obj) {
        String str = (String) obj;
        ITalkRoomInteractEmoji iTalkRoomInteractEmoji = null;
        if (TextUtils.isEmpty(str)) {
            ((Function2) aLambdaS28S2200000_37.l2).invoke(Boolean.FALSE, null);
            ALogger.e("InteractAnimation.ResourceReader", "readAndParseInteractEmoji#file empty:" + aLambdaS28S2200000_37.s0);
        } else {
            try {
                iTalkRoomInteractEmoji = (ITalkRoomInteractEmoji) GsonHelper.get().fromJson(str, ITalkRoomInteractEmoji.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.liv1.ani1.dat.InteractResourceReader$readAndParseInteractEmoji$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("InteractAnimation.ResourceReader", "readAndParseInteractEmoji#JSON parse error:" + th);
            }
            if (iTalkRoomInteractEmoji != null) {
                C1895240zJH c1895240zJH = (C1895240zJH) aLambdaS28S2200000_37.l3;
                String str2 = aLambdaS28S2200000_37.s1;
                c1895240zJH.getClass();
                C1895240zJH.LIZIZ(str2, iTalkRoomInteractEmoji.getSenderEmoji());
                C1895240zJH.LIZIZ(str2, iTalkRoomInteractEmoji.getPathEmoji());
                C1895240zJH.LIZIZ(str2, iTalkRoomInteractEmoji.getReceiverEmoji());
                C651402Zh<String, ITalkRoomInteractEmoji> c651402Zh = C1895250zJI.LIZ;
                String key = aLambdaS28S2200000_37.s0;
                Intrinsics.checkNotNullParameter(key, "key");
                if (!TextUtils.isEmpty(key)) {
                    C1895250zJI.LIZ.put(key, iTalkRoomInteractEmoji);
                }
                ((Function2) aLambdaS28S2200000_37.l2).invoke(Boolean.TRUE, iTalkRoomInteractEmoji);
                ALogger.i("InteractAnimation.ResourceReader", "readAndParseInteractEmoji#JSON parse success:" + aLambdaS28S2200000_37.s0 + ",data:" + iTalkRoomInteractEmoji);
            } else {
                ((Function2) aLambdaS28S2200000_37.l2).invoke(Boolean.FALSE, iTalkRoomInteractEmoji);
                ALogger.i("InteractAnimation.ResourceReader", "readAndParseInteractEmoji#JSON parse failed:" + aLambdaS28S2200000_37.s0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S2200000_37(NPDynamicResult nPDynamicResult, INPDynamicTemplateResultCallback iNPDynamicTemplateResultCallback, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l3 = nPDynamicResult;
        this.l2 = iNPDynamicTemplateResultCallback;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S2200000_37(Function2 function2, Function2<? super Boolean, ? super ITalkRoomInteractEmoji, Unit> function22, String str, C1895240zJH c1895240zJH, String str2) {
        super(1);
        this.$t = str2;
        this.l2 = function2;
        this.s0 = function22;
        this.l3 = str;
        this.s1 = c1895240zJH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS28S2200000_37(LogMonitor logMonitor, String str, String str2, C1869230ydK c1869230ydK, int i) {
        super(1);
        this.$t = i;
        this.l3 = logMonitor;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = c1869230ydK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS28S2200000_37(String str, String str2, String str3, Throwable th, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = str3;
        this.l2 = th;
    }
}
