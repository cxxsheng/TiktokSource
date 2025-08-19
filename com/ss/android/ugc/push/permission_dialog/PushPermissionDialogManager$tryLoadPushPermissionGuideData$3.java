package com.ss.android.ugc.push.permission_dialog;

import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionUIGuideLoadListener;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PermissionType;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager$tryLoadPushPermissionGuideData$3", f = "PushPermissionDialogManager.kt", i = {0}, l = {417}, m = "invokeSuspend", n = {"realPermissionType"}, s = {"L$0"})
/* loaded from: classes38.dex */
public final class PushPermissionDialogManager$tryLoadPushPermissionGuideData$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ JSONObject $extraData;
    public final /* synthetic */ boolean $isSingleScene;
    public final /* synthetic */ IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> $loadListener;
    public final /* synthetic */ Ref.ObjectRef<String> $openAllScene;
    public final /* synthetic */ JSONObject $originTrackData;
    public final /* synthetic */ PermissionScene $permissionScene;
    public final /* synthetic */ PermissionType $permissionType;
    public final /* synthetic */ Ref.ObjectRef<String> $singleScene;
    public final /* synthetic */ Ref.ObjectRef<JSONArray> $singleSceneList;
    public final /* synthetic */ boolean $toastEnable;
    public final /* synthetic */ String $triggerMode;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushPermissionDialogManager$tryLoadPushPermissionGuideData$3(PermissionType permissionType, boolean z, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<JSONArray> objectRef2, JSONObject jSONObject, PermissionScene permissionScene, String str, boolean z2, JSONObject jSONObject2, IPushPermissionUIGuideLoadListener<IPushPermissionGuideData> iPushPermissionUIGuideLoadListener, Ref.ObjectRef<String> objectRef3, Continuation<? super PushPermissionDialogManager$tryLoadPushPermissionGuideData$3> continuation) {
        super(2, continuation);
        this.$permissionType = permissionType;
        this.$isSingleScene = z;
        this.$singleScene = objectRef;
        this.$singleSceneList = objectRef2;
        this.$extraData = jSONObject;
        this.$permissionScene = permissionScene;
        this.$triggerMode = str;
        this.$toastEnable = z2;
        this.$originTrackData = jSONObject2;
        this.$loadListener = iPushPermissionUIGuideLoadListener;
        this.$openAllScene = objectRef3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PushPermissionDialogManager$tryLoadPushPermissionGuideData$3(this.$permissionType, this.$isSingleScene, this.$singleScene, this.$singleSceneList, this.$extraData, this.$permissionScene, this.$triggerMode, this.$toastEnable, this.$originTrackData, this.$loadListener, this.$openAllScene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00c1 A[EDGE_INSN: B:124:0x00c1->B:46:0x00c1 BREAK  A[LOOP:1: B:26:0x008d->B:44:0x00bb], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053 A[Catch: Exception -> 0x0114, TryCatch #1 {Exception -> 0x0114, blocks: (B:14:0x003d, B:15:0x0040, B:17:0x0053, B:18:0x005d, B:20:0x0063, B:22:0x006b, B:24:0x0078, B:25:0x0088, B:27:0x008f, B:32:0x00a1, B:33:0x00a5, B:35:0x00a9, B:38:0x00af, B:45:0x00be, B:44:0x00bb, B:46:0x00c1, B:48:0x00c7, B:50:0x00d6, B:53:0x00e0, B:54:0x00e3, B:57:0x00e9, B:60:0x00f0, B:62:0x00f6, B:63:0x00fb, B:65:0x0106, B:66:0x010e), top: B:121:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078 A[Catch: Exception -> 0x0114, LOOP:0: B:23:0x0076->B:24:0x0078, LOOP_END, TryCatch #1 {Exception -> 0x0114, blocks: (B:14:0x003d, B:15:0x0040, B:17:0x0053, B:18:0x005d, B:20:0x0063, B:22:0x006b, B:24:0x0078, B:25:0x0088, B:27:0x008f, B:32:0x00a1, B:33:0x00a5, B:35:0x00a9, B:38:0x00af, B:45:0x00be, B:44:0x00bb, B:46:0x00c1, B:48:0x00c7, B:50:0x00d6, B:53:0x00e0, B:54:0x00e3, B:57:0x00e9, B:60:0x00f0, B:62:0x00f6, B:63:0x00fb, B:65:0x0106, B:66:0x010e), top: B:121:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f A[Catch: Exception -> 0x0114, TryCatch #1 {Exception -> 0x0114, blocks: (B:14:0x003d, B:15:0x0040, B:17:0x0053, B:18:0x005d, B:20:0x0063, B:22:0x006b, B:24:0x0078, B:25:0x0088, B:27:0x008f, B:32:0x00a1, B:33:0x00a5, B:35:0x00a9, B:38:0x00af, B:45:0x00be, B:44:0x00bb, B:46:0x00c1, B:48:0x00c7, B:50:0x00d6, B:53:0x00e0, B:54:0x00e3, B:57:0x00e9, B:60:0x00f0, B:62:0x00f6, B:63:0x00fb, B:65:0x0106, B:66:0x010e), top: B:121:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7 A[Catch: Exception -> 0x0114, TryCatch #1 {Exception -> 0x0114, blocks: (B:14:0x003d, B:15:0x0040, B:17:0x0053, B:18:0x005d, B:20:0x0063, B:22:0x006b, B:24:0x0078, B:25:0x0088, B:27:0x008f, B:32:0x00a1, B:33:0x00a5, B:35:0x00a9, B:38:0x00af, B:45:0x00be, B:44:0x00bb, B:46:0x00c1, B:48:0x00c7, B:50:0x00d6, B:53:0x00e0, B:54:0x00e3, B:57:0x00e9, B:60:0x00f0, B:62:0x00f6, B:63:0x00fb, B:65:0x0106, B:66:0x010e), top: B:121:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6 A[Catch: Exception -> 0x0114, TRY_LEAVE, TryCatch #1 {Exception -> 0x0114, blocks: (B:14:0x003d, B:15:0x0040, B:17:0x0053, B:18:0x005d, B:20:0x0063, B:22:0x006b, B:24:0x0078, B:25:0x0088, B:27:0x008f, B:32:0x00a1, B:33:0x00a5, B:35:0x00a9, B:38:0x00af, B:45:0x00be, B:44:0x00bb, B:46:0x00c1, B:48:0x00c7, B:50:0x00d6, B:53:0x00e0, B:54:0x00e3, B:57:0x00e9, B:60:0x00f0, B:62:0x00f6, B:63:0x00fb, B:65:0x0106, B:66:0x010e), top: B:121:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0182  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.String] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager$tryLoadPushPermissionGuideData$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
