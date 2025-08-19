package kotlin.jvm.internal;

import X.C2188308b0;
import X.C850710XIs;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.search.VideoSummary;
import com.ss.android.ugc.aweme.feed.model.search.VideoSummaryPrefix;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public class ALambdaS51S1300000_21 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS51S1300000_21 aLambdaS51S1300000_21, Object obj) {
        FeedStructModel it = (FeedStructModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        BusinessDataItem businessDataItem = new BusinessDataItem();
        businessDataItem.setType(((BusinessDataItem) aLambdaS51S1300000_21.l1).getType());
        businessDataItem.setLog(((BusinessDataItem) aLambdaS51S1300000_21.l1).getLog());
        businessDataItem.setDataId(((BusinessDataItem) aLambdaS51S1300000_21.l1).getDataId());
        DynamicPatch dynamicPatch = (DynamicPatch) GsonProtectorUtils.fromJson(new Gson(), FormatExtensionKtKt.toJSONString(aLambdaS51S1300000_21.l2), DynamicCardData.class);
        if (dynamicPatch != null) {
            dynamicPatch.setRawData(aLambdaS51S1300000_21.s0);
        }
        businessDataItem.setData(dynamicPatch);
        return new Pair((FeedStructModel) aLambdaS51S1300000_21.l3, businessDataItem);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS51S1300000_21 aLambdaS51S1300000_21, Object obj) {
        Integer descIconWidth;
        int iIntValue;
        int height;
        Integer descIconHeight;
        Bitmap bitmap = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView = (MaxLinesEllipsizeEndTextView) aLambdaS51S1300000_21.l3;
        String str = aLambdaS51S1300000_21.s0;
        final Function0 function0 = (Function0) aLambdaS51S1300000_21.l1;
        VideoSummaryPrefix prefix = ((VideoSummary) aLambdaS51S1300000_21.l2).getPrefix();
        Integer num = null;
        if (prefix == null || (descIconWidth = prefix.getDescIconWidth()) == null || descIconWidth.intValue() <= 0) {
            descIconWidth = null;
        }
        VideoSummaryPrefix prefix2 = ((VideoSummary) aLambdaS51S1300000_21.l2).getPrefix();
        if (prefix2 != null && (descIconHeight = prefix2.getDescIconHeight()) != null && descIconHeight.intValue() > 0) {
            num = descIconHeight;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 16;
        }
        int iLIZJ = C850710XIs.LIZJ(iIntValue);
        if (descIconWidth != null) {
            height = C850710XIs.LIZJ(descIconWidth.intValue());
        } else {
            height = (int) (((iLIZJ * 1.0f) / bitmap.getHeight()) * bitmap.getWidth());
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, height, iLIZJ, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        Context context = maxLinesEllipsizeEndTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2188308b0 c2188308b0 = new C2188308b0(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
        c2188308b0.a = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        spannableStringBuilder.append((CharSequence) "I");
        if (function0 != null) {
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0Y2N
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (NoDoubleClickUtils.isDoubleClick(widget)) {
                        return;
                    }
                    function0.invoke();
                }
            }, 0, 1, 17);
        }
        spannableStringBuilder.setSpan(c2188308b0, 0, 1, 17);
        spannableStringBuilder.append((CharSequence) str);
        maxLinesEllipsizeEndTextView.setText(spannableStringBuilder);
        ViewExtensionsKt.LJIIIIZZ(maxLinesEllipsizeEndTextView);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS51S1300000_21(BusinessDataItem businessDataItem, Object obj, String str, FeedStructModel feedStructModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = businessDataItem;
        this.l2 = obj;
        this.s0 = str;
        this.l3 = feedStructModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS51S1300000_21(MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView, MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView2, String str, Function0<Unit> function0, VideoSummary videoSummary) {
        super(1);
        this.$t = videoSummary;
        this.l3 = maxLinesEllipsizeEndTextView;
        this.s0 = maxLinesEllipsizeEndTextView2;
        this.l1 = str;
        this.l2 = function0;
    }
}
