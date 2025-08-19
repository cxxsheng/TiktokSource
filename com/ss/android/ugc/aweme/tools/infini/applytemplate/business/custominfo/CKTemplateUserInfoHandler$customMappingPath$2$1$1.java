package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C1898770zOy;
import X.C2317371Fga;
import X.C527310KfO;
import X.C533280Kp1;
import X.C539780KzV;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback;
import com.ss.android.ugc.aweme.sticker.channel.download.FileUrlModel;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateUserInfoHandler$customMappingPath$2$1$1", f = "CKTemplateUserInfoHandler.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_8}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CKTemplateUserInfoHandler$customMappingPath$2$1$1 extends SuspendLambda implements Function3<NPCustomSlotInfo, String, Continuation<? super String>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;
    public final /* synthetic */ CKTemplateUserInfoHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CKTemplateUserInfoHandler$customMappingPath$2$1$1(CKTemplateUserInfoHandler cKTemplateUserInfoHandler, Continuation<? super CKTemplateUserInfoHandler$customMappingPath$2$1$1> continuation) {
        super(3, continuation);
        this.this$0 = cKTemplateUserInfoHandler;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(NPCustomSlotInfo nPCustomSlotInfo, String str, Continuation<? super String> continuation) {
        CKTemplateUserInfoHandler$customMappingPath$2$1$1 cKTemplateUserInfoHandler$customMappingPath$2$1$1 = new CKTemplateUserInfoHandler$customMappingPath$2$1$1(this.this$0, continuation);
        cKTemplateUserInfoHandler$customMappingPath$2$1$1.L$0 = nPCustomSlotInfo;
        cKTemplateUserInfoHandler$customMappingPath$2$1$1.L$1 = str;
        return cKTemplateUserInfoHandler$customMappingPath$2$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            NPCustomSlotInfo nPCustomSlotInfo = (NPCustomSlotInfo) this.L$0;
            String str = (String) this.L$1;
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(nPCustomSlotInfo, this.this$0, str, null);
            this.L$0 = null;
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateUserInfoHandler$customMappingPath$2$1$1$1", f = "CKTemplateUserInfoHandler.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateUserInfoHandler$customMappingPath$2$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        public final /* synthetic */ NPCustomSlotInfo $customSlotInfo;
        public final /* synthetic */ String $stickerName;
        public Object L$0;
        public int label;
        public final /* synthetic */ CKTemplateUserInfoHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NPCustomSlotInfo nPCustomSlotInfo, CKTemplateUserInfoHandler cKTemplateUserInfoHandler, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$customSlotInfo = nPCustomSlotInfo;
            this.this$0 = cKTemplateUserInfoHandler;
            this.$stickerName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$customSlotInfo, this.this$0, this.$stickerName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<String> listEmptyList;
            UrlModel avatarThumb;
            UrlModel avatarMedium;
            JsonElement jsonElement;
            JsonObject asJsonObject;
            JsonArray asJsonArray;
            JsonElement next;
            String asString;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Throwable th = null;
            asJsonArray = null;
            JsonArray asJsonArray2 = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CKTemplateUserInfoHandler cKTemplateUserInfoHandler = this.this$0;
                this.L$0 = cKTemplateUserInfoHandler;
                this.label = 1;
                final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
                C539780KzV c539780KzV = C533280Kp1.LIZ;
                User user = (User) cKTemplateUserInfoHandler.LIZIZ.getValue();
                if (user == null || (avatarMedium = user.getAvatarMedium()) == null || (listEmptyList = avatarMedium.getUrlList()) == null) {
                    User user2 = (User) cKTemplateUserInfoHandler.LIZIZ.getValue();
                    if (user2 != null && (avatarThumb = user2.getAvatarThumb()) != null) {
                        listEmptyList = avatarThumb.getUrlList();
                    } else {
                        listEmptyList = null;
                    }
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                }
                FileUrlModel fileUrlModel = new FileUrlModel(0, listEmptyList);
                Bundle bundle = new Bundle();
                bundle.putInt("parse_query", 1);
                C533280Kp1.LIZ(fileUrlModel, bundle, new DownloadCallback() { // from class: X.0KoP
                    @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                    public final void onProgress(int i2) {
                    }

                    @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                    public final void onSuccess(String filePath, Bundle bundle2) {
                        Intrinsics.checkNotNullParameter(filePath, "filePath");
                        Continuation<String> continuation = safeContinuation;
                        Result.m1866constructorimpl(filePath);
                        continuation.resumeWith(filePath);
                    }

                    @Override // com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback
                    public final void onFailed(Throwable throwable, Bundle bundle2) {
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        Continuation<String> continuation = safeContinuation;
                        Object objCreateFailure = ResultKt.createFailure(throwable);
                        Result.m1866constructorimpl(objCreateFailure);
                        continuation.resumeWith(objCreateFailure);
                    }
                });
                obj = safeContinuation.getOrThrow();
                if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = (String) obj;
            String effectPath = this.$customSlotInfo.getEffectPath();
            Intrinsics.checkNotNullExpressionValue(effectPath, "getEffectPath(...)");
            InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(FilesKt__UtilsKt.resolve(C1898770zOy.LIZ(effectPath, true), "content.json")), Charsets.UTF_8);
            String str2 = this.$stickerName;
            try {
                JsonObject jsonObject = (JsonObject) C2317371Fga.LIZIZ.fromJson((Reader) inputStreamReader, JsonObject.class);
                if (jsonObject != null && (asJsonArray = jsonObject.getAsJsonArray("children")) != null) {
                    Iterator<JsonElement> it = asJsonArray.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            JsonElement jsonElement2 = next.getAsJsonObject().get("name");
                            if (jsonElement2 != null) {
                                asString = jsonElement2.getAsString();
                            } else {
                                asString = null;
                            }
                            if (Intrinsics.areEqual(asString, str2)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    jsonElement = next;
                } else {
                    jsonElement = null;
                }
                CloseableKt.closeFinally(inputStreamReader, null);
                if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
                    asJsonArray2 = asJsonObject.getAsJsonArray("original_size");
                }
                if (asJsonArray2 != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray2, 10));
                    Iterator<JsonElement> it2 = asJsonArray2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(Boxing.boxInt(it2.next().getAsInt()));
                    }
                    C527310KfO.LIZIZ(str, ((Number) arrayList.get(0)).intValue(), ((Number) arrayList.get(1)).intValue(), str, Bitmap.CompressFormat.JPEG);
                }
                return str;
            } finally {
            }
        }
    }
}
