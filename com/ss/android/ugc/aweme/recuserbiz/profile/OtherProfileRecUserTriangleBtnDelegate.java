package com.ss.android.ugc.aweme.recuserbiz.profile;

import X.C104Q;
import X.C10PX;
import X.C10QD;
import X.C10ZP;
import X.C192315105m;
import X.C19363210iR;
import X.C2014907o8;
import X.InterfaceC19329010cv;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.recuser.core.adapter.RecUserAdapter;
import com.ss.android.ugc.aweme.recuserbiz.profile.OtherProfileRecUserTriangleBtnDelegate;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes33.dex */
public final class OtherProfileRecUserTriangleBtnDelegate extends OtherProfileRecCardBaseDelegate implements C10ZP {
    public boolean LJI;
    public C10QD LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;

    @Override // X.C10ZP
    public final boolean LIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.C10ZP
    public final void clearData() {
        this.LJFF = null;
        LIZIZ(null, false, false, false);
    }

    @Override // X.C10ZP
    public final void LJ(boolean z) {
        this.LJIIIIZZ = z;
    }

    @Override // X.C10ZP
    public final void LJFF(int i) {
        this.LJIIIZ = i;
    }

    @Override // X.C10ZP
    public final void LIZLLL(C10QD ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LJII = ability;
    }

    @Override // X.C10ZP
    public final void LIZJ(User user) {
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            C192315105m.LIZIZ(1, "PersonalRecommend is off, return");
            return;
        }
        this.LJIIIIZZ = true;
        this.LJ.setOnScrollListener(new ALambdaS869S0100000_38(this, 702));
        LJIIJJI(user, true, false, false);
    }

    @Override // com.ss.android.ugc.aweme.recuserbiz.profile.OtherProfileRecCardBaseDelegate
    public final void LJIIIIZZ(RelationItemViewMobParams.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.LJIIZILJ = new ALambdaS869S0100000_38(this, 703);
        builder.LJIJ = new ALambdaS869S0100000_38(this, 704);
        builder.LJIJJ = new ALambdaS869S0100000_38(this, 705);
        builder.LJIJJLI = new ALambdaS922S0100000_38(this, 847);
    }

    public final void LJIIJ(boolean z) {
        List<User> users;
        RecUserAdapter recUserAdapterAdapter;
        if (this.LJI) {
            return;
        }
        InterfaceC19329010cv interfaceC19329010cv = this.LJFF;
        if (interfaceC19329010cv == null || (users = interfaceC19329010cv.LJIILIIL()) == null) {
            users = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(users, "users");
        int i = 0;
        while (true) {
            int i2 = i + 20;
            if (i2 >= users.size()) {
                break;
            }
            ArrayList arrayList = new ArrayList();
            while (i < i2) {
                arrayList.add(users.get(i));
                i++;
            }
            C19363210iR.LIZIZ.LIZ().LIZIZ(arrayList);
            i = i2;
        }
        int size = users.size();
        ArrayList arrayList2 = new ArrayList();
        while (i < size) {
            arrayList2.add(users.get(i));
            i++;
        }
        C19363210iR.LIZIZ.LIZ().LIZIZ(arrayList2);
        this.LJI = true;
        C10QD c10qd = this.LJII;
        if (c10qd != null) {
            c10qd.LJI();
        }
        C10QD c10qd2 = this.LJII;
        if (c10qd2 != null) {
            c10qd2.LJ(true, z);
        }
        InterfaceC19329010cv interfaceC19329010cv2 = this.LJFF;
        if (interfaceC19329010cv2 != null && (recUserAdapterAdapter = interfaceC19329010cv2.adapter()) != null) {
            if (this.LJ.isInit()) {
                this.LJ.setAdapter(recUserAdapterAdapter);
            } else {
                this.LJ.LIZJ(recUserAdapterAdapter, null);
            }
        }
        C2014907o8.LIZ(true, this.LJ, true, LJII());
    }

    public final void LJIIIZ(boolean z, boolean z2) {
        if (!this.LJI) {
            return;
        }
        this.LJI = false;
        C10QD c10qd = this.LJII;
        if (c10qd != null) {
            c10qd.LJII();
        }
        C10QD c10qd2 = this.LJII;
        if (c10qd2 != null) {
            c10qd2.LJ(false, z);
        }
        C2014907o8.LIZ(false, this.LJ, z2, LJII());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtherProfileRecUserTriangleBtnDelegate(Context context, C10PX c10px, ViewGroup parentView) {
        super(context, c10px, parentView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    public final void LJIIJJI(User user, boolean z, final boolean z2, boolean z3) {
        if (this.LJI == z) {
            return;
        }
        if (z) {
            if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn() || user == null) {
                return;
            }
            InterfaceC19329010cv interfaceC19329010cv = this.LJFF;
            if (interfaceC19329010cv == null) {
                this.LJFF = LJI(user);
            } else {
                interfaceC19329010cv.LJFF((OtherProfileRecUserTriangleBtnDelegate$switchRecommendUserInner$1) new Function1<User, Boolean>() { // from class: com.ss.android.ugc.aweme.recuserbiz.profile.OtherProfileRecUserTriangleBtnDelegate$switchRecommendUserInner$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(User user2) {
                        boolean z4;
                        User it = user2;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (it.getFollowStatus() != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        return Boolean.valueOf(z4);
                    }
                });
            }
            InterfaceC19329010cv interfaceC19329010cv2 = this.LJFF;
            if (interfaceC19329010cv2 != null && interfaceC19329010cv2.isDataEmpty()) {
                InterfaceC19329010cv interfaceC19329010cv3 = this.LJFF;
                if (interfaceC19329010cv3 != null) {
                    interfaceC19329010cv3.LJIIIIZZ(new C104Q() { // from class: X.10QC
                        @Override // X.C104Q
                        public final void LIZIZ() {
                            C10QD c10qd = this.LIZ.LJII;
                            if (c10qd != null) {
                                c10qd.LIZJ();
                            }
                        }

                        @Override // X.C104Q
                        public final void LIZ(Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            OtherProfileRecUserTriangleBtnDelegate otherProfileRecUserTriangleBtnDelegate = this.LIZ;
                            otherProfileRecUserTriangleBtnDelegate.LJI = false;
                            C10QD c10qd = otherProfileRecUserTriangleBtnDelegate.LJII;
                            if (c10qd != null) {
                                c10qd.LJII();
                            }
                        }

                        @Override // X.C104Q
                        public final void LIZJ(boolean z4) {
                            C10QD c10qd;
                            if (z4) {
                                OtherProfileRecUserTriangleBtnDelegate otherProfileRecUserTriangleBtnDelegate = this.LIZ;
                                if (!otherProfileRecUserTriangleBtnDelegate.LJI && otherProfileRecUserTriangleBtnDelegate.LJIIIZ == 4) {
                                    DuxToast.showText(otherProfileRecUserTriangleBtnDelegate.LIZ, R.string.__res_0x7f1175a3);
                                }
                                OtherProfileRecUserTriangleBtnDelegate otherProfileRecUserTriangleBtnDelegate2 = this.LIZ;
                                if (!otherProfileRecUserTriangleBtnDelegate2.LJI && (c10qd = otherProfileRecUserTriangleBtnDelegate2.LJII) != null) {
                                    c10qd.LJII();
                                }
                                this.LIZ.LJIIIZ(false, true);
                                return;
                            }
                            this.LIZ.LJIIJ(z2);
                        }
                    }, false, false);
                    return;
                }
                return;
            }
            LJIIJ(z2);
            return;
        }
        LJIIIZ(z2, z3);
    }

    @Override // X.C10ZP
    public final void LIZIZ(User user, boolean z, boolean z2, boolean z3) {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            switchRecommendUser入口:\n                uid=");
        String nickname = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(",\n                nickname=");
        if (user != null) {
            nickname = user.getNickname();
        }
        sb.append(nickname);
        sb.append(",\n                isOpen=");
        sb.append(z);
        sb.append(",\n                isByHand=");
        sb.append(z2);
        sb.append(",\n                isSmooth=");
        sb.append(z3);
        sb.append("\n        ");
        C192315105m.LIZIZ(1, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
        if (z) {
            C10QD c10qd = this.LJII;
            if (c10qd != null && c10qd.LJFF(user)) {
                C192315105m.LIZIZ(1, "no need recommend btn");
                return;
            } else if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                C192315105m.LIZIZ(1, "isOpen && !isPersonalRecommendOn, return");
                return;
            }
        }
        C10QD c10qd2 = this.LJII;
        if ((c10qd2 != null && c10qd2.LIZLLL() == z) || this.LJI == z) {
            C192315105m.LIZIZ(1, "isOpen, return");
            return;
        }
        if (z) {
            if (user == null) {
                return;
            }
            C10PX c10px = this.LIZIZ;
            if (c10px != null) {
                c10px.LJI = "others_homepage";
            }
            this.LJ.setOnScrollListener(new ALambdaS869S0100000_38(this, 706));
            this.LJ.setOnScrollChangedListener(new ALambdaS869S0100000_38(this, 707));
        }
        LJIIJJI(user, z, z2, z3);
    }
}
