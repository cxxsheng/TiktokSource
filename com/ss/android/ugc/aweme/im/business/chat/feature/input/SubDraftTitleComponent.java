package com.ss.android.ugc.aweme.im.business.chat.feature.input;

import X.C1710440uVD;
import X.C1710460uVF;
import X.C1710480uVH;
import X.C1716790ufS;
import X.C1716820ufV;
import X.C1716920uff;
import X.C1716940ufh;
import X.C1716960ufj;
import X.C1716990ufm;
import X.C1717030ufq;
import X.C1717080ufv;
import X.C1720520ulT;
import X.C1722330uoO;
import X.C1723450uqC;
import X.C568870MCs;
import X.C568890MCu;
import X.InterfaceC1716930ufg;
import X.InterfaceC1719380ujd;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.InputMenuManagerNew;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.RecommendQuestion;
import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SubDraftTitleComponent extends BaseImComponent implements InterfaceC1719380ujd {
    public static final /* synthetic */ int G = 0;
    public View A;
    public View B;
    public MutableLiveData<C568890MCu> C;
    public InputMenuManagerNew D;
    public Integer E;
    public SessionInfo F;
    public final View g;
    public final View h;
    public final View i;
    public final View j;
    public final ViewStub k;
    public final ViewStub l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewStub f10463m;
    public final ViewStub n;
    public final ViewStub o;
    public InterfaceC1716930ufg p;
    public C1716960ufj q;
    public C1717030ufq r;
    public C1716920uff s;

    /* renamed from: t, reason: collision with root package name */
    public C1710440uVD f10464t;
    public C1710480uVH u;
    public Drawable v;
    public Drawable w;
    public Drawable x;
    public Drawable y;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean LJJI() {
        InterfaceC1716930ufg interfaceC1716930ufg = this.p;
        if (interfaceC1716930ufg == null || !interfaceC1716930ufg.hasContent()) {
            return false;
        }
        return true;
    }

    public final void clear() {
        InterfaceC1716930ufg interfaceC1716930ufg = this.p;
        if (interfaceC1716930ufg != null) {
            interfaceC1716930ufg.panelClear();
        }
        LJIJI();
    }

    public final SessionInfo getSessionInfo() {
        SessionInfo sessionInfo = this.F;
        if (sessionInfo != null) {
            return sessionInfo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionInfo");
        return null;
    }

    public final void LJIJI() {
        int i;
        this.p = null;
        InputUI.Companion.getClass();
        int iLIZ = C1716940ufh.LIZ(false);
        if (C1720520ulT.LIZIZ) {
            i = R.drawable.im_selector_bg_edittext_input_greet_emoji_younger;
        } else {
            i = R.drawable.im_selector_bg_edittext_input_greet_emoji;
        }
        LJJIJIIJIL(iLIZ, i);
    }

    public final RecommendQuestion LJIJJLI() {
        InterfaceC1716930ufg interfaceC1716930ufg = this.p;
        if ((interfaceC1716930ufg instanceof C1710480uVH) && interfaceC1716930ufg != null && interfaceC1716930ufg.hasContent()) {
            return getSessionInfo().getRecommendQuestion();
        }
        return null;
    }

    public final boolean LJJIFFI() {
        C1716920uff c1716920uff;
        InterfaceC1716930ufg interfaceC1716930ufg = this.p;
        if (interfaceC1716930ufg instanceof C1716920uff) {
            c1716920uff = (C1716920uff) interfaceC1716930ufg;
        } else {
            c1716920uff = null;
        }
        if (c1716920uff == null || !c1716920uff.hasContent() || c1716920uff.b != 1) {
            return false;
        }
        return true;
    }

    public final void LJJIJIL() {
        int i;
        InputUI.Companion.getClass();
        int iLIZJ = C1716940ufh.LIZJ();
        if (C1720520ulT.LIZIZ) {
            i = R.drawable.im_selector_bg_input_has_sub_draft_title_younger;
        } else {
            i = R.drawable.im_selector_bg_input_has_sub_draft_title;
        }
        LJJIJIIJIL(iLIZJ, i);
    }

    public final void LJJIII() {
        if (this.q == null) {
            View viewInflate = this.k.inflate();
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            this.q = C1716990ufm.LIZIZ(viewInflate, getSessionInfo().isGroupChat(), new ALambdaS865S0100000_34(this, 270), new ALambdaS865S0100000_34(this, 271), null);
        }
        LJJIJIIJI(this.q);
    }

    public final void LJIJ() {
        boolean z;
        View containerView;
        View view;
        View view2;
        View containerView2;
        boolean z2 = C568870MCs.LIZ;
        if (!C568870MCs.LIZ) {
            return;
        }
        InterfaceC1716930ufg interfaceC1716930ufg = this.p;
        boolean z3 = true;
        if (interfaceC1716930ufg != null && (containerView2 = interfaceC1716930ufg.getContainerView()) != null && containerView2.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (view2 = this.B) != null && view2.getVisibility() == 0) {
            if (C1722330uoO.LIZ(Boolean.valueOf(getSessionInfo().getFromHalfScreen()), getSessionInfo().getConversationId())) {
                View view3 = this.B;
                if (view3 != null) {
                    view3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.g.getContext(), R.color.__res_0x7f060fd2));
                }
                View view4 = this.A;
                if (view4 != null) {
                    view4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.g.getContext(), R.color.__res_0x7f060fd2));
                }
            } else {
                View view5 = this.B;
                if (view5 != null) {
                    view5.setBackground(null);
                }
                View view6 = this.A;
                if (view6 != null) {
                    view6.setBackground(null);
                }
            }
        } else {
            View view7 = this.B;
            if (view7 != null) {
                view7.setBackground(null);
            }
            View view8 = this.A;
            if (view8 != null) {
                view8.setBackground(null);
            }
        }
        boolean zLIZ = C1722330uoO.LIZ(Boolean.valueOf(getSessionInfo().getFromHalfScreen()), getSessionInfo().getConversationId());
        InterfaceC1716930ufg interfaceC1716930ufg2 = this.p;
        if (interfaceC1716930ufg2 == null || (containerView = interfaceC1716930ufg2.getContainerView()) == null || containerView.getVisibility() != 0 || (view = this.B) == null || view.getVisibility() != 0) {
            z3 = false;
        }
        C568890MCu c568890MCu = new C568890MCu(z3, zLIZ);
        if (!Intrinsics.areEqual(this.C.getValue(), c568890MCu)) {
            this.C.setValue(c568890MCu);
        }
    }

    @Override // X.InterfaceC1719380ujd
    public final void LIZ(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.F = sessionInfo;
    }

    public final MsgRefInfoWrapper LJIJJ(int... extraType) {
        Intrinsics.checkNotNullParameter(extraType, "extraType");
        InterfaceC1716930ufg interfaceC1716930ufg = this.p;
        if (interfaceC1716930ufg instanceof C1716960ufj) {
            Intrinsics.checkNotNull(interfaceC1716930ufg, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgPanel4InputView");
            return ((C1716960ufj) interfaceC1716930ufg).LJ(Arrays.copyOf(extraType, extraType.length));
        }
        if (!(interfaceC1716930ufg instanceof C1717030ufq)) {
            return null;
        }
        Intrinsics.checkNotNull(interfaceC1716930ufg, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.refmsgpage.ExternalRefPanel");
        ExternalRefInfo externalRefInfo = ((C1717030ufq) interfaceC1716930ufg).j;
        if (externalRefInfo == null) {
            return null;
        }
        MsgRefInfoWrapper.Companion.getClass();
        return C1717080ufv.LIZLLL(externalRefInfo);
    }

    public final void LJJIIJ(int i) {
        if (this.s == null) {
            C1716920uff c1716920uff = new C1716920uff(this.l);
            c1716920uff.b = i;
            this.s = c1716920uff;
            c1716920uff.c = new ALambdaS865S0100000_34(this, 272);
        }
        C1716920uff c1716920uff2 = this.s;
        if (c1716920uff2 != null) {
            c1716920uff2.b = i;
        }
        LJJIJIIJI(c1716920uff2);
        C1716920uff c1716920uff3 = this.s;
        if (c1716920uff3 != null) {
            c1716920uff3.setVisibility(0);
        }
    }

    public final void LJJIJIIJI(InterfaceC1716930ufg interfaceC1716930ufg) {
        View dividerLine;
        InterfaceC1716930ufg interfaceC1716930ufg2 = this.p;
        if (interfaceC1716930ufg2 != null) {
            interfaceC1716930ufg2.panelClear();
        }
        this.p = interfaceC1716930ufg;
        boolean z = C568870MCs.LIZ;
        if (C568870MCs.LIZ && this.z && interfaceC1716930ufg != null && (dividerLine = interfaceC1716930ufg.getDividerLine()) != null) {
            dividerLine.setVisibility(8);
        }
    }

    public final void LJJ(HalfFastReplyInfo fastReplyRefInfo) {
        C1717030ufq c1717030ufq;
        Intrinsics.checkNotNullParameter(fastReplyRefInfo, "fastReplyRefInfo");
        ViewStub viewStub = this.o;
        if (viewStub != null && this.r == null) {
            View viewInflate = viewStub.inflate();
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            C1717030ufq c1717030ufqLIZ = C1716990ufm.LIZ(viewInflate, getSessionInfo(), new ALambdaS865S0100000_34(this, 267), new ALambdaS865S0100000_34(this, 268), null);
            this.r = c1717030ufqLIZ;
            LJJIJIIJI(c1717030ufqLIZ);
        }
        InterfaceC1716930ufg interfaceC1716930ufg = this.p;
        if ((interfaceC1716930ufg instanceof C1717030ufq) && (c1717030ufq = (C1717030ufq) interfaceC1716930ufg) != null) {
            c1717030ufq.bindView(fastReplyRefInfo);
            c1717030ufq.onActivateStatusChange(true);
            LJJIJIL();
        }
    }

    public final void LJJIIJZLJL(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.n != null) {
            if (this.f10464t == null) {
                SessionInfo sessionInfo = getSessionInfo();
                View viewInflate = this.n.inflate();
                Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                this.f10464t = C1710460uVF.LIZ(viewInflate, sessionInfo, new ALambdaS865S0100000_34(this, 265), new ALambdaS865S0100000_34(this, 266), null);
            }
            LJJIJIIJI(this.f10464t);
        }
        InterfaceC1716930ufg interfaceC1716930ufg = this.p;
        if (interfaceC1716930ufg != null) {
            interfaceC1716930ufg.bindView(message);
        }
        InterfaceC1716930ufg interfaceC1716930ufg2 = this.p;
        if (interfaceC1716930ufg2 != null) {
            interfaceC1716930ufg2.onActivateStatusChange(true);
        }
        LJJIJIL();
    }

    public final void LJJII(Function1<? super String, Unit> callback) {
        ViewStub viewStub;
        int i;
        String question;
        InputMenuManagerNew inputMenuManagerNew;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getSessionInfo().getRecommendQuestion() != null) {
            if ((!C1716820ufV.LIZ || (inputMenuManagerNew = this.D) == null || (linearLayout = inputMenuManagerNew.LIZLLL) == null || linearLayout.getVisibility() != 0) && (viewStub = this.f10463m) != null) {
                if (this.u == null) {
                    C1710480uVH c1710480uVH = new C1710480uVH(viewStub);
                    this.u = c1710480uVH;
                    c1710480uVH.d = new ALambdaS865S0100000_34(this, 269);
                }
                LJJIJIIJI(this.u);
                LJJIJIL();
                C1710480uVH c1710480uVH2 = this.u;
                if (c1710480uVH2 != null) {
                    c1710480uVH2.setVisibility(0);
                }
                InterfaceC1716930ufg interfaceC1716930ufg = this.p;
                if (interfaceC1716930ufg != null) {
                    RecommendQuestion recommendQuestion = getSessionInfo().getRecommendQuestion();
                    Intrinsics.checkNotNull(recommendQuestion);
                    interfaceC1716930ufg.bindView(recommendQuestion);
                }
                InterfaceC1716930ufg interfaceC1716930ufg2 = this.p;
                if (interfaceC1716930ufg2 != null) {
                    interfaceC1716930ufg2.onActivateStatusChange(false);
                }
                InputUI.Companion.getClass();
                int iLIZJ = C1716940ufh.LIZJ();
                if (C1720520ulT.LIZIZ) {
                    i = R.drawable.im_selector_bg_input_has_sub_draft_title_younger;
                } else {
                    i = R.drawable.im_selector_bg_input_has_sub_draft_title;
                }
                LJJIJIIJIL(iLIZJ, i);
                RecommendQuestion recommendQuestion2 = getSessionInfo().getRecommendQuestion();
                if (recommendQuestion2 != null) {
                    question = recommendQuestion2.getQuestion();
                } else {
                    question = null;
                }
                callback.invoke(question);
            }
        }
    }

    public final void LJJIIZ(Message message, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(message, "message");
        LJJIII();
        InterfaceC1716930ufg interfaceC1716930ufg = this.p;
        if (interfaceC1716930ufg != null) {
            interfaceC1716930ufg.bindView(message);
        }
        InterfaceC1716930ufg interfaceC1716930ufg2 = this.p;
        if (interfaceC1716930ufg2 != null) {
            interfaceC1716930ufg2.onActivateStatusChange(true);
        }
        LJJIJIL();
        LJJIJ(message.getMsgId(), map);
    }

    public final void LJJIJL(int i, String title) {
        int i2;
        Intrinsics.checkNotNullParameter(title, "title");
        LJJIIJ(i);
        InterfaceC1716930ufg interfaceC1716930ufg = this.p;
        if (interfaceC1716930ufg != null) {
            interfaceC1716930ufg.bindView(title);
        }
        InterfaceC1716930ufg interfaceC1716930ufg2 = this.p;
        if (interfaceC1716930ufg2 != null) {
            interfaceC1716930ufg2.onActivateStatusChange(true);
        }
        InputUI.Companion.getClass();
        int iLIZJ = C1716940ufh.LIZJ();
        if (C1720520ulT.LIZIZ) {
            i2 = R.drawable.im_selector_bg_input_has_sub_draft_title_younger;
        } else {
            i2 = R.drawable.im_selector_bg_input_has_sub_draft_title;
        }
        LJJIJIIJIL(iLIZJ, i2);
        LJJIIZI(i, title);
    }

    public final void LJJIIZI(int i, String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null) {
            return;
        }
        Map<String, String> localExt = conversationLJII.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        localExt.put("a:leave_msg_type", String.valueOf(i));
        if (i != -1) {
            if (i != 1) {
                if (i == 2) {
                    localExt.put("a:new_member_report_msg_title", str);
                }
            } else {
                localExt.put("a:urge_leave_msg_title", str);
            }
        } else {
            localExt.put("a:new_member_report_msg_title", "");
            localExt.put("a:urge_leave_msg_title", "");
        }
        ConversationExtKt.LLLI(conversationLJII, localExt);
    }

    public final void LJJIJ(long j, Map<String, String> map) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
        if (conversationLJII == null || j == ConversationExtKt.LJJLIIIJJI(conversationLJII)) {
            return;
        }
        Map<String, String> localExt = conversationLJII.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append("");
        localExt.put("a:s_ref_msg_id", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(System.currentTimeMillis());
        sb2.append("");
        localExt.put("a:s_ref_msg_update_timestamp", StringBuilderCache.release(sb2));
        if (map != null) {
            localExt.put("a:text_msg_extras", GsonUtil.LJIIJJI(new C1716790ufS(String.valueOf(j), map)));
        }
        ConversationExtKt.LLLI(conversationLJII, localExt);
    }

    public final void LJJIJIIJIL(int i, int i2) {
        Drawable background;
        Drawable background2;
        View containerView;
        View view;
        if (C1722330uoO.LIZ(Boolean.valueOf(getSessionInfo().getFromHalfScreen()), getSessionInfo().getConversationId())) {
            this.g.setBackgroundResource(i);
            View view2 = this.h;
            if (view2 != null) {
                view2.setBackgroundResource(i);
            }
            View view3 = this.i;
            if (view3 != null) {
                view3.setBackgroundResource(i);
            }
            View view4 = this.j;
            if (view4 != null) {
                view4.setBackgroundResource(i);
            }
            if (ABIMExperienceOptPart1.LJFF()) {
                View view5 = this.g;
                GradientDrawable gradientDrawable = new GradientDrawable();
                C1716940ufh c1716940ufh = InputUI.Companion;
                Context context = this.g.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                InterfaceC1716930ufg interfaceC1716930ufg = this.p;
                boolean z = true;
                if (interfaceC1716930ufg == null || (containerView = interfaceC1716930ufg.getContainerView()) == null || containerView.getVisibility() != 0 || (view = this.B) == null || view.getVisibility() != 0) {
                    z = false;
                }
                c1716940ufh.getClass();
                gradientDrawable.setColor(C1716940ufh.LIZIZ(context, z));
                gradientDrawable.setCornerRadius(ABIMExperienceOptPart1.LJIIL());
                view5.setBackground(gradientDrawable);
            }
        } else {
            if (!ABIMExperienceOptPart1.LJFF() && !ABIMExperienceOptPart1.LJIILJJIL()) {
                this.g.setBackgroundResource(i2);
            } else {
                Context context2 = this.g.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                this.v = ABIMExperienceOptPart1.LJI(context2);
            }
            this.v = this.g.getBackground();
            View view6 = this.h;
            Drawable background3 = null;
            if (view6 != null) {
                background = view6.getBackground();
            } else {
                background = null;
            }
            this.w = background;
            View view7 = this.i;
            if (view7 != null) {
                background2 = view7.getBackground();
            } else {
                background2 = null;
            }
            this.x = background2;
            View view8 = this.j;
            if (view8 != null) {
                background3 = view8.getBackground();
            }
            this.y = background3;
        }
        LJIJ();
    }

    public SubDraftTitleComponent(View mInputBgLayout, View view, View view2, View view3, ViewStub viewStubRefMsg, ViewStub viewStubUrgeLeave, ViewStub viewStub, ViewStub viewStub2, ViewStub viewStub3) {
        Intrinsics.checkNotNullParameter(mInputBgLayout, "mInputBgLayout");
        Intrinsics.checkNotNullParameter(viewStubRefMsg, "viewStubRefMsg");
        Intrinsics.checkNotNullParameter(viewStubUrgeLeave, "viewStubUrgeLeave");
        this.g = mInputBgLayout;
        this.h = view;
        this.i = view2;
        this.j = view3;
        this.k = viewStubRefMsg;
        this.l = viewStubUrgeLeave;
        this.f10463m = viewStub;
        this.n = viewStub2;
        this.o = viewStub3;
        this.C = new MutableLiveData<>();
    }
}
