package com.ss.android.ugc.aweme.discover.alading;

import X.C0Y8Y;
import X.C0YIS;
import X.C0YSV;
import X.C1176270gbe;
import X.C1321460kNp;
import X.C865630Xqo;
import X.C878160YQh;
import X.C885400Yhb;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.widget.CenterVerticalWithMarginImageSpan;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAwemeCardForSpot extends SearchAwemeCardViewHolder implements C0YIS {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f9339m = 0;
    public SearchSpot g;
    public final boolean h;
    public SearchUser i;
    public final Lazy j;
    public int k;
    public final int l;

    @Override // X.AbstractC873540Y8n
    public final int LJIILIIL() {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder, X.InterfaceC1220630hlC
    public final void LJII() {
        LJIJJLI(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder
    public final String LJIILL() {
        if (this.h) {
            return "trending_topic";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder
    public final String LJIIZILJ() {
        if (this.h) {
            return "stardom";
        }
        return "trending_topic";
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder
    public final int getRank() {
        if (this.h) {
            SearchUser searchUser = this.i;
            if (searchUser != null) {
                return searchUser.rank;
            }
            return 0;
        }
        return this.l;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0028 A[PHI: r0
      0x0028: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v7 java.lang.String) binds: [B:16:0x0025, B:9:0x0014] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIILLIIL() {
        /*
            r2 = this;
            boolean r0 = r2.h
            java.lang.String r1 = ""
            if (r0 == 0) goto L17
            com.ss.android.ugc.aweme.discover.model.SearchUser r0 = r2.i
            if (r0 == 0) goto L16
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getUser()
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.getUid()
            if (r0 != 0) goto L28
        L16:
            return r1
        L17:
            com.ss.android.ugc.aweme.discover.alading.SearchSpot r0 = r2.g
            if (r0 == 0) goto L16
            com.ss.android.ugc.aweme.discover.alading.SearchSpotInfo r0 = r0.getSearchSpotInfo()
            if (r0 == 0) goto L16
            java.lang.String r0 = r0.getDocId()
            if (r0 != 0) goto L28
            return r1
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardForSpot.LJIILLIIL():java.lang.String");
    }

    @Override // X.AbstractC873540Y8n
    public final CharSequence LJIIL() {
        SearchSpotInfo searchSpotInfo;
        float fMeasureText;
        TextPaint paint;
        if (!this.h) {
            return "";
        }
        SearchSpot searchSpot = this.g;
        TextPaint paint2 = null;
        if (searchSpot == null || (searchSpotInfo = searchSpot.getSearchSpotInfo()) == null) {
            return "";
        }
        Context context = this.a.itemView.getContext();
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0856f0);
        int rank = searchSpotInfo.getRank();
        if (1 <= rank && rank < 11) {
            Resources resources = context.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            int rank2 = searchSpotInfo.getRank() - 1;
            if (rank2 >= 10) {
                rank2 = 9;
            }
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(BitmapFactory.decodeResource(resources, C0Y8Y.LIZ[rank2]), (int) (r11.getWidth() * 0.85d), (int) (r11.getHeight() * 0.85d), true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            drawable = new BitmapDrawable(resources, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
        } else if (drawable == null) {
            return "";
        }
        String string = context.getString(R.string.__res_0x7f1178ed, searchSpotInfo.getSentence());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("  ");
        sb.append(C865630Xqo.LIZ(searchSpotInfo.getHotValue()));
        sb.append("热度");
        String strRelease = StringBuilderCache.release(sb);
        if (this.k == 0) {
            this.k = (int) UIUtils.dip2Px(context, 53.0f);
        }
        TextView textView = this.a.a;
        if (textView != null) {
            paint2 = textView.getPaint();
        }
        float fIntValue = ((Number) this.j.getValue()).intValue() - this.k;
        TextView textView2 = this.a.a;
        if (textView2 != null && (paint = textView2.getPaint()) != null) {
            fMeasureText = paint.measureText(strRelease);
        } else {
            fMeasureText = 0.0f;
        }
        CharSequence charSequenceEllipsize = TextUtils.ellipsize(string, paint2, fIntValue - fMeasureText, TextUtils.TruncateAt.END);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "H");
        spannableStringBuilder.append(charSequenceEllipsize);
        spannableStringBuilder.append((CharSequence) strRelease);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        spannableStringBuilder.setSpan(new CenterVerticalWithMarginImageSpan(drawable, 0, 4), 0, 1, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.Primary2)), 1, charSequenceEllipsize.length() + 1, 33);
        return spannableStringBuilder;
    }

    @Override // X.C0YIS
    public final boolean LLLIIIL(SearchUser searchUser) {
        if (searchUser.getHotSpot() != null) {
            return true;
        }
        return false;
    }

    public final void LJIJJLI(String str) {
        SearchSpotInfo searchSpotInfo;
        SearchSpot searchSpot = this.g;
        if (searchSpot != null && (searchSpotInfo = searchSpot.getSearchSpotInfo()) != null) {
            String strLIZLLL = C1176270gbe.LIZLLL();
            HotSpotParam hotSpotParam = new HotSpotParam();
            hotSpotParam.setKeyword(searchSpotInfo.getSentence());
            hotSpotParam.setRealSearchWord(searchSpotInfo.getSentence());
            hotSpotParam.setWordType(searchSpotInfo.getType());
            hotSpotParam.setEntryName("search_aladdin");
            hotSpotParam.setAd(searchSpotInfo.isAd());
            hotSpotParam.setEnterFrom("general_search_aladdin");
            hotSpotParam.setSearchResultId(LJIILLIIL());
            hotSpotParam.setSearchId(strLIZLLL);
            Context context = this.a.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNull(hotSpotParam);
            SearchInternal.LJFF(context, hotSpotParam, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAwemeCardForSpot(C885400Yhb viewHolder, boolean z) {
        super(viewHolder);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.h = z;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(viewHolder, 173));
        this.l = -1;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder
    public final SearchResultShowMobEvent LJIJI(Aweme aweme, Integer num) {
        String sentenceId;
        SearchSpotInfo searchSpotInfo;
        SearchResultShowMobEvent searchResultShowMobEventLJIJI = super.LJIJI(aweme, num);
        SearchSpot searchSpot = this.g;
        if (searchSpot != null && (searchSpotInfo = searchSpot.getSearchSpotInfo()) != null) {
            sentenceId = searchSpotInfo.getSentenceId();
        } else {
            sentenceId = null;
        }
        searchResultShowMobEventLJIJI.LIZLLL("sentence_id", sentenceId);
        return searchResultShowMobEventLJIJI;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder
    public final SearchResultClickMobEvent LJIJ(Aweme aweme, Integer num, String aladdinButtonType) {
        String sentenceId;
        SearchSpotInfo searchSpotInfo;
        Intrinsics.checkNotNullParameter(aladdinButtonType, "aladdinButtonType");
        SearchResultClickMobEvent searchResultClickMobEventLJIJ = super.LJIJ(aweme, num, aladdinButtonType);
        SearchSpot searchSpot = this.g;
        if (searchSpot != null && (searchSpotInfo = searchSpot.getSearchSpotInfo()) != null) {
            sentenceId = searchSpotInfo.getSentenceId();
        } else {
            sentenceId = null;
        }
        searchResultClickMobEventLJIJ.LIZLLL("sentence_id", sentenceId);
        return searchResultClickMobEventLJIJ;
    }

    @Override // X.C0YIS
    public final void H0(SearchUser searchUser, SearchAdData searchAdData, ItemMobParam itemMobParam) {
        SearchSpot hotSpot;
        List<Aweme> listEmptyList;
        SearchSpot hotSpot2;
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        if (searchUser != null) {
            hotSpot = searchUser.getHotSpot();
        } else {
            hotSpot = null;
        }
        this.g = hotSpot;
        this.i = searchUser;
        if (searchUser == null || (hotSpot2 = searchUser.getHotSpot()) == null || (listEmptyList = hotSpot2.getAwemeCards()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LJIILJJIL(listEmptyList, searchAdData, itemMobParam);
        TextView textView = this.a.a;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS58S0100000_21(this, 16));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.discover.alading.SearchAwemeCardViewHolder, X.InterfaceC549410LZw
    public final void LIZJ(int i, View view, Aweme aweme, List<? extends Aweme> awemeList) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        C1321460kNp.LIZJ = awemeList;
        LJIJJLI(aweme.getAid());
        LJIJ(aweme, Integer.valueOf(i), "click_video").post();
        C0YSV.LJI(view, "general_search", aweme, this.c.LJFF, getRank(), LJIILLIIL(), aweme.getAid());
        C878160YQh.LIZ.LIZ(this.c);
    }
}
