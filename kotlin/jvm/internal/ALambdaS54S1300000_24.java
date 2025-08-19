package kotlin.jvm.internal;

import X.C1049880dJn;
import X.C1050070dK6;
import X.C1053630dPq;
import X.C1076740e17;
import X.C1082370eAC;
import X.C1318380kIr;
import X.C1364400lV5;
import X.C21578819Qh;
import X.C407360FrP;
import X.InterfaceC1054150dQg;
import X.InterfaceC1094210eTI;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.RelatedSearchViewStruct;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataCenter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPTimingCloseModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.utils.LongPressPanelUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.IMShareGetConvSyncExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.sharelist.IMShareContactsPresenter;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.share.improve.channel.ChallengeQrCodeChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS54S1300000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS54S1300000_24 aLambdaS54S1300000_24, Object obj) {
        Throwable th = (Throwable) obj;
        InterfaceC1054150dQg interfaceC1054150dQg = (InterfaceC1054150dQg) aLambdaS54S1300000_24.l2;
        Intrinsics.checkNotNull(th);
        interfaceC1054150dQg.LIZ(th);
        C1053630dPq c1053630dPq = (C1053630dPq) aLambdaS54S1300000_24.l3;
        Fragment fragment = (Fragment) aLambdaS54S1300000_24.l1;
        c1053630dPq.getClass();
        C1053630dPq.LIZIZ(fragment);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS54S1300000_24 aLambdaS54S1300000_24, Object obj) {
        InterfaceC1094210eTI it = (InterfaceC1094210eTI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new ChallengeQrCodeChannel((InterfaceC1094210eTI) aLambdaS54S1300000_24.l2, (Challenge) aLambdaS54S1300000_24.l1, aLambdaS54S1300000_24.s0, (SharePackage) aLambdaS54S1300000_24.l3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS54S1300000_24 aLambdaS54S1300000_24, Object obj) {
        List<? extends IMContact> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!((C1364400lV5) IMShareGetConvSyncExp.LIZIZ.getValue()).LIZIZ() || Intrinsics.areEqual(aLambdaS54S1300000_24.s0, "load_miss")) {
            ((IMShareContactsPresenter) aLambdaS54S1300000_24.l3).LIZ(((C1082370eAC) aLambdaS54S1300000_24.l2).LIZIZ, it, aLambdaS54S1300000_24.s0);
        }
        ((Function1) aLambdaS54S1300000_24.l1).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS54S1300000_24 aLambdaS54S1300000_24, Object obj) {
        FrameLayout customTail = (FrameLayout) obj;
        Intrinsics.checkNotNullParameter(customTail, "$this$customTail");
        DuxTextView duxTextView = new DuxTextView((Context) aLambdaS54S1300000_24.l1, null, 0);
        Context context = (Context) aLambdaS54S1300000_24.l1;
        String str = aLambdaS54S1300000_24.s0;
        LPPTimingCloseModule lPPTimingCloseModule = (LPPTimingCloseModule) aLambdaS54S1300000_24.l3;
        duxTextView.setTextSpec(DuxTextView.TextSpec.P1);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3));
        duxTextView.setText(str);
        if (lPPTimingCloseModule.LJIL().LIZ() && !lPPTimingCloseModule.LJIL().H0.LIZIZ()) {
            LongPressPanelUtils.LIZ.getClass();
            LongPressPanelUtils.LJIILLIIL(duxTextView, null);
        }
        LPPTimingCloseModule lPPTimingCloseModule2 = (LPPTimingCloseModule) aLambdaS54S1300000_24.l3;
        C1318380kIr c1318380kIr = (C1318380kIr) aLambdaS54S1300000_24.l2;
        lPPTimingCloseModule2.f9903m = duxTextView;
        if (c1318380kIr.LIZJ) {
            lPPTimingCloseModule2.LJJJJI(new ALambdaS553S0200000_28(lPPTimingCloseModule2, duxTextView, 39));
        }
        customTail.addView(duxTextView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS54S1300000_24 aLambdaS54S1300000_24, Object obj) {
        boolean z;
        List<? extends Comment> list;
        ArrayList arrayList;
        List mutableList;
        CommentItemList commentItemList = (CommentItemList) obj;
        List list2 = (List) aLambdaS54S1300000_24.l1;
        int size = 0;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        List<? extends Comment> list3 = null;
        if (!z && commentItemList != null) {
            List<? extends Comment> list4 = commentItemList.items;
            if (list4 != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list4)) != null) {
                List list5 = (List) aLambdaS54S1300000_24.l1;
                arrayList = new ArrayList();
                for (Object obj2 : mutableList) {
                    if (!list5.contains(obj2)) {
                        arrayList.add(obj2);
                    }
                }
            } else {
                arrayList = null;
            }
            commentItemList.items = arrayList;
        }
        C1049880dJn c1049880dJn = ((CommentEmbedDataCenter) aLambdaS54S1300000_24.l3).LIZIZ;
        String groupId = aLambdaS54S1300000_24.s0;
        if (commentItemList != null) {
            list3 = commentItemList.items;
        }
        c1049880dJn.getClass();
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        if (list3 != null) {
            List<Comment> arrayList2 = c1049880dJn.LIZ.get(groupId);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
                c1049880dJn.LIZ.put(groupId, arrayList2);
            }
            arrayList2.addAll(list3);
        }
        C1050070dK6 c1050070dK6 = (C1050070dK6) aLambdaS54S1300000_24.l2;
        if (c1050070dK6 != null) {
            int i = c1050070dK6.LIZLLL;
            if (commentItemList != null && (list = commentItemList.items) != null) {
                size = list.size();
            }
            c1050070dK6.LIZLLL = i + size;
        }
        if (commentItemList != null) {
            ((CommentEmbedDataCenter) aLambdaS54S1300000_24.l3).LJ.put(aLambdaS54S1300000_24.s0, Boolean.valueOf(commentItemList.hasMore));
            ((CommentEmbedDataCenter) aLambdaS54S1300000_24.l3).LIZJ.put(aLambdaS54S1300000_24.s0, Long.valueOf(commentItemList.cursor));
            ((CommentEmbedDataCenter) aLambdaS54S1300000_24.l3).getClass();
            List<? extends Comment> list6 = commentItemList.items;
            if (list6 != null) {
                Iterator<? extends Comment> it = list6.iterator();
                while (it.hasNext()) {
                    it.next().setCommentType(309);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS54S1300000_24 aLambdaS54S1300000_24, Object obj) {
        String aid;
        String authorUid;
        String jSONString;
        Map<String, Object> mapLIZJ;
        ISearchService execute = (ISearchService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS54S1300000_24.l2;
        Aweme aweme = (Aweme) aLambdaS54S1300000_24.l1;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = (Aweme) aLambdaS54S1300000_24.l1;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        String strLIZ = C407360FrP.LIZ((Aweme) aLambdaS54S1300000_24.l1);
        C1076740e17 c1076740e17 = C1076740e17.LIZ;
        String strLJII = ((RelatedSearchViewStruct) aLambdaS54S1300000_24.l3).LJII();
        c1076740e17.getClass();
        C21578819Qh c21578819QhLJFF = C1076740e17.LJFF(strLJII);
        if (c21578819QhLJFF != null && (mapLIZJ = c21578819QhLJFF.LIZJ()) != null) {
            jSONString = FormatExtensionKtKt.toJSONString(mapLIZJ);
        } else {
            jSONString = null;
        }
        execute.LLLLLJLJLL(fragmentActivity, new VisualSearchParams(aLambdaS54S1300000_24.s0, "visual_comment_related_search", null, "comment_related_search", null, aid, authorUid, "result", 0, Float.valueOf(0.9f), null, null, 1, 1, Boolean.FALSE, null, "comment_related_search", 0, 0L, null, null, strLIZ, Boolean.FALSE, null, null, null, "scan", null, null, null, null, null, null, null, null, null, null, null, null, null, 1, jSONString, null), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S1300000_24(FragmentActivity fragmentActivity, Aweme aweme, RelatedSearchViewStruct relatedSearchViewStruct, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = fragmentActivity;
        this.l1 = aweme;
        this.l3 = relatedSearchViewStruct;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S1300000_24(Context context, String str, LPPTimingCloseModule lPPTimingCloseModule, C1318380kIr c1318380kIr, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
        this.l3 = lPPTimingCloseModule;
        this.l2 = c1318380kIr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S1300000_24(InterfaceC1094210eTI interfaceC1094210eTI, Challenge challenge, String str, SharePackage sharePackage, int i) {
        super(1);
        this.$t = i;
        this.l2 = interfaceC1094210eTI;
        this.l1 = challenge;
        this.s0 = str;
        this.l3 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS54S1300000_24(List list, List<? extends Comment> list2, CommentEmbedDataCenter commentEmbedDataCenter, String str, C1050070dK6 c1050070dK6) {
        super(1);
        this.$t = c1050070dK6;
        this.l1 = list;
        this.l3 = list2;
        this.s0 = commentEmbedDataCenter;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S1300000_24(InterfaceC1054150dQg interfaceC1054150dQg, String str, C1053630dPq c1053630dPq, Fragment fragment, int i) {
        super(1);
        this.$t = i;
        this.l2 = interfaceC1054150dQg;
        this.s0 = str;
        this.l3 = c1053630dPq;
        this.l1 = fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS54S1300000_24(String str, String str2, IMShareContactsPresenter iMShareContactsPresenter, C1082370eAC c1082370eAC, Function1<? super List<IMContact>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l3 = str2;
        this.l2 = iMShareContactsPresenter;
        this.l1 = c1082370eAC;
    }
}
