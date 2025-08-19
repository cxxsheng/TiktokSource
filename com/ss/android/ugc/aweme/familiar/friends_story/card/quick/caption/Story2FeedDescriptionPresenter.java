package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.caption;

import X.AbstractC1078480e3v;
import X.C045D;
import X.C1078470e3u;
import X.C1677760teV;
import X.C1DCZ;
import X.InterfaceC1220540hl3;
import X.InterfaceC19380410lD;
import X.InterfaceC986203mb;
import X.InterfaceC987503mo;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.friends_story.card.view.Story2CaptionTextView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public class Story2FeedDescriptionPresenter extends AbstractC1078480e3v {
    public Story2CaptionTextView n;
    public DuxTextView o;

    public String b0() {
        return "";
    }

    public String c0() {
        return "";
    }

    public String d0() {
        return "";
    }

    public final void Z(boolean z) {
        int i;
        Story2CaptionTextView story2CaptionTextView = this.n;
        if (story2CaptionTextView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            story2CaptionTextView.setVisibility(i);
        }
    }

    public final void a0(boolean z) {
        int i;
        DuxTextView duxTextView = this.o;
        if (duxTextView != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            duxTextView.setVisibility(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(boolean r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L7
            r3.a0(r0)
            return
        L7:
            r1 = 1
            r3.a0(r1)
            com.bytedance.dux.text.DuxTextView r2 = r3.o
            if (r2 == 0) goto L27
            X.03mo r0 = r3.k
            if (r0 == 0) goto L28
            boolean r0 = r0.wk0()
            if (r0 != r1) goto L28
            android.content.Context r1 = r3.d
            if (r1 == 0) goto L34
            r0 = 2131854937(0x7f118659, float:1.9343563E38)
            java.lang.String r0 = r1.getString(r0)
        L24:
            r2.setText(r0)
        L27:
            return
        L28:
            android.content.Context r1 = r3.d
            if (r1 == 0) goto L34
            r0 = 2131854938(0x7f11865a, float:1.9343565E38)
            java.lang.String r0 = r1.getString(r0)
            goto L24
        L34:
            r0 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.friends_story.card.quick.caption.Story2FeedDescriptionPresenter.X(boolean):void");
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Story2CaptionTextView story2CaptionTextView = (Story2CaptionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.tv_description);
        if (story2CaptionTextView != null) {
            Intrinsics.checkNotNullExpressionValue(story2CaptionTextView.getContext(), "getContext(...)");
            story2CaptionTextView.setOptLine(C045D.LIZIZ(r1) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 76, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            story2CaptionTextView = null;
        }
        this.n = story2CaptionTextView;
        this.o = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._1_l_res_0x7f0ab780);
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) throws Resources.NotFoundException {
        int lineHeight;
        CharSequence text;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        super.T(c1078470e3u);
        InterfaceC987503mo interfaceC987503mo = this.k;
        boolean z = false;
        if (interfaceC987503mo != null) {
            interfaceC987503mo.MH(false);
        }
        Story2CaptionTextView story2CaptionTextView = this.n;
        if (story2CaptionTextView != null) {
            story2CaptionTextView.LJJIIJZLJL(4);
        }
        final Story2CaptionTextView story2CaptionTextView2 = this.n;
        if (story2CaptionTextView2 != null) {
            final Aweme aweme = this.j;
            String eventType = this.h;
            final ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(this, 380);
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            story2CaptionTextView2.I = eventType;
            if (aweme != null && !aweme.isHashTag()) {
                aweme.convertChallengeToHashTag();
            }
            story2CaptionTextView2.setOnSpanClickListener(new InterfaceC1220540hl3() { // from class: X.0da0
                @Override // X.InterfaceC1220540hl3
                public final void onClick(View view, TextExtraStruct textExtraStruct) {
                    String str;
                    Story2CaptionTextView story2CaptionTextView3 = story2CaptionTextView2;
                    Aweme aweme2 = aweme;
                    Function1<TextExtraStruct, Unit> function1 = aLambdaS908S0100000_24;
                    story2CaptionTextView3.getClass();
                    if (textExtraStruct != null && aweme2 != null) {
                        if (textExtraStruct.getType() == 1) {
                            Context context = story2CaptionTextView3.getContext();
                            if ((context instanceof FragmentActivity) && context != null) {
                                if (C1059920dZz.LIZ && !textExtraStruct.isCommerce()) {
                                    Context context2 = story2CaptionTextView3.getContext();
                                    if ((context2 instanceof FragmentActivity) && context2 != null) {
                                        String json = GsonUtil.toJson(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_enter_from", story2CaptionTextView3.I), TuplesKt.to("search_enter_method", "video_title_challenge"), TuplesKt.to("search_group_id", aweme2.getAid()), TuplesKt.to("search_author_id", aweme2.getAuthorUid())));
                                        String string = new Uri.Builder().scheme("aweme").authority("search").appendQueryParameter("keyword", textExtraStruct.getHashTagName()).build().toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), string);
                                        smartRouteBuildRoute.withParam("search_from", "video_title_challenge");
                                        smartRouteBuildRoute.withParam("author_id", aweme2.getAuthorUid());
                                        smartRouteBuildRoute.withParam("entrance_log", json);
                                        smartRouteBuildRoute.withParam("is_challenge_hashtag", true);
                                        smartRouteBuildRoute.withParam("group_id", aweme2.getAid());
                                        smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
                                        smartRouteBuildRoute.withParam("enter_from", story2CaptionTextView3.I);
                                        smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
                                        smartRouteBuildRoute.open();
                                        return;
                                    }
                                    return;
                                }
                                ServiceManager serviceManager = ServiceManager.get();
                                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                                ISearchService iSearchService = (ISearchService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(ISearchService.class));
                                if (iSearchService != null && iSearchService.LLLZL(null, textExtraStruct)) {
                                    str = "aweme://topic/detail";
                                } else {
                                    str = "aweme://challenge/detail/";
                                }
                                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, str);
                                smartRouteBuildRoute2.withParam("aweme_id", aweme2.getAid());
                                smartRouteBuildRoute2.withParam("structure_enter_method", "comment_title_hashtag");
                                smartRouteBuildRoute2.withParam("id", textExtraStruct.getHashTagName());
                                smartRouteBuildRoute2.withParam("extra_challenge_from", story2CaptionTextView3.I);
                                smartRouteBuildRoute2.withParam("com.ss.android.ugc.aweme.intent.extra.EXTRA_CHALLENGE_TYPE", 0);
                                smartRouteBuildRoute2.withParam("extra_challenge_is_hashtag", true);
                                smartRouteBuildRoute2.withParam("is_commerce", String.valueOf(textExtraStruct.isCommerce()));
                                smartRouteBuildRoute2.open();
                                return;
                            }
                            return;
                        }
                        if (function1 == null) {
                            return;
                        }
                        function1.invoke(textExtraStruct);
                    }
                }
            });
        }
        System.currentTimeMillis();
        String strB0 = b0();
        if (strB0 != null && strB0.length() != 0) {
            String strC0 = c0();
            if (strC0 != null && strC0.length() != 0) {
                Context context = this.d;
                Story2CaptionTextView story2CaptionTextView3 = this.n;
                if (story2CaptionTextView3 != null) {
                    lineHeight = story2CaptionTextView3.getLineHeight();
                } else {
                    lineHeight = 0;
                }
                SpannableString spannableString = new SpannableString(EmojiViewHelper.convertToEmojiSpan(context, strC0, lineHeight));
                if (TextUtils.isEmpty(spannableString)) {
                    Z(false);
                    a0(false);
                    return;
                }
                Y(spannableString);
                Story2CaptionTextView story2CaptionTextView4 = this.n;
                if (story2CaptionTextView4 != null) {
                    Context context2 = this.d;
                    if (context2 != null) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f0601f2);
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = 0;
                    }
                    story2CaptionTextView4.setSpanColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                }
                Story2CaptionTextView story2CaptionTextView5 = this.n;
                if (story2CaptionTextView5 != null) {
                    story2CaptionTextView5.setMovementMethod(LinkMovementMethod.getInstance());
                }
                Story2CaptionTextView story2CaptionTextView6 = this.n;
                if (story2CaptionTextView6 == null || (text = story2CaptionTextView6.getText()) == null || text.length() == 0) {
                    z = true;
                }
                Z(!z);
                Story2CaptionTextView story2CaptionTextView7 = this.n;
                if (story2CaptionTextView7 != null) {
                    story2CaptionTextView7.setOnMeasureCallBack(new ALambdaS908S0100000_24(this, 381));
                }
                DuxTextView duxTextView = this.o;
                if (duxTextView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS16S0200000_2(this, spannableString, 470));
                }
                View view = this.e;
                if (view == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, spannableString, 471));
                return;
            }
            Z(false);
            a0(false);
            return;
        }
        Z(false);
        a0(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(android.text.SpannableString r9) throws android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.j
            r7 = 0
            if (r0 == 0) goto L82
            java.util.List r3 = com.ss.android.ugc.aweme.flowfeed.utils.j.LIZ(r0)
        L9:
            com.ss.android.ugc.aweme.familiar.friends_story.card.view.Story2CaptionTextView r2 = r8.n
            r0 = 1
            if (r2 == 0) goto L26
            X.0XjS r1 = new X.0XjS
            r1.<init>(r0)
            X.0din r0 = r2.getCustomSpanBuilder()
            java.lang.CharSequence r1 = com.ss.android.ugc.aweme.views.MentionTextView.LJJII(r9, r3, r1, r0)
            boolean r0 = r1 instanceof android.text.SpannableString
            if (r0 == 0) goto L26
            android.text.SpannableString r1 = (android.text.SpannableString) r1
            r2.h = r1
            r2.setText(r1)
        L26:
            com.ss.android.ugc.aweme.familiar.friends_story.card.view.Story2CaptionTextView r0 = r8.n
            if (r0 == 0) goto L80
            java.lang.CharSequence r6 = r0.getText()
        L2e:
            java.lang.String r0 = r8.d0()
            r5 = 0
            if (r0 == 0) goto L78
            int r0 = r0.length()
            if (r0 == 0) goto L78
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r8.d0()
            r1.append(r0)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            int r4 = r0.length()
            int r3 = r9.length()
            com.ss.android.ugc.aweme.familiar.friends_story.card.view.Story2CaptionTextView r2 = r8.n
            if (r2 == 0) goto L75
            if (r4 >= r3) goto L76
            java.lang.String r1 = r8.d0()
            if (r1 != 0) goto L65
            java.lang.String r1 = ""
        L65:
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r9, r1, r5, r0, r7)
            if (r0 == 0) goto L76
            if (r6 == 0) goto L72
            java.lang.CharSequence r7 = r6.subSequence(r4, r3)
        L72:
            r2.setText(r7)
        L75:
            return
        L76:
            r7 = r6
            goto L72
        L78:
            com.ss.android.ugc.aweme.familiar.friends_story.card.view.Story2CaptionTextView r0 = r8.n
            if (r0 == 0) goto L75
            r0.setText(r6)
            return
        L80:
            r6 = r7
            goto L2e
        L82:
            r3 = r7
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.friends_story.card.quick.caption.Story2FeedDescriptionPresenter.Y(android.text.SpannableString):void");
    }

    public final void e0(String str) {
        String aid;
        String authorUid;
        Integer numValueOf;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = "homepage_familiar";
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
        Aweme aweme = this.j;
        String authorUid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        Aweme aweme3 = this.j;
        if (aweme3 != null) {
            numValueOf = Integer.valueOf(aweme3.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        String str3 = ProfileManager.VERSION;
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("is_waterfall_detail", "0");
        InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
        String str4 = this.g.f;
        if (str4 != null) {
            str2 = str4;
        }
        Aweme aweme4 = this.j;
        if (aweme4 != null) {
            authorUid2 = aweme4.getAuthorUid();
        }
        if (!interfaceC19380410lDLIZ.LIZIZ(str2, authorUid2)) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_friend", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.friends_story.card.quick.caption.Story2FeedDescriptionPresenter", "com.ss.android.ugc.aweme.familiar.friends_story.card.quick.caption.Story2FeedDescriptionPresenter", "mobVideoTitle", "(Ljava/lang/String;)V", "0");
    }

    public final void f0(SpannableString spannableString) {
        Boolean boolValueOf;
        if (spannableString == null) {
            return;
        }
        Story2CaptionTextView story2CaptionTextView = this.n;
        if (story2CaptionTextView != null && !story2CaptionTextView.getMisLongDesc()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFoldExpandClick before click state = ");
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null) {
            boolValueOf = Boolean.valueOf(interfaceC987503mo.wk0());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1677760teV.LIZIZ("Story2_Desc_Pr", StringBuilderCache.release(sb));
        InterfaceC987503mo interfaceC987503mo2 = this.k;
        if (interfaceC987503mo2 != null && interfaceC987503mo2.wk0()) {
            Story2CaptionTextView story2CaptionTextView2 = this.n;
            if (story2CaptionTextView2 != null) {
                story2CaptionTextView2.setMaxLines(4);
            }
            Y(spannableString);
            InterfaceC987503mo interfaceC987503mo3 = this.k;
            if (interfaceC987503mo3 != null) {
                interfaceC987503mo3.MH(false);
            }
            X(true);
            e0("fold");
        } else {
            Story2CaptionTextView story2CaptionTextView3 = this.n;
            if (story2CaptionTextView3 != null) {
                story2CaptionTextView3.setMaxLines(UserPublishActiveness.INVALID_VALUE);
            }
            Story2CaptionTextView story2CaptionTextView4 = this.n;
            if (story2CaptionTextView4 != null) {
                story2CaptionTextView4.setText(spannableString);
            }
            Y(spannableString);
            InterfaceC987503mo interfaceC987503mo4 = this.k;
            if (interfaceC987503mo4 != null) {
                interfaceC987503mo4.MH(true);
            }
            X(true);
            e0("spread");
        }
        InterfaceC986203mb interfaceC986203mb = this.l;
        if (interfaceC986203mb != null) {
            interfaceC986203mb.k40();
        }
    }
}
