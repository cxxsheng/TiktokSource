package kotlin.jvm.internal;

import X.C098L;
import X.InterfaceC1659530tB6;
import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.FeedVideoAbstractSectionPresenter;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ALambdaS127S0400000_4 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS127S0400000_4 aLambdaS127S0400000_4) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS127S0400000_4.l3).invoke()).booleanValue() && ((Boolean) ((Function0) aLambdaS127S0400000_4.l2).invoke()).booleanValue() && (((Boolean) ((Function0) aLambdaS127S0400000_4.l0).invoke()).booleanValue() || ((Boolean) ((Function0) aLambdaS127S0400000_4.l1).invoke()).booleanValue())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS127S0400000_4 aLambdaS127S0400000_4) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        if (!((Fragment) aLambdaS127S0400000_4.l0).isDetached() && ((Fragment) aLambdaS127S0400000_4.l0).isAdded()) {
            RecyclerView recyclerView = (RecyclerView) ((FeedVideoAbstractSectionPresenter) aLambdaS127S0400000_4.l3).getQuery().LJIIJ(R.id._4b3_res_0x7f0ac4fb).LJJIJL();
            if (recyclerView != null) {
                FeedVideoAbstractSectionPresenter feedVideoAbstractSectionPresenter = (FeedVideoAbstractSectionPresenter) aLambdaS127S0400000_4.l3;
                feedVideoAbstractSectionPresenter.A = recyclerView;
                recyclerView.setAdapter(feedVideoAbstractSectionPresenter.C);
            }
            ((FeedVideoAbstractSectionPresenter) aLambdaS127S0400000_4.l3).B.setValue(-1);
            final FeedVideoAbstractSectionPresenter feedVideoAbstractSectionPresenter2 = (FeedVideoAbstractSectionPresenter) aLambdaS127S0400000_4.l3;
            RecyclerView recyclerView2 = feedVideoAbstractSectionPresenter2.A;
            if (recyclerView2 != null) {
                recyclerView2.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.08jw
                    public int a = -1;

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrollStateChanged(RecyclerView recyclerView3, int i) {
                        String aid;
                        String searchId;
                        String searchId2;
                        String searchKeyword;
                        Intrinsics.checkNotNullParameter(recyclerView3, "recyclerView");
                        if (i != this.a) {
                            this.a = i;
                            if (i == 1) {
                                FeedVideoAbstractSectionPresenter feedVideoAbstractSectionPresenter3 = feedVideoAbstractSectionPresenter2;
                                feedVideoAbstractSectionPresenter3.getClass();
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
                                Aweme awemeLJJIJLIJ = feedVideoAbstractSectionPresenter3.LJJIJLIJ();
                                if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                                    aid = "";
                                }
                                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                                Context context = feedVideoAbstractSectionPresenter3.q;
                                String searchResultId = null;
                                if (context != null) {
                                    C1994307ko.b.getClass();
                                    searchId = C562730LvQ.LIZ(context).getSearchId();
                                } else {
                                    searchId = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("impr_id", searchId);
                                eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LJFF(C16EO.LJJIIZ(feedVideoAbstractSectionPresenter3.LJJIZ().getPageType(), feedVideoAbstractSectionPresenter3.LJJIJLIJ())));
                                Context context2 = feedVideoAbstractSectionPresenter3.q;
                                if (context2 != null) {
                                    C1994307ko.b.getClass();
                                    searchId2 = C562730LvQ.LIZ(context2).getSearchId();
                                } else {
                                    searchId2 = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("search_id", searchId2);
                                Context context3 = feedVideoAbstractSectionPresenter3.q;
                                if (context3 != null) {
                                    C1994307ko.b.getClass();
                                    searchKeyword = C562730LvQ.LIZ(context3).getSearchKeyword();
                                } else {
                                    searchKeyword = null;
                                }
                                eventMapBuilderNewBuilder.appendParam("search_keyword", searchKeyword);
                                Context context4 = feedVideoAbstractSectionPresenter3.q;
                                if (context4 != null) {
                                    C1994307ko.b.getClass();
                                    searchResultId = C562730LvQ.LIZ(context4).getSearchResultId();
                                }
                                eventMapBuilderNewBuilder.appendParam("search_result_id", searchResultId);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("video_summary_progress", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.FeedVideoAbstractSectionPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.FeedVideoAbstractSectionPresenter", "mobAbstractScroll", "()V", "0");
                            }
                        }
                    }
                });
                final Context context = recyclerView2.getContext();
                recyclerView2.setLayoutManager(new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.feed.quick.presenter.videoabstract.FeedVideoAbstractSectionPresenter$onAsyncBind$1$3
                    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
                        try {
                            super.onLayoutChildren(recycler, state);
                        } catch (IndexOutOfBoundsException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.videoabstract.FeedVideoAbstractSectionPresenter$onAsyncBind$1$3", "olaychi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        } catch (NullPointerException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.q.pre.videoabstract.FeedVideoAbstractSectionPresenter$onAsyncBind$1$3", "olaychi", "java/lang/NullPointerException", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e2);
                        }
                    }
                });
                if (!recyclerView2.isComputingLayout() && recyclerView2.getScrollState() == 0) {
                    ((FeedVideoAbstractSectionPresenter) aLambdaS127S0400000_4.l3).C.LLLLIL((List) aLambdaS127S0400000_4.l1);
                    ((FeedVideoAbstractSectionPresenter) aLambdaS127S0400000_4.l3).C.notifyDataSetChanged();
                    FeedPlayContextObserver feedPlayContextObserver = ((FeedVideoAbstractSectionPresenter) aLambdaS127S0400000_4.l3).v;
                    if (feedPlayContextObserver != null && (interfaceC1659530tB6 = ((VideoItemParams) aLambdaS127S0400000_4.l2).mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                        feedPlayerContext.observerForever(feedPlayContextObserver);
                    }
                } else {
                    recyclerView2.stopScroll();
                    final FeedVideoAbstractSectionPresenter feedVideoAbstractSectionPresenter3 = (FeedVideoAbstractSectionPresenter) aLambdaS127S0400000_4.l3;
                    final List list = (List) aLambdaS127S0400000_4.l1;
                    final VideoItemParams videoItemParams = (VideoItemParams) aLambdaS127S0400000_4.l2;
                    TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.08me
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1659530tB6 interfaceC1659530tB62;
                            FeedPlayerContext feedPlayerContext2;
                            try {
                                feedVideoAbstractSectionPresenter3.C.LLLLIL(list);
                                feedVideoAbstractSectionPresenter3.C.notifyDataSetChanged();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.videoabstract.FeedVideoAbstractSectionPresenter$onAsyncBind$1$5", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e);
                            }
                            FeedPlayContextObserver feedPlayContextObserver2 = feedVideoAbstractSectionPresenter3.v;
                            if (feedPlayContextObserver2 != null && (interfaceC1659530tB62 = videoItemParams.mFeedContext) != null && (feedPlayerContext2 = interfaceC1659530tB62.feedPlayerContext()) != null) {
                                feedPlayerContext2.observerForever(feedPlayContextObserver2);
                            }
                        }
                    });
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS127S0400000_4 aLambdaS127S0400000_4) {
        ArrayList arrayList;
        String strRelease;
        int length;
        int length2;
        String str;
        String str2;
        String str3;
        AlbumInfoStruct albumInfoStruct;
        AlbumInfoStruct albumInfoStruct2;
        AlbumInfoStruct albumInfoStruct3;
        List<TextExtraStruct> textExtra = ((Aweme) aLambdaS127S0400000_4.l0).getTextExtra();
        if (textExtra != null && !textExtra.isEmpty()) {
            MentionTextView mentionTextView = (MentionTextView) aLambdaS127S0400000_4.l2;
            final C098L c098l = (C098L) aLambdaS127S0400000_4.l3;
            String str4 = (String) ((Ref.ObjectRef) aLambdaS127S0400000_4.l1).element;
            if (str4 == null) {
                str4 = "";
            }
            List<TextExtraStruct> textExtra2 = ((Aweme) aLambdaS127S0400000_4.l0).getTextExtra();
            final Aweme aweme = (Aweme) aLambdaS127S0400000_4.l0;
            c098l.getClass();
            if (textExtra2 != null) {
                arrayList = new ArrayList();
                for (Object obj : textExtra2) {
                    TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
                    if (textExtraStruct.getHashTagName() != null && textExtraStruct.getType() == 1) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                strRelease = str4;
                while (it.hasNext()) {
                    TextExtraStruct textExtraStruct2 = (TextExtraStruct) it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append('#');
                    sb.append(textExtraStruct2.getHashTagName());
                    sb.append(' ');
                    strRelease = StringBuilderCache.release(sb);
                }
            } else {
                arrayList = null;
                strRelease = str4;
            }
            SpannableString spannableString = new SpannableString(strRelease);
            int length3 = str4.length();
            if (arrayList != null) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    final TextExtraStruct textExtraStruct3 = (TextExtraStruct) it2.next();
                    ClickableSpan clickableSpan = new ClickableSpan(c098l, textExtraStruct3, aweme) { // from class: X.098N
                        public final TextExtraStruct a;
                        public final Aweme b;
                        public final /* synthetic */ C098L c;

                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                        public final void updateDrawState(TextPaint ds) {
                            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                            Intrinsics.checkNotNullParameter(ds, "ds");
                            if (C098O.LIZ[C2369521HiV.LIZIZ().ordinal()] == 1) {
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#84BBF2");
                            } else {
                                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498D");
                            }
                            ds.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            ds.setTypeface(Typeface.defaultFromStyle(1));
                            ds.setUnderlineText(false);
                        }

                        @Override // android.text.style.ClickableSpan
                        public final void onClick(View widget) {
                            String hashTagName;
                            String str5;
                            String str6;
                            AlbumInfoStruct albumInfoStruct4;
                            AlbumInfoStruct albumInfoStruct5;
                            AlbumInfoStruct albumInfoStruct6;
                            Intrinsics.checkNotNullParameter(widget, "widget");
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(widget.getContext(), "aweme://search");
                            TextExtraStruct textExtraStruct4 = this.a;
                            String str7 = "";
                            if (textExtraStruct4 == null || (hashTagName = textExtraStruct4.getHashTagName()) == null) {
                                hashTagName = "";
                            }
                            smartRouteBuildRoute.withParam("keyword", hashTagName);
                            smartRouteBuildRoute.open();
                            C098L c098l2 = this.c;
                            Aweme aweme2 = this.b;
                            TextExtraStruct textExtraStruct5 = this.a;
                            c098l2.getClass();
                            if (aweme2 != null) {
                                HashMap map = new HashMap();
                                String hashTagName2 = textExtraStruct5.getHashTagName();
                                if (hashTagName2 == null) {
                                    hashTagName2 = "";
                                }
                                map.put("topic_text", hashTagName2);
                                String cid = textExtraStruct5.getCid();
                                if (cid != null) {
                                    str7 = cid;
                                }
                                map.put("tag_id", str7);
                                map.put("group_id", String.valueOf(aweme2.getAid()));
                                map.put("show_position", "recommend_page");
                                LVideoBriefStruct lVideoBriefStruct = aweme2.lvideoBrief;
                                String str8 = null;
                                if (lVideoBriefStruct != null && (albumInfoStruct6 = lVideoBriefStruct.albumInfo) != null) {
                                    str5 = albumInfoStruct6.compassId;
                                } else {
                                    str5 = null;
                                }
                                map.put("ysz_cid", String.valueOf(str5));
                                LVideoBriefStruct lVideoBriefStruct2 = aweme2.lvideoBrief;
                                if (lVideoBriefStruct2 != null && (albumInfoStruct5 = lVideoBriefStruct2.albumInfo) != null) {
                                    str6 = albumInfoStruct5.title;
                                } else {
                                    str6 = null;
                                }
                                map.put("ysz_name", String.valueOf(str6));
                                LVideoBriefStruct lVideoBriefStruct3 = aweme2.lvideoBrief;
                                if (lVideoBriefStruct3 != null && (albumInfoStruct4 = lVideoBriefStruct3.albumInfo) != null) {
                                    str8 = albumInfoStruct4.albumType;
                                }
                                map.put("ysz_type", String.valueOf(str8));
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("ysz_topic_entrance_click", map, "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.longvideo.DPPLongVideoDescViewPresenter", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.longvideo.DPPLongVideoDescViewPresenter", "mobChallengeClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;)V", "0");
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(textExtraStruct3, "challenge");
                            this.a = textExtraStruct3;
                            this.b = aweme;
                        }
                    };
                    String hashTagName = textExtraStruct3.getHashTagName();
                    if (hashTagName != null) {
                        length = hashTagName.length();
                    } else {
                        length = 0;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan, length3, length + length3 + 2, 33);
                    String hashTagName2 = textExtraStruct3.getHashTagName();
                    if (hashTagName2 != null) {
                        length2 = hashTagName2.length();
                    } else {
                        length2 = 0;
                    }
                    length3 += length2 + 2;
                    if (aweme != null) {
                        HashMap map = new HashMap();
                        String hashTagName3 = textExtraStruct3.getHashTagName();
                        if (hashTagName3 == null) {
                            hashTagName3 = "";
                        }
                        map.put("topic_text", hashTagName3);
                        String cid = textExtraStruct3.getCid();
                        if (cid == null) {
                            cid = "";
                        }
                        map.put("tag_id", cid);
                        map.put("group_id", String.valueOf(aweme.getAid()));
                        map.put("show_position", "recommend_page");
                        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                        if (lVideoBriefStruct != null && (albumInfoStruct3 = lVideoBriefStruct.albumInfo) != null) {
                            str = albumInfoStruct3.compassId;
                        } else {
                            str = null;
                        }
                        map.put("ysz_cid", String.valueOf(str));
                        LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
                        if (lVideoBriefStruct2 != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null) {
                            str2 = albumInfoStruct2.title;
                        } else {
                            str2 = null;
                        }
                        map.put("ysz_name", String.valueOf(str2));
                        LVideoBriefStruct lVideoBriefStruct3 = aweme.lvideoBrief;
                        if (lVideoBriefStruct3 != null && (albumInfoStruct = lVideoBriefStruct3.albumInfo) != null) {
                            str3 = albumInfoStruct.albumType;
                        } else {
                            str3 = null;
                        }
                        map.put("ysz_type", String.valueOf(str3));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("ysz_topic_entrance_show", map, "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.longvideo.DPPLongVideoDescViewPresenter", "com.ss.android.ugc.aweme.feed.detail_page_panel.quick.presenter.longvideo.DPPLongVideoDescViewPresenter", "mobChallengeShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;)V", "0");
                    }
                }
            }
            mentionTextView.setText(spannableString);
            ((MentionTextView) aLambdaS127S0400000_4.l2).setMovementMethod(LinkMovementMethod.getInstance());
            ((MentionTextView) aLambdaS127S0400000_4.l2).setHighlightColor(0);
        } else {
            ((MentionTextView) aLambdaS127S0400000_4.l2).setText((CharSequence) ((Ref.ObjectRef) aLambdaS127S0400000_4.l1).element);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS127S0400000_4(Function0 function0, Function0<Boolean> function02, Function0<Boolean> function03, Function0<Boolean> function04, Function0<Boolean> function05) {
        super(0);
        this.$t = function05;
        this.l3 = function0;
        this.l2 = function02;
        this.l0 = function03;
        this.l1 = function04;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS127S0400000_4(Fragment fragment, Fragment fragment2, FeedVideoAbstractSectionPresenter feedVideoAbstractSectionPresenter, List<VideoAbstractSections> list, VideoItemParams videoItemParams) {
        super(0);
        this.$t = videoItemParams;
        this.l0 = fragment;
        this.l3 = fragment2;
        this.l1 = feedVideoAbstractSectionPresenter;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS127S0400000_4(Aweme aweme, Aweme aweme2, MentionTextView mentionTextView, Ref.ObjectRef<String> objectRef, C098L c098l) {
        super(0);
        this.$t = c098l;
        this.l0 = aweme;
        this.l2 = aweme2;
        this.l1 = mentionTextView;
        this.l3 = objectRef;
    }
}
