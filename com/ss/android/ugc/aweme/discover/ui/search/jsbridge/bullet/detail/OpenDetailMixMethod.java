package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail;

import X.C0YD0;
import X.C0YDN;
import X.C0YR2;
import X.C1213540hZl;
import X.C405220Fnx;
import X.C8398039t;
import X.C861680XkR;
import X.C863290Xn2;
import X.C874530YCi;
import X.C876050YIe;
import X.C892520Yt5;
import X.InterfaceC1992507kW;
import X.InterfaceC537170KvI;
import X.InterfaceC874540YCj;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayTimeMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class OpenDetailMixMethod implements InterfaceC874540YCj {
    public final ContextProviderFactory LIZ;
    public final XContextProviderFactory LIZIZ;

    @Override // X.InterfaceC874540YCj
    public final XContextProviderFactory LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC874540YCj
    public final ContextProviderFactory getContextProviderFactory() {
        return this.LIZ;
    }

    @Override // X.InterfaceC874540YCj
    public final C892520Yt5 LIZ() {
        return C874530YCi.LIZLLL(this);
    }

    @Override // X.InterfaceC874540YCj
    public final void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, CompletionBlock<C0YDN> completionBlock) {
        C874530YCi.LJI(interfaceC537170KvI, completionBlock);
    }

    public OpenDetailMixMethod(ContextProviderFactory contextProviderFactory, XContextProviderFactory xContextProviderFactory) {
        this.LIZ = contextProviderFactory;
        this.LIZIZ = xContextProviderFactory;
    }

    @Override // X.InterfaceC874540YCj
    public final void LIZJ(String str, InterfaceC537170KvI interfaceC537170KvI, CompletionBlock completionBlock) {
        C874530YCi.LJ(str, interfaceC537170KvI, completionBlock);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03af  */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v97, types: [T, com.ss.android.ugc.aweme.feed.model.MixStruct] */
    @Override // X.InterfaceC874540YCj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData r21, X.InterfaceC537170KvI r22, com.bytedance.ies.xbridge.model.idl.CompletionBlock<X.C0YDN> r23) {
        /*
            Method dump skipped, instructions count: 955
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailMixMethod.LJ(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData, X.0KvI, com.bytedance.ies.xbridge.model.idl.CompletionBlock):void");
    }

    public static void LJFF(Aweme aweme, C0YD0 c0yd0, ItemMobParam itemMobParam, String eventType) {
        String str;
        ViewModel viewModel;
        ShortAnswer shortAnswer;
        String strInvoke;
        String requestId;
        String str2;
        int followStatus;
        String answerText;
        int i;
        int i2;
        int i3;
        Integer numValueOf;
        VideoAbstract videoAbstract;
        String contentText;
        User author;
        Function1<? super Aweme, String> function1;
        String aid;
        VideoAbstract videoAbstract2;
        FragmentActivity fragmentActivity;
        SearchResultActivity searchResultActivity;
        SearchResultFragment searchResultFragmentO4;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        q qVar = q.a.LIZ;
        Map<String, String> map = null;
        if (c0yd0 != null) {
            str = c0yd0.LIZJ;
        } else {
            str = null;
        }
        p pVarLIZJ = qVar.LIZJ(str);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (fragmentActivity instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) fragmentActivity) != null && (searchResultFragmentO4 = searchResultActivity.o4()) != null) {
            try {
                viewModel = ViewModelProviders.of(searchResultFragmentO4).get((Class<ViewModel>) C1213540hZl.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.bul.de.ope54", "stocal5autviplti", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            viewModel = null;
        }
        C405220Fnx.LIZLLL(aweme);
        if (pVarLIZJ != null) {
            pVarLIZJ.LJ();
            if (pVarLIZJ.LIZLLL != -1) {
                if (aweme != null && (videoAbstract2 = aweme.videoAbstract) != null) {
                    shortAnswer = videoAbstract2.getShortAnswer();
                } else {
                    shortAnswer = null;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - pVarLIZJ.LIZLLL;
                pVarLIZJ.LIZLLL = -1L;
                C1213540hZl c1213540hZl = (C1213540hZl) viewModel;
                if (c1213540hZl != null) {
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    c1213540hZl.bl1(jCurrentTimeMillis, aid);
                }
                VideoPlayTimeMobEvent videoPlayTimeMobEvent = new VideoPlayTimeMobEvent(itemMobParam);
                videoPlayTimeMobEvent.LIZJ = eventType;
                videoPlayTimeMobEvent.LJJJJL(aweme);
                videoPlayTimeMobEvent.LJJJLIIL = jCurrentTimeMillis;
                if (itemMobParam != null && (function1 = itemMobParam.LJJIFFI) != null) {
                    strInvoke = function1.invoke(aweme);
                } else {
                    strInvoke = null;
                }
                videoPlayTimeMobEvent.LJJIJIIJIL = strInvoke;
                videoPlayTimeMobEvent.LJJL = 0;
                if (aweme != null) {
                    requestId = aweme.getRequestId();
                } else {
                    requestId = null;
                }
                videoPlayTimeMobEvent.LJJLIIIJ = requestId;
                if (itemMobParam != null) {
                    str2 = itemMobParam.LJFF;
                } else {
                    str2 = null;
                }
                videoPlayTimeMobEvent.LJLL = str2;
                videoPlayTimeMobEvent.appendExtraParams(C0YR2.LIZLLL(aweme, "play_time", eventType));
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    followStatus = author.getFollowStatus();
                } else {
                    followStatus = 0;
                }
                String strValueOf = String.valueOf(followStatus);
                videoPlayTimeMobEvent.getClass();
                C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                videoPlayTimeMobEvent.LJ("relation_tag", strValueOf, c8398039t);
                videoPlayTimeMobEvent.LJ("postseek_duration", C405220Fnx.LIZ(aweme), c8398039t);
                videoPlayTimeMobEvent.LJ("has_abstract", C863290Xn2.LIZ(aweme), c8398039t);
                if (shortAnswer != null) {
                    answerText = shortAnswer.getAnswerText();
                } else {
                    answerText = null;
                }
                if (answerText != null && answerText.length() != 0) {
                    i = 0;
                } else {
                    i = 1;
                }
                videoPlayTimeMobEvent.LJ("has_summary_answer", String.valueOf(i ^ 1), c8398039t);
                if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                videoPlayTimeMobEvent.LJ("has_topic_sentence", String.valueOf(i2 ^ 1), c8398039t);
                if (shortAnswer == null) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                videoPlayTimeMobEvent.LJ("is_search_selected", String.valueOf(i3), c8398039t);
                if (aweme != null && (videoAbstract = aweme.videoAbstract) != null) {
                    numValueOf = Integer.valueOf(videoAbstract.getSectionsType());
                } else {
                    numValueOf = null;
                }
                videoPlayTimeMobEvent.LJ("has_part", String.valueOf(numValueOf), c8398039t);
                if (itemMobParam != null) {
                    map = itemMobParam.LJJIIJZLJL;
                }
                videoPlayTimeMobEvent.LJIIIZ(map);
                if (aweme != null && aweme.isAd() && C861680XkR.LIZ()) {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    Intrinsics.checkNotNull(videoPlayTimeMobEvent);
                    C876050YIe.LIZ(awemeRawAdLIZIZ, videoPlayTimeMobEvent, true);
                }
                videoPlayTimeMobEvent.post();
            }
        }
    }
}
