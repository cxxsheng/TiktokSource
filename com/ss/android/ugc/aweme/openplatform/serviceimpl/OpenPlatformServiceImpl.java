package com.ss.android.ugc.aweme.openplatform.serviceimpl;

import X.AbstractC1506330pC0;
import X.C08VJ;
import X.C0LGH;
import X.C0LH9;
import X.C0LHD;
import X.C0LI6;
import X.C0LI7;
import X.C0LI8;
import X.C0LIH;
import X.C0LIM;
import X.C0LIN;
import X.C0LIX;
import X.C0LIZ;
import X.C0LJS;
import X.C0LKA;
import X.C1491930oom;
import X.C1491980oor;
import X.C1491990oos;
import X.C1493550orO;
import X.C1521440paN;
import X.C1791410wbo;
import X.C2250731CwO;
import X.C528130Kgi;
import X.C535900KtF;
import X.C540060Kzx;
import X.C543920LEt;
import X.C544440LGt;
import X.C544920LIp;
import X.C544960LIt;
import X.C544980LIv;
import X.C545040LJb;
import X.C545080LJf;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.api.model.ThirdShareParams;
import com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenConfigMethod;
import com.ss.android.ugc.aweme.openplatform.entity.DYContactOpenRoomResponse;
import com.ss.android.ugc.aweme.openplatform.entity.DYContactOpenRoomUserId;
import com.ss.android.ugc.aweme.openplatform.entity.GameRoomInfoBody;
import com.ss.android.ugc.aweme.openplatform.helper.ImageXUploadHelper;
import com.ss.android.ugc.aweme.openplatform.livejsb.OpenAuthPageMethodLive;
import com.ss.android.ugc.aweme.openplatform.manager.OpenRequestManager;
import com.ss.android.ugc.aweme.openplatform.network.ContactsApi;
import com.ss.android.ugc.aweme.openplatform.network.OpenPlatformApi;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.openplatform.settings.OpenConfigAuthBean;
import com.ss.android.ugc.aweme.openplatform.share.OpenPlatformPublishCallback;
import com.ss.android.ugc.aweme.openplatform.share.OpenPlatformVideoAnchorPublishCallback;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.openplatform.share.ShareRespHelper;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.openplatform.share.share.OpenShareResult;
import com.ss.android.ugc.aweme.openplatform.share.share.PublishCallbackManager;
import com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline;
import com.ss.android.ugc.aweme.openplatform.ui.AuthHoldFragment;
import com.ss.android.ugc.aweme.openplatform.ui.AuthorizedActivityInternal;
import com.ss.android.ugc.aweme.openplatform.verifiedexchange.OpenVerifiedExchangeLauncher;
import com.ss.android.ugc.aweme.openplatform.verifiedexchange.data.remote.api.OpenVerifiedExchangeApi;
import com.ss.android.ugc.aweme.openplatform.verifiedexchange.domain.model.VerifiedExchangeModel;
import com.ss.android.ugc.aweme.openplatform.verifiedexchange.ui.VerifiedExchangeBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.openplatform.viewmodel.LocalAuthorizedScopesManager;
import com.ss.android.ugc.aweme.openplatform.webjsb.OpenAuthPageMethod;
import com.ss.android.ugc.aweme.openplatform.webjsb.OpenShowTemplate;
import com.ss.android.ugc.aweme.openplatform.webjsb.ShowOpenAuthHalf;
import com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.ChooseAvatarMethod;
import com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.HideNavigationBarRightButtonMethod;
import com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.JoinGroupMethod;
import com.ss.android.ugc.aweme.openplatform.webjsb.xbridge.OpenJumpProfileMethod;
import com.ss.android.ugc.aweme.opensdk.share.ui.DYShareResultPopDialog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.ShareGroupAbility;
import com.ss.android.ugc.aweme.web.jsbridge.AuthClickCallBackWeb;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public final class OpenPlatformServiceImpl implements IOpenplatformService {
    public static volatile OpenPlatformServiceImpl LIZIZ;

    public static OpenPlatformServiceImpl LJJIIJ() {
        if (LIZIZ == null) {
            synchronized (OpenPlatformServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new OpenPlatformServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final OpenPlatformVideoAnchorPublishCallback LIZJ() {
        return new OpenPlatformVideoAnchorPublishCallback();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final SharePublishServiceExtension LIZLLL() {
        return new SharePublishServiceExtension();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final OpenPlatformPublishCallback LJIIIIZZ() {
        return new OpenPlatformPublishCallback();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final C1521440paN LJIILLIIL() {
        return new C1521440paN();
    }

    public static IOpenplatformService LJJIII() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IOpenplatformService.class, false);
        if (serviceFromMap != null) {
            return (IOpenplatformService) serviceFromMap;
        }
        return LJJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final Map<String, BaseStatefulMethod.Provider> LJII() {
        HashMap map = new HashMap();
        map.put("showOpenAuth", new BaseStatefulMethod.Provider() { // from class: X.1HEZ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1HEX();
            }
        });
        map.put("jumpOpenAuthPage", new BaseStatefulMethod.Provider() { // from class: X.1HEa
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new OpenAuthPageMethodLive();
            }
        });
        map.put("showTemplateScope", new BaseStatefulMethod.Provider() { // from class: X.1HEb
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1HEY();
            }
        });
        return map;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final int LJIIL() {
        return (int) IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().getAlbumImportConfig().getVideoMinDuration();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final int LJIJ() {
        return (int) IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().getAlbumImportConfig().getVideoMaxDuration();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final boolean LJIIJ() {
        OpenConfigAuthBean openConfigAuthBean = C0LIM.LIZ;
        OpenConfigAuthBean openConfigAuthBean2 = (OpenConfigAuthBean) SettingsManager.getInstance().getValueSafely("openplatform_auth_config", OpenConfigAuthBean.class, C0LIM.LIZ);
        if (openConfigAuthBean2 == null) {
            openConfigAuthBean2 = new OpenConfigAuthBean(1, 168, 1, 0, 1, null, null, 2, 1, "aweme://lynxview/?surl=https%3A%2F%2Flf-normal-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fopen%2Fability%2Fauthorize%2Fdouyin_auth_lynx%2Fpages%2Findex%2Ftemplate.js&channel=douyin_auth_lynx&bundle=pages/index/template.js&accessKey=5fb33cde3ebff01c8433ddc22aac0816&hide_nav_bar=true&block_back_press=1&loader_name=forest&enable_preload=main&enable_prefetch=1&enable_code_cache=1&bdhm_bid=douyin_open_lynx_auth&bdhm_pid=index_v1", new String[]{"sdk", "jsb", "native", "scan", "schema", "template", "native_landscape"}, new String[]{"half", "full"}, 1, 1, 1, CollectionsKt__CollectionsKt.mutableListOf("snssdk1128", "snssdk2329", "sslocal", "snssdk8663"), 1, 0, 0, 0, 0, null, 1, 1, 1);
        }
        if (openConfigAuthBean2.getJsbHoleConfig() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final List<Class<? extends IDLXBridgeMethod>> LJIILL() {
        return CollectionsKt__CollectionsKt.mutableListOf(ChooseAvatarMethod.class, C544960LIt.class, OpenJumpProfileMethod.class, C1491930oom.class, C1491990oos.class, C1491980oor.class, C528130Kgi.class, JoinGroupMethod.class, C1493550orO.class, C543920LEt.class, C545080LJf.class, HideNavigationBarRightButtonMethod.class);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final boolean LJJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof AwemeAuthorizedActivity) {
            return true;
        }
        return false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl$joinGroup$1", f = "OpenPlatformServiceImpl.kt", i = {}, l = {418}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl$joinGroup$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function3<Integer, String, String, Unit> $callBack;
        public final /* synthetic */ String $clientKey;
        public final /* synthetic */ String $groupId;
        public final /* synthetic */ boolean $isHalfPage;
        public final /* synthetic */ boolean $isNeedSchema;
        public final /* synthetic */ String $openId;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(String str, String str2, String str3, boolean z, boolean z2, Function3<? super Integer, ? super String, ? super String, Unit> function3, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$clientKey = str;
            this.$openId = str2;
            this.$groupId = str3;
            this.$isNeedSchema = z;
            this.$isHalfPage = z2;
            this.$callBack = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$clientKey, this.$openId, this.$groupId, this.$isNeedSchema, this.$isHalfPage, this.$callBack, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                ShareGroupAbility shareGroupAbility = ShareGroupAbility.LIZ;
                C2250731CwO c2250731CwO = new C2250731CwO(this.$clientKey, this.$openId, this.$groupId, this.$isNeedSchema, this.$isHalfPage);
                final Function3<Integer, String, String, Unit> function3 = this.$callBack;
                Function3<Integer, String, String, Unit> function32 = new Function3<Integer, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl.joinGroup.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, String str2) {
                        function3.invoke(num, str, str2);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (shareGroupAbility.LIZIZ(c2250731CwO, function32, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl$joinGroup$2", f = "OpenPlatformServiceImpl.kt", i = {}, l = {437}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl$joinGroup$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function3<Integer, String, String, Unit> $callBack;
        public final /* synthetic */ C2250731CwO $opJoinGroupParam;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(C2250731CwO c2250731CwO, Function3<? super Integer, ? super String, ? super String, Unit> function3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$opJoinGroupParam = c2250731CwO;
            this.$callBack = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$opJoinGroupParam, this.$callBack, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
                ShareGroupAbility shareGroupAbility = ShareGroupAbility.LIZ;
                C2250731CwO c2250731CwO = this.$opJoinGroupParam;
                final Function3<Integer, String, String, Unit> function3 = this.$callBack;
                Function3<Integer, String, String, Unit> function32 = new Function3<Integer, String, String, Unit>() { // from class: com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl.joinGroup.2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, String str2) {
                        function3.invoke(num, str, str2);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (shareGroupAbility.LIZIZ(c2250731CwO, function32, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final Map<String, BaseCommonJavaMethod> LJIJJ(IESJsBridge iesJsBridge) {
        Intrinsics.checkNotNullParameter(iesJsBridge, "iesJsBridge");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("showTemplateScope", new OpenShowTemplate(iesJsBridge));
        linkedHashMap.put("showOpenAuth", new ShowOpenAuthHalf(iesJsBridge));
        linkedHashMap.put("jumpOpenAuthPage", new OpenAuthPageMethod(iesJsBridge));
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final boolean LJIL(String activityClassName) {
        Intrinsics.checkNotNullParameter(activityClassName, "activityClassName");
        return ArraysKt___ArraysKt.contains(new String[]{"com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity", "com.ss.android.ugc.aweme.openauthorize.AwemeAuthSilentActivity", "com.ss.android.ugc.aweme.openshare.ShareToContactsActivity", "com.ss.android.ugc.aweme.share.SystemShareActivity", "com.ss.android.ugc.aweme.share.OpenPlatformShareRealActivity", "com.ss.android.ugc.aweme.share.ui.SystemShareNewActivity", "com.ss.android.ugc.aweme.share.H5ShareActivity", "com.ss.android.ugc.aweme.opensdk.OpenCameraActivity", "com.ss.android.ugc.aweme.openability.CommonAbilityActivity", "com.ss.android.ugc.aweme.openplatform.auth.activity.SchemaAuthorizedActivity"}, activityClassName);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final List<IBridgeMethod> LJJIFFI(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new OpenConfigMethod(providerFactory), new com.ss.android.ugc.aweme.openplatform.bulletjsb.ShowOpenAuthHalf(providerFactory), new com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenAuthPageMethod(providerFactory), new com.ss.android.ugc.aweme.openplatform.bulletjsb.OpenShowTemplate(providerFactory), new C545040LJb(providerFactory)});
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void LJIIIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C540060Kzx c540060Kzx = new C540060Kzx(activity);
        c540060Kzx.LIZ(new C08VJ("拍一张", new ALambdaS843S0100000_12(activity, 236)));
        c540060Kzx.LIZ(new C08VJ("从相册选择", new ALambdaS843S0100000_12(activity, 237)));
        AFLambdaS309S0000000_12 aFLambdaS309S0000000_12 = AFLambdaS309S0000000_12.get$arr$(340);
        c540060Kzx.LIZLLL = "";
        c540060Kzx.LJ = aFLambdaS309S0000000_12;
        c540060Kzx.LJFF = new ALambdaS843S0100000_12(activity, 238);
        c540060Kzx.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void LJFF(String filePath, C544980LIv listener) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ImageXUploadHelper.LIZJ(null, filePath, listener);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final DYShareResultPopDialog LJIIZILJ(Activity activity, ThirdShareParams thirdShareParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(thirdShareParams, "thirdShareParams");
        return C544920LIp.LIZIZ(activity, thirdShareParams);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void LIZIZ(final FragmentActivity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        final Serializable serializableExtra = intent.getSerializableExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_SHOW_OPEN_SHARE_DIALOG");
        if (!(serializableExtra instanceof ShareContext)) {
            return;
        }
        TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0LH4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Serializable serializable = serializableExtra;
                    OpenShareResult openShareResult = new OpenShareResult(20015, "Users store shared content for draft or user accounts are not allowed to post videos", 1, (ShareContext) serializable, C0LGH.LIZ(((ShareContext) serializable).openShareExtra));
                    OpenPlatformServiceImpl openPlatformServiceImpl = this;
                    Activity activity2 = activity;
                    openPlatformServiceImpl.getClass();
                    OpenPlatformServiceImpl.LJJIIJZLJL(activity2, openShareResult);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ser3.OpenPlatformServiceImpl$showShareSaveDraftDialog$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    if (!(e instanceof IllegalArgumentException)) {
                        CrashlyticsWrapper.catchException(e);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void LJIJJLI(C2250731CwO opJoinGroupParam, Function3<? super Integer, ? super String, ? super String, Unit> callBack) {
        Intrinsics.checkNotNullParameter(opJoinGroupParam, "opJoinGroupParam");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass2(opJoinGroupParam, callBack, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void LJJI(FragmentActivity context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("source");
        if (string == null || string.length() == 0) {
            bundle.putString("source", AuthLevelViewModel.AUTHFROM.NATIVE.getKey());
        }
        Intent intent = new Intent(context, (Class<?>) AuthorizedActivityInternal.class);
        intent.putExtras(bundle);
        intent.addFlags(268435456);
        intent.addFlags(32768);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void LJJII(Activity activity, ShareContext shareContext) throws JSONException {
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Lazy<PublishCallbackManager> lazy = PublishCallbackManager.LIZIZ;
        PublishCallbackManager publishCallbackManagerLIZ = C0LH9.LIZ();
        publishCallbackManagerLIZ.getClass();
        OpenShareResult openShareResult = new OpenShareResult(20013, "Sharing canceled", 1, shareContext, C0LGH.LIZ(shareContext.openShareExtra));
        String str = shareContext.openShareLocalId;
        if (str == null) {
            str = "";
        }
        C0LHD c0lhdLIZ = publishCallbackManagerLIZ.LIZ(str);
        if (c0lhdLIZ != null) {
            c0lhdLIZ.LIZJ(activity, openShareResult);
            return;
        }
        C535900KtF.LJ("ToolShareCallbackManage", "backToThird, callback is null");
        C0LI7 c0li7LJ = openShareResult.LJ.LJ();
        if (c0li7LJ != null) {
            c0li7LJ.LIZ("douyin_call_other_back");
        }
        ArrayList<C0LI8> arrayList = C0LI6.LIZ;
        C0LI6.LIZ(openShareResult.LJ.LJ(), 20013, "Sharing canceled");
        if (activity == null) {
            return;
        }
        new ShareRespHelper(activity).LIZ(openShareResult, true);
        if (C544440LGt.LIZJ(shareContext)) {
            return;
        }
        try {
            activity.finish();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.sha.pub32", "bactthirec", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZJ("ToolShareCallbackManage", "finish activity error", e);
        }
    }

    public static void LJJIIJZLJL(Activity activity, OpenShareResult openShareResult) throws JSONException {
        boolean z;
        Lazy<PublishCallbackManager> lazy = PublishCallbackManager.LIZIZ;
        PublishCallbackManager publishCallbackManagerLIZ = C0LH9.LIZ();
        String str = openShareResult.LIZLLL.openShareLocalId;
        if (str == null) {
            str = "";
        }
        C0LHD c0lhdLIZ = publishCallbackManagerLIZ.LIZ(str);
        if (c0lhdLIZ != null) {
            C0LH9.LIZ().getClass();
            c0lhdLIZ.LIZ(activity, openShareResult);
            return;
        }
        C0LI7 c0li7LJ = openShareResult.LJ.LJ();
        if (c0li7LJ != null) {
            c0li7LJ.LIZ("douyin_call_other_back");
        }
        ArrayList<C0LI8> arrayList = C0LI6.LIZ;
        C0LI6.LIZ(openShareResult.LJ.LJ(), 20015, "Users store shared content for draft or user accounts are not allowed to post videos");
        int shareMobType = openShareResult.LIZLLL.getShareMobType() & 61440;
        ShareContext shareContext = openShareResult.LIZLLL;
        if (shareMobType != 12288) {
            z = true;
        } else {
            z = false;
        }
        shareContext.mNeedShowDialog = z;
        ShareCallbackMob shareCallbackMob = new ShareCallbackMob(openShareResult.LIZLLL, openShareResult.LJ);
        ShareCallbackMob.ShareResult shareResult = ShareCallbackMob.ShareResult.SAVED_DRAFT;
        List<String> list = Utils.LIZ;
        shareCallbackMob.LIZ(shareResult, Utils.LJFF(20015), 20015, "Users store shared content for draft or user accounts are not allowed to post videos", false, 1);
        String str2 = shareContext.mClientKey;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && shareContext.mNeedShowDialog) {
            SharePipeline.Companion.LIZIZ(activity, openShareResult, new ALambdaS537S0200000_12(openShareResult, activity, 68), new ALambdaS537S0200000_12(openShareResult, activity, 69));
        } else {
            "ClientKey无效".toString();
            throw new IllegalArgumentException("ClientKey无效");
        }
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void LJIILJJIL(Activity activity, ShareContext shareContext) throws JSONException {
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Lazy<PublishCallbackManager> lazy = PublishCallbackManager.LIZIZ;
        PublishCallbackManager publishCallbackManagerLIZ = C0LH9.LIZ();
        publishCallbackManagerLIZ.getClass();
        OpenShareResult openShareResult = new OpenShareResult(20013, "Sharing canceled", 1, shareContext, C0LGH.LIZ(shareContext.openShareExtra));
        String str = shareContext.openShareLocalId;
        if (str == null) {
            str = "";
        }
        C0LHD c0lhdLIZ = publishCallbackManagerLIZ.LIZ(str);
        if (c0lhdLIZ != null) {
            c0lhdLIZ.LIZJ(activity, openShareResult);
            return;
        }
        C535900KtF.LJ("ToolShareCallbackManage", "backToThird, callback is null");
        C0LI7 c0li7LJ = openShareResult.LJ.LJ();
        if (c0li7LJ != null) {
            c0li7LJ.LIZ("douyin_call_other_back");
        }
        ArrayList<C0LI8> arrayList = C0LI6.LIZ;
        C0LI6.LIZ(openShareResult.LJ.LJ(), 20013, "Sharing canceled");
        ShareCallbackMob shareCallbackMob = new ShareCallbackMob(shareContext, openShareResult.LJ);
        ShareCallbackMob.ShareResult shareResult = ShareCallbackMob.ShareResult.USER_CANCEL;
        List<String> list = Utils.LIZ;
        shareCallbackMob.LIZ(shareResult, Utils.LJFF(20013), 20013, "Sharing canceled", false, 1);
        if (activity == null) {
            return;
        }
        String str2 = shareContext.mClientKey;
        boolean z = false;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && C544440LGt.LIZJ(shareContext)) {
            z = true;
        }
        new ShareRespHelper(activity).LIZIZ(openShareResult, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0176 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v34, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v37, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v38, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v48, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v50, types: [T, java.lang.Object, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(com.ss.ugc.aweme.VideoShareInfoStruct r27, final X.C0LIE r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl.LJIILIIL(com.ss.ugc.aweme.VideoShareInfoStruct, X.0LIE):void");
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void LJI(FragmentActivity fragmentActivity, C0LKA request, C0LIX c0lix) {
        Intrinsics.checkNotNullParameter(request, "request");
        OpenRequestManager.LIZ.getClass();
        OpenRequestManager.LIZ(fragmentActivity, request, c0lix);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final boolean getAuthorizeInfo(String clientKey, String authInfo, boolean z) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        Lazy<HashMap<String, String>> lazy = LocalAuthorizedScopesManager.LIZ;
        return C1791410wbo.LIZIZ(clientKey, authInfo, z);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final boolean saveAuthorizeInfo(String clientKey, String authInfo, boolean z) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(authInfo, "authInfo");
        Lazy<HashMap<String, String>> lazy = LocalAuthorizedScopesManager.LIZ;
        return C1791410wbo.LIZLLL(clientKey, authInfo, z);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void LJIIJJI(Context context, Bundle bundle, AuthClickCallBackWeb listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intent intent = new Intent();
        intent.setClass(context, AwemeAuthorizedActivity.class);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        AwemeAuthorizedActivity.Companion.getClass();
        AwemeAuthorizedActivity.callBackWeb = listener;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void LJIJI(final FragmentActivity activity, C0LJS params, C0LIX c0lix) throws Throwable {
        C0LIH c0lih;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        final OpenVerifiedExchangeLauncher openVerifiedExchangeLauncher = new OpenVerifiedExchangeLauncher(params, c0lix);
        if ((openVerifiedExchangeLauncher.LIZ.LIZIZ.length() == 0 || openVerifiedExchangeLauncher.LIZ.LIZJ.length() == 0) && (c0lih = openVerifiedExchangeLauncher.LIZJ) != null) {
            c0lih.LIZ(OpenVerifiedExchangeLauncher.VerifiedExchangeResult.PARAMS_ERROR, null, null);
        }
        SingleObserver<VerifiedExchangeModel> singleObserver = new SingleObserver<VerifiedExchangeModel>() { // from class: X.0LJR
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C0LIH c0lih2 = openVerifiedExchangeLauncher.LIZJ;
                if (c0lih2 != null) {
                    c0lih2.LIZ(OpenVerifiedExchangeLauncher.VerifiedExchangeResult.GRANT_NETWORK_ERR, null, e.getMessage());
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(VerifiedExchangeModel verifiedExchangeModel) {
                VerifiedExchangeBottomSheetDialogFragment verifiedExchangeBottomSheetDialogFragment;
                VerifiedExchangeModel t2 = verifiedExchangeModel;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.LIZ() == null) {
                    ALog.d("OpenVerifiedExchangeLauncher", "VerifiedExchangeDto opt error");
                    C0LIH c0lih2 = openVerifiedExchangeLauncher.LIZJ;
                    if (c0lih2 != null) {
                        c0lih2.LIZ(OpenVerifiedExchangeLauncher.VerifiedExchangeResult.GRANT_NETWORK_ERR, null, "opt error");
                        return;
                    }
                    return;
                }
                ALog.d("OpenVerifiedExchangeLauncher", "VerifiedExchangeDto opt success");
                VerifiedExchangeModel.VerifiedExchangeData verifiedExchangeDataLIZ = t2.LIZ();
                ALog.d("OpenVerifiedExchangeLauncher", verifiedExchangeDataLIZ.toString());
                if (verifiedExchangeDataLIZ.LIZLLL()) {
                    final OpenVerifiedExchangeLauncher openVerifiedExchangeLauncher2 = openVerifiedExchangeLauncher;
                    final FragmentActivity fragmentActivity = activity;
                    openVerifiedExchangeLauncher2.getClass();
                    C0LJU c0lju = VerifiedExchangeBottomSheetDialogFragment.Companion;
                    FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    C0LJS c0ljs = openVerifiedExchangeLauncher2.LIZ;
                    boolean z = c0ljs.LIZ;
                    String clientKey = c0ljs.LIZJ;
                    InterfaceC286590B5a interfaceC286590B5a = new InterfaceC286590B5a() { // from class: X.0LJQ
                        @Override // X.InterfaceC286590B5a
                        public final void onCancel() {
                            OpenVerifiedExchangeLauncher openVerifiedExchangeLauncher3 = openVerifiedExchangeLauncher2;
                            openVerifiedExchangeLauncher3.LIZIZ = null;
                            C0LIH c0lih3 = openVerifiedExchangeLauncher3.LIZJ;
                            if (c0lih3 != null) {
                                c0lih3.LIZ(OpenVerifiedExchangeLauncher.VerifiedExchangeResult.CANCEL, null, null);
                            }
                        }

                        @Override // X.InterfaceC286590B5a
                        public final void onConfirm() {
                            final OpenVerifiedExchangeLauncher openVerifiedExchangeLauncher3 = openVerifiedExchangeLauncher2;
                            FragmentActivity fragmentActivity2 = fragmentActivity;
                            Bundle bundle = openVerifiedExchangeLauncher3.LIZ.LIZLLL;
                            bundle.putString("_bytedance_params_scope", "skip_auth_confirm,real.name.sync");
                            OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle, new IAuthHalfResponseListener() { // from class: X.0LJP
                                @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
                                public final void onCancel(SendAuth$Response response, String isAutoAuth) {
                                    Intrinsics.checkNotNullParameter(response, "response");
                                    Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                                    VerifiedExchangeBottomSheetDialogFragment verifiedExchangeBottomSheetDialogFragment2 = openVerifiedExchangeLauncher3.LIZIZ;
                                    if (verifiedExchangeBottomSheetDialogFragment2 != null) {
                                        verifiedExchangeBottomSheetDialogFragment2.mobResult(false, 20034, "cancel");
                                    }
                                    C0LIH c0lih3 = openVerifiedExchangeLauncher3.LIZJ;
                                    if (c0lih3 != null) {
                                        c0lih3.LIZ(OpenVerifiedExchangeLauncher.VerifiedExchangeResult.CANCEL, OpenVerifiedExchangeLauncher.LIZ(response), null);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
                                public final void onError(SendAuth$Response response, String isAutoAuth) {
                                    Intrinsics.checkNotNullParameter(response, "response");
                                    Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                                    VerifiedExchangeBottomSheetDialogFragment verifiedExchangeBottomSheetDialogFragment2 = openVerifiedExchangeLauncher3.LIZIZ;
                                    if (verifiedExchangeBottomSheetDialogFragment2 != null) {
                                        verifiedExchangeBottomSheetDialogFragment2.mobResult(false, 20003, "Not enough permissions to operation.");
                                    }
                                    C0LIH c0lih3 = openVerifiedExchangeLauncher3.LIZJ;
                                    if (c0lih3 != null) {
                                        c0lih3.LIZ(OpenVerifiedExchangeLauncher.VerifiedExchangeResult.INVALID_GRANT, OpenVerifiedExchangeLauncher.LIZ(response), null);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
                                public final void onSuccess(SendAuth$Response response, String isAutoAuth) {
                                    Intrinsics.checkNotNullParameter(response, "response");
                                    Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
                                    VerifiedExchangeBottomSheetDialogFragment verifiedExchangeBottomSheetDialogFragment2 = openVerifiedExchangeLauncher3.LIZIZ;
                                    if (verifiedExchangeBottomSheetDialogFragment2 != null) {
                                        verifiedExchangeBottomSheetDialogFragment2.mobResult(true, 0, "Success");
                                    }
                                    C0LIH c0lih3 = openVerifiedExchangeLauncher3.LIZJ;
                                    if (c0lih3 != null) {
                                        c0lih3.LIZ(OpenVerifiedExchangeLauncher.VerifiedExchangeResult.SUCCESS, OpenVerifiedExchangeLauncher.LIZ(response), null);
                                    }
                                }
                            }, fragmentActivity2, openVerifiedExchangeLauncher3.LIZ.LJ);
                        }
                    };
                    c0lju.getClass();
                    Intrinsics.checkNotNullParameter(clientKey, "clientKey");
                    Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("VerifiedExchangeBottomSheetDialog");
                    if (!(fragmentFindFragmentByTag instanceof VerifiedExchangeBottomSheetDialogFragment) || (verifiedExchangeBottomSheetDialogFragment = (VerifiedExchangeBottomSheetDialogFragment) fragmentFindFragmentByTag) == null) {
                        verifiedExchangeBottomSheetDialogFragment = new VerifiedExchangeBottomSheetDialogFragment();
                    }
                    verifiedExchangeBottomSheetDialogFragment.setListener(interfaceC286590B5a);
                    verifiedExchangeBottomSheetDialogFragment.setDataModel(verifiedExchangeDataLIZ);
                    verifiedExchangeBottomSheetDialogFragment.setOrientationPortrait(z);
                    verifiedExchangeBottomSheetDialogFragment.setClientKey(clientKey);
                    String strLJFF = verifiedExchangeDataLIZ.LJFF();
                    String str = "";
                    if (strLJFF == null) {
                        strLJFF = "";
                    }
                    verifiedExchangeBottomSheetDialogFragment.setClientName(strLJFF);
                    String strLIZIZ = verifiedExchangeDataLIZ.LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    verifiedExchangeBottomSheetDialogFragment.setClientType(strLIZIZ);
                    String strLIZ = verifiedExchangeDataLIZ.LIZ();
                    if (strLIZ != null) {
                        str = strLIZ;
                    }
                    verifiedExchangeBottomSheetDialogFragment.setClientAppType(str);
                    if (!verifiedExchangeBottomSheetDialogFragment.isAdded()) {
                        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                        fragmentTransactionBeginTransaction.add(verifiedExchangeBottomSheetDialogFragment, "VerifiedExchangeBottomSheetDialog");
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    }
                    openVerifiedExchangeLauncher2.LIZIZ = verifiedExchangeBottomSheetDialogFragment;
                    return;
                }
                C0LIH c0lih3 = openVerifiedExchangeLauncher.LIZJ;
                if (c0lih3 == null) {
                    return;
                }
                c0lih3.LIZ(OpenVerifiedExchangeLauncher.VerifiedExchangeResult.INVALID_GRANT, null, null);
            }
        };
        OpenVerifiedExchangeApi.LIZ.getClass();
        Object objCreate = OpenPlatformApi.LIZIZ.create(OpenVerifiedExchangeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        C0LJS c0ljs = openVerifiedExchangeLauncher.LIZ;
        ((OpenVerifiedExchangeApi) objCreate).fetchModel(c0ljs.LIZIZ, c0ljs.LIZJ).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(singleObserver);
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void LJ(String secUId, String roomId, int i, final C0LIZ listener) throws Throwable {
        Intrinsics.checkNotNullParameter(secUId, "secUId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        GameRoomInfoBody gameRoomInfoBody = new GameRoomInfoBody();
        gameRoomInfoBody.setAppId(i);
        gameRoomInfoBody.setRoomId(roomId);
        gameRoomInfoBody.setSecUId(secUId);
        ContactsApi.LIZ.getClass();
        C0LIN.LIZ().fetchOpenRoomInfoFromSecUid(gameRoomInfoBody).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<DYContactOpenRoomResponse>() { // from class: X.0LIk
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC544880LIl interfaceC544880LIl = listener;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                interfaceC544880LIl.onError(message);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(DYContactOpenRoomResponse dYContactOpenRoomResponse) {
                DYContactOpenRoomResponse t2 = dYContactOpenRoomResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.getData() != null) {
                    InterfaceC544880LIl interfaceC544880LIl = listener;
                    DYContactOpenRoomUserId data = t2.getData();
                    Intrinsics.checkNotNull(data);
                    String inviteeRoleId = data.getInviteeRoleId();
                    DYContactOpenRoomUserId data2 = t2.getData();
                    Intrinsics.checkNotNull(data2);
                    Integer inviteeServerId = data2.getInviteeServerId();
                    DYContactOpenRoomUserId data3 = t2.getData();
                    Intrinsics.checkNotNull(data3);
                    String hostRoleId = data3.getHostRoleId();
                    DYContactOpenRoomUserId data4 = t2.getData();
                    Intrinsics.checkNotNull(data4);
                    interfaceC544880LIl.LIZ(inviteeServerId, data4.getHostServerId(), inviteeRoleId, hostRoleId);
                    return;
                }
                listener.LIZ(null, null, null, null);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void openLoadingAuthDialog(Bundle bundle, IAuthHalfResponseListener listener, FragmentActivity activity, AuthJsbType authJsbType) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(authJsbType, "authJsbType");
        String string = bundle.getString("source");
        if (string == null || string.length() == 0) {
            bundle.putString("source", AuthLevelViewModel.AUTHFROM.NATIVE.getKey());
        }
        AuthHoldFragment authHoldFragment = new AuthHoldFragment();
        authHoldFragment.f = authJsbType;
        authHoldFragment.e = listener;
        authHoldFragment.setArguments(bundle);
        authHoldFragment.g = bundle.getInt("aweme_auth_dialog_orientation", -1);
        FragmentTransaction fragmentTransactionBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(authHoldFragment, AuthHoldFragment.class.getSimpleName());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService
    public final void joinGroup(boolean z, String clientKey, String openId, String groupId, boolean z2, Function3<? super Integer, ? super String, ? super String, Unit> callBack) {
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1(clientKey, openId, groupId, z, z2, callBack, null), 2, null);
    }
}
