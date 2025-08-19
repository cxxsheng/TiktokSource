package kotlin.jvm.internal;

import X.C521000KOp;
import X.C521030KOs;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import com.ss.android.ugc.aweme.dsp.bridge.image.picker.ImageSelectionMethod;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ALambdaS72S0500000_12 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS72S0500000_12 aLambdaS72S0500000_12, Object obj, Object obj2) {
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS72S0500000_12.l1;
        if (!booleanRef.element) {
            booleanRef.element = true;
            ImageSelectionMethod imageSelectionMethod = (ImageSelectionMethod) aLambdaS72S0500000_12.l4;
            FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS72S0500000_12.l0;
            imageSelectionMethod.LIZIZ(fragmentActivity, new String[]{"android.permission.CAMERA"}, "拍照需要相机权限", false, new ALambdaS286S0300000_12(imageSelectionMethod, (IActivityResult) aLambdaS72S0500000_12.l3, fragmentActivity, 6));
            ((Ref.BooleanRef) aLambdaS72S0500000_12.l2).element = false;
            dialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS72S0500000_12 aLambdaS72S0500000_12, Object obj, Object obj2) {
        String fromUrl = (String) obj;
        String str = (String) obj2;
        Intrinsics.checkNotNullParameter(fromUrl, "fromUrl");
        if (str != null && FileUtils.LIZ(str)) {
            ((Map) aLambdaS72S0500000_12.l1).put(fromUrl, str);
            if (((Map) aLambdaS72S0500000_12.l1).size() == ((List) aLambdaS72S0500000_12.l3).size()) {
                Ref.BooleanRef booleanRef = (Ref.BooleanRef) aLambdaS72S0500000_12.l2;
                if (!booleanRef.element) {
                    booleanRef.element = true;
                    Continuation continuation = (Continuation) aLambdaS72S0500000_12.l0;
                    Map map = (Map) aLambdaS72S0500000_12.l1;
                    Result.m1866constructorimpl(map);
                    continuation.resumeWith(map);
                    C521000KOp c521000KOp = ((MomentMemoryManager) aLambdaS72S0500000_12.l4).LJ;
                    if (c521000KOp != null) {
                        c521000KOp.LJ = System.currentTimeMillis();
                    }
                }
            }
        } else {
            Ref.BooleanRef booleanRef2 = (Ref.BooleanRef) aLambdaS72S0500000_12.l2;
            if (!booleanRef2.element) {
                booleanRef2.element = true;
                Continuation continuation2 = (Continuation) aLambdaS72S0500000_12.l0;
                Map map2 = (Map) aLambdaS72S0500000_12.l1;
                Result.m1866constructorimpl(map2);
                continuation2.resumeWith(map2);
            }
            C521030KOs c521030KOs = C521030KOs.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("downloadAllUrl url: ");
            sb.append(fromUrl);
            sb.append(", localPath: ");
            sb.append(str);
            sb.append(", error: null path or not exist path");
            ToolsLogUtil.e(c521030KOs, "closefriends.memories", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0500000_12(Ref.BooleanRef booleanRef, ImageSelectionMethod imageSelectionMethod, FragmentActivity fragmentActivity, Ref.BooleanRef booleanRef2, IActivityResult iActivityResult, int i) {
        super(2);
        this.$t = i;
        this.l1 = booleanRef;
        this.l4 = imageSelectionMethod;
        this.l0 = fragmentActivity;
        this.l2 = booleanRef2;
        this.l3 = iActivityResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS72S0500000_12(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Continuation<? super Map<String, String>> continuation, Map<String, String> map, List<String> list, MomentMemoryManager momentMemoryManager) {
        super(2);
        this.$t = momentMemoryManager;
        this.l2 = booleanRef;
        this.l0 = booleanRef2;
        this.l1 = continuation;
        this.l3 = map;
        this.l4 = list;
    }
}
