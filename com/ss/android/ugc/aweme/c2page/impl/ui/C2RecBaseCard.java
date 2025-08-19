package com.ss.android.ugc.aweme.c2page.impl.ui;

import X.C150000b1;
import X.C1664810tJc;
import X.C1B9D;
import X.C1B9W;
import X.C1BBS;
import X.C1BC4;
import X.C1BCK;
import X.C1BCM;
import X.C1BCY;
import X.C2204461B9l;
import X.C2204931BBg;
import X.C2204941BBh;
import X.C2205101BBx;
import X.C2205321BCt;
import X.C412420FzZ;
import X.C551110Lcg;
import X.InterfaceC1700700uFV;
import X.InterfaceC2205021BBp;
import X.InterfaceC2205051BBs;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2feed.exp.C2CardAnimCoveredOpt;
import com.ss.android.ugc.aweme.c2feed.exp.C2FeedSearchExp;
import com.ss.android.ugc.aweme.c2feed.helper.C2GlobalVariable;
import com.ss.android.ugc.aweme.c2feed.helper.DataUtils;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import com.ss.android.ugc.aweme.c2page.impl.dislike.LPPresenter;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2FirstFrameSupportExp;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2LightenResizeSetting;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.mob.ClientShowV2Type;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder;
import com.ss.android.ugc.aweme.c2page.impl.ui.questionnaire.C2RecQuestionnaire;
import com.ss.android.ugc.aweme.c2page.impl.viewmodel.CardShowMobVM;
import com.ss.android.ugc.aweme.c2recommend.landing.optimize.C2LandingOptimizeExp;
import com.ss.android.ugc.aweme.c2recommend.landing.optimize.C2LandingOptimizeStrategy;
import com.ss.android.ugc.aweme.c2recommend.landing.optimize.EffectiveConditionAction;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.FixSizeLinkedList;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.model.AfterFeedExtra;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.FallCardStruct;
import com.ss.ugc.aweme.QuestionnaireStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes42.dex */
public class C2RecBaseCard extends C1B9W implements InterfaceC1700700uFV {
    public final InterfaceC2205021BBp h;
    public final C2204931BBg i;
    public int j;
    public final Fragment k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8818m;
    public final Lazy n;
    public final Lazy o;
    public final Set<C1BC4> p;
    public C2RecQuestionnaire q;

    @Override // X.C1B9W
    public final void LJIILIIL() {
    }

    @Override // X.C1B9W
    public String LJIIZILJ() {
        throw null;
    }

    @Override // X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d1118;
    }

    @Override // X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onCardAdded() {
    }

    @Override // X.C1B9W
    public final int LJIIJJI() {
        return this.j;
    }

    @Override // X.C1B9W
    public final boolean LJIIL() {
        return C2LightenResizeSetting.LIZ();
    }

    @Override // X.C1B9W
    public final boolean LJIILJJIL() {
        return C2LightenResizeSetting.LIZ();
    }

    public final boolean LJJ() {
        return !this.i.LJIILL;
    }

    @Override // X.C1B9W
    public final String LJFF() {
        Lazy lazy = DataUtils.LIZ;
        return DataUtils.LIZIZ(this.h.getEventType());
    }

    @Override // X.C1B9W
    public final String LJII() {
        Lazy lazy = DataUtils.LIZ;
        return DataUtils.LIZJ(this.h.getEventType());
    }

    public final void LJJIFFI() {
        C2FeedConfig c2FeedConfig;
        int iLJ;
        C2FeedConfig c2FeedConfig2;
        if (this.i.LJJ) {
            Lazy lazy = DCPadHelper.LIZ;
            Context context = this.d;
            C2Feed c2Feed = getC2Feed();
            if (c2Feed != null && (c2FeedConfig2 = c2Feed.b) != null) {
                iLJ = ExtKt.LJ(c2FeedConfig2.LJJIJIIJI);
            } else {
                iLJ = 0;
            }
            this.j = DCPadHelper.LIZIZ(iLJ, context);
            return;
        }
        C2Feed c2Feed2 = getC2Feed();
        if (c2Feed2 == null || (c2FeedConfig = c2Feed2.b) == null) {
            return;
        }
        c2FeedConfig.getExtraConfig();
    }

    @Override // X.C1B9W
    public final void LJIJI(int i) {
        this.j = i;
    }

    public final void LJIJJ(C1BC4 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.p.add(handler);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public void onCreateCard(View itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCreateCard(itemView);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cv_);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.d), R.layout.__res_0x7f0d110b, viewGroup, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    @Override // X.C1B9W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LJ(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            r6 = this;
            boolean r0 = r6.LJJ()
            if (r0 == 0) goto L8b
            r2 = 1068149419(0x3faaaaab, float:1.3333334)
            if (r7 == 0) goto L71
            com.ss.android.ugc.aweme.feed.model.Video r3 = r7.getVideo()
            if (r3 == 0) goto L71
            int r4 = r3.getWidth()
            int r1 = r3.getHeight()
            X.1BBg r0 = r6.i
            boolean r0 = r0.LJIILJJIL
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r3.getCover()
            if (r3 == 0) goto L53
            java.lang.Integer r0 = r3.getWidth()
            int r0 = r0.intValue()
            if (r0 <= 0) goto L53
            java.lang.Integer r0 = r3.getHeight()
            int r0 = r0.intValue()
            if (r0 <= 0) goto L53
            java.lang.Integer r1 = r3.getWidth()
            java.lang.String r0 = "getWidth(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r4 = r1.intValue()
            java.lang.Integer r1 = r3.getHeight()
            java.lang.String r0 = "getHeight(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r1 = r1.intValue()
        L53:
            if (r4 <= 0) goto L71
            if (r1 <= 0) goto L71
            float r1 = (float) r1
            float r0 = (float) r4
            float r1 = r1 / r0
        L5a:
            X.1BBg r5 = r6.i
            X.1BA0 r4 = r5.LJIILIIL
            com.ss.android.ugc.aweme.c2page.common.config.C2CoverStrategy r3 = r4.LIZ
            com.ss.android.ugc.aweme.c2page.common.config.C2CoverStrategy r0 = com.ss.android.ugc.aweme.c2page.common.config.C2CoverStrategy.ADAPTION
            if (r3 != r0) goto L76
            float r2 = r4.LIZJ
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 < 0) goto L70
            float r2 = r4.LIZIZ
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L75
        L70:
            return r2
        L71:
            r1 = 1068149419(0x3faaaaab, float:1.3333334)
            goto L5a
        L75:
            return r1
        L76:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L7f
            r2 = 1061158912(0x3f400000, float:0.75)
        L7e:
            return r2
        L7f:
            if (r0 != 0) goto L84
            r2 = 1065353216(0x3f800000, float:1.0)
            return r2
        L84:
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L7e
            float r2 = r5.LJIILLIIL
            return r2
        L8b:
            com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper r0 = com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper.LIZ
            r0.getClass()
            float r0 = com.ss.android.ugc.aweme.c2recommend.helper.C2ViewHelper.LIZ()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard.LJ(com.ss.android.ugc.aweme.feed.model.Aweme):float");
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final Map<String, String> onCardPerfMobExtraProvide(C2Model c2Model) {
        C1B9D c1b9d;
        Aweme aweme;
        Long creativeId;
        String string;
        String idStr;
        String ownerUserIdString;
        Room room;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!(c2Model instanceof C1B9D) || (c1b9d = (C1B9D) c2Model) == null || (aweme = c1b9d.b) == null) {
            return null;
        }
        linkedHashMap.put("enter_from", "homepage_square");
        String authorUid = aweme.getAuthorUid();
        String str = "";
        if (authorUid == null) {
            authorUid = "";
        }
        linkedHashMap.put("author_id", authorUid);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        linkedHashMap.put("aweme_id", aid);
        String string2 = Integer.valueOf(aweme.getAwemeType()).toString();
        if (string2 == null) {
            string2 = "";
        }
        linkedHashMap.put("aweme_type", string2);
        if (aweme.getAwemeType() == 101) {
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom == null || (idStr = liveRoom.getIdStr()) == null) {
                idStr = "";
            }
            linkedHashMap.put("room_id", idStr);
            IRoom liveRoom2 = aweme.getLiveRoom();
            if (liveRoom2 == null || (room = AwemeUtilsKt.toRoom(liveRoom2)) == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            linkedHashMap.put("author_id", ownerUserIdString);
        }
        if (aweme.isAd()) {
            linkedHashMap.put("is_ad", ProfileManager.VERSION);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null && (string = creativeId.toString()) != null) {
                str = string;
            }
            linkedHashMap.put("cid", str);
        }
        return linkedHashMap;
    }

    @Override // X.C1B9W
    public final ImageDisplayListener LJIIIIZZ(C2ItemViewHolder c2ItemViewHolder, boolean z) {
        return new C2204941BBh(this, c2ItemViewHolder, z);
    }

    @Override // X.InterfaceC1700700uFV
    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        C2RecommendHolder c2RecommendHolderLJIL = LJIL(itemView, card);
        c2RecommendHolderLJIL.e = this;
        c2RecommendHolderLJIL.f = this;
        return c2RecommendHolderLJIL;
    }

    public C2RecommendHolder LJIL(View itemView, AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        return new C2RecommendHolder(itemView, card, this.i, this.h);
    }

    @Override // X.C1B9W
    public final void LIZLLL(Aweme aweme, LightenImageRequestBuilder builder) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Function2<Aweme, LightenImageRequestBuilder, Unit> function2 = this.i.LJIJI;
        if (function2 != null) {
            function2.invoke(aweme, builder);
        }
        if (this.i.LJIL != null) {
            builder.bitmapConfig(Bitmap.Config.ARGB_8888);
            Integer num = this.i.LJIL;
            Intrinsics.checkNotNull(num);
            builder.LJJIII = new C1664810tJc(num.intValue());
        }
    }

    @Override // X.C1B9W
    public final void LJIJ(Aweme aweme, DuxImageView duxImageView) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (duxImageView != null) {
            if (aweme.isLike()) {
                duxImageView.setImageResource(R.drawable.__res_0x7f081eab);
                DrawableCompat.setTint(duxImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxImageView.getResources(), R.color.__res_0x7f060156));
            } else {
                duxImageView.setImageResource(R.drawable.__res_0x7f081eac);
                DrawableCompat.setTint(duxImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(duxImageView.getResources(), R.color.__res_0x7f060631));
            }
        }
    }

    public void LJJI(Aweme aweme, C2RecommendHolder c2RecommendHolder) {
        AppCompatTextView appCompatTextView;
        User author;
        String desc = null;
        if (c2RecommendHolder != null && (appCompatTextView = (AppCompatTextView) c2RecommendHolder.getView(R.id.cxk)) != null) {
            if (aweme != null && (desc = aweme.previewTitle) == null) {
                desc = aweme.getDesc();
            }
            int i = 0;
            if (desc == null || desc.length() == 0) {
                String strRelease = "";
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    String strLIZIZ = UserNameUtils.LIZIZ(author, "");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZIZ);
                    sb.append("发布的作品");
                    strRelease = StringBuilderCache.release(sb);
                }
                appCompatTextView.setText(strRelease);
            }
            CharSequence text = appCompatTextView.getText();
            if (text == null || text.length() == 0) {
                i = 8;
            }
            appCompatTextView.setVisibility(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardGone(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        FragmentActivity fragmentActivity;
        C2Model mCurrentData;
        Aweme aweme;
        String aid;
        View view;
        C2RecQuestionnaire c2RecQuestionnaire;
        C1B9D c1b9d;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardGone(contextState, c2ItemViewHolder);
        if (!getNeedShowQuestionnaire()) {
            return;
        }
        CardContextState.TriggerReason triggerReason = contextState.LIZIZ;
        if (triggerReason == CardContextState.TriggerReason.SCROLL || triggerReason == CardContextState.TriggerReason.DETACH) {
            Context context = this.d;
            QuestionnaireStruct questionnaireStruct = null;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                C2AcViewModel c2AcViewModelLIZ = C551110Lcg.LIZ(fragmentActivity);
                if (c2ItemViewHolder != null) {
                    mCurrentData = c2ItemViewHolder.getMCurrentData();
                } else {
                    mCurrentData = null;
                }
                if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null) {
                    aweme = c1b9d.b;
                } else {
                    aweme = null;
                }
                String value = c2AcViewModelLIZ.d.getValue();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (StringExtKt.LIZIZ(value, aid) && c2ItemViewHolder != null && (view = c2ItemViewHolder.getView(R.id.kwc)) != null && ViewExtensionsKt.isVisibile(view) && (c2RecQuestionnaire = this.q) != null) {
                    if (aweme != null) {
                        questionnaireStruct = aweme.questionnaire;
                    }
                    c2RecQuestionnaire.LIZJ("survey_quit", questionnaireStruct, aweme, "slide");
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2RecBaseCard(InterfaceC2205021BBp c2Context, C2204931BBg c2CardConfiguration) {
        int iFloor;
        int i;
        C2FeedConfig c2FeedConfig;
        super(c2Context.getContext(), true);
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(c2CardConfiguration, "c2CardConfiguration");
        this.h = c2Context;
        this.i = c2CardConfiguration;
        if (C150000b1.LIZ == 1) {
            float screenWidth = UIUtils.getScreenWidth(this.d) / 2.0f;
            C2Feed c2FeedLIZIZ = c2Context.LIZIZ();
            if (c2FeedLIZIZ != null && (c2FeedConfig = c2FeedLIZIZ.b) != null) {
                i = c2FeedConfig.LJJIJIIJI;
            } else {
                i = 0;
            }
            iFloor = (int) Math.floor(screenWidth - ExtKt.LIZLLL((i / 2.0f) * 3));
        } else {
            iFloor = this.f;
        }
        this.j = iFloor;
        this.k = c2Context.getFragment();
        this.l = c2Context.getEventType();
        this.f8818m = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 252));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 251));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 253));
        this.p = new LinkedHashSet();
        LJIJJ(new C1BC4() { // from class: X.1BCl
            @Override // X.C1BC4
            public final boolean LIZ(C2RecBaseCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                if (!Intrinsics.areEqual(card.l, "homepage_square") && !Intrinsics.areEqual(card.l, "homepage_hangout")) {
                    return false;
                }
                return true;
            }

            @Override // X.C1BC4
            public final void LIZJ(C2RecBaseCard card, C2ItemViewHolder c2ItemViewHolder) {
                C1B9D c1b9d;
                Aweme aweme;
                String aid;
                C1B9D c1b9d2;
                Aweme aweme2;
                String desc;
                C1B9D c1b9d3;
                Aweme aweme3;
                Intrinsics.checkNotNullParameter(card, "card");
                if ((card instanceof C1BCB) || (card instanceof C1BCC)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enter ");
                    C2Model mCurrentData = c2ItemViewHolder.getMCurrentData();
                    String aid2 = null;
                    if ((mCurrentData instanceof C1B9D) && (c1b9d3 = (C1B9D) mCurrentData) != null && (aweme3 = c1b9d3.b) != null) {
                        aid2 = aweme3.getAid();
                    }
                    String str = "";
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    sb.append(aid2);
                    sb.append(' ');
                    C2Model mCurrentData2 = c2ItemViewHolder.getMCurrentData();
                    if ((mCurrentData2 instanceof C1B9D) && (c1b9d2 = (C1B9D) mCurrentData2) != null && (aweme2 = c1b9d2.b) != null && (desc = aweme2.getDesc()) != null) {
                        str = desc;
                    }
                    sb.append(str);
                    StringBuilderCache.release(sb);
                    C2Model mCurrentData3 = c2ItemViewHolder.getMCurrentData();
                    if ((mCurrentData3 instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData3) != null && (aweme = c1b9d.b) != null && (aid = aweme.getAid()) != null && StringExtKt.isNotNullOrEmpty(aid)) {
                        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                        String str2 = card.l;
                        c2VariableStore.getClass();
                        C2VariableStore.LJI(str2, aid);
                    }
                }
            }

            @Override // X.C1BC4
            public final void LIZIZ(C2RecBaseCard card, C2Model c2Model, C2ItemViewHolder holder) {
                C1B9D c1b9d;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(card, "card");
                Intrinsics.checkNotNullParameter(holder, "holder");
                if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null) {
                    Lazy lazy = C2GlobalVariable.LIZ;
                    String aid = aweme.getAid();
                    if (aid != null) {
                        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                        String eventType = card.l;
                        c2VariableStore.getClass();
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        FixSizeLinkedList<String> fixSizeLinkedList = C2VariableStore.LJIIIZ(eventType).LJIIIIZZ;
                        if (!fixSizeLinkedList.contains(aid)) {
                            fixSizeLinkedList.add(aid);
                        }
                        String eventType2 = card.l;
                        Intrinsics.checkNotNullParameter(eventType2, "eventType");
                        C2VariableStore.LJIIIZ(eventType2).LJIIIZ = true;
                    }
                    String aid2 = aweme.getAid();
                    if (aid2 != null) {
                        C2VariableStore c2VariableStore2 = C2VariableStore.INSTANCE;
                        String str = card.l;
                        c2VariableStore2.getClass();
                        C2VariableStore.LJIIIIZZ(str, aid2);
                        if (C2FeedSearchExp.LIZ() && ((card instanceof C1BCB) || (card instanceof C1BCC))) {
                            C2GlobalVariable.LJI = new AfterFeedExtra.SugSource(aid2, Long.valueOf(System.currentTimeMillis()));
                        }
                        SearchEntranceService.INSTANCE.getSearchC2VariableCollector().LJ(card.l, aid2, true);
                    }
                }
            }
        });
        LJIJJ(new C1BC4() { // from class: X.1BBk
            @Override // X.C1BC4
            public final boolean LIZ(C2RecBaseCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                if (!Intrinsics.areEqual(card.l, "homepage_square") && !Intrinsics.areEqual(card.l, "homepage_hangout")) {
                    return false;
                }
                return true;
            }

            @Override // X.C1BC4
            public final void LIZJ(C2RecBaseCard card, C2ItemViewHolder c2ItemViewHolder) {
                Intrinsics.checkNotNullParameter(card, "card");
            }

            @Override // X.C1BC4
            public final void LIZIZ(C2RecBaseCard card, C2Model c2Model, C2ItemViewHolder holder) {
                C1B9D c1b9d;
                Aweme aweme;
                String aid;
                Intrinsics.checkNotNullParameter(card, "card");
                Intrinsics.checkNotNullParameter(holder, "holder");
                if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null && (aid = aweme.getAid()) != null) {
                    C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
                    String eventType = card.h.getEventType();
                    String strLJFF = C1671410tUG.LJFF(aweme);
                    c2VariableStore.getClass();
                    C2VariableStore.LJ(eventType, aid, strLJFF);
                }
            }
        });
        LJIJJ(new C1BC4() { // from class: X.1BBo
            @Override // X.C1BC4
            public final boolean LIZ(C2RecBaseCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                return Intrinsics.areEqual(card.l, "homepage_square");
            }

            @Override // X.C1BC4
            public final void LIZJ(C2RecBaseCard card, C2ItemViewHolder c2ItemViewHolder) {
                Intrinsics.checkNotNullParameter(card, "card");
            }

            @Override // X.C1BC4
            public final void LIZIZ(C2RecBaseCard card, C2Model c2Model, C2ItemViewHolder holder) {
                Intrinsics.checkNotNullParameter(card, "card");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Keva keva = C20205113uw.LIZ;
                C20205113uw.LIZ.storeBoolean("c2_card_click_guide_clicked", true);
            }
        });
        LJIJJ(new C1BC4() { // from class: X.1BBr
            @Override // X.C1BC4
            public final boolean LIZ(C2RecBaseCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                return true;
            }

            @Override // X.C1BC4
            public final void LIZJ(C2RecBaseCard card, C2ItemViewHolder c2ItemViewHolder) {
                Intrinsics.checkNotNullParameter(card, "card");
            }

            @Override // X.C1BC4
            public final void LIZIZ(C2RecBaseCard card, C2Model c2Model, C2ItemViewHolder holder) {
                Activity activity;
                Intrinsics.checkNotNullParameter(card, "card");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Context context = holder.itemView.getContext();
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    C1BJX.LIZIZ(activity, card.l);
                }
            }
        });
        if (C2CardAnimCoveredOpt.LIZ()) {
            LJIJJ(new C1BC4() { // from class: X.1BBi
                public final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"0", ProfileManager.VERSION});

                @Override // X.C1BC4
                public final boolean LIZ(C2RecBaseCard card) {
                    Intrinsics.checkNotNullParameter(card, "card");
                    if (Intrinsics.areEqual(card.l, "homepage_square") && C2CardAnimCoveredOpt.LIZ() && this.LIZ.contains(card.LJIIZILJ())) {
                        return true;
                    }
                    return false;
                }

                @Override // X.C1BC4
                public final void LIZJ(C2RecBaseCard card, C2ItemViewHolder c2ItemViewHolder) {
                    Intrinsics.checkNotNullParameter(card, "card");
                }

                @Override // X.C1BC4
                public final void LIZIZ(C2RecBaseCard card, C2Model c2Model, C2ItemViewHolder holder) {
                    C2RecommendHolder c2RecommendHolder;
                    Intrinsics.checkNotNullParameter(card, "card");
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if ((holder instanceof C2RecommendHolder) && (c2RecommendHolder = (C2RecommendHolder) holder) != null) {
                        NextLiveData<C2205191BCg> nextLiveData = ((C2205101BBx) c2RecommendHolder.k.getValue()).b;
                        Aweme aweme = ((C2RecommendHolder) holder).getAweme();
                        View view = holder.itemView;
                        String strW0 = ((C2RecommendHolder) holder).W0();
                        if (strW0 == null) {
                            strW0 = "0";
                        }
                        nextLiveData.setValue(new C2205191BCg(view, aweme, strW0));
                    }
                }
            });
        }
        LJIJJ(new C1BC4() { // from class: X.1BC7
            public CardShowMobVM LIZ;

            @Override // X.C1BC4
            public final boolean LIZ(C2RecBaseCard card) {
                Intrinsics.checkNotNullParameter(card, "card");
                if (!Intrinsics.areEqual(card.l, "homepage_square") && !Intrinsics.areEqual(card.l, "homepage_hangout")) {
                    return false;
                }
                return true;
            }

            @Override // X.C1BC4
            public final void LIZJ(C2RecBaseCard card, C2ItemViewHolder c2ItemViewHolder) {
                Intrinsics.checkNotNullParameter(card, "card");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1BC4
            public final void LIZIZ(C2RecBaseCard card, C2Model c2Model, C2ItemViewHolder holder) {
                C1BCS c1bcs;
                C1B63 c1b63LJFF;
                C1BCS c1bcs2;
                Intrinsics.checkNotNullParameter(card, "card");
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (this.LIZ == null && (holder instanceof C1BCY) && (c1bcs2 = (C1BCS) holder) != null) {
                    CardShowMobVM cardShowMobVM = (CardShowMobVM) C1231890i3M.LIZIZ(CardShowMobVM.class, c1bcs2.LJIILIIL().getFragment());
                    if (cardShowMobVM == null) {
                        cardShowMobVM = new CardShowMobVM();
                    }
                    this.LIZ = cardShowMobVM;
                }
                if ((holder instanceof C1BCY) && (c1bcs = (C1BCS) holder) != null && (c1b63LJFF = c1bcs.LJIILIIL().LJFF()) != null && this.LIZ != null) {
                    CardShowMobVM.bl1(c1b63LJFF, ClientShowV2Type.CLICK);
                }
            }
        });
        if (((Number) C2FirstFrameSupportExp.LIZ.getValue()).intValue() >= 0) {
            LJIJJ(new C1BC4() { // from class: X.1BC9
                public C1301560jrj LIZ;

                @Override // X.C1BC4
                public final boolean LIZ(C2RecBaseCard card) {
                    Intrinsics.checkNotNullParameter(card, "card");
                    if (((Number) C2FirstFrameSupportExp.LIZ.getValue()).intValue() >= 0 && Intrinsics.areEqual(card.l, "homepage_square")) {
                        return true;
                    }
                    return false;
                }

                @Override // X.C1BC4
                public final void LIZJ(C2RecBaseCard card, C2ItemViewHolder c2ItemViewHolder) {
                    C1301560jrj c1301560jrjLIZ;
                    Intrinsics.checkNotNullParameter(card, "card");
                    if (this.LIZ == null) {
                        FragmentActivity activity = card.h.getActivity();
                        if (activity != null) {
                            c1301560jrjLIZ = C1301550jri.LIZ(activity);
                        } else {
                            c1301560jrjLIZ = null;
                        }
                        this.LIZ = c1301560jrjLIZ;
                    }
                    C1301560jrj c1301560jrj = this.LIZ;
                    if (c1301560jrj != null) {
                        c1301560jrj.a.setValue(Boolean.TRUE);
                    }
                }

                @Override // X.C1BC4
                public final void LIZIZ(C2RecBaseCard card, C2Model c2Model, C2ItemViewHolder holder) {
                    Intrinsics.checkNotNullParameter(card, "card");
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        FragmentActivity fragmentActivity;
        C2Model mCurrentData;
        Aweme aweme;
        String aid;
        View view;
        C2RecQuestionnaire c2RecQuestionnaire;
        QuestionnaireStruct questionnaireStruct;
        C1B9D c1b9d;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState, c2ItemViewHolder);
        if (Intrinsics.areEqual(this.h.getEventType(), C2Scene.HOMEPAGE_SQUARE.getValue()) || Intrinsics.areEqual(this.h.getEventType(), C2Scene.HOMEPAGE_HANGOUT.getValue())) {
            if (!(c2ItemViewHolder instanceof C1BCY)) {
                return;
            } else {
                this.h.LIZLLL();
            }
        }
        if (!getNeedShowQuestionnaire()) {
            return;
        }
        CardContextState.TriggerReason triggerReason = contextState.LIZIZ;
        if (triggerReason == CardContextState.TriggerReason.SCROLL || triggerReason == CardContextState.TriggerReason.DETACH) {
            Context context = this.d;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                C2AcViewModel c2AcViewModelLIZ = C551110Lcg.LIZ(fragmentActivity);
                if (c2ItemViewHolder != null) {
                    mCurrentData = c2ItemViewHolder.getMCurrentData();
                } else {
                    mCurrentData = null;
                }
                if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null) {
                    aweme = c1b9d.b;
                } else {
                    aweme = null;
                }
                String value = c2AcViewModelLIZ.d.getValue();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (StringExtKt.LIZIZ(value, aid) && c2ItemViewHolder != null && (view = c2ItemViewHolder.getView(R.id.kwc)) != null && ViewExtensionsKt.isVisibile(view) && (c2RecQuestionnaire = this.q) != null) {
                    if (aweme != null) {
                        questionnaireStruct = aweme.questionnaire;
                    } else {
                        questionnaireStruct = null;
                    }
                    c2RecQuestionnaire.LIZJ("survey_try_show", questionnaireStruct, aweme, null);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard$onHolderCreated$presenter$1] */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onHolderCreated(final View itemView, final C2ItemViewHolder holder) throws Throwable {
        ViewGroup viewGroup;
        C1BCY c1bcy;
        C2RecommendHolder c2RecommendHolder;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((!LJJ() || !this.i.LJIIZILJ) && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cxb)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.d), R.layout.__res_0x7f0d1123, viewGroup, true);
        }
        LPPresenter lPPresenter = new LPPresenter(new InterfaceC2205051BBs() { // from class: com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard$onHolderCreated$presenter$1
            @Override // X.InterfaceC2205051BBs
            public final boolean LIZLLL() {
                return this.LIZ.i.LJJ;
            }

            @Override // X.InterfaceC2205051BBs
            public final InterfaceC2205021BBp getContext() {
                return this.LIZ.h;
            }

            @Override // X.InterfaceC2205051BBs
            public final Function1<Rect, Unit> LIZIZ() {
                return new ALambdaS930S0100000_46(this.LIZ, 122);
            }

            @Override // X.InterfaceC2205051BBs
            public final C2RecommendHolder LJ() {
                C2ItemViewHolder c2ItemViewHolder = holder;
                if (c2ItemViewHolder instanceof C2RecommendHolder) {
                    return (C2RecommendHolder) c2ItemViewHolder;
                }
                return null;
            }

            @Override // X.InterfaceC2205051BBs
            public final Fragment getFragment() {
                return this.LIZ.h.getFragment();
            }

            @Override // X.InterfaceC2205051BBs
            public final C412420FzZ LIZ() {
                int paddingLeft;
                int paddingRight;
                int paddingTop;
                int paddingBottom;
                RecyclerView recyclerView;
                RecyclerView recyclerView2;
                RecyclerView recyclerView3;
                RecyclerView recyclerView4;
                C2Feed c2Feed = this.LIZ.getC2Feed();
                if (c2Feed != null && (recyclerView4 = c2Feed.getRecyclerView()) != null) {
                    paddingLeft = recyclerView4.getPaddingLeft();
                } else {
                    paddingLeft = 0;
                }
                int i = paddingLeft * 2;
                C2Feed c2Feed2 = this.LIZ.getC2Feed();
                if (c2Feed2 != null && (recyclerView3 = c2Feed2.getRecyclerView()) != null) {
                    paddingRight = recyclerView3.getPaddingRight();
                } else {
                    paddingRight = 0;
                }
                int i2 = 2 * paddingRight;
                C2Feed c2Feed3 = this.LIZ.getC2Feed();
                if (c2Feed3 != null && (recyclerView2 = c2Feed3.getRecyclerView()) != null) {
                    paddingTop = recyclerView2.getPaddingTop();
                } else {
                    paddingTop = 0;
                }
                C2Feed c2Feed4 = this.LIZ.getC2Feed();
                if (c2Feed4 != null && (recyclerView = c2Feed4.getRecyclerView()) != null) {
                    paddingBottom = recyclerView.getPaddingBottom();
                } else {
                    paddingBottom = 0;
                }
                return new C412420FzZ(i, i2, paddingTop, paddingBottom, itemView.getHeight(), itemView.getWidth());
            }
        }, itemView);
        if ((holder instanceof C2RecommendHolder) && (c2RecommendHolder = (C2RecommendHolder) holder) != null) {
            c2RecommendHolder.o = lPPresenter;
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) holder.getView(R.id.oa__res_0x7f0a5ff4);
        if (appCompatTextView != null) {
            appCompatTextView.setTextSize(1, 12.0f);
        }
        if ((Intrinsics.areEqual(this.h.getEventType(), C2Scene.HOMEPAGE_SQUARE.getValue()) || Intrinsics.areEqual(this.h.getEventType(), C2Scene.HOMEPAGE_HANGOUT.getValue())) && (holder instanceof C1BCY) && (c1bcy = (C1BCY) holder) != null) {
            View itemView2 = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            new C2205321BCt(itemView2, c1bcy);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7 A[PHI: r2
      0x00a7: PHI (r2v12 java.lang.Integer) = (r2v11 java.lang.Integer), (r2v16 java.lang.Integer) binds: [B:34:0x00a2, B:36:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0135 A[PHI: r2
      0x0135: PHI (r2v6 java.lang.Integer) = (r2v5 java.lang.Integer), (r2v8 java.lang.Integer) binds: [B:64:0x0130, B:66:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0163 A[PHI: r2
      0x0163: PHI (r2v15 java.lang.Integer) = (r2v12 java.lang.Integer), (r2v12 java.lang.Integer), (r2v16 java.lang.Integer) binds: [B:38:0x00ab, B:40:0x00b7, B:36:0x00a5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIJJLI(com.ss.android.ugc.aweme.feed.model.Aweme r11, com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder r12) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard.LJIJJLI(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.c2page.impl.ui.C2RecommendHolder):void");
    }

    @Override // X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public void onClick(C2Model c2Model, C2ItemViewHolder holder) {
        C1B9D c1b9d;
        C2RecommendHolder c2RecommendHolder;
        Aweme aweme;
        String str;
        String str2;
        int i;
        String str3;
        String str4;
        C2RecommendHolder c2RecommendHolder2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z = holder instanceof C2RecommendHolder;
        if (z && (c2RecommendHolder2 = (C2RecommendHolder) holder) != null) {
            ((C2205101BBx) c2RecommendHolder2.k.getValue()).a.setValue(Boolean.TRUE);
            boolean z2 = c2Model instanceof C1B9D;
        }
        if (C2LandingOptimizeExp.LIZ()) {
            CoroutineScope coroutineScope = C2LandingOptimizeStrategy.LIZ;
            C2LandingOptimizeStrategy.LIZ(EffectiveConditionAction.CLICK_CARD);
        }
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && c1b9d.b != null) {
            Set<C1BC4> set = this.p;
            ArrayList arrayList = new ArrayList();
            for (C1BC4 c1bc4 : set) {
                if (c1bc4.LIZ(this)) {
                    arrayList.add(c1bc4);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C1BC4) it.next()).LIZIZ(this, c2Model, holder);
            }
            if (z && (c2RecommendHolder = (C2RecommendHolder) holder) != null && (aweme = c2RecommendHolder.getAweme()) != null) {
                C2204461B9l c2204461B9lLLLF = c2RecommendHolder.LLLF();
                boolean zLJIJ = C1BCM.LJIJ(aweme);
                String str5 = ProfileManager.VERSION;
                if (!zLJIJ) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                if (!C1BCM.LJIILL(aweme)) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                C1BCK.LIZ(eventMapBuilderNewBuilder, c2RecommendHolder);
                eventMapBuilderNewBuilder.appendParam("client_rank", String.valueOf(c2RecommendHolder.LLZLLIL() + 1));
                eventMapBuilderNewBuilder.appendParam("card_type", c2RecommendHolder.W0());
                eventMapBuilderNewBuilder.appendParam("is_from_cache", str);
                eventMapBuilderNewBuilder.appendParam("is_from_single_feed", str2);
                if (c2204461B9lLLLF != null) {
                    i = c2204461B9lLLLF.LIZ;
                } else {
                    i = 0;
                }
                eventMapBuilderNewBuilder.appendParam("cut_type", i);
                eventMapBuilderNewBuilder.appendParam("is_cut", 0);
                if (!C1BCM.LJI(aweme)) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("is_from_c2_playable", str3);
                FallCardStruct fallCardStruct = aweme.fallCardStruct;
                if (fallCardStruct == null || !fallCardStruct.isTidy) {
                    str4 = "0";
                } else {
                    str4 = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("is_tidy", str4);
                if (!C1BCM.LJIILIIL(aweme)) {
                    str5 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_first_refresh", str5);
                C1BCK.LJII(eventMapBuilderNewBuilder, aweme);
                C1BCK.LJIIIIZZ(eventMapBuilderNewBuilder, aweme);
                if (C1BCM.LJI(aweme) && C1BCM.LJII(aweme)) {
                    eventMapBuilderNewBuilder.appendParam("cover_play_type", "cover_auto_play");
                }
                C1BBS.LIZIZ(eventMapBuilderNewBuilder, c2RecommendHolder.i);
                C1BCK.LIZJ(eventMapBuilderNewBuilder, c2RecommendHolder);
                C1BCK.LIZIZ(aweme, c2RecommendHolder.i.getEventType(), eventMapBuilderNewBuilder);
                C1BCK.LIZLLL(eventMapBuilderNewBuilder, aweme);
                C1BCK.LJ(eventMapBuilderNewBuilder, aweme);
                eventMapBuilderNewBuilder.appendParam("list_req_cnt", C1BCM.LJFF(aweme));
                eventMapBuilderNewBuilder.appendParam(c2RecommendHolder.i.LIZ().LIZ(C2MobEventName.FEED_CLIENT_CLICK, null));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_client_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "com.ss.android.ugc.aweme.c2page.impl.mob.C2RecommendMobExtKt", "c2MobClientClick", "(Lcom/ss/android/ugc/aweme/c2page/common/context/IC2AwemeVHContext;)V", ProfileManager.VERSION);
            }
            ((CardShowMobVM) this.n.getValue()).Yk1();
            C2PreviewViewModel.w = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:201:0x02e8 A[PHI: r1
      0x02e8: PHI (r1v20 java.lang.String) = (r1v19 java.lang.String), (r1v26 java.lang.String) binds: [B:199:0x02e4, B:54:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0370 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0109  */
    @Override // X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindData(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r13, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder r14) {
        /*
            Method dump skipped, instructions count: 1138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard.onBindData(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder):void");
    }
}
