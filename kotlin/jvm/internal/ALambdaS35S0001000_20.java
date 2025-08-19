package kotlin.jvm.internal;

import X.C038Z;
import X.C1111104Gc;
import X.C1695730u7U;
import X.C776040UPn;
import android.view.View;
import com.bytedance.android.ug.Log;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes14.dex */
public class ALambdaS35S0001000_20 extends Lambda implements Function1 {
    public final int $t;
    public int i0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS35S0001000_20(int i, int i2) {
        super(1);
        this.$t = i2;
        this.i0 = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS35S0001000_20 aLambdaS35S0001000_20, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "<this>");
        C1111104Gc.LIZ(28, 28, view);
        int i = aLambdaS35S0001000_20.i0;
        view.setPadding(i, i, i, i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS35S0001000_20 aLambdaS35S0001000_20, Object obj) {
        C776040UPn setState = (C776040UPn) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        int i = aLambdaS35S0001000_20.i0;
        setState.getClass();
        return new C776040UPn(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS35S0001000_20 aLambdaS35S0001000_20, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(C1695730u7U.LJIL(it) - aLambdaS35S0001000_20.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS35S0001000_20 aLambdaS35S0001000_20, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(C1695730u7U.LJIL(it) - aLambdaS35S0001000_20.i0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS35S0001000_20 aLambdaS35S0001000_20, Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse.status_code == 0) {
            C038Z.LIZ().storeInt("sync_bg_to_comment", aLambdaS35S0001000_20.i0);
        }
        if (baseResponse.status_code != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSyncBgToCommentTypeAndRequest: status_code = ");
            sb.append(baseResponse.status_code);
            Log.e("CommentThemeSyncConfig", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS35S0001000_20 aLambdaS35S0001000_20, Object obj) {
        DanmakuConfig it = (DanmakuConfig) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.copy(aLambdaS35S0001000_20.i0, it.textColor, it.textSize, it.textStrokeColor, it.textStrokeWidth, it.textLetterSpacing, it.borderWidth, it.borderColor, it.backgroundColor, it.itemMarginStart, it.lineHeight, it.maxHeight, it.hasSpecialLine, it.itemMarginTop, it.itemMarginEnd, it.itemMarginBottom, it.scrollDuration, it.itemPaddingStart, it.itemPaddingTop, it.itemPaddingEnd, it.itemPaddingBottom, it.itemRadius, it.supportSeamless);
    }
}
