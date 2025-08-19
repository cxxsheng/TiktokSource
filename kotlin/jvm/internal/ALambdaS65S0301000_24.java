package kotlin.jvm.internal;

import X.AbstractC1051160dLr;
import X.C1036380cy1;
import X.C1036960cyx;
import X.C1040280d4J;
import X.C1055690dTA;
import X.InterfaceC1036390cy2;
import X.InterfaceC1036970cyy;
import X.InterfaceC1051180dLt;
import X.InterfaceC1061150dby;
import X.ViewOnClickListenerC2360921HNf;
import android.text.Editable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.CommentListPresenter;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.bottom.bottomright.interactive.InteractiveViewModel;
import com.ss.android.ugc.aweme.comment.commentlist.inputmanager.CommentListInputManagerViewModel;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifHelper;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiGifModule;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class ALambdaS65S0301000_24 extends Lambda implements Function0 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS65S0301000_24 aLambdaS65S0301000_24) {
        ((InteractiveViewModel) aLambdaS65S0301000_24.l2).LIZIZ((C1040280d4J) aLambdaS65S0301000_24.l1, aLambdaS65S0301000_24.i3 + 1, (Function0) aLambdaS65S0301000_24.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS65S0301000_24 aLambdaS65S0301000_24) {
        boolean z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen((View) aLambdaS65S0301000_24.l0, (int[]) aLambdaS65S0301000_24.l1);
        boolean z2 = true;
        int i = ((int[]) aLambdaS65S0301000_24.l1)[1];
        CommentListPresenter commentListPresenter = (CommentListPresenter) aLambdaS65S0301000_24.l2;
        if (1 <= i && i < commentListPresenter.LJJIFFI().getHeight() + aLambdaS65S0301000_24.i3) {
            z = true;
        } else {
            z = false;
        }
        commentListPresenter.r = z;
        CommentListPresenter commentListPresenter2 = (CommentListPresenter) aLambdaS65S0301000_24.l2;
        if (!commentListPresenter2.r || !commentListPresenter2.q) {
            z2 = false;
        }
        commentListPresenter2.LJJJIL(z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS65S0301000_24 aLambdaS65S0301000_24) {
        InterfaceC1051180dLt externalAbility;
        Function0<Unit> function0LLLJIL;
        CommentListInputManagerViewModel commentListInputManagerViewModel = (CommentListInputManagerViewModel) aLambdaS65S0301000_24.l2;
        Exception exc = (Exception) aLambdaS65S0301000_24.l1;
        int i = aLambdaS65S0301000_24.i3;
        Comment comment = (Comment) aLambdaS65S0301000_24.l0;
        commentListInputManagerViewModel.getClass();
        if (comment != null && exc != null) {
            Iterator it = ((ArrayList) commentListInputManagerViewModel.f8970m).iterator();
            while (it.hasNext()) {
                ((AbstractC1051160dLr) it.next()).LIZLLL(exc, i, comment);
            }
            VideoCommentPageParam videoCommentPageParam = commentListInputManagerViewModel.g.h;
            if (videoCommentPageParam != null && (externalAbility = videoCommentPageParam.getExternalAbility()) != null && (function0LLLJIL = externalAbility.LLLJIL()) != null) {
                function0LLLJIL.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS65S0301000_24 aLambdaS65S0301000_24) {
        Editable text;
        EmojiGifModule emojiGifModule = (EmojiGifModule) aLambdaS65S0301000_24.l2;
        Emoji emoji = (Emoji) aLambdaS65S0301000_24.l0;
        int i = aLambdaS65S0301000_24.i3;
        emojiGifModule.getClass();
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        InputContent inputContentLJI = emojiGifModule.e.LJI();
        if (inputContentLJI != null) {
            InputContent.LJI(inputContentLJI, emoji, null, null, null, null, null, 126);
        }
        InterfaceC1061150dby interfaceC1061150dby = emojiGifModule.e.C;
        if (interfaceC1061150dby != null) {
            ViewOnClickListenerC2360921HNf viewOnClickListenerC2360921HNf = emojiGifModule.E;
            if (viewOnClickListenerC2360921HNf != null) {
                text = viewOnClickListenerC2360921HNf.LJI().getText();
            } else {
                text = null;
            }
            interfaceC1061150dby.LIZ("search", text, EmojiGifHelper.LIZ(emoji), i, emoji.getLogPb());
        }
        C1036380cy1 c1036380cy1 = InterfaceC1036390cy2.k0;
        C1055690dTA c1055690dTA = emojiGifModule.e;
        c1036380cy1.getClass();
        InterfaceC1036390cy2 interfaceC1036390cy2LIZ = C1036380cy1.LIZ(c1055690dTA);
        if (interfaceC1036390cy2LIZ != null) {
            interfaceC1036390cy2LIZ.Ru0(true);
        }
        ((EmojiGifModule) aLambdaS65S0301000_24.l2).LJJIJIIJIL((View) aLambdaS65S0301000_24.l1, false);
        C1036960cyx c1036960cyx = InterfaceC1036970cyy.c0;
        C1055690dTA c1055690dTA2 = ((EmojiGifModule) aLambdaS65S0301000_24.l2).e;
        c1036960cyx.getClass();
        InterfaceC1036970cyy interfaceC1036970cyyLIZ = C1036960cyx.LIZ(c1055690dTA2);
        if (interfaceC1036970cyyLIZ == null) {
            return null;
        }
        interfaceC1036970cyyLIZ.Fm0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0301000_24(EmojiGifModule emojiGifModule, Emoji emoji, int i, View view, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = emojiGifModule;
        this.l0 = emoji;
        this.i3 = i;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS65S0301000_24(InteractiveViewModel interactiveViewModel, InteractiveViewModel interactiveViewModel2, C1040280d4J c1040280d4J, int i, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = interactiveViewModel;
        this.l1 = interactiveViewModel2;
        this.i3 = c1040280d4J;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0301000_24(View view, int[] iArr, CommentListPresenter commentListPresenter, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = view;
        this.l1 = iArr;
        this.l2 = commentListPresenter;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS65S0301000_24(CommentListInputManagerViewModel commentListInputManagerViewModel, Exception exc, int i, Comment comment, int i2) {
        super(0);
        this.$t = i2;
        this.l2 = commentListInputManagerViewModel;
        this.l1 = exc;
        this.i3 = i;
        this.l0 = comment;
    }
}
