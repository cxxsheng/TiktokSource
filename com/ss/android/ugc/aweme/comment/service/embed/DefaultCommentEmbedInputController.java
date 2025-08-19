package com.ss.android.ugc.aweme.comment.service.embed;

import X.C1050790dLG;
import X.C1051360dMB;
import X.C1051520dMR;
import X.C1051840dMx;
import X.C1053000dOp;
import X.InterfaceC1051320dM7;
import X.InterfaceC1051330dM8;
import X.InterfaceC1051350dMA;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.TrackNodeParams;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS1010S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DefaultCommentEmbedInputController {
    public final InterfaceC1051320dM7 LIZ;
    public final Fragment LIZIZ;
    public final C1051840dMx LIZJ;
    public final Lazy LIZLLL;
    public String LJ;
    public Comment LJFF;

    public DefaultCommentEmbedInputController(CommentEmbedPostManager callback, Fragment fragment, C1051840dMx commentEmbedParam) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(commentEmbedParam, "commentEmbedParam");
        this.LIZ = callback;
        this.LIZIZ = fragment;
        this.LIZJ = commentEmbedParam;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(189));
        this.LIZLLL = lazy;
        this.LJ = "";
        C1051520dMR c1051520dMRLIZ = ((InterfaceC1051330dM8) lazy.getValue()).LIZ();
        ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(this, 243);
        c1051520dMRLIZ.getClass();
        c1051520dMRLIZ.LJ = aLambdaS908S0100000_24;
        c1051520dMRLIZ.LJFF(new ALambdaS961S0100000_24(this, 23));
        c1051520dMRLIZ.LIZJ(new ALambdaS1010S0100000_24(this, 6));
        c1051520dMRLIZ.LJI = new ALambdaS908S0100000_24(this, 244);
        c1051520dMRLIZ.LJFF = new ALambdaS961S0100000_24(this, 24);
        c1051520dMRLIZ.LJIIIIZZ = new ALambdaS908S0100000_24(this, 245);
        c1051520dMRLIZ.LIZ.LIZLLL().LIZIZ(new ALambdaS908S0100000_24(this, 246));
    }

    public final void LIZ(String groupId, User user, CommentMobParameters commentMobParameters) {
        InterfaceC1051350dMA interfaceC1051350dMAReferrerTrackNode;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentInputController: start reply ");
        sb.append(groupId);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        this.LJ = groupId;
        InterfaceC1051350dMA commentTrackNode = C1050790dLG.LIZLLL(this.LIZJ).getCommentTrackNode();
        InterfaceC1051330dM8 interfaceC1051330dM8 = (InterfaceC1051330dM8) this.LIZLLL.getValue();
        Fragment fragment = this.LIZIZ;
        BravoInputConfig bravoInputConfig = this.LIZJ.LJI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Comment_Embed_");
        sb2.append(this.LIZJ.LIZLLL);
        bravoInputConfig.setCompatConfig(new CompatConfig(StringBuilderCache.release(sb2), false, commentMobParameters, null, 32));
        ALambdaS961S0100000_24 aLambdaS961S0100000_24 = new ALambdaS961S0100000_24(commentTrackNode, 25);
        User author = null;
        if (commentTrackNode != null) {
            interfaceC1051350dMAReferrerTrackNode = commentTrackNode.referrerTrackNode();
        } else {
            interfaceC1051350dMAReferrerTrackNode = null;
        }
        bravoInputConfig.setTrackNodeParams(new TrackNodeParams(aLambdaS961S0100000_24, interfaceC1051350dMAReferrerTrackNode, 2));
        C1051840dMx c1051840dMx = this.LIZJ;
        String str = c1051840dMx.LIZLLL;
        String strLIZJ = C1050790dLG.LIZJ(c1051840dMx);
        Aweme aweme = this.LIZJ.LIZJ;
        if (aweme != null) {
            author = aweme.getAuthor();
        }
        C1051840dMx c1051840dMx2 = this.LIZJ;
        interfaceC1051330dM8.LJ(fragment, new BravoConfig(str, groupId, strLIZJ, author, new C1051360dMB(groupId, c1051840dMx2.LIZJ), C1050790dLG.LIZLLL(c1051840dMx2).getCommentHostAwemePlayerDelegate(), null, 64), bravoInputConfig, user, null, null, null);
    }
}
