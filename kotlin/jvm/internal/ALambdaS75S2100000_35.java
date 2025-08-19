package kotlin.jvm.internal;

import X.C12R8;
import X.C1766590vxm;
import X.C2317371Fga;
import android.app.Application;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.ec.yata.view.render.controller.manager.exposure.AbsExposureHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.vesdk.VEUtils;
import dmt.av.video.loader.TELibraryLoaderManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes30.dex */
public class ALambdaS75S2100000_35 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS75S2100000_35 aLambdaS75S2100000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS75S2100000_35.s1);
        sb.append(", ");
        sb.append(aLambdaS75S2100000_35.s0);
        sb.append(", ");
        sb.append((PageInfoStack) aLambdaS75S2100000_35.l2);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS75S2100000_35 aLambdaS75S2100000_35) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("actionName=");
        sb.append(aLambdaS75S2100000_35.s1);
        sb.append(" 触发节点");
        sb.append(aLambdaS75S2100000_35.s0);
        sb.append("的AutoExposure");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS75S2100000_35 aLambdaS75S2100000_35) {
        C1766590vxm c1766590vxm = TELibraryLoaderManager.LJFF;
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        c1766590vxm.LIZ(application).LIZ();
        C2317371Fga.LJII();
        int iRemuxVideo = VEUtils.remuxVideo(aLambdaS75S2100000_35.s0, aLambdaS75S2100000_35.s1);
        IAVProcessService.IProcessCallback iProcessCallback = (IAVProcessService.IProcessCallback) aLambdaS75S2100000_35.l2;
        if (iProcessCallback != null) {
            iProcessCallback.finish(Integer.valueOf(iRemuxVideo));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS75S2100000_35 aLambdaS75S2100000_35) {
        String strRelease;
        if (aLambdaS75S2100000_35.s0.length() == 0) {
            strRelease = aLambdaS75S2100000_35.s1;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aLambdaS75S2100000_35.s1);
            sb.append('(');
            sb.append(aLambdaS75S2100000_35.s0);
            sb.append(')');
            strRelease = StringBuilderCache.release(sb);
        }
        C12R8.LIZ(true, strRelease);
        Function0 function0 = (Function0) aLambdaS75S2100000_35.l2;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S2100000_35(String str, String str2, PageInfoStack pageInfoStack, int i) {
        super(0);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = pageInfoStack;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS75S2100000_35(String str, String str2, String str3, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS75S2100000_35(String str, String str2, String str3, IAVProcessService.IProcessCallback<Integer> iProcessCallback) {
        super(0);
        this.$t = iProcessCallback;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS75S2100000_35(String str, AbsExposureHelper absExposureHelper, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = absExposureHelper;
        this.s1 = str2;
    }
}
