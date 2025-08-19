package com.ss.android.ugc.aweme.sticker.delegate;

import X.C725270SQg;
import X.C740360SuF;
import X.C740380SuH;
import X.C740390SuI;
import X.InterfaceC733940Sjt;
import X.InterfaceC736820SoX;
import X.InterfaceC737310SpK;
import X.InterfaceC737360SpP;
import X.InterfaceC737500Spd;
import X.InterfaceC737620Spp;
import X.InterfaceC737630Spq;
import X.InterfaceC737660Spt;
import X.InterfaceC737870SqE;
import X.InterfaceC738130Sqe;
import X.InterfaceC738290Squ;
import X.InterfaceC738410Sr6;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.ReadTextModel;
import com.ss.android.ugc.aweme.sticker.delegate.impl.DefaultRecordPassThroughDataDelegate;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;

/* loaded from: classes10.dex */
public interface IEditDataDelegate {
    public static final Companion E1 = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<C740360SuF> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(155));
        public static final Lazy<C740390SuI> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(157));
        public static final Lazy<C740380SuH> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(153));
        public static final Lazy<DefaultRecordPassThroughDataDelegate> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(156));
        public static final Lazy<C725270SQg> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(154));
    }

    boolean LJIIIIZZ();

    boolean LJLJJLL();

    InterfaceC737660Spt LJLJL();

    Map<String, Map<String, String>> LJLJLJ();

    InterfaceC733940Sjt LJLJLLL();

    InterfaceC738410Sr6 LJLLI();

    InterfaceC737310SpK LJLLILLLL();

    InterfaceC737620Spp LJLLJ();

    InterfaceC736820SoX LJLLL();

    InterfaceC737500Spd LJLLLL();

    void LJLLLLLL(CommentVideoModel commentVideoModel);

    InterfaceC737630Spq LJLZ();

    InterfaceC737360SpP LJZ();

    void LJZI(String str);

    InterfaceC738290Squ LJZL();

    Set<ReadTextModel> LL();

    GlobalStickersConfig LLD();

    CommentVideoModel getCommentVideoModel();

    InterfaceC738130Sqe getMobData();

    InterfaceC737870SqE getShortVideoContext();

    /* renamed from: if */
    MainBusinessContext mo829if();

    String qf();
}
