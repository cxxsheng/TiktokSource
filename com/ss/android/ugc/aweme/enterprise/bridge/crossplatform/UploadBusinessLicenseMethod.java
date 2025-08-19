package com.ss.android.ugc.aweme.enterprise.bridge.crossplatform;

import X.C0WV8;
import X.C23618097d;
import Y.AActionS576S0100000_12;
import Y.ACListenerS540S0100000_12;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.io.BdFile;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity;
import com.ss.android.ugc.aweme.enterprise.util.LoadToolPluginUtil;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class UploadBusinessLicenseMethod extends BaseCommonJavaMethod implements WeakHandler.IHandler, ActivityResultListener {
    public final Lazy A;
    public String a;
    public String b;
    public String c;
    public String d;
    public boolean e;
    public boolean f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9708m;
    public CompositeDisposable n;
    public boolean o;
    public boolean p;
    public int q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f9709t;
    public long u;
    public long v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public UploadBusinessLicenseMethod() {
        this(null);
    }

    public UploadBusinessLicenseMethod(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
        this.a = "";
        this.b = "";
        this.c = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.l = "";
        this.f9708m = true;
        this.o = true;
        this.p = true;
        this.s = "";
        this.u = -1L;
        this.v = -1L;
        this.y = -1;
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(116));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod$onActivityResult$1", f = "UploadBusinessLicenseMethod.kt", i = {0}, l = {301}, m = "invokeSuspend", n = {"photoPath"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod$onActivityResult$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Intent $data;
        public final /* synthetic */ int $resultCode;
        public final /* synthetic */ Uri $uri;
        public Object L$0;
        public int label;
        public final /* synthetic */ UploadBusinessLicenseMethod this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Intent intent, UploadBusinessLicenseMethod uploadBusinessLicenseMethod, int i, Uri uri, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$data = intent;
            this.this$0 = uploadBusinessLicenseMethod;
            this.$resultCode = i;
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$data, this.this$0, this.$resultCode, this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                C02381 c02381 = new C02381(this.this$0, this.$uri, objectRef, null);
                this.L$0 = objectRef;
                this.label = 1;
                if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, c02381, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            this.$data.putExtra("photo_path", (String) objectRef.element);
            this.$data.putExtra("picture_from", "album");
            this.this$0.onActivityResult(1024, this.$resultCode, this.$data);
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod$onActivityResult$1$1", f = "UploadBusinessLicenseMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod$onActivityResult$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Serializable>, Object> {
            public final /* synthetic */ Ref.ObjectRef<String> $photoPath;
            public final /* synthetic */ Uri $uri;
            public int label;
            public final /* synthetic */ UploadBusinessLicenseMethod this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02381(UploadBusinessLicenseMethod uploadBusinessLicenseMethod, Uri uri, Ref.ObjectRef<String> objectRef, Continuation<? super C02381> continuation) {
                super(2, continuation);
                this.this$0 = uploadBusinessLicenseMethod;
                this.$uri = uri;
                this.$photoPath = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02381(this.this$0, this.$uri, this.$photoPath, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Serializable> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.Object, java.lang.String] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objCreateFailure;
                BdFile parentFile;
                Context context;
                Activity activityLIZ;
                ContentResolver contentResolver;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    UploadBusinessLicenseMethod uploadBusinessLicenseMethod = this.this$0;
                    String str = "jpg";
                    boolean z = true;
                    if (uploadBusinessLicenseMethod.w) {
                        WeakReference<Context> weakReference = uploadBusinessLicenseMethod.mContextRef;
                        if (weakReference != null && (context = weakReference.get()) != null && (activityLIZ = C0WV8.LIZ(context)) != null && (contentResolver = activityLIZ.getContentResolver()) != null) {
                            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(contentResolver.getType(this.$uri));
                            if (extensionFromMimeType != null) {
                                str = extensionFromMimeType;
                            }
                        } else {
                            return Boxing.boxBoolean(true);
                        }
                    }
                    Uri uri = this.$uri;
                    Ref.ObjectRef<String> objectRef = this.$photoPath;
                    try {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(File.separator);
                        sb.append(System.currentTimeMillis());
                        sb.append('.');
                        sb.append(str);
                        BdFile bdFile = new BdFile("y+2T0e/qfIqkZDbYHfFiN/8XI5fyqrwX5d+bZ2FLxi1E6LD99U2nJP3Ye36baTAhFJZS46vS", StringBuilderCache.release(sb));
                        BdFile parentFile2 = bdFile.getParentFile();
                        if (parentFile2 == null || !parentFile2.exists()) {
                            z = false;
                        }
                        if (!z && (parentFile = bdFile.getParentFile()) != null) {
                            Boxing.boxBoolean(parentFile.mkdirs());
                        }
                        BdFileSystem.LJ(AppContextManager.INSTANCE.getApplicationContext().getContentResolver().openInputStream(uri), new FileOutputStream(bdFile));
                        ?? absolutePath = bdFile.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        objectRef.element = absolutePath;
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.en.br.cro1.UploadBusinessLicenseMethod$onActivityResult$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    return Result.m1865boximpl(objCreateFailure);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void LJIIIZ(Activity activity) {
        int i;
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", this.i);
        bundle.putString("tips_text", this.g);
        bundle.putString("link_url", this.h);
        bundle.putString("upload_page_name", this.a);
        bundle.putString("camera_page_name", this.b);
        bundle.putString(MiPushMessage.KEY_TITLE, this.j);
        bundle.putString("camera_tips_vertical", this.l);
        bundle.putString("camera_tips_horizontal", this.k);
        if (this.f9708m) {
            i = 0;
        } else {
            i = 4;
        }
        bundle.putInt("show_national_emblem", i);
        bundle.putBoolean("need_show_hint", this.p);
        bundle.putBoolean("need_show_gallery", this.o);
        bundle.putInt("mask_type", this.q);
        bundle.putBoolean("image_type_change", this.w);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) UploadBusinessLicenseActivity.class);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 1024);
    }

    public final void LJIIJ(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, ProfileManager.VERSION);
            jSONObject.put("code", 1);
            jSONObject.put("upload_id", this.r);
            jSONObject2.put("type", "image");
            jSONObject2.put("args", jSONObject);
            jSONObject2.put("msg", "H5_uploadBusinessLicenseCancel");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.br.cro1.upl8", "sencan1etjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        sendEvent("H5_uploadBusinessLicenseCancel", jSONObject2, 3);
    }

    public final void LJIIL(final Activity activity) {
        List<String> listListOf;
        if (PermissionUtils.checkCameraPermission(activity) != 0) {
            final ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12(this, activity, 27);
            if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.CAMERA", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"});
            } else {
                listListOf = CollectionsKt__CollectionsJVMKt.listOf("android.permission.CAMERA");
            }
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-enterprise_UploadBusinessLicenseMethod"));
            ezPermissionRequestBuilderWith.permissions(listListOf);
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0L34
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> list2) {
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    if (!z) {
                        DmtDialog.Builder builder = new DmtDialog.Builder(activity);
                        builder.setMessage(R.string.__res_0x7f112b7b);
                        builder.setPositiveButton(R.string.__res_0x7f112b90, new ACListenerS540S0100000_12(activity, 8));
                        builder.setNegativeButton(R.string.__res_0x7f110cca, new DialogInterface.OnClickListener() { // from class: X.0L37
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                            }
                        });
                        builder.create().showDefaultDialog();
                        this.LJIIJ(ProfileManager.VERSION);
                        return;
                    }
                    aLambdaS537S0200000_12.invoke();
                }
            });
            return;
        }
        LJIIIZ(activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r12) throws org.json.JSONException {
        /*
            r11 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            io.reactivex.disposables.CompositeDisposable r0 = r11.n
            r3 = 1
            r5 = 0
            if (r0 == 0) goto L12
            boolean r0 = r0.isDisposed()
            if (r0 != r3) goto L12
            return
        L12:
            io.reactivex.disposables.CompositeDisposable r0 = r11.n
            if (r0 == 0) goto L19
            r0.dispose()
        L19:
            java.lang.ref.WeakReference<android.content.Context> r0 = r11.mContextRef
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r1 = r0.get()
            android.content.Context r1 = (android.content.Context) r1
            if (r1 == 0) goto L6d
            java.lang.Object r2 = r12.obj
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            java.lang.String r4 = ""
            if (r0 == 0) goto L71
            r0 = 2131831719(0x7f112ba7, float:1.9296472E38)
            java.lang.String r0 = r1.getString(r0)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNegativeToast(r1, r0)
            r0.show()
            org.json.JSONObject r1 = r11.LJIIIIZZ(r5, r4, r4)
        L40:
            r3 = 0
        L41:
            java.lang.String r0 = "image"
            r11.LJIIJJI(r0, r1)
            java.lang.String r4 = "upload_certification_image_result"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "upload_image_source"
            java.lang.String r0 = r11.s
            r2.appendParam(r1, r0)
            if (r3 == 0) goto L6e
            java.lang.String r1 = "success"
        L57:
            java.lang.String r0 = "upload_result"
            r2.appendParam(r0, r1)
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod"
            java.lang.String r7 = "com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod"
            java.lang.String r8 = "handleMsg"
            java.lang.String r9 = "(Landroid/os/Message;)V"
            java.lang.String r10 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
        L6d:
            return
        L6e:
            java.lang.String r1 = "failed"
            goto L57
        L71:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.profile.model.AvatarUri
            if (r0 == 0) goto La6
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.ss.android.ugc.aweme.profile.model.AvatarUri r2 = (com.ss.android.ugc.aweme.profile.model.AvatarUri) r2
            java.util.List r0 = r2.getUrlList()
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
            if (r0 != 0) goto La1
            java.util.List r0 = r2.getUrlList()
            if (r0 == 0) goto L94
            java.lang.Object r1 = r0.get(r5)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L95
        L94:
            r1 = r4
        L95:
            java.lang.String r0 = r2.getUri()
            if (r0 == 0) goto L9c
            r4 = r0
        L9c:
            org.json.JSONObject r1 = r11.LJIIIIZZ(r3, r1, r4)
            goto L41
        La1:
            org.json.JSONObject r1 = r11.LJIIIIZZ(r5, r4, r4)
            goto L41
        La6:
            int r1 = r12.what
            r0 = 112(0x70, float:1.57E-43)
            if (r1 != r0) goto Ld2
            boolean r0 = r2 instanceof X.C531710KmU
            if (r0 == 0) goto Ld2
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadResultData"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            X.0KmU r2 = (X.C531710KmU) r2
            java.lang.String r2 = r2.LIZ()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r2)
            if (r0 == 0) goto Lcc
            org.json.JSONObject r1 = r11.LJIIIIZZ(r3, r4, r4)
            java.lang.String r0 = "file_id"
            r1.put(r0, r2)
            goto L40
        Lcc:
            org.json.JSONObject r1 = r11.LJIIIIZZ(r5, r4, r4)
            goto L40
        Ld2:
            org.json.JSONObject r1 = r11.LJIIIIZZ(r5, r4, r4)
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod.handleMsg(android.os.Message):void");
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        Context context;
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null) {
            context = weakReference.get();
        } else {
            context = null;
        }
        if (context instanceof Activity) {
            LoadToolPluginUtil.LIZ((Activity) context, new ALambdaS286S0300000_12(this, jSONObject, iReturn, 8));
        }
    }

    public final void LJIIJJI(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("type", "image");
            jSONObject2.put("args", jSONObject);
            jSONObject2.put("msg", "H5_uploadBusinessLicense");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.br.cro1.upl8", "senetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        sendEvent("H5_uploadBusinessLicense", jSONObject2, 3);
    }

    public final JSONObject LJIIIIZZ(int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        String strLIZLLL = null;
        try {
            try {
                if (!this.e && FileUtils.LIZ(this.d)) {
                    IAVProcessService iAVProcessServiceProcessService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abilityService().processService();
                    String str3 = this.d;
                    Intrinsics.checkNotNull(str3);
                    iAVProcessServiceProcessService.compressPhoto(str3, null, null, new IAVProcessService.IProcessCallback<String>() { // from class: X.0JfW
                        @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
                        public final void finish(String str4) {
                            taskCompletionSource.trySetResult(str4);
                        }
                    });
                } else {
                    taskCompletionSource.trySetResult(null);
                }
            } catch (Throwable th) {
                this.e = false;
                this.d = "";
                throw th;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.br.cro1.upl8", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.e = false;
        this.d = "";
        Task task = taskCompletionSource.getTask();
        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
        try {
            task.waitForCompletion();
        } catch (InterruptedException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.en.br.cro1.upl8", "buob", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        String str4 = (String) task.getResult();
        if (str4 != null) {
            strLIZLLL = FileUtils.LIZLLL(str4);
        }
        try {
            jSONObject.put("code", i);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("url", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("uri", str2);
            }
            if (!TextUtils.isEmpty(strLIZLLL)) {
                jSONObject.put("img_base64", strLIZLLL);
            }
            jSONObject.put("upload_id", this.r);
            return jSONObject;
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.en.br.cro1.upl8", "buob", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return jSONObject;
        }
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [T, android.app.Dialog, com.ss.android.ugc.aweme.views.DmtLoadingDialog] */
    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        boolean z;
        String strSubstring;
        if (i == 2048) {
            if (i2 != 0 && intent != null) {
                Uri data = intent.getData();
                if (data == null) {
                    return true;
                }
                BuildersKt__Builders_commonKt.launch$default(C23618097d.LIZ(true), null, null, new AnonymousClass1(intent, this, i2, data, null), 3, null);
                return true;
            }
            LJIIJ(ProfileManager.VERSION);
            return true;
        }
        if (i == 1024) {
            if (i2 != 0 && intent != null) {
                WeakReference<Context> weakReference = this.mContextRef;
                Intrinsics.checkNotNull(weakReference);
                Context context = weakReference.get();
                if (context == null) {
                    return true;
                }
                String stringExtra = intent.getStringExtra("photo_path");
                String stringExtra2 = intent.getStringExtra("picture_from");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                this.s = stringExtra2;
                if (stringExtra != null && stringExtra.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    UIUtils.displayToastWithIcon(context, R.drawable.__res_0x7f081c6d, R.string.__res_0x7f112bcf);
                    return true;
                }
                int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) stringExtra, ".", 0, false, 6, (Object) null);
                if (iLastIndexOf$default < 0) {
                    strSubstring = ".jpg";
                } else {
                    strSubstring = stringExtra.substring(iLastIndexOf$default, stringExtra.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                File file = new File(stringExtra);
                if (!file.exists()) {
                    UIUtils.displayToastWithIcon(context, R.drawable.__res_0x7f081c6d, R.string.__res_0x7f112bcf);
                    return true;
                }
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (this.x && this.y > 0) {
                    ?? dmtLoadingDialog = new DmtLoadingDialog(context, "图片上传中");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
                    objectRef.element = dmtLoadingDialog;
                }
                Disposable disposableSubscribe = Observable.just(file).map(new AFunctionS445S0100000_12((Function1) new ALambdaS94S1200000_12(this, file, strSubstring, 10), 9)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new AActionS576S0100000_12(objectRef, 1)).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12(this, 270), 29), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(247), 29));
                CompositeDisposable compositeDisposable = this.n;
                if (compositeDisposable != null) {
                    compositeDisposable.add(disposableSubscribe);
                }
                return true;
            }
            LJIIJ(ProfileManager.VERSION);
        }
        return true;
    }
}
