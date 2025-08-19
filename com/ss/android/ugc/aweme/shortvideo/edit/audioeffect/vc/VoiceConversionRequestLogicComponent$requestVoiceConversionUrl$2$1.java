package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionRequestLogicComponent$requestVoiceConversionUrl$2$1", f = "VoiceConversionRequestLogicComponent.kt", i = {0, 0, 0, 0}, l = {LivePhotoEditExperiments.DEFAULT}, m = "invokeSuspend", n = {"response", "cacheResponse", "newSpeakers", "startTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes32.dex */
public final class VoiceConversionRequestLogicComponent$requestVoiceConversionUrl$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $appKey;
    public final /* synthetic */ CancellableContinuation<List<Pair<String, String>>> $continuation;
    public final /* synthetic */ List<String> $speakers;
    public final /* synthetic */ String $type;
    public final /* synthetic */ ArrayList<String> $vids;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ VoiceConversionRequestLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VoiceConversionRequestLogicComponent$requestVoiceConversionUrl$2$1(VoiceConversionRequestLogicComponent voiceConversionRequestLogicComponent, String str, List<String> list, ArrayList<String> arrayList, CancellableContinuation<? super List<Pair<String, String>>> cancellableContinuation, String str2, Continuation<? super VoiceConversionRequestLogicComponent$requestVoiceConversionUrl$2$1> continuation) {
        super(2, continuation);
        this.this$0 = voiceConversionRequestLogicComponent;
        this.$type = str;
        this.$speakers = list;
        this.$vids = arrayList;
        this.$continuation = cancellableContinuation;
        this.$appKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VoiceConversionRequestLogicComponent$requestVoiceConversionUrl$2$1(this.this$0, this.$type, this.$speakers, this.$vids, this.$continuation, this.$appKey, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:0|2|166|(1:(2:5|6)(2:7|8))(5:9|10|(3:15|(4:18|(2:20|178)(2:22|177)|(2:176|24)(1:179)|16)|175)(1:14)|21|(2:26|27)(2:28|(2:30|31)(4:32|(2:37|(2:42|43)(5:44|(10:47|(1:49)|50|(3:165|52|(1:54)(1:55))(0)|(1:57)(1:58)|59|(1:61)(1:62)|(2:64|174)(5:65|(1:70)(1:69)|(1:72)(1:73)|74|173)|75|45)|172|76|(2:78|79)(2:80|(1:82))))(4:34|(1:36)(1:38)|(1:40)(0)|(0)(0))|163|164)))|83|(1:88)(1:87)|89|167|(6:91|(3:93|(6:96|(1:98)|99|(6:101|(1:103)|104|(1:108)|109|(7:111|(1:116)(1:115)|(1:118)(1:119)|120|(1:122)|123|171)(1:170))(6:124|(1:126)|127|(1:129)|130|169)|131|94)|168)|132|(1:134)|135|(4:137|(2:139|140)|141|142))|143|(1:145)(5:147|(1:149)|150|(1:152)|153)|146|163|164|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0489, code lost:
    
        r8 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0155 A[Catch: Exception -> 0x048b, TryCatch #1 {Exception -> 0x048b, blocks: (B:6:0x0036, B:10:0x004b, B:12:0x008c, B:26:0x00b3, B:28:0x00f6, B:30:0x00fe, B:32:0x0141, B:34:0x0145, B:42:0x0155, B:44:0x0198, B:45:0x01ab, B:47:0x01b1, B:49:0x01b9, B:50:0x01bc, B:15:0x0093, B:16:0x0097, B:18:0x009d), top: B:166:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0198 A[Catch: Exception -> 0x048b, TryCatch #1 {Exception -> 0x048b, blocks: (B:6:0x0036, B:10:0x004b, B:12:0x008c, B:26:0x00b3, B:28:0x00f6, B:30:0x00fe, B:32:0x0141, B:34:0x0145, B:42:0x0155, B:44:0x0198, B:45:0x01ab, B:47:0x01b1, B:49:0x01b9, B:50:0x01bc, B:15:0x0093, B:16:0x0097, B:18:0x009d), top: B:166:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d0  */
    /* JADX WARN: Type inference failed for: r0v193, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v196, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 1210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc.VoiceConversionRequestLogicComponent$requestVoiceConversionUrl$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
