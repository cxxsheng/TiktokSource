package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.C0Y02;
import X.C0YR2;
import X.C1345890l1E;
import X.C1699130uCy;
import X.C861070XjS;
import X.C865630Xqo;
import X.C938603ev;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.flowfeed.utils.j;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.views.MentionTextView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class BaseSearchBottomBlock {
    public final View LIZ;
    public CheckableImageView LIZIZ;
    public TextView LIZJ;
    public Aweme LIZLLL;
    public ItemMobParam LJ;
    public C0Y02 LJFF;
    public final View LJI;
    public final View LJII;
    public final TextView LJIIIIZZ;
    public String LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;

    public int LIZLLL() {
        return R.drawable.__res_0x7f085405;
    }

    public void LIZJ() {
        C0Y02 c0y02 = this.LJFF;
        if (c0y02 != null) {
            C0YR2.LIZJ = this.LJ;
            String str = this.LJIIIZ;
            if (str == null) {
                str = "";
            }
            c0y02.LJI(System.currentTimeMillis(), str);
        }
    }

    public final void LJ() {
        String aid;
        Aweme aweme;
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        Aweme aweme2 = this.LIZLLL;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(aid);
        if (awemeById == null) {
            return;
        }
        Aweme aweme3 = this.LIZLLL;
        if (aweme3 != null) {
            aweme3.setUserDigg(awemeById.getUserDigg());
        }
        AwemeStatistics statistics = awemeById.getStatistics();
        if (statistics != null && (aweme = this.LIZLLL) != null) {
            aweme.setStatistics(statistics);
        }
        C0Y02 c0y02 = this.LJFF;
        if (c0y02 != null) {
            c0y02.LIZIZ(this.LIZLLL);
        }
        LJFF();
    }

    public void LJFF() {
        String string;
        Context context;
        int i;
        long diggCount;
        AwemeStatistics statistics;
        View view = this.LJI;
        if (view != null && (context = view.getContext()) != null) {
            C0Y02 c0y02 = this.LJFF;
            if (c0y02 != null && c0y02.LJIILIIL) {
                i = R.string.__res_0x7f110dc7;
            } else {
                i = R.string.__res_0x7f110dc9;
            }
            Object[] objArr = new Object[1];
            Aweme aweme = this.LIZLLL;
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
            objArr[0] = C865630Xqo.LIZ(diggCount);
            string = context.getString(i, objArr);
        } else {
            string = null;
        }
        View view2 = this.LJI;
        if (view2 != null) {
            view2.setContentDescription(string);
        }
    }

    public BaseSearchBottomBlock(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oa8);
        this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a_9_res_0x7f0a0cbd);
        this.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fe_);
        this.LJIIJ = 18;
        this.LJIIJJI = (int) C938603ev.LIZ(24);
        this.LJIIL = (int) C938603ev.LIZ(6);
        this.LJIILIIL = (int) C938603ev.LIZ(8);
        this.LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0617cc);
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 532));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 531));
    }

    public void LIZIZ(int i, Aweme aweme) {
        LiveRoomStruct newLiveRoomData;
        String optimizeTitleDesc;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        MentionTextView mentionTextView = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.desc);
        if (mentionTextView != null) {
            ((Number) this.LJIILL.getValue()).floatValue();
            ((Number) this.LJIILLIIL.getValue()).floatValue();
            if (!aweme.isHashTag()) {
                aweme.convertChallengeToHashTag();
            }
            mentionTextView.setMaxSize(55);
            String desc = aweme.getDesc();
            if (desc == null) {
                desc = "";
            }
            SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
            int i2 = 0;
            if (searchExtraStruct != null && (optimizeTitleDesc = searchExtraStruct.getOptimizeTitleDesc()) != null && optimizeTitleDesc.length() > 0) {
                desc = optimizeTitleDesc;
            }
            if (TextUtils.isEmpty(desc) && aweme.isLive() && aweme.getNewLiveRoomData() != null && ((newLiveRoomData = aweme.getNewLiveRoomData()) == null || (desc = newLiveRoomData.title) == null)) {
                desc = "";
            }
            if (!TextUtils.isEmpty(desc)) {
                Pair pair = new Pair(desc, 0);
                Context context = mentionTextView.getContext();
                String str = (String) pair.getFirst();
                List<Position> position = aweme.getPosition();
                if (position == null) {
                    position = CollectionsKt__CollectionsKt.emptyList();
                }
                SpannableString spannableStringLIZLLL = C1345890l1E.LIZLLL(context, -((Number) pair.getSecond()).intValue(), position, str);
                mentionTextView.setMaxLines(i);
                mentionTextView.setEllipsize(TextUtils.TruncateAt.END);
                mentionTextView.setText(spannableStringLIZLLL);
                mentionTextView.setVisibility(0);
                ItemMobParam itemMobParam = this.LJ;
                j.LIZ(aweme);
                mentionTextView.LJJIFFI(null, new C861070XjS(true));
                return;
            }
            mentionTextView.setText("");
            if (!C1699130uCy.LJJIII(aweme)) {
                i2 = 8;
            }
            mentionTextView.setVisibility(i2);
        }
    }
}
