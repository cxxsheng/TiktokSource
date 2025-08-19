package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data;

import X.AbstractC1860600yPP;
import X.C1740710vI2;
import X.C1747200vSV;
import X.C1758880vlL;
import X.C1835430xko;
import X.C1838770xqC;
import X.C1854820yG5;
import X.C1859540yNh;
import X.C1859810yO8;
import X.C1860800yPj;
import X.C1862060yRl;
import X.InterfaceC1863060yTN;
import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionListUserActiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.hint.HintGeneratorChain;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.service.experiment.ABMessageTabUnreadOptExpr2;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupSessionData extends AbstractC1860600yPP {
    public final HintGeneratorChain LJIIIZ;
    public final int LJIIJ;
    public final String LJIIJJI;
    public final AppImageUri LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public FastMediaState LJIILL;
    public final UnreadState LJIILLIIL;
    public C1747200vSV LJIIZILJ;
    public String LJIJ;

    public /* synthetic */ GroupSessionData() {
        throw null;
    }

    @Override // X.AbstractC1860600yPP
    public final AppImageUri LIZLLL() {
        return this.LJIIL;
    }

    @Override // X.AbstractC1860600yPP
    public final FastMediaState LJI() {
        return this.LJIILL;
    }

    @Override // X.AbstractC1860600yPP
    public final String LJII() {
        return this.LJIILIIL;
    }

    @Override // X.AbstractC1860600yPP
    public final String LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    @Override // X.AbstractC1860600yPP
    public final String LJIIIZ() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC1860600yPP
    public final UnreadState LJIIJ() {
        return this.LJIILLIIL;
    }

    @Override // X.AbstractC1860600yPP
    public final String LIZIZ() {
        if (ConversationExtKt.LLILZIL(this.LIZ)) {
            return null;
        }
        return super.LIZIZ();
    }

    @Override // X.AbstractC1860600yPP
    public final C1859540yNh LIZ() {
        C1862060yRl c1862060yRlLIZ = this.LJIIIZ.LIZ(new InterfaceC1863060yTN() { // from class: X.0yPU
            public final String LIZ;
            public final C1747200vSV LIZIZ;
            public final Conversation LIZJ;
            public final Context LIZLLL = C1740710vI2.LIZJ();

            @Override // X.InterfaceC1863060yTN
            public final C1747200vSV LIZIZ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1862950yTC
            public final Context getContext() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC1862950yTC
            public final Conversation getConversation() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC1862950yTC
            public final String getName() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1862950yTC
            public final C1758880vlL getExt() {
                return this.LJ.LIZIZ;
            }

            @Override // X.InterfaceC1862950yTC
            public final SessionListUserActiveViewModel LIZ() {
                InterfaceC1860920yPv interfaceC1860920yPv;
                WeakReference<InterfaceC1860920yPv> weakReference = this.LJ.LJFF;
                if (weakReference != null && (interfaceC1860920yPv = weakReference.get()) != null) {
                    return interfaceC1860920yPv.LIZJ();
                }
                return null;
            }

            @Override // X.InterfaceC1862950yTC
            public final void refresh() {
                InterfaceC1860920yPv interfaceC1860920yPv;
                WeakReference<InterfaceC1860920yPv> weakReference = this.LJ.LJFF;
                if (weakReference != null && (interfaceC1860920yPv = weakReference.get()) != null) {
                    interfaceC1860920yPv.LIZ();
                }
            }

            {
                this.LIZ = this.LJ.LJIIJJI;
                this.LIZIZ = this.LJ.LJIIZILJ;
                this.LIZJ = this.LJ.LIZ;
            }

            @Override // X.InterfaceC1862950yTC
            public final void LIZLLL(String id) {
                InterfaceC1860920yPv interfaceC1860920yPv;
                Intrinsics.checkNotNullParameter(id, "id");
                WeakReference<InterfaceC1860920yPv> weakReference = this.LJ.LJFF;
                if (weakReference == null || weakReference.get() == null) {
                    IMLog.LIZJ("SingleSessionDatadataContext?.get() is null");
                }
                WeakReference<InterfaceC1860920yPv> weakReference2 = this.LJ.LJFF;
                if (weakReference2 != null && (interfaceC1860920yPv = weakReference2.get()) != null) {
                    interfaceC1860920yPv.LIZLLL(id);
                }
            }

            @Override // X.InterfaceC1862950yTC
            public final void LIZJ(String id, Function1<? super Boolean, Unit> callback) {
                InterfaceC1860920yPv interfaceC1860920yPv;
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(callback, "callback");
                WeakReference<InterfaceC1860920yPv> weakReference = this.LJ.LJFF;
                if (weakReference == null || weakReference.get() == null) {
                    IMLog.LIZJ("SingleSessionDatadataContext?.get() is null");
                }
                WeakReference<InterfaceC1860920yPv> weakReference2 = this.LJ.LJFF;
                if (weakReference2 != null && (interfaceC1860920yPv = weakReference2.get()) != null) {
                    interfaceC1860920yPv.LIZIZ(id, callback);
                }
            }
        });
        this.LIZJ = c1862060yRlLIZ.LJ;
        if (c1862060yRlLIZ.LIZLLL) {
            this.LJIILL = LJIIL();
        }
        return c1862060yRlLIZ.LIZ();
    }

    public final void LJIILIIL() {
        C1860800yPj c1860800yPjLIZ;
        if (GroupConfigsManager.LJJIIZI(this.LIZ)) {
            this.LJIIZILJ = new C1747200vSV();
        }
        this.LJ = LIZ();
        this.LIZLLL = LIZIZ();
        if (this.LIZ.isMember()) {
            C1854820yG5 c1854820yG5 = C1854820yG5.LIZ;
            String conversationId = this.LIZ.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            c1854820yG5.getClass();
            c1860800yPjLIZ = C1854820yG5.LIZ(conversationId, true);
        } else {
            c1860800yPjLIZ = null;
        }
        this.LJIIIIZZ = c1860800yPjLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.im.service.rips.FastMediaState LJIIL() {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.data.GroupSessionData.LJIIL():com.ss.android.ugc.aweme.im.service.rips.FastMediaState");
    }

    @Override // X.AbstractC1860600yPP
    public final AbstractC1860600yPP LJIIJJI(int i) {
        GroupSessionData groupSessionData = new GroupSessionData(this.LIZ, this.LJIIIZ, i);
        groupSessionData.LJFF = this.LJFF;
        groupSessionData.LJIILIIL();
        groupSessionData.LIZIZ = new C1758880vlL(i, !groupSessionData.LIZ.isFolded());
        return groupSessionData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupSessionData(Conversation conversation, HintGeneratorChain hintGeneratorChain, int i) {
        AppImageUri appImageUri;
        String strLJJLI;
        UnreadState unreadStateLIZ;
        super(conversation);
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(hintGeneratorChain, "hintGeneratorChain");
        this.LJIIIZ = hintGeneratorChain;
        this.LJIIJ = i;
        C1835430xko c1835430xko = C1838770xqC.LIZ;
        String strLJI = C1838770xqC.LJI(this.LIZ);
        if (strLJI == null) {
            strLJI = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1140cf);
            Intrinsics.checkNotNullExpressionValue(strLJI, "getString(...)");
        }
        this.LJIIJJI = strLJI;
        C1835430xko c1835430xko2 = C1838770xqC.LIZ;
        Conversation conversation2 = this.LIZ;
        c1835430xko2.getClass();
        String strLIZ = C1835430xko.LIZ(conversation2);
        if (strLIZ == null) {
            appImageUri = null;
        } else {
            appImageUri = AppImageUri.parse(strLIZ);
        }
        this.LJIIL = appImageUri;
        this.LJIILIIL = ConversationExtKt.LJL(conversation);
        if (ConversationExtKt.LLILZIL(this.LIZ)) {
            strLJJLI = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11474f);
        } else {
            strLJJLI = ConversationExtKt.LJJLI(this.LIZ);
        }
        this.LJIILJJIL = strLJJLI;
        this.LJIILL = LJIIL();
        C1859810yO8 c1859810yO8 = new C1859810yO8();
        conversation.isMute();
        if (this.LJIILL != null) {
            unreadStateLIZ = new UnreadState(0, UnreadState.UnreadStyle.Number, 0, 0);
        } else {
            unreadStateLIZ = c1859810yO8.LIZ(this.LIZ);
        }
        LIZJ(unreadStateLIZ);
        this.LJIILLIIL = unreadStateLIZ;
        if (ABMessageTabUnreadOptExpr2.LIZ().LIZLLL()) {
            RedPointReporter redPointReporter = RedPointReporter.a;
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            redPointReporter.LJIIIZ(conversationId, unreadStateLIZ.LIZLLL(), false, -1000, null);
        }
    }
}
