package kotlin.jvm.internal;

import X.C1771950w6Q;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.video.utils.CheckFilePathError;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.tt.miniapp.base.path.PathUtil;
import com.tt.miniapp.component.nativeview.webview.WebviewSafeUtil;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes30.dex */
public class ALambdaS37S1110000_35 extends Lambda implements Function2 {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS37S1110000_35 aLambdaS37S1110000_35, Object obj, Object obj2) {
        Function0 function0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        if (aLambdaS37S1110000_35.z2) {
            FileUtils.LJIJI(aLambdaS37S1110000_35.s0);
        }
        if (zBooleanValue && (function0 = (Function0) aLambdaS37S1110000_35.l1) != null) {
            function0.invoke();
        }
        String str2 = C1771950w6Q.LIZ;
        C1771950w6Q.LIZJ(System.currentTimeMillis(), str, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS37S1110000_35 aLambdaS37S1110000_35, Object obj, Object obj2) throws CheckFilePathError {
        Flow map = (Flow) obj;
        Intrinsics.checkNotNullParameter(map, "$this$map");
        if (!TextUtils.isEmpty(aLambdaS37S1110000_35.s0)) {
            if (StringsKt__StringsJVMKt.startsWith$default(aLambdaS37S1110000_35.s0, "ttfile://", false, 2, null)) {
                if (PathUtil.isLegalTTFilePath(aLambdaS37S1110000_35.s0)) {
                    PathService pathService = (PathService) ((BdpAppContext) aLambdaS37S1110000_35.l1).getService(PathService.class);
                    String realPath = pathService.toRealPath(aLambdaS37S1110000_35.s0);
                    File file = new File(realPath);
                    if (pathService.isReadable(realPath)) {
                        if (!file.exists()) {
                            CheckFilePathError.ErrorType errorType = CheckFilePathError.ErrorType.FILE_NOT_EXIST;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("filePath is not exists: ");
                            sb.append(aLambdaS37S1110000_35.s0);
                            throw new CheckFilePathError(errorType, StringBuilderCache.release(sb));
                        }
                        return realPath;
                    }
                    CheckFilePathError.ErrorType errorType2 = CheckFilePathError.ErrorType.FILE_NOT_READABLE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("filePath is not readable: ");
                    sb2.append(aLambdaS37S1110000_35.s0);
                    throw new CheckFilePathError(errorType2, StringBuilderCache.release(sb2));
                }
                CheckFilePathError.ErrorType errorType3 = CheckFilePathError.ErrorType.FILE_PATH_ILLEGAL;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("filePath is not legal: ");
                sb3.append(aLambdaS37S1110000_35.s0);
                throw new CheckFilePathError(errorType3, StringBuilderCache.release(sb3));
            }
            if (WebviewSafeUtil.INSTANCE.isHttpUrl(aLambdaS37S1110000_35.s0) && aLambdaS37S1110000_35.z2) {
                return aLambdaS37S1110000_35.s0;
            }
            CheckFilePathError.ErrorType errorType4 = CheckFilePathError.ErrorType.FILE_PATH_ILLEGAL;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("filePath is not legal: ");
            sb4.append(aLambdaS37S1110000_35.s0);
            throw new CheckFilePathError(errorType4, StringBuilderCache.release(sb4));
        }
        throw new CheckFilePathError(CheckFilePathError.ErrorType.FILE_PATH_EMPTY, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS37S1110000_35(String str, boolean z, BdpAppContext bdpAppContext, int i) {
        super(2);
        this.$t = i;
        this.s0 = str;
        this.z2 = z;
        this.l1 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS37S1110000_35(boolean z, boolean z2, String str, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.z2 = z;
        this.s0 = z2;
        this.l1 = str;
    }
}
