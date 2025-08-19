package kotlin.jvm.internal;

import X.C1338760kpj;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.anchor.MovieTagFeedsAnchor;
import com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment;
import com.ss.android.ugc.aweme.experiment.LoadingAnimDelayHelper;
import com.ss.android.ugc.aweme.experiment.LoadingAnimationDelayTime;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.router.AVRouterIntentParse;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.MvInfo;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ALambdaS95S1300000_28 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS95S1300000_28 aLambdaS95S1300000_28) {
        AVRouterIntentParse.LJIIIZ((Context) aLambdaS95S1300000_28.l1, (Uri) aLambdaS95S1300000_28.l3, aLambdaS95S1300000_28.s0, (Intent) aLambdaS95S1300000_28.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS95S1300000_28 aLambdaS95S1300000_28) {
        String aid;
        if (FYPAnimationDelayExperiment.LIZIZ() && !FYPAnimationDelayExperiment.LIZJ) {
            FYPAnimationDelayExperiment.LIZ((Runnable) aLambdaS95S1300000_28.l2, aLambdaS95S1300000_28.s0);
        } else {
            String aid2 = null;
            if (LoadingAnimationDelayTime.LIZ() == 0) {
                ((LoadingAnimDelayHelper) aLambdaS95S1300000_28.l3).LIZIZ.remove(aLambdaS95S1300000_28.s0);
                ((Runnable) aLambdaS95S1300000_28.l2).run();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((LoadingAnimDelayHelper) aLambdaS95S1300000_28.l3);
                sb.append(" delayLoadingAnimation not enable awemeId ");
                Aweme aweme = (Aweme) aLambdaS95S1300000_28.l1;
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                sb.append(aid2);
                sb.append(" return");
                StringBuilderCache.release(sb);
            } else if (LoadingAnimationDelayTime.LIZ() > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((LoadingAnimDelayHelper) aLambdaS95S1300000_28.l3);
                sb2.append(" delayLoadingAnimation contains ");
                sb2.append(((LoadingAnimDelayHelper) aLambdaS95S1300000_28.l3).LIZIZ.containsKey(aLambdaS95S1300000_28.s0));
                sb2.append(" awemeId ");
                Aweme aweme2 = (Aweme) aLambdaS95S1300000_28.l1;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                sb2.append(aid);
                StringBuilderCache.release(sb2);
                if (!((LoadingAnimDelayHelper) aLambdaS95S1300000_28.l3).LIZIZ.containsKey(aLambdaS95S1300000_28.s0)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append((LoadingAnimDelayHelper) aLambdaS95S1300000_28.l3);
                    sb3.append(" delayLoadingAnimation awemeId ");
                    Aweme aweme3 = (Aweme) aLambdaS95S1300000_28.l1;
                    if (aweme3 != null) {
                        aid2 = aweme3.getAid();
                    }
                    sb3.append(aid2);
                    sb3.append(" put ");
                    sb3.append(aLambdaS95S1300000_28.s0);
                    sb3.append(' ');
                    sb3.append((Runnable) aLambdaS95S1300000_28.l2);
                    StringBuilderCache.release(sb3);
                    ((LoadingAnimDelayHelper) aLambdaS95S1300000_28.l3).LIZIZ.put(aLambdaS95S1300000_28.s0, (Runnable) aLambdaS95S1300000_28.l2);
                    final LoadingAnimDelayHelper loadingAnimDelayHelper = (LoadingAnimDelayHelper) aLambdaS95S1300000_28.l3;
                    loadingAnimDelayHelper.LIZ.postDelayed(new Runnable() { // from class: X.0IV1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Iterator it = ((LinkedHashMap) loadingAnimDelayHelper.LIZIZ).values().iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            ((LinkedHashMap) loadingAnimDelayHelper.LIZIZ).clear();
                        }
                    }, LoadingAnimationDelayTime.LIZ());
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS95S1300000_28 aLambdaS95S1300000_28) {
        boolean z;
        String strLIZLLL;
        String strLIZIZ;
        Long lValueOf;
        String str;
        Integer numValueOf;
        Long lValueOf2;
        String str2;
        String str3;
        boolean z2;
        List<MvInfo> list;
        MvInfo mvInfo;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct;
        Music music;
        boolean z3 = true;
        int i = 0;
        if (C1338760kpj.LIZIZ((View) aLambdaS95S1300000_28.l2) != null) {
            z = true;
        } else {
            z = false;
        }
        Aweme aweme = ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).l;
        String aid = null;
        if (aweme != null) {
            strLIZLLL = AwemeUtilKt.LIZLLL(aweme);
        } else {
            strLIZLLL = null;
        }
        Aweme aweme2 = ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).l;
        if (aweme2 != null) {
            strLIZIZ = AwemeUtilKt.LIZIZ(aweme2);
        } else {
            strLIZIZ = null;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).B, "//movie/detail");
        smartRouteBuildRoute.withParam("mv_id", ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).G);
        smartRouteBuildRoute.withParam("enter_from", "mv_anchor_page");
        smartRouteBuildRoute.withParam("enter_method", "click_anchor");
        Aweme aweme3 = ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).l;
        if (aweme3 != null && (music = aweme3.getMusic()) != null) {
            lValueOf = Long.valueOf(music.getId());
        } else {
            lValueOf = null;
        }
        smartRouteBuildRoute.withParam("music_id", lValueOf);
        Aweme aweme4 = ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).l;
        if (aweme4 != null) {
            str = aweme4.dynamicTemplateTransitionPath;
        } else {
            str = null;
        }
        smartRouteBuildRoute.withParam("template_transition_path", str);
        Aweme aweme5 = ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).l;
        if (aweme5 != null) {
            numValueOf = Integer.valueOf(aweme5.isDynamicTemplate);
        } else {
            numValueOf = null;
        }
        smartRouteBuildRoute.withParam("is_dynamic_template", numValueOf);
        Aweme aweme6 = ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).l;
        if (aweme6 != null && (unifiedMusicGroupStruct = aweme6.unifiedMusicGroup) != null) {
            lValueOf2 = Long.valueOf(unifiedMusicGroupStruct.ugId);
        } else {
            lValueOf2 = null;
        }
        smartRouteBuildRoute.withParam("ug_id", lValueOf2);
        Aweme aweme7 = ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).l;
        if (aweme7 != null) {
            aid = aweme7.getAid();
        }
        if (aid == null) {
            aid = "";
        }
        smartRouteBuildRoute.withParam("group_id", aid);
        smartRouteBuildRoute.withParam("type", ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).H);
        smartRouteBuildRoute.withParam("mv_type", ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).H);
        if (((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).F) {
            str2 = "click_hint_mv_anchor";
        } else {
            str2 = "click_cover";
        }
        smartRouteBuildRoute.withParam("new_selected_type", str2);
        smartRouteBuildRoute.withParam("mv_source", "page_anchor");
        smartRouteBuildRoute.withParam("mv_loki_id", ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).K);
        Pair pair = (Pair) aLambdaS95S1300000_28.l1;
        if (pair == null || ((Number) pair.getFirst()).intValue() != 14) {
            z3 = false;
        }
        smartRouteBuildRoute.withParam("extra_is_note", z3);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        smartRouteBuildRoute.withParam("is_feed_video_anchor", str3);
        smartRouteBuildRoute.withParam("anchor_title", aLambdaS95S1300000_28.s0);
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        smartRouteBuildRoute.withParam("mv_provider", strLIZLLL);
        Aweme aweme8 = ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).l;
        if (aweme8 != null && (list = aweme8.mvInfo) != null && (mvInfo = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            z2 = mvInfo.isImageTemplate;
        } else {
            z2 = false;
        }
        smartRouteBuildRoute.withParam("is_image_template", z2);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        smartRouteBuildRoute.withParam("mv_ability", strLIZIZ);
        Aweme aweme9 = ((MovieTagFeedsAnchor) aLambdaS95S1300000_28.l3).l;
        if (aweme9 != null) {
            i = aweme9.isNewTextMode;
        }
        smartRouteBuildRoute.withParam("is_new_text_mode", i);
        smartRouteBuildRoute.open(10086);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S1300000_28(View view, View view2, MovieTagFeedsAnchor movieTagFeedsAnchor, Pair<Integer, String> pair, String str) {
        super(0);
        this.$t = str;
        this.l2 = view;
        this.l3 = view2;
        this.l1 = movieTagFeedsAnchor;
        this.s0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S1300000_28(String str, Runnable runnable, LoadingAnimDelayHelper loadingAnimDelayHelper, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = runnable;
        this.l3 = loadingAnimDelayHelper;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S1300000_28(Uri uri, String str, Context context, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l3 = uri;
        this.s0 = str;
        this.l1 = context;
        this.l2 = intent;
    }
}
