package com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter;

import X.C08V7;
import X.C098E;
import X.C10G3;
import X.C1697090u9g;
import X.C2250208kz;
import X.C818150VwQ;
import X.C857510Xdi;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS3S0400000_4;
import Y.AObserverS238S0100000_4;
import android.graphics.Typeface;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.desc.ui.ScrollMentionTextView;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class FeedBottomDescPresenter extends C818150VwQ {
    public View b;
    public int c;
    public final long a = 1000;
    public final ArrayList<C2250208kz> d = new ArrayList<>();
    public final C08V7 e = new ClickableSpan() { // from class: X.08V7
        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint ds) {
            Intrinsics.checkNotNullParameter(ds, "ds");
            ds.setUnderlineText(false);
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            FeedBottomDescPresenter feedBottomDescPresenter = this.a;
            Aweme aweme = feedBottomDescPresenter.videoItemParams.getAweme();
            View view = this.a.b;
            boolean z = false;
            if (view != null && view.getVisibility() == 0) {
                z = true;
            }
            feedBottomDescPresenter.V(aweme, "click_caption", z);
        }
    };

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        super.observeVM(fragment);
        if (fragment == null || this.videoItemParams == null) {
            return;
        }
        C10G3 c10g3 = C10G3.LIZIZ;
        QContext qContext = getQContext();
        String eventType = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c10g3.LIZLLL(qContext, fragment, eventType, false, new ALambdaS903S0100000_19(this, 512));
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.K4.observe(fragment, new AObserverS238S0100000_4(this, 68));
        feedItemFragmentVM.b.observe(fragment, new AObserverS238S0100000_4(this, 69));
    }

    public final void U(Aweme aweme) {
        String str;
        String str2;
        Integer numValueOf;
        String str3;
        String str4;
        AlbumInfoStruct albumInfoStruct;
        AlbumInfoStruct albumInfoStruct2;
        AlbumInfoStruct albumInfoStruct3;
        AlbumInfoStruct albumInfoStruct4;
        AlbumInfoStruct albumInfoStruct5;
        EpisodeInfoStructNew episodeInfoStructNew;
        HashMap map = new HashMap();
        map.put("enter_from", this.videoItemParams.getEventType());
        map.put("block_type", "info_intro");
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        String str5 = null;
        if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            str = episodeInfoStructNew.episodeId;
        } else {
            str = null;
        }
        map.put("episode_id", String.valueOf(str));
        LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
        if (lVideoBriefStruct2 != null && (albumInfoStruct5 = lVideoBriefStruct2.albumInfo) != null) {
            str2 = albumInfoStruct5.albumId;
        } else {
            str2 = null;
        }
        map.put("album_id", String.valueOf(str2));
        LVideoBriefStruct lVideoBriefStruct3 = aweme.lvideoBrief;
        if (lVideoBriefStruct3 != null && (albumInfoStruct4 = lVideoBriefStruct3.albumInfo) != null) {
            numValueOf = Integer.valueOf(albumInfoStruct4.groupSource);
        } else {
            numValueOf = null;
        }
        map.put("group_source", String.valueOf(numValueOf));
        LVideoBriefStruct lVideoBriefStruct4 = aweme.lvideoBrief;
        if (lVideoBriefStruct4 != null && (albumInfoStruct3 = lVideoBriefStruct4.albumInfo) != null) {
            str3 = albumInfoStruct3.compassId;
        } else {
            str3 = null;
        }
        map.put("ysz_cid", String.valueOf(str3));
        LVideoBriefStruct lVideoBriefStruct5 = aweme.lvideoBrief;
        if (lVideoBriefStruct5 != null && (albumInfoStruct2 = lVideoBriefStruct5.albumInfo) != null) {
            str4 = albumInfoStruct2.title;
        } else {
            str4 = null;
        }
        map.put("ysz_name", String.valueOf(str4));
        LVideoBriefStruct lVideoBriefStruct6 = aweme.lvideoBrief;
        if (lVideoBriefStruct6 != null && (albumInfoStruct = lVideoBriefStruct6.albumInfo) != null) {
            str5 = albumInfoStruct.albumType;
        }
        map.put("ysz_type", String.valueOf(str5));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_info_show", map, "com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter", "com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter", "mobShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        final ScrollMentionTextView scrollMentionTextView;
        LVideoBriefStruct lVideoBriefStruct;
        String str;
        AlbumInfoStruct albumInfoStruct;
        ArrayList arrayList;
        String strRelease;
        View view;
        View view2;
        int length;
        int length2;
        View view3;
        List<TextExtraStruct> textExtra;
        View view4;
        EpisodeInfoStructNew episodeInfoStructNew;
        if (qModel == null) {
            return;
        }
        Object parent = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (scrollMentionTextView = (ScrollMentionTextView) getQuery().find(R.id.p5e).viewNullable()) != null) {
            LVideoBriefStruct lVideoBriefStruct2 = videoItemParams.getAweme().lvideoBrief;
            if ((lVideoBriefStruct2 == null || (episodeInfoStructNew = lVideoBriefStruct2.episodeInfo) == null || (str = episodeInfoStructNew.title) == null) && ((lVideoBriefStruct = videoItemParams.getAweme().lvideoBrief) == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str = albumInfoStruct.subTitle) == null)) {
                str = "";
            }
            View viewViewNullable = getQuery().find(R.id.p___res_0x7f0a6be9).viewNullable();
            if (TextUtils.isEmpty(str) && (textExtra = videoItemParams.getAweme().getTextExtra()) != null && textExtra.isEmpty()) {
                if (viewViewNullable != null) {
                    parent = viewViewNullable.getParent();
                }
                if ((parent instanceof View) && (view4 = (View) parent) != null) {
                    view4.setVisibility(8);
                    return;
                }
                return;
            }
            this.b = getQuery().find(R.id.e2k).viewNullable();
            List<TextExtraStruct> textExtra2 = videoItemParams.getAweme().getTextExtra();
            if (textExtra2 != null && textExtra2.isEmpty()) {
                scrollMentionTextView.setText(str);
                if (viewViewNullable != null) {
                    parent = viewViewNullable.getParent();
                }
                if ((parent instanceof View) && (view3 = (View) parent) != null) {
                    view3.setVisibility(0);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(scrollMentionTextView, new ACListenerS18S0200000_4(this, videoItemParams, 238));
            } else {
                List<TextExtraStruct> textExtra3 = videoItemParams.getAweme().getTextExtra();
                final Aweme aweme = videoItemParams.getAweme();
                if (textExtra3 != null) {
                    arrayList = new ArrayList();
                    for (Object obj : textExtra3) {
                        TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
                        if (textExtraStruct.getHashTagName() != null && textExtraStruct.getType() == 1) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    strRelease = str;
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
                    strRelease = str;
                }
                SpannableString spannableString = new SpannableString(strRelease);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, this.e, 0, str.length(), 33);
                int length3 = str.length();
                this.d.clear();
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        final TextExtraStruct textExtraStruct3 = (TextExtraStruct) it2.next();
                        final String eventType = this.videoItemParams.getEventType();
                        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                        ClickableSpan clickableSpan = new ClickableSpan(this, textExtraStruct3, eventType, aweme) { // from class: X.098D
                            public final TextExtraStruct a;
                            public final String b;
                            public final Aweme c;
                            public final /* synthetic */ FeedBottomDescPresenter d;

                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint ds) {
                                Intrinsics.checkNotNullParameter(ds, "ds");
                                ds.setTypeface(Typeface.defaultFromStyle(1));
                                ds.setUnderlineText(false);
                            }

                            @Override // android.text.style.ClickableSpan
                            public final void onClick(View widget) {
                                String hashTagName;
                                String str2;
                                String str3;
                                AlbumInfoStruct albumInfoStruct2;
                                AlbumInfoStruct albumInfoStruct3;
                                AlbumInfoStruct albumInfoStruct4;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(widget.getContext(), "aweme://search");
                                smartRouteBuildRoute.withParam("enter_from", this.b);
                                TextExtraStruct textExtraStruct4 = this.a;
                                String str4 = "";
                                if (textExtraStruct4 == null || (hashTagName = textExtraStruct4.getHashTagName()) == null) {
                                    hashTagName = "";
                                }
                                smartRouteBuildRoute.withParam("keyword", hashTagName);
                                smartRouteBuildRoute.open();
                                FeedBottomDescPresenter feedBottomDescPresenter = this.d;
                                Aweme aweme2 = this.c;
                                TextExtraStruct textExtraStruct5 = this.a;
                                feedBottomDescPresenter.getClass();
                                if (aweme2 != null) {
                                    HashMap map = new HashMap();
                                    String hashTagName2 = textExtraStruct5.getHashTagName();
                                    if (hashTagName2 == null) {
                                        hashTagName2 = "";
                                    }
                                    map.put("hashtag", hashTagName2);
                                    String cid = textExtraStruct5.getCid();
                                    if (cid != null) {
                                        str4 = cid;
                                    }
                                    map.put("tag_id", str4);
                                    map.put("group_id", String.valueOf(aweme2.getAid()));
                                    map.put("ysz_show_position", "lvideo_title_topic");
                                    LVideoBriefStruct lVideoBriefStruct3 = aweme2.lvideoBrief;
                                    String str5 = null;
                                    if (lVideoBriefStruct3 != null && (albumInfoStruct4 = lVideoBriefStruct3.albumInfo) != null) {
                                        str2 = albumInfoStruct4.compassId;
                                    } else {
                                        str2 = null;
                                    }
                                    map.put("ysz_cid", String.valueOf(str2));
                                    LVideoBriefStruct lVideoBriefStruct4 = aweme2.lvideoBrief;
                                    if (lVideoBriefStruct4 != null && (albumInfoStruct3 = lVideoBriefStruct4.albumInfo) != null) {
                                        str3 = albumInfoStruct3.title;
                                    } else {
                                        str3 = null;
                                    }
                                    map.put("ysz_name", String.valueOf(str3));
                                    LVideoBriefStruct lVideoBriefStruct5 = aweme2.lvideoBrief;
                                    if (lVideoBriefStruct5 != null && (albumInfoStruct2 = lVideoBriefStruct5.albumInfo) != null) {
                                        str5 = albumInfoStruct2.albumType;
                                    }
                                    map.put("ysz_type", String.valueOf(str5));
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_title_click", map, "com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter", "com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter", "mobChallengeClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;)V", "0");
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(textExtraStruct3, "challenge");
                                Intrinsics.checkNotNullParameter(eventType, "eventType");
                                this.d = this;
                                this.a = textExtraStruct3;
                                this.b = eventType;
                                this.c = aweme;
                            }
                        };
                        String hashTagName = textExtraStruct3.getHashTagName();
                        if (hashTagName != null) {
                            length = hashTagName.length();
                        } else {
                            length = 0;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan, length3, length + length3 + 2, 33);
                        this.d.add(new C2250208kz(textExtraStruct3, length3));
                        String hashTagName2 = textExtraStruct3.getHashTagName();
                        if (hashTagName2 != null) {
                            length2 = hashTagName2.length();
                        } else {
                            length2 = 0;
                        }
                        length3 += length2 + 2;
                    }
                }
                if (!TextUtils.isEmpty(spannableString)) {
                    scrollMentionTextView.setText(spannableString);
                    scrollMentionTextView.setMovementMethod(LinkMovementMethod.getInstance());
                    scrollMentionTextView.setHighlightColor(0);
                    if (viewViewNullable != null) {
                        parent = viewViewNullable.getParent();
                    }
                    if ((parent instanceof View) && (view2 = (View) parent) != null) {
                        view2.setVisibility(0);
                    }
                } else {
                    if (viewViewNullable != null) {
                        parent = viewViewNullable.getParent();
                    }
                    if (!(parent instanceof View) || (view = (View) parent) == null) {
                        return;
                    }
                    view.setVisibility(8);
                    return;
                }
            }
            View view5 = this.b;
            if (view5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS3S0400000_4(view5, this, videoItemParams, scrollMentionTextView, 13));
            }
            TimonTransmit.android_view_View_postDelayed(scrollMentionTextView, new Runnable() { // from class: X.08gU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view6;
                    FeedBottomDescPresenter feedBottomDescPresenter = this.a;
                    CharSequence text = scrollMentionTextView.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    ScrollMentionTextView scrollMentionTextView2 = scrollMentionTextView;
                    int measuredWidth = scrollMentionTextView2.getMeasuredWidth();
                    feedBottomDescPresenter.getClass();
                    DynamicLayout dynamicLayout = new DynamicLayout(text, scrollMentionTextView2.getPaint(), measuredWidth, Layout.Alignment.ALIGN_NORMAL, scrollMentionTextView2.getLineSpacingExtra(), scrollMentionTextView2.getLineSpacingMultiplier(), scrollMentionTextView2.getIncludeFontPadding());
                    int lineCount = dynamicLayout.getLineCount();
                    feedBottomDescPresenter.c = dynamicLayout.getLineEnd(0);
                    if (lineCount > 1) {
                        scrollMentionTextView.setEllipsize(TextUtils.TruncateAt.END);
                        scrollMentionTextView.setSingleLine(true);
                        View view7 = this.a.b;
                        if (view7 != null && view7.getVisibility() == 0) {
                            return;
                        }
                        View view8 = this.a.b;
                        if (view8 != null) {
                            view8.setVisibility(0);
                        }
                        ViewTreeObserver viewTreeObserver = scrollMentionTextView.getViewTreeObserver();
                        if (viewTreeObserver != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, scrollMentionTextView);
                            return;
                        }
                        return;
                    }
                    View view9 = this.a.b;
                    if ((view9 == null || view9.getVisibility() != 8) && (view6 = this.a.b) != null) {
                        view6.setVisibility(8);
                    }
                }
            }, this.a);
        }
    }

    public final void T(Aweme aweme, TextExtraStruct textExtraStruct) {
        String str;
        String str2;
        AlbumInfoStruct albumInfoStruct;
        AlbumInfoStruct albumInfoStruct2;
        AlbumInfoStruct albumInfoStruct3;
        if (aweme == null) {
            return;
        }
        HashMap map = new HashMap();
        String hashTagName = textExtraStruct.getHashTagName();
        String str3 = "";
        if (hashTagName == null) {
            hashTagName = "";
        }
        map.put("hashtag", hashTagName);
        String cid = textExtraStruct.getCid();
        if (cid != null) {
            str3 = cid;
        }
        map.put("tag_id", str3);
        map.put("group_id", String.valueOf(aweme.getAid()));
        map.put("ysz_show_position", "lvideo_title_topic");
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        String str4 = null;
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
            str4 = albumInfoStruct.albumType;
        }
        map.put("ysz_type", String.valueOf(str4));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("challenge_title_show", map, "com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter", "com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter", "mobChallengeShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/model/TextExtraStruct;)V", "0");
    }

    public final boolean V(Aweme aweme, String str, boolean z) {
        Object obj;
        String str2;
        String str3;
        Integer numValueOf;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Integer numValueOf2;
        String str9;
        String str10;
        String str11;
        AlbumInfoStruct albumInfoStruct;
        AlbumInfoStruct albumInfoStruct2;
        AlbumInfoStruct albumInfoStruct3;
        AlbumInfoStruct albumInfoStruct4;
        AlbumInfoStruct albumInfoStruct5;
        EpisodeInfoStructNew episodeInfoStructNew;
        AlbumInfoStruct albumInfoStruct6;
        AlbumInfoStruct albumInfoStruct7;
        AlbumInfoStruct albumInfoStruct8;
        AlbumInfoStruct albumInfoStruct9;
        AlbumInfoStruct albumInfoStruct10;
        EpisodeInfoStructNew episodeInfoStructNew2;
        if (aweme == null || !C098E.LIZ()) {
            return false;
        }
        if (!TextUtils.equals(this.videoItemParams.getEventType(), "homepage_hot") && !TextUtils.equals(this.videoItemParams.getEventType(), "homepage_follow")) {
            return false;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        VideoItemParams videoItemParams = this.videoItemParams;
        C857510Xdi c857510Xdi = new C857510Xdi();
        c857510Xdi.LIZIZ = string;
        DetailPagePanelProxy.LJIIIIZZ(fragmentActivityActivity, videoItemParams, str, c857510Xdi);
        HashMap map = new HashMap();
        Map<String, String> mapLJII = C1697090u9g.LJII(this.videoItemParams.getEventType(), "", MapsKt__MapsKt.emptyMap(), aweme, null, Boolean.FALSE);
        if (mapLJII != null) {
            map.putAll(mapLJII);
        }
        map.put("enter_from", this.videoItemParams.getEventType());
        map.put("process_id", string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(aweme.getAid());
        map.put("group_id", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(aweme.getAuthorUid());
        map.put("author_id", StringBuilderCache.release(sb2));
        map.put("click_method", "click_btn");
        String str12 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_fold", obj);
        if (!aweme.isAd()) {
            str12 = "0";
        }
        map.put("if_ad", str12);
        map.put("business_type", "long_video");
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        if (lVideoBriefStruct != null && (episodeInfoStructNew2 = lVideoBriefStruct.episodeInfo) != null) {
            str2 = episodeInfoStructNew2.episodeId;
        } else {
            str2 = null;
        }
        map.put("episode_id", String.valueOf(str2));
        LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
        if (lVideoBriefStruct2 != null && (albumInfoStruct10 = lVideoBriefStruct2.albumInfo) != null) {
            str3 = albumInfoStruct10.albumId;
        } else {
            str3 = null;
        }
        map.put("album_id", String.valueOf(str3));
        LVideoBriefStruct lVideoBriefStruct3 = aweme.lvideoBrief;
        if (lVideoBriefStruct3 != null && (albumInfoStruct9 = lVideoBriefStruct3.albumInfo) != null) {
            numValueOf = Integer.valueOf(albumInfoStruct9.groupSource);
        } else {
            numValueOf = null;
        }
        map.put("group_source", String.valueOf(numValueOf));
        LVideoBriefStruct lVideoBriefStruct4 = aweme.lvideoBrief;
        if (lVideoBriefStruct4 != null && (albumInfoStruct8 = lVideoBriefStruct4.albumInfo) != null) {
            str4 = albumInfoStruct8.compassId;
        } else {
            str4 = null;
        }
        map.put("ysz_cid", String.valueOf(str4));
        LVideoBriefStruct lVideoBriefStruct5 = aweme.lvideoBrief;
        if (lVideoBriefStruct5 != null && (albumInfoStruct7 = lVideoBriefStruct5.albumInfo) != null) {
            str5 = albumInfoStruct7.title;
        } else {
            str5 = null;
        }
        map.put("ysz_name", String.valueOf(str5));
        LVideoBriefStruct lVideoBriefStruct6 = aweme.lvideoBrief;
        if (lVideoBriefStruct6 != null && (albumInfoStruct6 = lVideoBriefStruct6.albumInfo) != null) {
            str6 = albumInfoStruct6.albumType;
        } else {
            str6 = null;
        }
        map.put("ysz_type", String.valueOf(str6));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title_click", map, "com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter", "com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter", "mobOpenRelatedPanel", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Z)V", "0");
        HashMap map2 = new HashMap();
        map2.put("enter_from", this.videoItemParams.getEventType());
        map2.put("block_type", "info_intro");
        LVideoBriefStruct lVideoBriefStruct7 = aweme.lvideoBrief;
        if (lVideoBriefStruct7 != null && (episodeInfoStructNew = lVideoBriefStruct7.episodeInfo) != null) {
            str7 = episodeInfoStructNew.episodeId;
        } else {
            str7 = null;
        }
        map2.put("episode_id", String.valueOf(str7));
        LVideoBriefStruct lVideoBriefStruct8 = aweme.lvideoBrief;
        if (lVideoBriefStruct8 != null && (albumInfoStruct5 = lVideoBriefStruct8.albumInfo) != null) {
            str8 = albumInfoStruct5.albumId;
        } else {
            str8 = null;
        }
        map2.put("album_id", String.valueOf(str8));
        LVideoBriefStruct lVideoBriefStruct9 = aweme.lvideoBrief;
        if (lVideoBriefStruct9 != null && (albumInfoStruct4 = lVideoBriefStruct9.albumInfo) != null) {
            numValueOf2 = Integer.valueOf(albumInfoStruct4.groupSource);
        } else {
            numValueOf2 = null;
        }
        map2.put("group_source", String.valueOf(numValueOf2));
        LVideoBriefStruct lVideoBriefStruct10 = aweme.lvideoBrief;
        if (lVideoBriefStruct10 != null && (albumInfoStruct3 = lVideoBriefStruct10.albumInfo) != null) {
            str9 = albumInfoStruct3.compassId;
        } else {
            str9 = null;
        }
        map2.put("ysz_cid", String.valueOf(str9));
        LVideoBriefStruct lVideoBriefStruct11 = aweme.lvideoBrief;
        if (lVideoBriefStruct11 != null && (albumInfoStruct2 = lVideoBriefStruct11.albumInfo) != null) {
            str10 = albumInfoStruct2.title;
        } else {
            str10 = null;
        }
        map2.put("ysz_name", String.valueOf(str10));
        LVideoBriefStruct lVideoBriefStruct12 = aweme.lvideoBrief;
        if (lVideoBriefStruct12 != null && (albumInfoStruct = lVideoBriefStruct12.albumInfo) != null) {
            str11 = albumInfoStruct.albumType;
        } else {
            str11 = null;
        }
        map2.put("ysz_type", String.valueOf(str11));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lvideo_info_click", map2, "com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter", "com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter.FeedBottomDescPresenter", "mobClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        return true;
    }
}
