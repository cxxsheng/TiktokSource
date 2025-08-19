package kotlin.jvm.internal;

import X.C535150Ks2;
import X.InterfaceC520250KLs;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IStoryService;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class ALambdaS12S0401000_12 extends Lambda implements Function1 {
    public final int $t;
    public int i4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0401000_12 aLambdaS12S0401000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FilesKt__UtilsKt.getNameWithoutExtension((File) aLambdaS12S0401000_12.l2));
        sb.append(System.currentTimeMillis());
        sb.append(".jpeg");
        final String strSaveSystemAlbumFile$default = IStoryService.DefaultImpls.saveSystemAlbumFile$default(execute.storyService(), ((File) aLambdaS12S0401000_12.l2).getAbsolutePath(), StringBuilderCache.release(sb), false, null, 8, null);
        Handler mainThreadHandler = ThreadUtils.getMainThreadHandler();
        final CompletionBlock completionBlock = (CompletionBlock) aLambdaS12S0401000_12.l0;
        final LinkedHashMap linkedHashMap = (LinkedHashMap) aLambdaS12S0401000_12.l3;
        final int i = aLambdaS12S0401000_12.i4;
        final Integer num = (Integer) aLambdaS12S0401000_12.l1;
        return Boolean.valueOf(mainThreadHandler.post(new Runnable() { // from class: X.0KLq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                CompletionBlock<InterfaceC520250KLs> completionBlock2 = completionBlock;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC520250KLs.class));
                LinkedHashMap<String, String> linkedHashMap2 = linkedHashMap;
                String str = strSaveSystemAlbumFile$default;
                int i2 = i;
                Object objCreateFailure2 = num;
                InterfaceC520250KLs interfaceC520250KLs = (InterfaceC520250KLs) xBaseModelCreateXModel;
                try {
                    objCreateFailure = Integer.valueOf(i2);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.for1.js.DownloadFileWithMetaDataMethod$handleDownloadFile$2$responseCallback$1$handleConnection$4$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = 0;
                }
                interfaceC520250KLs.setHttpCode((Number) objCreateFailure);
                try {
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.ext.for1.js.DownloadFileWithMetaDataMethod$handleDownloadFile$2$responseCallback$1$handleConnection$4$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = 0;
                }
                interfaceC520250KLs.setClientCode((Number) objCreateFailure2);
                interfaceC520250KLs.setHeader(linkedHashMap2);
                interfaceC520250KLs.setFilePath(str);
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        }));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0401000_12 aLambdaS12S0401000_12, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((Function0) aLambdaS12S0401000_12.l1).invoke();
        } else {
            final List listLIZJ = C535150Ks2.LIZJ((FragmentActivity) aLambdaS12S0401000_12.l0, aLambdaS12S0401000_12.i4, (List) aLambdaS12S0401000_12.l3);
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS12S0401000_12.l0;
            String[] strArr = (String[]) listLIZJ.toArray(new String[0]);
            ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12((Function0) aLambdaS12S0401000_12.l2, (Function0<Unit>) 373);
            final FragmentActivity fragmentActivity2 = (FragmentActivity) aLambdaS12S0401000_12.l0;
            final int i = aLambdaS12S0401000_12.i4;
            final Function0 function0 = (Function0) aLambdaS12S0401000_12.l2;
            final List list = (List) aLambdaS12S0401000_12.l3;
            final Function0 function02 = (Function0) aLambdaS12S0401000_12.l1;
            C535150Ks2.LJ(fragmentActivity, aLambdaS843S0100000_12, new Function0<Unit>() { // from class: com.ss.android.ugc.dynamic.utils.PermissionCheckUtilsKt$checkPermissionsForDynamic$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    FragmentActivity fragmentActivity3 = fragmentActivity2;
                    if (CreativePermissionManager.LJIJI(fragmentActivity3, (String[]) ((ArrayList) C535150Ks2.LIZIZ(fragmentActivity3, listLIZJ)).toArray(new String[0]))) {
                        CreativePermissionManager.LJJ(fragmentActivity2, null);
                        function0.invoke();
                    } else {
                        C535150Ks2.LIZ(function02, fragmentActivity2, list, i, function0);
                    }
                    return Unit.INSTANCE;
                }
            }, strArr);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S0401000_12(File file, File file2, CompletionBlock<InterfaceC520250KLs> completionBlock, LinkedHashMap<String, String> linkedHashMap, int i, Integer num) {
        super(1);
        this.$t = num;
        this.l2 = file;
        this.l0 = file2;
        this.l3 = completionBlock;
        this.i4 = linkedHashMap;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS12S0401000_12(Function0 function0, Function0<Unit> function02, FragmentActivity fragmentActivity, List<String> list, int i, Function0<Unit> function03) {
        super(1);
        this.$t = function03;
        this.l1 = function0;
        this.l0 = function02;
        this.l3 = fragmentActivity;
        this.i4 = list;
        this.l2 = i;
    }
}
