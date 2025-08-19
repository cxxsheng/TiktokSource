package kotlin.jvm.internal;

import X.InterfaceC2346611Gme;
import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.ss.android.ugc.aweme.social.gif.GifEmojiListState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class ALambdaS100S1000000_51 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS100S1000000_51(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onSpecificViewAttached(aLambdaS100S1000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        InterfaceC2346611Gme performSubControllers = (InterfaceC2346611Gme) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onSpecificWidgetLoadFinished(aLambdaS100S1000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onSpecificWidgetLoadFinished(aLambdaS100S1000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        ILiveMergeRoomController performSubControllers = (ILiveMergeRoomController) obj;
        Intrinsics.checkNotNullParameter(performSubControllers, "$this$performSubControllers");
        performSubControllers.onSpecificWidgetLoadFinished(aLambdaS100S1000000_51.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        CommonEvent it = (CommonEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.getNativeBase().url = aLambdaS100S1000000_51.s0;
        it.getNativeBase().containerType = "lynx";
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        GifEmojiListState setState = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.keyword, setState.awemeId, setState.source, setState.requestProxy, setState.awemeUid, setState.awemeTitle, setState.awemeText, setState.refreshGifEmojiList, setState.hasMore, setState.logPb, setState.cursor, setState.commentId, setState.commentUid, aLambdaS100S1000000_51.s0, setState.listState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        GifEmojiListState setState = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.keyword, setState.awemeId, setState.source, setState.requestProxy, setState.awemeUid, setState.awemeTitle, setState.awemeText, setState.refreshGifEmojiList, setState.hasMore, setState.logPb, setState.cursor, setState.commentId, aLambdaS100S1000000_51.s0, setState.commentText, setState.listState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        GifEmojiListState setState = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.keyword, setState.awemeId, aLambdaS100S1000000_51.s0, setState.requestProxy, setState.awemeUid, setState.awemeTitle, setState.awemeText, setState.refreshGifEmojiList, setState.hasMore, setState.logPb, setState.cursor, setState.commentId, setState.commentUid, setState.commentText, setState.listState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        GifEmojiListState setState = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.keyword, aLambdaS100S1000000_51.s0, setState.source, setState.requestProxy, setState.awemeUid, setState.awemeTitle, setState.awemeText, setState.refreshGifEmojiList, setState.hasMore, setState.logPb, setState.cursor, setState.commentId, setState.commentUid, setState.commentText, setState.listState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        GifEmojiListState setState = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.keyword, setState.awemeId, setState.source, setState.requestProxy, setState.awemeUid, setState.awemeTitle, aLambdaS100S1000000_51.s0, setState.refreshGifEmojiList, setState.hasMore, setState.logPb, setState.cursor, setState.commentId, setState.commentUid, setState.commentText, setState.listState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        GifEmojiListState setState = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.keyword, setState.awemeId, setState.source, setState.requestProxy, setState.awemeUid, aLambdaS100S1000000_51.s0, setState.awemeText, setState.refreshGifEmojiList, setState.hasMore, setState.logPb, setState.cursor, setState.commentId, setState.commentUid, setState.commentText, setState.listState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        GifEmojiListState setState = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.keyword, setState.awemeId, setState.source, setState.requestProxy, aLambdaS100S1000000_51.s0, setState.awemeTitle, setState.awemeText, setState.refreshGifEmojiList, setState.hasMore, setState.logPb, setState.cursor, setState.commentId, setState.commentUid, setState.commentText, setState.listState);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS100S1000000_51 aLambdaS100S1000000_51, Object obj) {
        GifEmojiListState setState = (GifEmojiListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return setState.copy(setState.keyword, setState.awemeId, setState.source, setState.requestProxy, setState.awemeUid, setState.awemeTitle, setState.awemeText, setState.refreshGifEmojiList, setState.hasMore, setState.logPb, setState.cursor, aLambdaS100S1000000_51.s0, setState.commentUid, setState.commentText, setState.listState);
    }
}
