package kotlin.jvm.internal;

import X.C1057560dWB;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.widget.EditText;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.view.CommentTopActionButtonsImageView;
import com.ss.android.ugc.aweme.social.at.utils.MentionHintHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes18.dex */
public class ALambdaS202S0101000_24 extends Lambda implements Function2 {
    public final int $t;
    public int i1;
    public Object l0;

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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS202S0101000_24(MentionHintHelper mentionHintHelper, int i, int i2) {
        super(2);
        this.$t = i2;
        this.l0 = mentionHintHelper;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS202S0101000_24(int i, C1057560dWB c1057560dWB, int i2) {
        super(2);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c1057560dWB;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS202S0101000_24 aLambdaS202S0101000_24, Object obj, Object obj2) {
        CommentTopActionButtonsImageView commentTopActionButtonsImageView;
        Context context = (Context) obj;
        ImageView fullScreenBtn = (ImageView) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fullScreenBtn, "fullScreenBtn");
        Drawable drawableTintDrawable = CommentColorUtil.tintDrawable(context, aLambdaS202S0101000_24.i1, R.color.TextPrimary, ((C1057560dWB) aLambdaS202S0101000_24.l0).f);
        if ((fullScreenBtn instanceof CommentTopActionButtonsImageView) && (commentTopActionButtonsImageView = (CommentTopActionButtonsImageView) fullScreenBtn) != null) {
            commentTopActionButtonsImageView.setStyle(2);
        }
        fullScreenBtn.setImageDrawable(drawableTintDrawable);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS202S0101000_24 aLambdaS202S0101000_24, Object obj, Object obj2) {
        EditText editText;
        Editable text;
        int iIntValue = ((Number) obj).intValue();
        ((Number) obj2).intValue();
        int i = iIntValue - 1;
        if (i < 0 ? i != -1 : (editText = ((MentionHintHelper) aLambdaS202S0101000_24.l0).LIZLLL) != null && (text = editText.getText()) != null && text.charAt(i) == '@') {
            if (aLambdaS202S0101000_24.i1 < iIntValue) {
                ((MentionHintHelper) aLambdaS202S0101000_24.l0).hideMentionHint();
            }
        } else {
            ((MentionHintHelper) aLambdaS202S0101000_24.l0).hideMentionHint();
        }
        return Unit.INSTANCE;
    }
}
