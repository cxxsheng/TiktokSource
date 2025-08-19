package com.ss.android.ugc.aweme.social;

import X.C0LCF;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C500380Jd3;
import X.C523280KXj;
import X.C701690RXo;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.creation.CameraComposerSettings;
import com.ss.android.ugc.aweme.creation.ShootWayCheck;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.ISDKService;
import com.ss.android.ugc.aweme.services.SDKServiceImpl;
import com.ss.android.ugc.aweme.services.SplitParams;
import com.ss.android.ugc.aweme.services.composer.IComposerSchemaService;
import com.ss.android.ugc.aweme.services.composer.IMainComposerService;
import com.ss.android.ugc.aweme.services.composer.SchemaCallback;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.camera.EffectCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.edit.MusicCompat;
import com.ss.android.ugc.aweme.services.composer.editor.EditorComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerCompat;
import com.ss.android.ugc.aweme.services.external.pixelplastic.IPixelPlasticService;
import com.ss.android.ugc.aweme.services.external.ui.DuetConfig;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerDownloadConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.DuetRecordShortcutConfig;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.SwitchMain;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl;
import com.ss.android.ugc.aweme.social.schemacheck.ComposerSafeCheckService;
import com.ss.android.ugc.aweme.social.track.TrackingContextExtKt$asTrackingContext$1;
import com.ss.android.ugc.aweme.social.util.ComposerMobUtilKt;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.InitialScene;
import com.ss.ugc.aweme.creation.JumpType;
import com.ss.ugc.aweme.creation.MVDataConfig;
import com.ss.ugc.aweme.creation.MVTargetPageType;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.album.AlbumCustomCellType;
import com.ss.ugc.aweme.creation.base.Text;
import com.ss.ugc.aweme.creation.base.TextExtra;
import com.ss.ugc.aweme.creation.base.TextExtraType;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.DuetMovie;
import com.ss.ugc.aweme.creation.camera.DuetSwitchMain;
import com.ss.ugc.aweme.creation.camera.Effect;
import com.ss.ugc.aweme.creation.camera.Feature;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.effect.EditorEffect;
import com.ss.ugc.aweme.music.Music;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticContextModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticEnterFrom;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticExtra;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS0S01000000_12;
import kotlin.jvm.internal.ALambdaS24S0500000_9;
import kotlin.jvm.internal.ALambdaS2S0700000_9;
import kotlin.jvm.internal.ALambdaS2S0800000_12;
import kotlin.jvm.internal.ALambdaS2S0900000_12;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;

/* loaded from: classes5.dex */
public final class ComposerSchemaServiceImpl implements IComposerSchemaService {
    public static final ComposerSchemaServiceImpl LIZ = new ComposerSchemaServiceImpl();
    public static final SDKServiceImpl LIZIZ = new SDKServiceImpl();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS309S0000000_12.get$arr$(438));
    public static final Callback LIZLLL = CreationDslKt.callback(AFLambdaS365S0000000_12.get$arr$(711));
    public static Pair<Boolean, ? extends DialogFragment> LJ;
    public static SchemaCallback LJFF;

    public static Callback LIZJ() {
        return LIZLLL;
    }

    public static Gson LIZLLL() {
        return (Gson) LIZJ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSchemaService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void editFirstFrameRender() {
        /*
            r3 = this;
            kotlin.Pair<java.lang.Boolean, ? extends androidx.fragment.app.DialogFragment> r0 = com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl.LJ
            if (r0 == 0) goto L43
            java.lang.Object r0 = r0.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r1 = r0.booleanValue()
            r0 = 1
            if (r1 != r0) goto L43
        L11:
            r2 = 0
            if (r0 == 0) goto L3e
            kotlin.Pair<java.lang.Boolean, ? extends androidx.fragment.app.DialogFragment> r0 = com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl.LJ
            if (r0 == 0) goto L41
            java.lang.Object r1 = r0.getSecond()
            androidx.fragment.app.DialogFragment r1 = (androidx.fragment.app.DialogFragment) r1
        L1e:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment r1 = (com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment) r1
            if (r1 == 0) goto L2b
            r0 = 100
            r1.aggregatingProgress(r0)
        L2b:
            com.ss.android.ugc.aweme.services.composer.SchemaCallback r0 = com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl.LJFF
            if (r0 == 0) goto L32
            r0.finish()
        L32:
            com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil r0 = com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil.LIZ
            X.0LCC r0 = com.ss.android.ugc.aweme.tools.infini.launch.AnnualMemoryPackComposer2NLEModel.LIZIZ
            r0.getClass()
            long r0 = com.ss.android.ugc.aweme.tools.infini.launch.AnnualMemoryPackComposer2NLEModel.LIZLLL
            com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil.LIZIZ(r0)
        L3e:
            com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl.LJFF = r2
            return
        L41:
            r1 = r2
            goto L1e
        L43:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl.editFirstFrameRender():void");
    }

    public static void LIZ(PublishComposer publishComposer) {
        List<TextExtra> extra;
        Text text = publishComposer.getText();
        if (text != null && (extra = text.getExtra()) != null) {
            for (TextExtra textExtra : extra) {
                if (textExtra.getType() == null || (textExtra.getType() == TextExtraType.TextExtraTypeUser && textExtra.getUser() == null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("illegal argument for ");
                    sb.append(publishComposer);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSchemaService
    public final Pair<Creation, CommonData> uriToCreation(Uri composerUri) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        Object objCreateFailure5;
        Object objCreateFailure6;
        Object objCreateFailure7;
        Object objCreateFailure8;
        Object objCreateFailure9;
        Intrinsics.checkNotNullParameter(composerUri, "composerUri");
        String queryParameter = composerUri.getQueryParameter("config");
        if (queryParameter == null) {
            return null;
        }
        try {
            objCreateFailure = new JsonParser().parse(queryParameter).getAsJsonObject();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.com385", "uriToCreation", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JsonObject jsonObject = (JsonObject) objCreateFailure;
        if (jsonObject == null) {
            return null;
        }
        JsonElement jsonElement = jsonObject.get("camera");
        JsonElement jsonElement2 = jsonObject.get("editor");
        JsonElement jsonElement3 = jsonObject.get("infini_editor");
        JsonElement jsonElement4 = jsonObject.get("publish");
        JsonElement jsonElement5 = jsonObject.get("biz_data");
        JsonElement jsonElement6 = jsonObject.get("album");
        JsonElement jsonElement7 = jsonObject.get("data_config");
        JsonElement jsonElement8 = jsonObject.get("common_data");
        try {
            objCreateFailure2 = (CameraComposer) LIZLLL().fromJson(jsonElement, CameraComposer.class);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.so.com385", "uriToCreation", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        CameraComposer cameraComposer = (CameraComposer) objCreateFailure2;
        try {
            objCreateFailure3 = (EditComposerCompat) LIZLLL().fromJson(jsonElement2, EditComposerCompat.class);
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.so.com385", "uriToCreation", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        if (Result.m1872isFailureimpl(objCreateFailure3)) {
            objCreateFailure3 = null;
        }
        EditComposerCompat editComposerCompat = (EditComposerCompat) objCreateFailure3;
        try {
            objCreateFailure4 = (EditorComposerCompat) LIZLLL().fromJson(jsonElement3, EditorComposerCompat.class);
            Result.m1866constructorimpl(objCreateFailure4);
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.so.com385", "uriToCreation", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure4 = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure4);
        }
        if (Result.m1872isFailureimpl(objCreateFailure4)) {
            objCreateFailure4 = null;
        }
        EditorComposerCompat editorComposerCompat = (EditorComposerCompat) objCreateFailure4;
        try {
            objCreateFailure5 = (PublishComposerCompat) LIZLLL().fromJson(jsonElement4, PublishComposerCompat.class);
            Result.m1866constructorimpl(objCreateFailure5);
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.so.com385", "uriToCreation", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure5 = ResultKt.createFailure(th5);
            Result.m1866constructorimpl(objCreateFailure5);
        }
        if (Result.m1872isFailureimpl(objCreateFailure5)) {
            objCreateFailure5 = null;
        }
        PublishComposerCompat publishComposerCompat = (PublishComposerCompat) objCreateFailure5;
        try {
            objCreateFailure6 = (BizDataCompat) LIZLLL().fromJson(jsonElement5, BizDataCompat.class);
            Result.m1866constructorimpl(objCreateFailure6);
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.so.com385", "uriToCreation", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure6 = ResultKt.createFailure(th6);
            Result.m1866constructorimpl(objCreateFailure6);
        }
        if (Result.m1872isFailureimpl(objCreateFailure6)) {
            objCreateFailure6 = null;
        }
        BizDataCompat bizDataCompat = (BizDataCompat) objCreateFailure6;
        try {
            objCreateFailure7 = (AlbumComposerCompat) LIZLLL().fromJson(jsonElement6, AlbumComposerCompat.class);
            Result.m1866constructorimpl(objCreateFailure7);
        } catch (Throwable th7) {
            CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.so.com385", "uriToCreation", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure7 = ResultKt.createFailure(th7);
            Result.m1866constructorimpl(objCreateFailure7);
        }
        if (Result.m1872isFailureimpl(objCreateFailure7)) {
            objCreateFailure7 = null;
        }
        AlbumComposerCompat albumComposerCompat = (AlbumComposerCompat) objCreateFailure7;
        try {
            objCreateFailure8 = (DataConfig) LIZLLL().fromJson(jsonElement7, DataConfig.class);
            Result.m1866constructorimpl(objCreateFailure8);
        } catch (Throwable th8) {
            CatcherTrace.reportThrowable(th8, "c.s.a.u.aw.so.com385", "uriToCreation", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure8 = ResultKt.createFailure(th8);
            Result.m1866constructorimpl(objCreateFailure8);
        }
        if (Result.m1872isFailureimpl(objCreateFailure8)) {
            objCreateFailure8 = null;
        }
        DataConfig dataConfig = (DataConfig) objCreateFailure8;
        try {
            objCreateFailure9 = (CommonData) LIZLLL().fromJson(jsonElement8, CommonData.class);
            Result.m1866constructorimpl(objCreateFailure9);
        } catch (Throwable th9) {
            CatcherTrace.reportThrowable(th9, "c.s.a.u.aw.so.com385", "uriToCreation", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure9 = ResultKt.createFailure(th9);
            Result.m1866constructorimpl(objCreateFailure9);
        }
        CommonData commonData = new CommonData(InitialScene.INITIALSCENE_INVALID, 0);
        if (Result.m1872isFailureimpl(objCreateFailure9)) {
            objCreateFailure9 = commonData;
        }
        return TuplesKt.to(CreationDslKt.creation(new ALambdaS2S0700000_9(cameraComposer, editComposerCompat, editorComposerCompat, publishComposerCompat, bizDataCompat, albumComposerCompat, dataConfig, 0)), objCreateFailure9);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl$schemaParser$1", f = "ComposerSchemaServiceImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {303, 323, 354}, m = "invokeSuspend", n = {"encodeToString", "cameraComposer", "editComposerCompat", "infiniEditComposer", "publishComposer", "bizData", "albumComposer", "dataConfig", "feature", "annualMemorySchemaParser", "encodeToString", "cameraComposer", "editComposerCompat", "infiniEditComposer", "publishComposer", "bizData", "albumComposer", "dataConfig", "feature", "result", "templateStartTime", "encodeToString", "cameraComposer", "editComposerCompat", "infiniEditComposer", "publishComposer", "bizData", "albumComposer", "dataConfig", "feature"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
    /* renamed from: com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl$schemaParser$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Activity $activity;
        public final /* synthetic */ Ref.ObjectRef<DialogFragment> $annualDialogFragment;
        public final /* synthetic */ boolean $autoTest;
        public final /* synthetic */ String $autoTestId;
        public final /* synthetic */ Ref.ObjectRef<CommonData> $commonData;
        public final /* synthetic */ String $data;
        public final /* synthetic */ String $featureConfig;
        public final /* synthetic */ Ref.BooleanRef $isAnnualMemory;
        public final /* synthetic */ String $rawSchema;
        public final /* synthetic */ SchemaCallback $schemaCallback;
        public long J$0;
        public Object L$0;
        public Object L$1;
        public Object L$10;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public Object L$7;
        public Object L$8;
        public Object L$9;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Activity activity, Ref.ObjectRef<CommonData> objectRef, String str2, String str3, Ref.BooleanRef booleanRef, Ref.ObjectRef<DialogFragment> objectRef2, SchemaCallback schemaCallback, boolean z, String str4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$data = str;
            this.$activity = activity;
            this.$commonData = objectRef;
            this.$featureConfig = str2;
            this.$rawSchema = str3;
            this.$isAnnualMemory = booleanRef;
            this.$annualDialogFragment = objectRef2;
            this.$schemaCallback = schemaCallback;
            this.$autoTest = z;
            this.$autoTestId = str4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$data, this.$activity, this.$commonData, this.$featureConfig, this.$rawSchema, this.$isAnnualMemory, this.$annualDialogFragment, this.$schemaCallback, this.$autoTest, this.$autoTestId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:134:0x0420  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x044f A[Catch: all -> 0x049f, Exception -> 0x04a2, TRY_LEAVE, TryCatch #6 {Exception -> 0x04a2, blocks: (B:135:0x0421, B:137:0x0439, B:139:0x044f, B:83:0x0204, B:86:0x0219, B:89:0x022f, B:92:0x0260, B:95:0x0291, B:100:0x02b2, B:105:0x02c1, B:107:0x02d4), top: B:246:0x0204 }] */
        /* JADX WARN: Removed duplicated region for block: B:177:0x051c A[Catch: all -> 0x05cc, Exception -> 0x05cf, TRY_LEAVE, TryCatch #25 {Exception -> 0x05cf, all -> 0x05cc, blocks: (B:175:0x0514, B:177:0x051c, B:81:0x01fa, B:84:0x0209, B:87:0x0221, B:90:0x0254, B:93:0x026c, B:96:0x0296, B:98:0x02a8, B:103:0x02ba, B:172:0x04f1), top: B:267:0x01fa }] */
        /* JADX WARN: Removed duplicated region for block: B:191:0x0555 A[Catch: Exception -> 0x05ca, all -> 0x065f, TRY_ENTER, TryCatch #9 {Exception -> 0x05ca, blocks: (B:196:0x0586, B:197:0x058b, B:191:0x0555, B:193:0x0570, B:194:0x0574), top: B:243:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:196:0x0586 A[Catch: Exception -> 0x05ca, all -> 0x065f, TryCatch #9 {Exception -> 0x05ca, blocks: (B:196:0x0586, B:197:0x058b, B:191:0x0555, B:193:0x0570, B:194:0x0574), top: B:243:0x0013 }] */
        /* JADX WARN: Removed duplicated region for block: B:219:0x0644  */
        /* JADX WARN: Removed duplicated region for block: B:223:0x0656 A[PHI: r0
          0x0656: PHI (r0v10 com.ss.android.ugc.aweme.services.composer.SchemaCallback) = 
          (r0v23 com.ss.android.ugc.aweme.services.composer.SchemaCallback)
          (r0v186 com.ss.android.ugc.aweme.services.composer.SchemaCallback)
         binds: [B:215:0x0634, B:222:0x0654] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:232:0x066f  */
        /* JADX WARN: Removed duplicated region for block: B:234:0x067d  */
        /* JADX WARN: Removed duplicated region for block: B:236:0x0681  */
        /* JADX WARN: Removed duplicated region for block: B:244:0x0338 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:263:0x047e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r0v155, types: [T, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v31, types: [T, java.lang.Object, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r41) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 1672
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static final void LIZ(final CameraComposerSettings cameraComposerSettings, final Ref.ObjectRef objectRef, final Ref.ObjectRef objectRef2, final Ref.ObjectRef objectRef3, final Activity activity, final AlbumComposer albumComposer, final CameraComposer cameraComposer, final EditorComposer editorComposer, final EditComposerCompat editComposerCompat, final PublishComposer publishComposer, final DataConfig dataConfig, final FeatureConfig featureConfig, final String str) {
            ComposerSafeCheckService composerSafeCheckService = ComposerSafeCheckService.LIZ;
            if (composerSafeCheckService.needCheck()) {
                composerSafeCheckService.check(str, ((BizData) objectRef.element).getShootWay(), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl$schemaParser$1$parserWithSafeCheck$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        ComposerSchemaServiceImpl.AnonymousClass1.invokeSuspend$parserWithShootWayCheck(cameraComposerSettings, objectRef, objectRef2, objectRef3, activity, albumComposer, cameraComposer, editorComposer, editComposerCompat, publishComposer, dataConfig, featureConfig, str);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                invokeSuspend$parserWithShootWayCheck(cameraComposerSettings, objectRef, objectRef2, objectRef3, activity, albumComposer, cameraComposer, editorComposer, editComposerCompat, publishComposer, dataConfig, featureConfig, str);
            }
        }

        public static final void invokeSuspend$parserWithShootWayCheck(CameraComposerSettings cameraComposerSettings, Ref.ObjectRef<BizDataSchemaCompat> objectRef, Ref.ObjectRef<CommonData> objectRef2, Ref.ObjectRef<String> objectRef3, Activity activity, AlbumComposer albumComposer, CameraComposer cameraComposer, EditorComposer editorComposer, EditComposerCompat editComposerCompat, PublishComposer publishComposer, DataConfig dataConfig, FeatureConfig featureConfig, String str) {
            ShootWayCheck shootWayCheck = cameraComposerSettings.getShootWayCheck();
            if (shootWayCheck != null && Intrinsics.areEqual(shootWayCheck.getEnabled(), Boolean.TRUE)) {
                ComposerSchemaServiceImpl composerSchemaServiceImpl = ComposerSchemaServiceImpl.LIZ;
                objectRef.element.getShootWay();
            }
            C1G59.LJIILJJIL(ToolsLogBusiness.ComposerScheme.LIZIZ, "ShootWayChecker", "start no need to check");
            ComposerSchemaServiceImpl composerSchemaServiceImpl2 = ComposerSchemaServiceImpl.LIZ;
            BizDataSchemaCompat bizDataSchemaCompat = objectRef.element;
            Intrinsics.checkNotNull(bizDataSchemaCompat);
            ComposerSchemaServiceImpl.LJ(activity, albumComposer, cameraComposer, editorComposer, editComposerCompat, publishComposer, bizDataSchemaCompat, dataConfig, objectRef2.element, featureConfig, null, str);
        }
    }

    public static final class EffectJsonDeserializer implements JsonDeserializer<Effect> {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [com.ss.ugc.aweme.creation.camera.Effect, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v6 */
        @Override // com.google.gson.JsonDeserializer
        public final Effect deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext context) {
            ?? r1;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                EffectCompat effectCompat = (EffectCompat) context.deserialize(jsonElement, EffectCompat.class);
                Result.m1866constructorimpl(effectCompat);
                r1 = effectCompat;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.ComposerSchemaServiceImpl$EffectJsonDeserializer", "des2", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                r1 = objCreateFailure;
            }
            ResultKt.throwOnFailure(r1);
            Intrinsics.checkNotNullExpressionValue(r1, "getOrThrow(...)");
            return r1;
        }
    }

    public static final class MusicJsonDeserializer implements JsonDeserializer<Music> {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [com.ss.ugc.aweme.music.Music, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v6 */
        @Override // com.google.gson.JsonDeserializer
        public final Music deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext context) {
            ?? r1;
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                MusicCompat musicCompat = (MusicCompat) context.deserialize(jsonElement, MusicCompat.class);
                Result.m1866constructorimpl(musicCompat);
                r1 = musicCompat;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.ComposerSchemaServiceImpl$MusicJsonDeserializer", "des2", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                r1 = objCreateFailure;
            }
            ResultKt.throwOnFailure(r1);
            Intrinsics.checkNotNullExpressionValue(r1, "getOrThrow(...)");
            return r1;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSchemaService
    public final Uri creationAppendToUri(Uri uri, Creation creation, CommonData commonData) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        try {
            objCreateFailure = new JsonParser().parse(uri.getQueryParameter("config")).getAsJsonObject();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.com385", "creationAppendToUri", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        JsonObject jsonObject = new JsonObject();
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = jsonObject;
        }
        JsonObject jsonObject2 = (JsonObject) objCreateFailure;
        jsonObject2.add("camera", GsonProtectorUtils.toJsonTree(LIZLLL(), creation.getCamera()));
        jsonObject2.add("editor", GsonProtectorUtils.toJsonTree(LIZLLL(), creation.getEditor()));
        jsonObject2.add("infini_editor", GsonProtectorUtils.toJsonTree(LIZLLL(), creation.getInfiniEditor()));
        jsonObject2.add("publish", GsonProtectorUtils.toJsonTree(LIZLLL(), creation.getPublish()));
        jsonObject2.add("biz_data", GsonProtectorUtils.toJsonTree(LIZLLL(), creation.getBizData()));
        jsonObject2.add("album", GsonProtectorUtils.toJsonTree(LIZLLL(), creation.getAlbum()));
        jsonObject2.add("data_config", GsonProtectorUtils.toJsonTree(LIZLLL(), creation.getDataConfig()));
        jsonObject2.add("common_data", GsonProtectorUtils.toJsonTree(LIZLLL(), commonData));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
        HunterUtilsKt.LJ(builderBuildUpon, "config");
        Uri uriBuild = builderBuildUpon.appendQueryParameter("config", jsonObject2.toString()).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSchemaService
    public final void schemaParser(Activity activity, Uri composerUri, Creation creation, CommonData commonData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(composerUri, "composerUri");
        Intrinsics.checkNotNullParameter(creation, "creation");
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        AlbumComposer album = creation.getAlbum();
        if (album == null) {
            album = new AlbumComposerCompat();
        }
        CameraComposer camera = creation.getCamera();
        if (camera == null) {
            camera = new CameraComposer(null, null, null, null, null, null, null, null);
        }
        EditorComposer infiniEditor = creation.getInfiniEditor();
        EditComposerCompat editor = creation.getEditor();
        if (editor == null) {
            editor = new EditComposerCompat();
        }
        PublishComposer publish = creation.getPublish();
        if (publish == null) {
            publish = new PublishComposerCompat();
        }
        BizData bizData = creation.getBizData();
        Intrinsics.checkNotNull(bizData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat");
        BizDataSchemaCompat bizDataSchemaCompat = (BizDataSchemaCompat) bizData;
        DataConfig dataConfig = creation.getDataConfig();
        if (dataConfig == null) {
            dataConfig = new DataConfig(null, null, null, null, null);
        }
        FeatureConfig featureConfig = creation.getFeatureConfig();
        FlowConfig flowConfig = creation.getFlowConfig();
        composerUri.getQueryParameter("config");
        String string = composerUri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LJ(activity, album, camera, infiniEditor, editor, publish, bizDataSchemaCompat, dataConfig, commonData, featureConfig, flowConfig, string);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.ss.ugc.aweme.creation.CommonData] */
    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSchemaService
    public final void schemaParser(Activity activity, String str, String str2, boolean z, String str3, String rawSchema, SchemaCallback schemaCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rawSchema, "rawSchema");
        ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schemaParser   config:");
        sb.append(str);
        sb.append("  activity:");
        sb.append(activity);
        C1G59.LJIILIIL(composerScheme, StringBuilderCache.release(sb));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = new CommonData(InitialScene.INITIALSCENE_INVALID, 0);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(str, activity, objectRef2, str2, rawSchema, booleanRef, objectRef, schemaCallback, z, str3, null), 3, null);
    }

    public static boolean LIZIZ(final Activity activity, final DataConfig dataConfig, final BizData bizData, AlbumComposer albumComposer, EditorComposer editorComposer, PublishComposer publishComposer, Callback callback) {
        final String strLIZ;
        String activityMobJson;
        final PixelPlasticEnterFrom pixelPlasticEnterFrom;
        String templateId;
        String customCellSchema;
        String strName;
        List<String> templateIds;
        EditorEffect effect;
        AlbumCustomCellType customCellType;
        String vidFeatures;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (dataConfig == null) {
            C1G59.LJIILIIL(ToolsLogBusiness.PixelPlastic.INSTANCE, "dealTemplateBusinessJump false, dataConfig is null");
            return false;
        }
        if (bizData == null) {
            C1G59.LJIILIIL(ToolsLogBusiness.PixelPlastic.INSTANCE, "dealTemplateBusinessJump false, bizData is null");
            return false;
        }
        final MVDataConfig mvData = dataConfig.getMvData();
        if (mvData != null && mvData.getTargetPageType() == MVTargetPageType.MVTARGETPAGETYPE_ALBUM && StringExtKt.isNotNullOrEmpty(mvData.getTemplateId())) {
            String creationId = bizData.getCreationId();
            if (creationId != null && creationId.length() != 0) {
                strLIZ = bizData.getCreationId();
            } else {
                strLIZ = C500380Jd3.LIZ();
                bizData.setCreationId(strLIZ);
            }
            Creation creation = CreationDslKt.creation(new ALambdaS24S0500000_9(albumComposer, editorComposer, bizData, publishComposer, callback, 2));
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("creation", creation);
            com.ss.ugc.aweme.creation.Activity activity2 = bizData.getActivity();
            if (activity2 == null || (activityMobJson = activity2.getActivityMobJson()) == null) {
                activityMobJson = "";
            }
            pairArr[1] = TuplesKt.to("activity_mob_json", activityMobJson);
            final Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            final HashMap map = new HashMap();
            if (albumComposer != null && (vidFeatures = albumComposer.getVidFeatures()) != null && !StringsKt__StringsKt.isBlank(vidFeatures)) {
                map.put("extra_features_json", vidFeatures);
            }
            if (Intrinsics.areEqual(bizData.getShootWay(), "publish_card")) {
                pixelPlasticEnterFrom = PixelPlasticEnterFrom.PublishCard.INSTANCE;
            } else if (Intrinsics.areEqual(bizData.getCoreTrackParams().get("from_mv_source"), "music_detail")) {
                pixelPlasticEnterFrom = PixelPlasticEnterFrom.MusicDetail.INSTANCE;
            } else {
                pixelPlasticEnterFrom = PixelPlasticEnterFrom.Composer.INSTANCE;
            }
            Intrinsics.checkNotNullParameter(creation, "<this>");
            CreativeMonitorExperiment.LJFF("shoot", new TrackingContextExtKt$asTrackingContext$1(creation), new ALambdaS482S0200000_9(bizData, dataConfig, 120));
            final long jCurrentTimeMillis = System.currentTimeMillis();
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(activity);
            asyncServiceAsyncSpi.execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.social.ComposerSchemaServiceImpl$dealTemplateBusinessJump$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                    String str;
                    String dynamicTemplateTransitionPath;
                    int iIntValue;
                    Integer numIsDynamicTemplate;
                    List<String> musicIdList;
                    IExternalService execute = iExternalService;
                    Intrinsics.checkNotNullParameter(execute, "$this$execute");
                    IPixelPlasticService iPixelPlasticServicePixelPlasticService = execute.pixelPlasticService();
                    Activity activity3 = activity;
                    String templateId2 = mvData.getTemplateId();
                    if (templateId2 == null) {
                        templateId2 = "";
                    }
                    boolean zAreEqual = Intrinsics.areEqual(mvData.isPicTemplate(), Boolean.TRUE);
                    String shootWay = bizData.getShootWay();
                    if (shootWay == null) {
                        shootWay = "default_composer_mv";
                    }
                    String name = pixelPlasticEnterFrom.getName();
                    String enterFrom = bizData.getEnterFrom();
                    if (enterFrom == null) {
                        enterFrom = pixelPlasticEnterFrom.getName();
                    }
                    PixelPlasticPerformanceMob pixelPlasticPerformanceMob = new PixelPlasticPerformanceMob(jCurrentTimeMillis, 0L, 0L, 0L, false, 0L, false, 0, 0L, false, false, "", 0L, false, 0L, 0L, "", 0L, false, "", 0L, 0L, 0L, -1L);
                    PixelPlasticExtra pixelPlasticExtra = new PixelPlasticExtra("", null, bizData.getShootEnterFrom());
                    MVDataConfig mvData2 = dataConfig.getMvData();
                    if (mvData2 != null && (musicIdList = mvData2.getMusicIdList()) != null) {
                        str = (String) CollectionsKt___CollectionsKt.getOrNull(musicIdList, 0);
                    } else {
                        str = null;
                    }
                    MVDataConfig mvData3 = dataConfig.getMvData();
                    if (mvData3 != null) {
                        dynamicTemplateTransitionPath = mvData3.getDynamicTemplateTransitionPath();
                    } else {
                        dynamicTemplateTransitionPath = null;
                    }
                    MVDataConfig mvData4 = dataConfig.getMvData();
                    if (mvData4 != null && (numIsDynamicTemplate = mvData4.isDynamicTemplate()) != null) {
                        iIntValue = numIsDynamicTemplate.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    String str2 = strLIZ;
                    PixelPlasticEnterFrom pixelPlasticEnterFrom2 = pixelPlasticEnterFrom;
                    IPixelPlasticService.DefaultImpls.launchToAlbum$default(iPixelPlasticServicePixelPlasticService, activity3, templateId2, zAreEqual, new PixelPlasticContextModel(shootWay, str2, name, pixelPlasticEnterFrom2, enterFrom, null, pixelPlasticPerformanceMob, pixelPlasticExtra, pixelPlasticEnterFrom2, null, null, null, str, iIntValue, dynamicTemplateTransitionPath), null, false, 0, mapMapOf, map, 112, null);
                    return Unit.INSTANCE;
                }
            });
            ToolsLogBusiness.PixelPlastic pixelPlastic = ToolsLogBusiness.PixelPlastic.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dealTemplateBusinessJump success composerSchema,launch album,shootWay:");
            sb.append(bizData.getShootWay());
            sb.append(",mvId:");
            MVDataConfig mvData2 = dataConfig.getMvData();
            if (mvData2 != null) {
                templateId = mvData2.getTemplateId();
            } else {
                templateId = null;
            }
            sb.append(templateId);
            sb.append(",albumCustomCellSchema:");
            if (albumComposer != null) {
                customCellSchema = albumComposer.getCustomCellSchema();
            } else {
                customCellSchema = null;
            }
            sb.append(customCellSchema);
            sb.append(",albumCustomCellType:");
            if (albumComposer != null && (customCellType = albumComposer.getCustomCellType()) != null) {
                strName = customCellType.name();
            } else {
                strName = null;
            }
            sb.append(strName);
            sb.append(",fromSoftMvId:");
            if (editorComposer != null && (effect = editorComposer.getEffect()) != null) {
                templateIds = effect.getTemplateIds();
            } else {
                templateIds = null;
            }
            sb.append(templateIds);
            sb.append(",fromMvSource:");
            sb.append(pixelPlasticEnterFrom.getName());
            C1G59.LJIILIIL(pixelPlastic, StringBuilderCache.release(sb));
            return true;
        }
        C1G59.LJIILIIL(ToolsLogBusiness.PixelPlastic.INSTANCE, "dealTemplateBusinessJump false, bizData is null");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IComposerSchemaService
    public final void startCamera(Activity activity, Object cameraComposer, Object editComposerCompat, Object publishComposer, Object obj, Object bizData, Object obj2, Object callback, final RecordConfig config, DuetConfig duetConfig) throws JSONException {
        AlbumComposer albumComposer;
        Integer numValueOf;
        String stickerId;
        Boolean support;
        Integer defaultMode;
        AVMusic aVMusicLJJIIJZLJL;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraComposer, "cameraComposer");
        Intrinsics.checkNotNullParameter(editComposerCompat, "editComposerCompat");
        Intrinsics.checkNotNullParameter(publishComposer, "publishComposer");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(duetConfig, "duetConfig");
        CameraComposer cameraComposer2 = (CameraComposer) cameraComposer;
        EditComposerCompat editComposerCompat2 = (EditComposerCompat) editComposerCompat;
        PublishComposer publishComposer2 = (PublishComposer) publishComposer;
        Integer numValueOf2 = null;
        if (obj instanceof AlbumComposer) {
            albumComposer = (AlbumComposer) obj;
        } else {
            albumComposer = null;
        }
        BizData bizData2 = (BizData) bizData;
        if (cameraComposer2.getDuetMovie() == null) {
            cameraComposer2.setDuetMovie(new DuetMovie(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null));
        }
        DuetMovie duetMovie = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie);
        duetMovie.setOriginVideoFile(duetConfig.getOriginVideo());
        DuetMovie duetMovie2 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie2);
        duetMovie2.setTargetVideoFile(duetConfig.getMp4Path());
        DuetMovie duetMovie3 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie3);
        duetMovie3.setTargetAudioFile(duetConfig.getWavPath());
        DuetMovie duetMovie4 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie4);
        duetMovie4.setAwemeId(duetConfig.getDuetFrom());
        DuetMovie duetMovie5 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie5);
        duetMovie5.setDuetOrigin(duetConfig.getDuetOrigin());
        DuetMovie duetMovie6 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie6);
        duetMovie6.setDuetOriginalGroupId(duetConfig.getDuetOriginalGroupId());
        DuetMovie duetMovie7 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie7);
        duetMovie7.setDuetGroupId(duetConfig.getDuetGroupId());
        DuetMovie duetMovie8 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie8);
        duetMovie8.setDuetSing(duetConfig.isDuetSing());
        DuetMovie duetMovie9 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie9);
        duetMovie9.setChorusMethod(duetConfig.getChorusMethod());
        DuetMovie duetMovie10 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie10);
        duetMovie10.setOutputDir(duetConfig.getOutputDir());
        DuetMovie duetMovie11 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie11);
        duetMovie11.setDuetChallenge(duetConfig.getDuetChallenge());
        DuetMovie duetMovie12 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie12);
        Long awemeDuration = config.getAwemeDuration();
        if (awemeDuration != null) {
            numValueOf = Integer.valueOf((int) awemeDuration.longValue());
        } else {
            numValueOf = null;
        }
        duetMovie12.setAwemeDuration(numValueOf);
        DuetMovie duetMovie13 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie13);
        StickerDownloadConfig mStickerDownloadConfig = duetConfig.getMStickerDownloadConfig();
        if (mStickerDownloadConfig != null) {
            stickerId = mStickerDownloadConfig.getStickerId();
        } else {
            stickerId = null;
        }
        duetMovie13.setGameStickerId(stickerId);
        DuetMovie duetMovie14 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie14);
        duetMovie14.setAwemeAuthor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(FormatExtensionKtKt.toJSONObject(duetConfig.getAuthor())));
        DuetMovie duetMovie15 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie15);
        SwitchMain switchMain = duetConfig.getSwitchMain();
        if (switchMain != null) {
            support = switchMain.getSupport();
        } else {
            support = null;
        }
        SwitchMain switchMain2 = duetConfig.getSwitchMain();
        if (switchMain2 != null) {
            defaultMode = switchMain2.getDefaultMode();
        } else {
            defaultMode = null;
        }
        duetMovie15.setSwitchMain(new DuetSwitchMain(support, defaultMode));
        DuetMovie duetMovie16 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie16);
        duetMovie16.setDuetVideoWidth(Integer.valueOf(duetConfig.getDuetVideoWidth()));
        DuetMovie duetMovie17 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie17);
        duetMovie17.setDuetVideoHeight(Integer.valueOf(duetConfig.getDuetVideoHeight()));
        DuetMovie duetMovie18 = cameraComposer2.getDuetMovie();
        Intrinsics.checkNotNull(duetMovie18);
        duetMovie18.setMaterialMediaType(Integer.valueOf(duetConfig.getMaterialMediaType()));
        Feature feature = cameraComposer2.getFeature();
        if (feature != null) {
            Long videoDownloadDuration = config.getVideoDownloadDuration();
            if (videoDownloadDuration != null) {
                numValueOf2 = Integer.valueOf((int) videoDownloadDuration.longValue());
            }
            feature.setVideoDownloadDuration(numValueOf2);
        }
        if (duetConfig.getMaterialMediaType() != 1 && duetConfig.getMaterialMediaType() != 2) {
            LIZIZ.splitForDuet(new SplitParams(activity, duetConfig.getMinDuration(), duetConfig.getOutputDir(), duetConfig.getOriginVideo(), duetConfig.getWavPath(), duetConfig.getMp4Path(), false, new ISDKService.SplitCallback() { // from class: X.0Gc6
                @Override // com.ss.android.ugc.aweme.services.ISDKService.SplitCallback
                public final void onFail(String errorCode, String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    C1G59.LJI(C423330Gc4.LIZIZ, errorMsg);
                }

                @Override // com.ss.android.ugc.aweme.services.ISDKService.SplitCallback
                public final void onSuccess(int i, int i2) {
                    C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("video&audio split is success. config=");
                    sb.append(config);
                    C1G59.LIZJ(c423330Gc4, StringBuilderCache.release(sb));
                }
            }), true);
        }
        MusicModel musicModel = config.getMusicModel();
        if (musicModel != null && (aVMusicLJJIIJZLJL = C2317371Fga.LJII.LJJIIJZLJL(musicModel)) != null) {
            C701690RXo.LJ().LJI(aVMusicLJJIIJZLJL, false);
        }
        IExternalService.Companion.asyncSpi(activity).execute(new ALambdaS2S0800000_12(activity, cameraComposer2, editComposerCompat2, publishComposer2, bizData2, obj2, albumComposer, callback, 2));
    }

    public static void LJ(Activity activity, AlbumComposer albumComposer, CameraComposer cameraComposer, EditorComposer editorComposer, EditComposerCompat editComposerCompat, PublishComposer publishComposer, BizDataSchemaCompat bizDataSchemaCompat, DataConfig dataConfig, CommonData commonData, FeatureConfig featureConfig, FlowConfig flowConfig, String str) {
        String awemeId;
        String awemeId2;
        String awemeId3;
        String duetOrigin;
        Activity validTopActivity = activity;
        String shootWay = bizDataSchemaCompat.getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        ComposerMobUtilKt.LIZJ(shootWay, str);
        String creationId = bizDataSchemaCompat.getCreationId();
        if (creationId == null || creationId.length() == 0) {
            bizDataSchemaCompat.setCreationId(C500380Jd3.LIZ());
        }
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
        String creationId2 = bizDataSchemaCompat.getCreationId();
        String str2 = "none";
        if (creationId2 == null) {
            creationId2 = "none";
        }
        String shootWay2 = bizDataSchemaCompat.getShootWay();
        if (shootWay2 == null) {
            shootWay2 = "none";
        }
        if (str != null) {
            str2 = str;
        }
        creationXBizServiceImpl.LIZIZ(new C0LCF(creationId2, shootWay2, str2));
        if (!TextUtils.isEmpty(bizDataSchemaCompat.getCustomTrackParamsString())) {
            try {
                bizDataSchemaCompat.setComposerMob((Map) C2317371Fga.LIZIZ.fromJson(bizDataSchemaCompat.getCustomTrackParamsString(), new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: X.087y
                }.getType()));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.com385", "par5alcom6sc", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Callback callback = LIZLLL;
        if (LIZIZ(validTopActivity, dataConfig, bizDataSchemaCompat, albumComposer, editorComposer, publishComposer, callback)) {
            return;
        }
        if (commonData.getInitialScene() != InitialScene.INITIALSCENE_INVALID) {
            ToolsLogBusiness.ComposerScheme composerScheme = ToolsLogBusiness.ComposerScheme.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initialScene:");
            sb.append(commonData.getInitialScene().name());
            C1G59.LJIILIIL(composerScheme, StringBuilderCache.release(sb));
            new C523280KXj(commonData.getInitialScene()).LIZ(validTopActivity, cameraComposer, editComposerCompat, editorComposer, publishComposer, albumComposer, bizDataSchemaCompat, dataConfig, commonData, featureConfig, flowConfig, callback);
            return;
        }
        int type = commonData.getType();
        if (type == JumpType.JUMPTYPE_DUET_VIDEO.getValue()) {
            DuetMovie duetMovie = cameraComposer.getDuetMovie();
            String originDuetResourceUri = null;
            if (duetMovie != null) {
                awemeId = duetMovie.getAwemeId();
            } else {
                awemeId = null;
            }
            if (TextUtils.isEmpty(awemeId)) {
                return;
            }
            if (validTopActivity.isFinishing() || validTopActivity.isDestroyed()) {
                validTopActivity = ActivityStack.getValidTopActivity();
            }
            DuetMovie duetMovie2 = cameraComposer.getDuetMovie();
            if (duetMovie2 != null) {
                DuetRecordShortcutConfig.Builder builder = new DuetRecordShortcutConfig.Builder();
                DuetMovie duetMovie3 = cameraComposer.getDuetMovie();
                if (duetMovie3 != null) {
                    awemeId2 = duetMovie3.getAwemeId();
                } else {
                    awemeId2 = null;
                }
                builder.duetFromAwemeId(awemeId2);
                DuetMovie duetMovie4 = cameraComposer.getDuetMovie();
                if (duetMovie4 == null || (awemeId3 = duetMovie4.getDuetGroupId()) == null) {
                    DuetMovie duetMovie5 = cameraComposer.getDuetMovie();
                    if (duetMovie5 != null) {
                        awemeId3 = duetMovie5.getAwemeId();
                    } else {
                        awemeId3 = null;
                    }
                }
                builder.duetGroupId(awemeId3);
                DuetMovie duetMovie6 = cameraComposer.getDuetMovie();
                if (duetMovie6 == null || (duetOrigin = duetMovie6.getDuetOriginalGroupId()) == null) {
                    DuetMovie duetMovie7 = cameraComposer.getDuetMovie();
                    if (duetMovie7 != null) {
                        duetOrigin = duetMovie7.getDuetOrigin();
                    } else {
                        duetOrigin = null;
                    }
                }
                builder.duetOriginalGroupId(duetOrigin);
                builder.context(validTopActivity);
                builder.enterFrom(bizDataSchemaCompat.getEnterFrom());
                builder.shootWay(bizDataSchemaCompat.getShootWay());
                builder.enterMethod(bizDataSchemaCompat.getEnterMethod());
                builder.isDuetSing(duetMovie2.isDuetSing());
                DuetMovie duetMovie8 = cameraComposer.getDuetMovie();
                if (duetMovie8 != null) {
                    originDuetResourceUri = duetMovie8.getOriginDuetResourceUri();
                }
                builder.originDuetResourceUri(originDuetResourceUri);
                DuetRecordShortcutConfig duetRecordShortcutConfigBuild = builder.build();
                IMainComposerService iMainComposerService = C2317371Fga.LJJIFFI;
                Intrinsics.checkNotNull(publishComposer);
                iMainComposerService.goComposerDuetWithMovie(duetRecordShortcutConfigBuild, cameraComposer, editComposerCompat, publishComposer, bizDataSchemaCompat, null, callback);
                return;
            }
            return;
        }
        if (type == JumpType.JUMPTYPE_DOWNLOAD_VIDEO.getValue()) {
            IExternalService.Companion.asyncSpi(validTopActivity).execute(new ALambdaS2S0800000_12(validTopActivity, editComposerCompat, editorComposer, publishComposer, bizDataSchemaCompat, dataConfig, featureConfig, flowConfig, 0));
            return;
        }
        if (type != JumpType.JUMPTYPE_USE_STICKER.getValue() && type != JumpType.JUMPTYPE_USE_CHALLENGE.getValue() && type != JumpType.JUMPTYPE_NORMAL.getValue() && type != JumpType.JUMPTYPE_DEFAULT.getValue()) {
            if (type == JumpType.JUMPTYPE_IMAGES.getValue()) {
                IExternalService.Companion.asyncSpi(validTopActivity).execute(new ALambdaS2S0800000_12(editorComposer, validTopActivity, publishComposer, bizDataSchemaCompat, dataConfig, featureConfig, flowConfig, editComposerCompat, 1));
                return;
            } else {
                if (type != JumpType.JUMPTYPE_ALBUM.getValue()) {
                    return;
                }
                IExternalService.Companion.asyncSpi(validTopActivity).execute(new ALambdaS2S0900000_12(editorComposer, validTopActivity, albumComposer, publishComposer, bizDataSchemaCompat, dataConfig, featureConfig, flowConfig, editComposerCompat, 0));
                return;
            }
        }
        IExternalService.Companion.asyncSpi(validTopActivity).execute(new ALambdaS0S01000000_12(editorComposer, validTopActivity, cameraComposer, publishComposer, bizDataSchemaCompat, dataConfig, featureConfig, flowConfig, albumComposer, editComposerCompat, 0));
    }
}
