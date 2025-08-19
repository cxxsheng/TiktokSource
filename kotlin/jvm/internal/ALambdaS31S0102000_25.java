package kotlin.jvm.internal;

import Y.AFunctionS458S0100000_25;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.novelapi.appwidget.Book;
import com.bytedance.ies.ugc.aweme.novelapi.appwidget.Gold;
import com.bytedance.ies.ugc.aweme.novelapi.appwidget.MiscKt;
import com.bytedance.ies.ugc.aweme.novelapi.appwidget.WidgetUIModel;
import io.reactivex.Single;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public class ALambdaS31S0102000_25 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S0102000_25 aLambdaS31S0102000_25, Object obj) {
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        return new Gold(path, MiscKt.LIZIZ(aLambdaS31S0102000_25.i2, aLambdaS31S0102000_25.i1, path), ((Gold) aLambdaS31S0102000_25.l0).getGoldTag(), ((Gold) aLambdaS31S0102000_25.l0).getWidgetTitle(), ((Gold) aLambdaS31S0102000_25.l0).getGoldSchema());
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S0102000_25 aLambdaS31S0102000_25, Object obj) {
        String path = (String) obj;
        Intrinsics.checkNotNullParameter(path, "path");
        return new Book(path, MiscKt.LIZIZ(aLambdaS31S0102000_25.i2, aLambdaS31S0102000_25.i1, path), ((Book) aLambdaS31S0102000_25.l0).getTag(), ((Book) aLambdaS31S0102000_25.l0).getBookName(), ((Book) aLambdaS31S0102000_25.l0).getIconTitle(), ((Book) aLambdaS31S0102000_25.l0).getIntro(), ((Book) aLambdaS31S0102000_25.l0).getSchema(), ((Book) aLambdaS31S0102000_25.l0).getActionDesc());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0102000_25 aLambdaS31S0102000_25, Object obj) {
        Single singleJust;
        String bookCoverUrl;
        WidgetUIModel uiModel = (WidgetUIModel) obj;
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Book book = uiModel.getBook();
        if (book != null && (bookCoverUrl = book.getBookCoverUrl()) != null && bookCoverUrl.length() != 0) {
            singleJust = MiscKt.LIZJ((Context) aLambdaS31S0102000_25.l0, book.getBookCoverUrl()).onErrorReturnItem(book.getBookCoverUrl()).map(new AFunctionS458S0100000_25(new ALambdaS31S0102000_25(aLambdaS31S0102000_25.i2, aLambdaS31S0102000_25.i1, book, 0), 0));
        } else {
            singleJust = Single.just(book);
        }
        return singleJust.map(new AFunctionS458S0100000_25(new ALambdaS909S0100000_25(uiModel, 25), 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS31S0102000_25 aLambdaS31S0102000_25, Object obj) {
        Single singleJust;
        String goldImageUrl;
        WidgetUIModel uiModel = (WidgetUIModel) obj;
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        Gold gold = uiModel.getGold();
        if (gold != null && (goldImageUrl = gold.getGoldImageUrl()) != null && goldImageUrl.length() != 0) {
            singleJust = MiscKt.LIZJ((Context) aLambdaS31S0102000_25.l0, gold.getGoldImageUrl()).onErrorReturnItem(gold.getGoldImageUrl()).map(new AFunctionS458S0100000_25(new ALambdaS31S0102000_25(aLambdaS31S0102000_25.i2, aLambdaS31S0102000_25.i1, gold, 2), 0));
        } else {
            singleJust = Single.just(gold);
        }
        return singleJust.map(new AFunctionS458S0100000_25(new ALambdaS909S0100000_25(uiModel, 26), 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0102000_25(int i, int i2, Book book, int i3) {
        super(1);
        this.$t = i3;
        this.i2 = i;
        this.i1 = i2;
        this.l0 = book;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0102000_25(int i, int i2, Gold gold, int i3) {
        super(1);
        this.$t = i3;
        this.i2 = i;
        this.i1 = i2;
        this.l0 = gold;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0102000_25(Context context, int i, int i2, int i3) {
        super(1);
        this.$t = i3;
        this.l0 = context;
        this.i2 = i;
        this.i1 = i2;
    }
}
