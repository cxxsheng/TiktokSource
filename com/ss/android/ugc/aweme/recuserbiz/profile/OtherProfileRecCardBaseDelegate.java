package com.ss.android.ugc.aweme.recuserbiz.profile;

import X.C102G;
import X.C102Z;
import X.C105K;
import X.C10DW;
import X.C10PX;
import X.C192304105b;
import X.C19320110bU;
import X.C19320310bW;
import X.C19321110be;
import X.C19322910bw;
import X.C19323410c1;
import X.C19326610cX;
import X.C19326710cY;
import X.C783620Uhp;
import X.InterfaceC192309105g;
import X.InterfaceC192314105l;
import X.InterfaceC19329010cv;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RecUserExitConfig;
import com.ss.android.ugc.aweme.recuser.config.RecUserModelConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationActionConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationAdapterConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public abstract class OtherProfileRecCardBaseDelegate {
    public final Context LIZ;
    public final C10PX LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final InterfaceC192314105l LJ;
    public InterfaceC19329010cv LJFF;

    public void LJIIIIZZ(RelationItemViewMobParams.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public final int LJII() {
        return ((Number) this.LIZJ.getValue()).intValue();
    }

    public final InterfaceC19329010cv LJI(User user) {
        int iIntValue;
        String str;
        String str2;
        String str3;
        Aweme aweme;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Integer num;
        Integer num2;
        InterfaceC192309105g interfaceC192309105gRecUserService = RelationService.INSTANCE.recUserService();
        Context context = this.LIZ;
        C19320110bU c19320110bU = new C19320110bU();
        c19320110bU.LIZIZ(C102Z.LIZ);
        RelationItemViewMobParams.Builder builder = new RelationItemViewMobParams.Builder();
        C10PX c10px = this.LIZIZ;
        int iIntValue2 = 31;
        if (c10px != null && (num2 = c10px.LJII) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 31;
        }
        builder.LJJ = iIntValue;
        C10PX c10px2 = this.LIZIZ;
        String str9 = "";
        if (c10px2 == null || (str = c10px2.LJI) == null) {
            str = "";
        }
        builder.LIZ = str;
        builder.LJIL = "others_homepage";
        C10PX c10px3 = this.LIZIZ;
        if (c10px3 == null || (str2 = c10px3.LJFF) == null) {
            str2 = "";
        }
        builder.LIZJ = str2;
        C10PX c10px4 = this.LIZIZ;
        if (c10px4 == null || (str3 = c10px4.LJ) == null) {
            str3 = "";
        }
        builder.LIZLLL = str3;
        String nickname = null;
        if (c10px4 != null) {
            aweme = c10px4.LIZJ;
        } else {
            aweme = null;
        }
        builder.LJII = aweme;
        if (c10px4 != null) {
            str4 = c10px4.LIZ;
        } else {
            str4 = null;
        }
        builder.LJI = str4;
        if (c10px4 == null || (str5 = c10px4.LIZLLL) == null) {
            str5 = "";
        }
        builder.LJIIIIZZ = str5;
        builder.LIZIZ = "others_homepage_rec_cards";
        builder.LJIIJJI = new ALambdaS869S0100000_38(this, 697);
        builder.LJIIL = new ALambdaS869S0100000_38(this, 698);
        builder.LJIILIIL = new ALambdaS869S0100000_38(this, 699);
        builder.LJIILL = new ALambdaS869S0100000_38(this, 700);
        builder.LJIJI = new ALambdaS869S0100000_38(this, 701);
        LJIIIIZZ(builder);
        c19320110bU.LIZLLL = new RelationItemViewMobParams(builder);
        RelationAdapterConfig.Builder builder2 = new RelationAdapterConfig.Builder();
        C105K c105k = (C105K) this.LIZLLL.getValue();
        Intrinsics.checkNotNullParameter(c105k, "<set-?>");
        builder2.LJIIL = c105k;
        builder2.LJIIIIZZ = true;
        builder2.LJIIIZ = 10;
        builder2.LJIIJ = this.LIZ.getString(R.string.__res_0x7f11759d);
        builder2.LJII = !r8.abService().LJJIII();
        builder2.LJI = !r8.abService().LJJIII();
        C19320310bW c19320310bW = C19320310bW.LIZ;
        Intrinsics.checkNotNullParameter(c19320310bW, "<set-?>");
        builder2.LJIILJJIL = c19320310bW;
        C19323410c1 c19323410c1 = new C19323410c1();
        C19321110be c19321110be = new C19321110be();
        c19321110be.LIZIZ = false;
        c19323410c1.LJI = new RelationActionConfig(c19321110be);
        builder2.LIZLLL = new C19322910bw(c19323410c1);
        c19320110bU.LJ = new RelationAdapterConfig(builder2);
        RecUserModelConfig.Builder builder3 = new RecUserModelConfig.Builder();
        C19326610cX c19326610cX = new C19326610cX();
        C10PX c10px5 = this.LIZIZ;
        if (c10px5 != null && (num = c10px5.LJII) != null) {
            iIntValue2 = num.intValue();
        }
        c19326610cX.LIZIZ = iIntValue2;
        C10PX c10px6 = this.LIZIZ;
        if (c10px6 != null && (str8 = c10px6.LJI) != null) {
            str9 = str8;
        }
        c19326610cX.LJIIJ = str9;
        if (c10px6 != null) {
            str6 = c10px6.LIZ;
        } else {
            str6 = null;
        }
        c19326610cX.LIZJ = str6;
        if (c10px6 != null) {
            str7 = c10px6.LIZIZ;
        } else {
            str7 = null;
        }
        c19326610cX.LIZLLL = str7;
        if (user != null) {
            nickname = user.getNickname();
        }
        c19326610cX.LJII = nickname;
        builder3.LIZ = new C19326710cY(c19326610cX);
        AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(360);
        Intrinsics.checkNotNullParameter(aFLambdaS353S0000000_1, "<set-?>");
        builder3.LIZJ = aFLambdaS353S0000000_1;
        builder3.LIZLLL = 120;
        builder3.LJFF = new C102G(false);
        c19320110bU.LJFF = builder3.LIZ();
        RecUserExitConfig.Builder builder4 = new RecUserExitConfig.Builder();
        builder4.LIZ = false;
        c19320110bU.LJI = builder4.LIZ();
        return interfaceC192309105gRecUserService.LJIIIIZZ(context, c19320110bU.LIZ());
    }

    public OtherProfileRecCardBaseDelegate(Context context, C10PX c10px, ViewGroup parentView) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZ = context;
        this.LIZIZ = c10px;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS297S0000000_1.get$arr$(796));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(638));
        this.LIZLLL = lazy;
        C10DW c10dwLIZLLL = RelationService.INSTANCE.recUserService().LIZLLL(context, new C192304105b(((C105K) lazy.getValue()).LIZ.getWidth(), (c10px == null || (str = c10px.LJI) == null) ? "others_homepage" : str, false, 0, null, new C783620Uhp(false, null, 0, true, null, 23), null, 92));
        c10dwLIZLLL.getView();
        parentView.addView(c10dwLIZLLL);
        this.LJ = c10dwLIZLLL;
    }
}
