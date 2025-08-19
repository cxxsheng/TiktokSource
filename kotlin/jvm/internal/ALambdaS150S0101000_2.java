package kotlin.jvm.internal;

import X.C05VW;
import android.text.TextPaint;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.broadcast.dialog.FansClubSettingDetailDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.cjpay.helper.CJPluginEnsureHelper;
import com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderViewModel;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.widget.OriginMediaView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes23.dex */
public class ALambdaS150S0101000_2 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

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
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS150S0101000_2 aLambdaS150S0101000_2) {
        ((FansClubSettingDetailDialog) aLambdaS150S0101000_2.l0).doChangeFansClubType(aLambdaS150S0101000_2.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS150S0101000_2 aLambdaS150S0101000_2) {
        ((FollowSetUpdateReminderViewModel) aLambdaS150S0101000_2.l0).jl1(true);
        ((FollowSetUpdateReminderViewModel) aLambdaS150S0101000_2.l0).g.setValue(Integer.valueOf(aLambdaS150S0101000_2.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS150S0101000_2 aLambdaS150S0101000_2) {
        ((FollowSetUpdateReminderViewModel) aLambdaS150S0101000_2.l0).hl1(true);
        ((FollowSetUpdateReminderViewModel) aLambdaS150S0101000_2.l0).h.setValue(Integer.valueOf(aLambdaS150S0101000_2.i1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS150S0101000_2 aLambdaS150S0101000_2) {
        C05VW c05vw = ((CJPluginEnsureHelper) aLambdaS150S0101000_2.l0).LJ;
        if (c05vw != null) {
            int i = aLambdaS150S0101000_2.i1;
            if (i > 100) {
                i %= 100;
            }
            c05vw.LIZJ.setProgress(i);
            TextView textView = c05vw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS150S0101000_2 aLambdaS150S0101000_2) {
        TextPaint paint;
        Float fValueOf;
        ViewGroup.LayoutParams layoutParams;
        if (aLambdaS150S0101000_2.i1 >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((OriginMediaView) aLambdaS150S0101000_2.l0).LIZLLL.getString(R.string.__res_0x7f113e7f, 100));
            sb.append('%');
            String strRelease = StringBuilderCache.release(sb);
            TextView textView = ((OriginMediaView) aLambdaS150S0101000_2.l0).LJFF;
            if (textView != null && (paint = textView.getPaint()) != null && (fValueOf = Float.valueOf(paint.measureText(strRelease))) != null) {
                OriginMediaView originMediaView = (OriginMediaView) aLambdaS150S0101000_2.l0;
                float fFloatValue = fValueOf.floatValue();
                TextView textView2 = originMediaView.LJFF;
                if (textView2 != null && (layoutParams = textView2.getLayoutParams()) != null) {
                    layoutParams.width = (int) fFloatValue;
                }
            }
            TextView textView3 = ((OriginMediaView) aLambdaS150S0101000_2.l0).LJFF;
            if (textView3 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(((OriginMediaView) aLambdaS150S0101000_2.l0).LIZLLL.getString(R.string.__res_0x7f113e7f, Integer.valueOf(aLambdaS150S0101000_2.i1)));
                sb2.append('%');
                textView3.setText(StringBuilderCache.release(sb2));
            }
            TextView textView4 = ((OriginMediaView) aLambdaS150S0101000_2.l0).LJFF;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            ImageView imageView = ((OriginMediaView) aLambdaS150S0101000_2.l0).LJI;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0101000_2(FansClubSettingDetailDialog fansClubSettingDetailDialog, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = fansClubSettingDetailDialog;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0101000_2(FollowSetUpdateReminderViewModel followSetUpdateReminderViewModel, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = followSetUpdateReminderViewModel;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0101000_2(CJPluginEnsureHelper cJPluginEnsureHelper, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = cJPluginEnsureHelper;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0101000_2(int i, OriginMediaView originMediaView, int i2) {
        super(0);
        this.$t = i2;
        this.i1 = i;
        this.l0 = originMediaView;
    }
}
