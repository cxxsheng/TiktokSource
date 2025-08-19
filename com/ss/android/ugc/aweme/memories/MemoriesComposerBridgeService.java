package com.ss.android.ugc.aweme.memories;

import X.C0L7B;
import X.C0L7C;
import X.C0LKW;
import X.C1387700m6f;
import X.C1G59;
import X.C2268221DjV;
import X.C2276551Dww;
import X.C2317371Fga;
import X.C444680HPb;
import X.C523280KXj;
import X.C736520So3;
import X.C736530So4;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.port.BridgeCallback;
import com.ss.android.ugc.aweme.port.ICreativeMemoriesComposerBridgeService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDslFunctionsKt;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.social.composer.ComposerFrom;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.InitialScene;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.base.Text;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.creation.base.TextExtraType;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class MemoriesComposerBridgeService implements ICreativeMemoriesComposerBridgeService {
    public static final MemoriesComposerBridgeService LIZ = new MemoriesComposerBridgeService();
    public static final Callback LIZIZ = CreationDslKt.callback(AFLambdaS365S0000000_12.get$arr$(485));

    public final Pair<Integer, Integer> LIZ() {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        C736530So4 c736530So4LIZ = C736520So3.LIZ("measureSurfaceSize", applicationLIZIZ, C2276551Dww.LIZ);
        return TuplesKt.to(Integer.valueOf(c736530So4LIZ.LIZLLL.LIZJ), Integer.valueOf(c736530So4LIZ.LIZLLL.LIZLLL));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.memories.MemoriesComposerBridgeService$startComposer$2", f = "MemoriesComposerBridgeService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.memories.MemoriesComposerBridgeService$startComposer$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FragmentActivity $activity;
        public final /* synthetic */ BridgeCallback $bridgeCallback;
        public final /* synthetic */ String $composerConfig;
        public final /* synthetic */ String $composerFeatureConfig;
        public final /* synthetic */ long $start;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, FragmentActivity fragmentActivity, String str2, long j, BridgeCallback bridgeCallback, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$composerConfig = str;
            this.$activity = fragmentActivity;
            this.$composerFeatureConfig = str2;
            this.$start = j;
            this.$bridgeCallback = bridgeCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$composerConfig, this.$activity, this.$composerFeatureConfig, this.$start, this.$bridgeCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v42, types: [T, com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat] */
        /* JADX WARN: Type inference failed for: r1v72 */
        /* JADX WARN: Type inference failed for: r1v73 */
        /* JADX WARN: Type inference failed for: r6v5, types: [T, com.ss.ugc.aweme.EditorComposer] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString5;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString6;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString7;
            EditComposerCompat editComposerCompat;
            List<TextExtra> extra;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    try {
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.MemoriesComposerBridgeService$startComposer$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f111e57, this.$activity);
                        ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("schemaParser router ");
                        sb.append(C444680HPb.LIZIZ(e));
                        C1G59.LJI(composerScheme, StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[MemoriesComposerBridgeService] finally all flow cost:");
                        sb2.append(System.currentTimeMillis() - this.$start);
                        C1387700m6f.LJI(StringBuilderCache.release(sb2));
                        BridgeCallback bridgeCallback = this.$bridgeCallback;
                        if (bridgeCallback != null) {
                            bridgeCallback.finishCall();
                        }
                        C1G59.LIZJ(composerScheme, "schemaParser call finally");
                        MemoriesComposerBridgeService memoriesComposerBridgeService = MemoriesComposerBridgeService.LIZ;
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesComposerBridgeService$startComposer$2$invokeSuspend$$inlined$memoryTrack$5("start_composer", System.currentTimeMillis() - this.$start, null, this.$bridgeCallback), 2, null);
                    }
                    if (TextUtils.isEmpty(this.$composerConfig)) {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f111e58, this.$activity);
                        Unit unit = Unit.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[MemoriesComposerBridgeService] finally all flow cost:");
                        sb3.append(System.currentTimeMillis() - this.$start);
                        C1387700m6f.LJI(StringBuilderCache.release(sb3));
                        BridgeCallback bridgeCallback2 = this.$bridgeCallback;
                        if (bridgeCallback2 != null) {
                            bridgeCallback2.finishCall();
                        }
                        C1G59.LIZJ(ToolsLogBusiness.ComposerScheme.LIZIZ, "schemaParser call finally");
                        MemoriesComposerBridgeService memoriesComposerBridgeService2 = MemoriesComposerBridgeService.LIZ;
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesComposerBridgeService$startComposer$2$invokeSuspend$$inlined$memoryTrack$1("start_composer", System.currentTimeMillis() - this.$start, null, this.$bridgeCallback), 2, null);
                        return unit;
                    }
                    String strDecode = Uri.decode(this.$composerConfig);
                    Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                    JSONObject jSONObject = new JSONObject(strDecode);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("camera");
                    if (jSONObjectOptJSONObject != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("editor");
                    if (jSONObjectOptJSONObject2 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
                    }
                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("infini_editor");
                    if (jSONObjectOptJSONObject3 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject3);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = null;
                    }
                    JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("publish");
                    if (jSONObjectOptJSONObject4 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject4);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = null;
                    }
                    JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("biz_data");
                    if (jSONObjectOptJSONObject5 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject5);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString5 = null;
                    }
                    JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("common_data");
                    if (jSONObjectOptJSONObject6 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject6);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString6 = null;
                    }
                    JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("album");
                    if (jSONObjectOptJSONObject7 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject7);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString7 = null;
                    }
                    CameraComposer cameraComposer = (CameraComposer) C2317371Fga.LIZIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, CameraComposer.class);
                    if (cameraComposer == null) {
                        cameraComposer = new CameraComposer(null, null, null, null, null, null, null, null);
                    }
                    EditComposerCompat editComposerCompat2 = (EditComposerCompat) C2317371Fga.LIZIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, EditComposerCompat.class);
                    ?? editComposerCompat3 = editComposerCompat2;
                    if (editComposerCompat2 == null) {
                        editComposerCompat3 = new EditComposerCompat();
                    }
                    ?? r6 = (EditorComposer) C2317371Fga.LIZIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, EditorComposer.class);
                    PublishComposer publishComposer = (PublishComposer) C2317371Fga.LIZIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4, PublishComposer.class);
                    if (publishComposer == null) {
                        publishComposer = new PublishComposer(null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, null, null);
                    }
                    BizData bizData = (BizData) C2317371Fga.LIZIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString5, BizData.class);
                    if (bizData == null) {
                        bizData = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
                    }
                    CommonData commonData = (CommonData) C2317371Fga.LIZIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString6, CommonData.class);
                    if (commonData == null) {
                        commonData = new CommonData(InitialScene.INITIALSCENE_INVALID, 0);
                    }
                    AlbumComposer albumComposer = (AlbumComposer) C2317371Fga.LIZIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString7, AlbumComposer.class);
                    if (albumComposer == null) {
                        albumComposer = new AlbumComposer(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                    }
                    FeatureConfig featureConfig = (FeatureConfig) C2317371Fga.LIZIZ.fromJson(this.$composerFeatureConfig, FeatureConfig.class);
                    Text text = publishComposer.getText();
                    if (text != null && (extra = text.getExtra()) != null) {
                        for (TextExtra textExtra : extra) {
                            if (textExtra.getType() == null || (textExtra.getType() == TextExtraType.TextExtraTypeUser && textExtra.getUser() == null)) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("illegal argument for ");
                                sb4.append(publishComposer);
                                throw new RuntimeException(StringBuilderCache.release(sb4));
                            }
                        }
                    }
                    editComposerCompat3.setFrom(ComposerFrom.COMPOSER_SCHEMA);
                    C0L7B.LIZ(commonData);
                    Callback callback = MemoriesComposerBridgeService.LIZIZ;
                    callback.setEditCallback(null);
                    if (commonData.getInitialScene() != InitialScene.INITIALSCENE_INVALID) {
                        ToolsLogBusiness.ComposerScheme composerScheme2 = ToolsLogBusiness.ComposerScheme.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("initialScene:");
                        sb5.append(commonData.getInitialScene().name());
                        C1G59.LJIILIIL(composerScheme2, StringBuilderCache.release(sb5));
                        callback.setEditCallback(EditComposerDslFunctionsKt.editCallback(new ALambdaS40S0100100_12(this.$start, this.$bridgeCallback, 14)));
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        objectRef.element = r6;
                        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = editComposerCompat3;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("[MemoriesComposerBridgeService] callback before startComposer cost:");
                        sb6.append(jCurrentTimeMillis - this.$start);
                        C1387700m6f.LJI(StringBuilderCache.release(sb6));
                        BridgeCallback bridgeCallback3 = this.$bridgeCallback;
                        if (bridgeCallback3 != null) {
                            bridgeCallback3.LIZ(cameraComposer, objectRef2, objectRef, publishComposer, albumComposer, bizData, commonData);
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        BridgeCallback bridgeCallback4 = this.$bridgeCallback;
                        GlobalScope globalScope = GlobalScope.INSTANCE;
                        BuildersKt__Builders_commonKt.launch$default(globalScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesComposerBridgeService$startComposer$2$invokeSuspend$$inlined$memoryTrack$2("fill_data", jCurrentTimeMillis2, null, objectRef2, objectRef, bridgeCallback4), 2, null);
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("[MemoriesComposerBridgeService] callback before startComposer cost:");
                        sb7.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        C1387700m6f.LJI(StringBuilderCache.release(sb7));
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        C523280KXj c523280KXj = new C523280KXj(commonData.getInitialScene());
                        FragmentActivity fragmentActivity = this.$activity;
                        T t2 = objectRef2.element;
                        if (!(t2 instanceof EditComposerCompat) || (editComposerCompat = (EditComposerCompat) t2) == null) {
                            editComposerCompat = editComposerCompat3;
                        }
                        c523280KXj.LIZ(fragmentActivity, cameraComposer, editComposerCompat, (EditorComposer) objectRef.element, publishComposer, albumComposer, bizData, null, commonData, featureConfig, null, callback);
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("[MemoriesComposerBridgeService] start composer cost:");
                        sb8.append(System.currentTimeMillis() - jCurrentTimeMillis3);
                        C1387700m6f.LJI(StringBuilderCache.release(sb8));
                        Unit unit2 = Unit.INSTANCE;
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("[MemoriesComposerBridgeService] finally all flow cost:");
                        sb9.append(System.currentTimeMillis() - this.$start);
                        C1387700m6f.LJI(StringBuilderCache.release(sb9));
                        BridgeCallback bridgeCallback5 = this.$bridgeCallback;
                        if (bridgeCallback5 != null) {
                            bridgeCallback5.finishCall();
                        }
                        C1G59.LIZJ(composerScheme2, "schemaParser call finally");
                        BuildersKt__Builders_commonKt.launch$default(globalScope, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesComposerBridgeService$startComposer$2$invokeSuspend$$inlined$memoryTrack$3("start_composer", System.currentTimeMillis() - this.$start, null, this.$bridgeCallback), 2, null);
                        return unit2;
                    }
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append("[MemoriesComposerBridgeService] finally all flow cost:");
                    sb10.append(System.currentTimeMillis() - this.$start);
                    C1387700m6f.LJI(StringBuilderCache.release(sb10));
                    BridgeCallback bridgeCallback6 = this.$bridgeCallback;
                    if (bridgeCallback6 != null) {
                        bridgeCallback6.finishCall();
                    }
                    C1G59.LIZJ(ToolsLogBusiness.ComposerScheme.LIZIZ, "schemaParser call finally");
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesComposerBridgeService$startComposer$2$invokeSuspend$$inlined$memoryTrack$4("start_composer", System.currentTimeMillis() - this.$start, null, this.$bridgeCallback), 2, null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("[MemoriesComposerBridgeService] finally all flow cost:");
                    sb11.append(System.currentTimeMillis() - this.$start);
                    C1387700m6f.LJI(StringBuilderCache.release(sb11));
                    BridgeCallback bridgeCallback7 = this.$bridgeCallback;
                    if (bridgeCallback7 != null) {
                        bridgeCallback7.finishCall();
                    }
                    C1G59.LIZJ(ToolsLogBusiness.ComposerScheme.LIZIZ, "schemaParser call finally");
                    MemoriesComposerBridgeService memoriesComposerBridgeService3 = MemoriesComposerBridgeService.LIZ;
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MemoriesComposerBridgeService$startComposer$2$invokeSuspend$$inlined$memoryTrack$6("start_composer", System.currentTimeMillis() - this.$start, null, this.$bridgeCallback), 2, null);
                    throw th;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.ss.android.ugc.aweme.port.ICreativeMemoriesComposerBridgeService
    public final Object buildCreationDataFromComposer(Object infiniComposer, Intent intent) {
        InfiniComposer infiniComposer2;
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        if (!(infiniComposer instanceof InfiniComposer) || (infiniComposer2 = (InfiniComposer) infiniComposer) == null) {
            infiniComposer2 = new InfiniComposer();
        }
        return C0LKW.LIZ(intent, infiniComposer2);
    }

    @Override // com.ss.android.ugc.aweme.port.ICreativeMemoriesComposerBridgeService
    public final void startComposer(FragmentActivity activity, String composerConfig, String str, BridgeCallback bridgeCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(composerConfig, "composerConfig");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(new C0L7C(CoroutineExceptionHandler.Key, bridgeCallback)), null, new AnonymousClass2(composerConfig, activity, str, System.currentTimeMillis(), bridgeCallback, null), 2, null);
    }
}
