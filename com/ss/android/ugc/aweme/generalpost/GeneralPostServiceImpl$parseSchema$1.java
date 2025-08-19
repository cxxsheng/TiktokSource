package com.ss.android.ugc.aweme.generalpost;

import X.C0KK7;
import X.C2317371Fga;
import X.C438850H2q;
import X.C500380Jd3;
import X.C505250Jku;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.ThemeConfig;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.download.DownloadMonitorData;
import com.ss.android.ugc.aweme.services.download.DownloadVideoListener;
import com.ss.android.ugc.aweme.services.download.IDownloadVideoService;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostMobData;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS24S0500000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.generalpost.GeneralPostServiceImpl$parseSchema$1", f = "GeneralPostServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class GeneralPostServiceImpl$parseSchema$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ Callback $callback;
    public final /* synthetic */ String $schema;
    public final /* synthetic */ String $themeId;
    public int label;
    public final /* synthetic */ GeneralPostServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeneralPostServiceImpl$parseSchema$1(Activity activity, String str, String str2, GeneralPostServiceImpl generalPostServiceImpl, Callback callback, Continuation<? super GeneralPostServiceImpl$parseSchema$1> continuation) {
        super(2, continuation);
        this.$activity = activity;
        this.$themeId = str;
        this.$schema = str2;
        this.this$0 = generalPostServiceImpl;
        this.$callback = callback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeneralPostServiceImpl$parseSchema$1(this.$activity, this.$themeId, this.$schema, this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4;
        BizData bizData;
        BizDataSchemaCompat bizDataSchemaCompat;
        ThemeConfig themeConfig;
        String creationId;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (C438850H2q.LIZ(this.$activity)) {
                Uri uri = Uri.parse(this.$schema);
                String queryParameter = uri.getQueryParameter("composer_data");
                if (queryParameter != null) {
                    String queryParameter2 = uri.getQueryParameter("feature");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        JSONObject jSONObject = new JSONObject(queryParameter);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("infini_editor");
                        if (jSONObjectOptJSONObject != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("biz_data");
                        if (jSONObjectOptJSONObject2 != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("publish");
                        if (jSONObjectOptJSONObject3 != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject3);
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = null;
                        }
                        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("data_config");
                        if (jSONObjectOptJSONObject4 != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject4);
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = null;
                        }
                        EditorComposer editorComposer = (EditorComposer) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, EditorComposer.class);
                        PublishComposer publishComposer = (PublishComposer) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, PublishComposer.class);
                        if (publishComposer == null) {
                            publishComposer = new PublishComposer(null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, null, null);
                        }
                        BizDataCompat bizDataCompat = (BizDataCompat) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, BizDataCompat.class);
                        if (bizDataCompat == null) {
                            bizDataCompat = new BizDataCompat();
                        }
                        DataConfig dataConfig = (DataConfig) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4, DataConfig.class);
                        if (dataConfig == null) {
                            dataConfig = new DataConfig(null, null, null, null, null);
                        }
                        this.this$0.LIZLLL(this.$themeId).LIZJ = CreationDslKt.creation(new ALambdaS24S0500000_9(editorComposer, publishComposer, bizDataCompat, dataConfig, (FeatureConfig) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, queryParameter2, FeatureConfig.class), 0));
                        String queryParameter3 = uri.getQueryParameter("cover");
                        if (queryParameter3 != null) {
                            final GeneralPostServiceImpl generalPostServiceImpl = this.this$0;
                            final String str = this.$themeId;
                            generalPostServiceImpl.LIZ.getClass();
                            C0KK7 c0kk7LIZ = C505250Jku.LIZ(str);
                            if (c0kk7LIZ == null || !FileHelper.LIZ(c0kk7LIZ.LJFF)) {
                                String strHexDigest = Md5Utils.hexDigest(queryParameter3);
                                IDownloadVideoService iDownloadVideoServiceDownloadVideoService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).downloadVideoService();
                                Intrinsics.checkNotNull(strHexDigest);
                                iDownloadVideoServiceDownloadVideoService.startDownload(strHexDigest, queryParameter3, new DownloadVideoListener() { // from class: X.0LCG
                                    @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                                    public final void onCancel() {
                                    }

                                    @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                                    public final void onError(String errorMsg) {
                                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                    }

                                    @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                                    public final void onProgress(int i) {
                                    }

                                    @Override // com.ss.android.ugc.aweme.services.download.DownloadVideoListener
                                    public final void onSuccess(String localPath) {
                                        Intrinsics.checkNotNullParameter(localPath, "localPath");
                                        generalPostServiceImpl.LIZLLL(str).LJFF = localPath;
                                    }
                                }, new DownloadMonitorData(true, true, 0), generalPostServiceImpl.LJ);
                            }
                        }
                        Creation creation = this.this$0.LIZLLL(this.$themeId).LIZJ;
                        Intrinsics.checkNotNull(creation);
                        BizData bizData2 = creation.getBizData();
                        if ((bizData2 == null || (creationId = bizData2.getCreationId()) == null || StringsKt__StringsKt.isBlank(creationId)) && (bizData = creation.getBizData()) != null) {
                            bizData.setCreationId(C500380Jd3.LIZ());
                        }
                        String queryParameter4 = uri.getQueryParameter("story_category");
                        String queryParameter5 = uri.getQueryParameter("theme_title");
                        BizData bizData3 = creation.getBizData();
                        if ((bizData3 instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData3) != null && (themeConfig = bizDataSchemaCompat.getThemeConfig()) != null) {
                            themeConfig.setMobData(new GeneralPostMobData(queryParameter4, queryParameter5));
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("general_post_");
                        sb.append(this.$themeId);
                        sb.append('_');
                        sb.append(System.currentTimeMillis());
                        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().composerInfiniEditIntent(this.$activity, creation, StringBuilderCache.release(sb), this.$callback);
                        return Unit.INSTANCE;
                    }
                    throw new GeneralPostServiceImpl.ParseSchemaException.ComposerData(this.$themeId);
                }
                throw new GeneralPostServiceImpl.ParseSchemaException.SchemaFormat(this.$themeId);
            }
            throw new GeneralPostServiceImpl.ParseSchemaException.Network(this.$themeId);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
