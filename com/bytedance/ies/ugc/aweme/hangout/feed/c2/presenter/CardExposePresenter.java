package com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter;

import X.C0ME3;
import X.C14MT;
import X.C14N3;
import X.C1B4T;
import X.C1B63;
import X.C1BCQ;
import X.C20292414Ln;
import X.C506480Jmt;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.bridge.HangoutPageBridge;
import com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter.CardExposePresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellShowPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CommonLynxAppearPresenter;
import com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.RecentShowItemsPresenter;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseViewHolder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.HangoutCard;
import com.ss.ugc.aweme.HangoutCardStruct;
import com.ss.ugc.aweme.ImageRelatedCardStruct;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class CardExposePresenter extends C14MT {
    public final C0ME3 g;
    public final Lazy h;
    public final SparseArray<C14N3> i;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJJL() {
        C20292414Ln c20292414Ln;
        C1B63 c1b63 = (C1B63) this.h.getValue();
        if (c1b63 != null) {
            c1b63.LJII(new C1BCQ() { // from class: X.14N1
                @Override // X.C1BCQ
                public final void LIZ(RecyclerView.ViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    C14N3 c14n3LLJZ = this.LIZ.LLJZ(vh);
                    if (c14n3LLJZ != null) {
                        c14n3LLJZ.detach();
                    }
                }

                @Override // X.C1BCQ
                public final void LIZJ(RecyclerView.ViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    C14N3 c14n3LLJZ = this.LIZ.LLJZ(vh);
                    if (c14n3LLJZ != null) {
                        c14n3LLJZ.LIZIZ();
                    }
                }

                @Override // X.C1BCQ
                public final void onViewRecycled(RecyclerView.ViewHolder vh) {
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    C14N3 c14n3LLJZ = this.LIZ.LLJZ(vh);
                    if (c14n3LLJZ != null) {
                        c14n3LLJZ.unbind();
                    }
                }

                @Override // X.C1BCQ
                public final void LIZIZ(C2ItemViewHolder vh) {
                    C2FeedBaseViewHolder c2FeedBaseViewHolder;
                    C14N2 c14n2;
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    View itemView = vh.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    C1AIX c1aix = new C1AIX(this.LIZ.c);
                    C2Card c2Card = null;
                    if (vh instanceof C2FeedBaseViewHolder) {
                        c2FeedBaseViewHolder = (C2FeedBaseViewHolder) vh;
                    } else {
                        c2FeedBaseViewHolder = null;
                    }
                    CardExposePresenter cardExposePresenter = this.LIZ;
                    if (c2FeedBaseViewHolder != null) {
                        c2Card = c2FeedBaseViewHolder.h;
                    }
                    if (c2Card instanceof C2204261B8r) {
                        c14n2 = new C14N2();
                        c14n2.LIZ(new AbstractC20291814Lh(itemView, c1aix) { // from class: X.14MA
                            public final HunterContainerView p;

                            @Override // com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellShowPresenter
                            public final void LJII() throws JSONException {
                                C14M9 c14m9Zk1;
                                JSONObject jSONObject = new JSONObject();
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("dot_text", (Object) null);
                                jSONObject2.put("dot_type", (Object) null);
                                jSONObject.put("tracker", jSONObject2);
                                this.p.LJIIZILJ("hangoutLynxCardDidShow", jSONObject);
                                if (HangoutUtilsKt.LJIIIIZZ(this.i) && (c14m9Zk1 = ((HangoutPageBridge) this.f7689m.getValue()).Zk1()) != null && !c14m9Zk1.LIZLLL) {
                                    c14m9Zk1.LJFF = false;
                                    c14m9Zk1.LJ = 0;
                                    c14m9Zk1.LIZJ.clear();
                                    c14m9Zk1.LIZIZ.erase("hangout_consume_cnt_key");
                                    c14m9Zk1.LIZIZ.erase("hangout_consume_date_key");
                                    InterfaceC983050ba0 interfaceC983050ba0 = c14m9Zk1.LIZ;
                                    if (interfaceC983050ba0 != null) {
                                        interfaceC983050ba0.LJI(new C1009540cGj("homepage_hangout", 0, "homepage_hangout", null, null, 24));
                                    }
                                    c14m9Zk1.LIZLLL = true;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new CellShowPresenter(itemView, c1aix) { // from class: X.14Lh
                                    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.vh.presenter.CellShowPresenter
                                    public final String LJI() {
                                        HangoutCardStruct hangoutCardStruct;
                                        HangoutCard card;
                                        ImageRelatedCardStruct imageRelatedCardStruct;
                                        if (HangoutUtilsKt.LJI(this.i)) {
                                            Aweme aweme = this.i;
                                            if (aweme != null && (imageRelatedCardStruct = aweme.imageRelatedCard) != null) {
                                                return String.valueOf(imageRelatedCardStruct.hashCode());
                                            }
                                            return null;
                                        }
                                        Aweme aweme2 = this.i;
                                        if (aweme2 != null && (hangoutCardStruct = aweme2.hangoutCardStruct) != null && (card = hangoutCardStruct.getCard()) != null) {
                                            return card.getKey();
                                        }
                                        return null;
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(itemView, c1aix);
                                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                                        Intrinsics.checkNotNullParameter(c1aix, "vhContext");
                                    }
                                };
                                Intrinsics.checkNotNullParameter(itemView, "itemView");
                                Intrinsics.checkNotNullParameter(c1aix, "vhContext");
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.c3d);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                                this.p = (HunterContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            }
                        });
                        c14n2.LIZ(new CommonLynxAppearPresenter(itemView, c1aix));
                    } else if (c2Card instanceof C2204251B8q) {
                        c14n2 = new C14N2();
                    } else {
                        c14n2 = new C14N2();
                        c14n2.LIZ(new C14MP(itemView, c1aix));
                        c14n2.LIZ(new RecentShowItemsPresenter(itemView, c1aix));
                    }
                    cardExposePresenter.i.put(vh.hashCode(), c14n2);
                }

                @Override // X.C1BCQ
                public final void LIZLLL(RecyclerView.ViewHolder vh, C2Model c2Model, int i) {
                    C1B9D c1b9d;
                    Intrinsics.checkNotNullParameter(vh, "vh");
                    C14N3 c14n3LLJZ = this.LIZ.LLJZ(vh);
                    if (c14n3LLJZ != null) {
                        Aweme aweme = null;
                        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null) {
                            aweme = c1b9d.b;
                        }
                        c14n3LLJZ.bind(aweme, i);
                    }
                }
            });
        }
        C1B4T c1b4tVl0 = this.g.vl0();
        if ((c1b4tVl0 instanceof C20292414Ln) && (c20292414Ln = (C20292414Ln) c1b4tVl0) != null) {
            c20292414Ln.N.observe(getFragment(), new C506480Jmt(new ALambdaS513S0200000_40((RecyclerView) LLJL(R.id.cyz), this, 3)));
        }
    }

    public final C14N3 LLJZ(RecyclerView.ViewHolder viewHolder) {
        return this.i.get(viewHolder.hashCode());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardExposePresenter(PageContext pageContext, C0ME3 c2Context) {
        super(pageContext);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.g = c2Context;
        this.h = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 29));
        this.i = new SparseArray<>();
    }
}
